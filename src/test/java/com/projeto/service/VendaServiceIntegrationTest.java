package com.projeto.service;

import com.projeto.dto.ItemVendaRequest;
import com.projeto.dto.VendaRequest;
import com.projeto.dto.VendaResponse;
import com.projeto.exception.VendaSemItensException;
import com.projeto.model.StatusVenda;
import com.projeto.repository.VendaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class VendaServiceIntegrationTest {

    @Autowired
    private VendaService vendaService;

    @Autowired
    private VendaRepository vendaRepository;

    @BeforeEach
    void setUp() {
        vendaRepository.deleteAll();
    }

    @Test
    void criarVenda_ComSucesso() {
        // GIVEN
        List<ItemVendaRequest> itens = new ArrayList<>();
        itens.add(new ItemVendaRequest("livro-1", 2, new BigDecimal("49.90")));
        itens.add(new ItemVendaRequest("livro-2", 1, new BigDecimal("25.00")));
        VendaRequest request = new VendaRequest(itens);

        // WHEN
        VendaResponse response = vendaService.criarVenda(request);

        // THEN
        assertNotNull(response.getId());
        assertNotNull(response.getDataVenda());
        assertEquals(StatusVenda.PENDENTE, response.getStatus());
        assertEquals(new BigDecimal("124.80"), response.getValorTotal()); // (2 * 49.90) + (1 * 25.00) = 99.80 + 25.00 = 124.80
        assertEquals(2, response.getItens().size());

        // Validando itens individualmente
        var item1 = response.getItens().stream().filter(i -> i.getLivroId().equals("livro-1")).findFirst().orElseThrow();
        assertEquals(2, item1.getQuantidade());
        assertEquals(new BigDecimal("49.90"), item1.getPrecoUnitario());
        assertEquals(new BigDecimal("99.80"), item1.getPrecoTotal());
    }

    @Test
    void criarVenda_Erro_SemItens() {
        // GIVEN: Request com lista de itens nula
        VendaRequest requestNull = new VendaRequest(null);
        // GIVEN: Request com lista de itens vazia
        VendaRequest requestVazio = new VendaRequest(Collections.emptyList());

        // WHEN & THEN
        assertThrows(VendaSemItensException.class, () -> vendaService.criarVenda(requestNull));
        assertThrows(VendaSemItensException.class, () -> vendaService.criarVenda(requestVazio));
    }

    @Test
    void criarVenda_Erro_QuantidadeInvalida() {
        // GIVEN: Item com quantidade zero
        List<ItemVendaRequest> itens = new ArrayList<>();
        itens.add(new ItemVendaRequest("livro-1", 0, new BigDecimal("49.90")));
        VendaRequest requestZero = new VendaRequest(itens);

        // GIVEN: Item com quantidade negativa
        List<ItemVendaRequest> itensNegativos = new ArrayList<>();
        itensNegativos.add(new ItemVendaRequest("livro-1", -5, new BigDecimal("49.90")));
        VendaRequest requestNegativo = new VendaRequest(itensNegativos);

        // WHEN & THEN
        assertThrows(IllegalArgumentException.class, () -> vendaService.criarVenda(requestZero));
        assertThrows(IllegalArgumentException.class, () -> vendaService.criarVenda(requestNegativo));
    }

    @Test
    void criarVenda_Erro_PrecoUnitarioInvalido() {
        // GIVEN: Preço unitário zero
        List<ItemVendaRequest> itensZero = new ArrayList<>();
        itensZero.add(new ItemVendaRequest("livro-1", 2, BigDecimal.ZERO));
        VendaRequest requestZero = new VendaRequest(itensZero);

        // GIVEN: Preço unitário negativo
        List<ItemVendaRequest> itensNegativos = new ArrayList<>();
        itensNegativos.add(new ItemVendaRequest("livro-1", 2, new BigDecimal("-10.00")));
        VendaRequest requestNegativo = new VendaRequest(itensNegativos);

        // WHEN & THEN
        assertThrows(IllegalArgumentException.class, () -> vendaService.criarVenda(requestZero));
        assertThrows(IllegalArgumentException.class, () -> vendaService.criarVenda(requestNegativo));
    }

    @Test
    void criarVenda_Erro_LivroIdInvalido() {
        // GIVEN: livroId nulo
        List<ItemVendaRequest> itensNull = new ArrayList<>();
        itensNull.add(new ItemVendaRequest(null, 2, new BigDecimal("49.90")));
        VendaRequest requestNull = new VendaRequest(itensNull);

        // GIVEN: livroId vazio
        List<ItemVendaRequest> itensVazio = new ArrayList<>();
        itensVazio.add(new ItemVendaRequest("   ", 2, new BigDecimal("49.90")));
        VendaRequest requestVazio = new VendaRequest(itensVazio);

        // WHEN & THEN
        assertThrows(IllegalArgumentException.class, () -> vendaService.criarVenda(requestNull));
        assertThrows(IllegalArgumentException.class, () -> vendaService.criarVenda(requestVazio));
    }

    @Test
    void buscarPorId_ComSucesso() {
        // GIVEN
        List<ItemVendaRequest> itens = List.of(new ItemVendaRequest("livro-1", 1, new BigDecimal("10.00")));
        VendaResponse criada = vendaService.criarVenda(new VendaRequest(itens));

        // WHEN
        VendaResponse buscada = vendaService.buscarPorId(criada.getId());

        // THEN
        assertNotNull(buscada);
        assertEquals(criada.getId(), buscada.getId());
        assertEquals(criada.getValorTotal(), buscada.getValorTotal());
    }

    @Test
    void buscarPorId_Erro_NaoEncontrado() {
        // GIVEN
        UUID randomId = UUID.randomUUID();

        // WHEN & THEN
        assertThrows(IllegalArgumentException.class, () -> vendaService.buscarPorId(randomId));
    }

    @Test
    void listarVendas_ComSucesso() {
        // GIVEN: Nenhuma venda cadastrada
        assertEquals(0, vendaService.listarVendas().size());

        // GIVEN: Cadastra duas vendas
        vendaService.criarVenda(new VendaRequest(List.of(new ItemVendaRequest("livro-1", 1, new BigDecimal("10.00")))));
        vendaService.criarVenda(new VendaRequest(List.of(new ItemVendaRequest("livro-2", 2, new BigDecimal("20.00")))));

        // WHEN & THEN
        assertEquals(2, vendaService.listarVendas().size());
    }

    @Test
    void atualizarStatus_ComSucesso() {
        // GIVEN
        List<ItemVendaRequest> itens = List.of(new ItemVendaRequest("livro-1", 1, new BigDecimal("10.00")));
        VendaResponse criada = vendaService.criarVenda(new VendaRequest(itens));
        assertEquals(StatusVenda.PENDENTE, criada.getStatus());

        // WHEN
        VendaResponse atualizada = vendaService.atualizarStatus(criada.getId(), StatusVenda.CONFIRMADA);

        // THEN
        assertEquals(StatusVenda.CONFIRMADA, atualizada.getStatus());
        
        // Verifica no banco
        VendaResponse buscada = vendaService.buscarPorId(criada.getId());
        assertEquals(StatusVenda.CONFIRMADA, buscada.getStatus());
    }

    @Test
    void atualizarStatus_Erro_NaoEncontrado() {
        // GIVEN
        UUID randomId = UUID.randomUUID();

        // WHEN & THEN
        assertThrows(IllegalArgumentException.class, () -> vendaService.atualizarStatus(randomId, StatusVenda.CANCELADA));
    }
}
