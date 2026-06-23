package com.projeto.dto;

import java.math.BigDecimal;

public class ItemVendaRequest {
    private String livroId;
    private Integer quantidade;
    private BigDecimal precoUnitario;

    public ItemVendaRequest() {}

    public ItemVendaRequest(String livroId, Integer quantidade, BigDecimal precoUnitario) {
        this.livroId = livroId;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public String getLivroId() {
        return livroId;
    }

    public void setLivroId(String livroId) {
        this.livroId = livroId;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(BigDecimal precoUnitario) {
        this.precoUnitario = precoUnitario;
    }
}
