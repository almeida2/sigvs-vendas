package com.projeto.controller;

import com.projeto.dto.VendaRequest;
import com.projeto.dto.VendaResponse;
import com.projeto.model.StatusVenda;
import com.projeto.service.VendaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/vendas")
public class VendaController {

    private final VendaService vendaService;

    public VendaController(VendaService vendaService) {
        this.vendaService = vendaService;
    }

    @PostMapping
    public ResponseEntity<ResponseEnvelope<VendaResponse>> criarVenda(@RequestBody VendaRequest request) {
        VendaResponse response = vendaService.criarVenda(request);
        ResponseEnvelope<VendaResponse> envelope = new ResponseEnvelope<>(
                HttpStatus.CREATED.value(),
                true,
                "Venda criada com sucesso.",
                response
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(envelope);
    }

    @GetMapping
    public ResponseEntity<ResponseEnvelope<List<VendaResponse>>> listarVendas() {
        List<VendaResponse> response = vendaService.listarVendas();
        ResponseEnvelope<List<VendaResponse>> envelope = new ResponseEnvelope<>(
                HttpStatus.OK.value(),
                true,
                "Lista de vendas recuperada com sucesso.",
                response
        );
        return ResponseEntity.ok(envelope);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseEnvelope<VendaResponse>> buscarPorId(@PathVariable UUID id) {
        VendaResponse response = vendaService.buscarPorId(id);
        ResponseEnvelope<VendaResponse> envelope = new ResponseEnvelope<>(
                HttpStatus.OK.value(),
                true,
                "Venda recuperada com sucesso.",
                response
        );
        return ResponseEntity.ok(envelope);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ResponseEnvelope<VendaResponse>> atualizarStatus(
            @PathVariable UUID id,
            @RequestParam StatusVenda status) {
        VendaResponse response = vendaService.atualizarStatus(id, status);
        ResponseEnvelope<VendaResponse> envelope = new ResponseEnvelope<>(
                HttpStatus.OK.value(),
                true,
                "Status da venda atualizado com sucesso.",
                response
        );
        return ResponseEntity.ok(envelope);
    }
}
