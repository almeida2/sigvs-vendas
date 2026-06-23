package com.projeto.exception;

import com.projeto.controller.ResponseEnvelope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(VendaSemItensException.class)
    public ResponseEntity<ResponseEnvelope<Void>> handleVendaSemItensException(VendaSemItensException ex) {
        ResponseEnvelope<Void> envelope = new ResponseEnvelope<>(
                HttpStatus.BAD_REQUEST.value(),
                false,
                ex.getMessage(),
                null
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(envelope);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ResponseEnvelope<Void>> handleIllegalArgumentException(IllegalArgumentException ex) {
        ResponseEnvelope<Void> envelope = new ResponseEnvelope<>(
                HttpStatus.BAD_REQUEST.value(),
                false,
                ex.getMessage(),
                null
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(envelope);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseEnvelope<Void>> handleGeneralException(Exception ex) {
        ResponseEnvelope<Void> envelope = new ResponseEnvelope<>(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                false,
                "Ocorreu um erro interno no servidor: " + ex.getMessage(),
                null
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(envelope);
    }
}
