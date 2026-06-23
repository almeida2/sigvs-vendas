package com.projeto.dto;

import com.projeto.model.StatusVenda;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class VendaResponse {
    private UUID id;
    private LocalDateTime dataVenda;
    private BigDecimal valorTotal;
    private StatusVenda status;
    private List<ItemVendaResponse> itens;

    public VendaResponse() {}

    public VendaResponse(UUID id, LocalDateTime dataVenda, BigDecimal valorTotal, StatusVenda status, List<ItemVendaResponse> itens) {
        this.id = id;
        this.dataVenda = dataVenda;
        this.valorTotal = valorTotal;
        this.status = status;
        this.itens = itens;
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
        this.dataVenda = dataVenda;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public StatusVenda getStatus() {
        return status;
    }

    public void setStatus(StatusVenda status) {
        this.status = status;
    }

    public List<ItemVendaResponse> getItens() {
        return itens;
    }

    public void setItens(List<ItemVendaResponse> itens) {
        this.itens = itens;
    }
}
