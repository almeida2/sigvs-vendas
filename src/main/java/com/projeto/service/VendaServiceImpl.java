package com.projeto.service;

import com.projeto.dto.ItemVendaRequest;
import com.projeto.dto.ItemVendaResponse;
import com.projeto.dto.VendaRequest;
import com.projeto.dto.VendaResponse;
import com.projeto.exception.VendaSemItensException;
import com.projeto.model.ItemVenda;
import com.projeto.model.StatusVenda;
import com.projeto.model.Venda;
import com.projeto.repository.VendaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class VendaServiceImpl implements VendaService {

    private final VendaRepository vendaRepository;

    public VendaServiceImpl(VendaRepository vendaRepository) {
        this.vendaRepository = vendaRepository;
    }

    @Override
    @Transactional
    public VendaResponse criarVenda(VendaRequest request) {
        if (request == null || request.getItens() == null || request.getItens().isEmpty()) {
            throw new VendaSemItensException("A venda deve possuir pelo menos um item.");
        }

        Venda venda = new Venda();

        for (ItemVendaRequest itemReq : request.getItens()) {
            if (itemReq == null) {
                throw new IllegalArgumentException("O item da venda não pode ser nulo.");
            }
            ItemVenda item = new ItemVenda(
                    itemReq.getLivroId(),
                    itemReq.getQuantidade(),
                    itemReq.getPrecoUnitario()
            );
            venda.adicionarItem(item);
        }

        Venda savedVenda = vendaRepository.save(venda);
        return mapToResponse(savedVenda);
    }

    @Override
    @Transactional(readOnly = true)
    public VendaResponse buscarPorId(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("O ID da venda não pode ser nulo.");
        }
        Venda venda = vendaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Venda não encontrada com o ID: " + id));
        return mapToResponse(venda);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VendaResponse> listarVendas() {
        return vendaRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public VendaResponse atualizarStatus(UUID id, StatusVenda status) {
        if (id == null) {
            throw new IllegalArgumentException("O ID da venda não pode ser nulo.");
        }
        if (status == null) {
            throw new IllegalArgumentException("O status da venda não pode ser nulo.");
        }
        Venda venda = vendaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Venda não encontrada com o ID: " + id));
        venda.setStatus(status);
        Venda savedVenda = vendaRepository.save(venda);
        return mapToResponse(savedVenda);
    }

    private VendaResponse mapToResponse(Venda venda) {
        List<ItemVendaResponse> itensResponse = venda.getItens().stream()
                .map(item -> new ItemVendaResponse(
                        item.getId(),
                        item.getLivroId(),
                        item.getQuantidade(),
                        item.getPrecoUnitario(),
                        item.getPrecoTotal()
                ))
                .toList();

        return new VendaResponse(
                venda.getId(),
                venda.getDataVenda(),
                venda.getValorTotal(),
                venda.getStatus(),
                itensResponse
        );
    }
}
