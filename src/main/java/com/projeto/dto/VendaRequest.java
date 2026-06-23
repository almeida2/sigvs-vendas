package com.projeto.dto;

import java.util.List;

public class VendaRequest {
    private List<ItemVendaRequest> itens;

    public VendaRequest() {}

    public VendaRequest(List<ItemVendaRequest> itens) {
        this.itens = itens;
    }

    public List<ItemVendaRequest> getItens() {
        return itens;
    }

    public void setItens(List<ItemVendaRequest> itens) {
        this.itens = itens;
    }
}
