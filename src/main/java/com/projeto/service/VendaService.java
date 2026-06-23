package com.projeto.service;

import com.projeto.dto.VendaRequest;
import com.projeto.dto.VendaResponse;
import com.projeto.model.StatusVenda;
import java.util.List;
import java.util.UUID;

public interface VendaService {
    VendaResponse criarVenda(VendaRequest request);
    VendaResponse buscarPorId(UUID id);
    List<VendaResponse> listarVendas();
    VendaResponse atualizarStatus(UUID id, StatusVenda status);
}
