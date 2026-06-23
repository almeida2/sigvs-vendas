package com.projeto.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "vendas")
public class Venda {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private LocalDateTime dataVenda;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal valorTotal;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusVenda status;

    @OneToMany(mappedBy = "venda", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemVenda> itens = new ArrayList<>();

    // Construtor padrão exigido pelo JPA
    public Venda() {
        this.dataVenda = LocalDateTime.now();
        this.valorTotal = BigDecimal.ZERO;
        this.status = StatusVenda.PENDENTE;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDateTime dataVenda) {
        if (dataVenda == null) {
            throw new IllegalArgumentException("A data da venda não pode ser nula.");
        }
        this.dataVenda = dataVenda;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    // Regra do SKILL.md: Números não podem ser zero ou negativos
    public void setValorTotal(BigDecimal valorTotal) {
        if (valorTotal == null || valorTotal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor total da venda deve ser maior que zero.");
        }
        this.valorTotal = valorTotal;
    }

    public StatusVenda getStatus() {
        return status;
    }

    public void setStatus(StatusVenda status) {
        if (status == null) {
            throw new IllegalArgumentException("O status da venda não pode ser nulo.");
        }
        this.status = status;
    }

    // Encapsulamento: impede modificações diretas na lista por coleções externas
    public List<ItemVenda> getItens() {
        return Collections.unmodifiableList(itens);
    }

    // Método de negócio para adicionar itens validando o estado e recalculando o total
    public void adicionarItem(ItemVenda item) {
        if (item == null) {
            throw new IllegalArgumentException("O item da venda não pode ser nulo.");
        }
        this.itens.add(item);
        item.setVenda(this);
        atualizarValorTotal();
    }

    private void atualizarValorTotal() {
        this.valorTotal = itens.stream()
                .map(ItemVenda::getPrecoTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
