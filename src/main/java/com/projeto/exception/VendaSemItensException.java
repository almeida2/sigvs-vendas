package com.projeto.exception;

public class VendaSemItensException extends IllegalArgumentException {
    public VendaSemItensException(String message) {
        super(message);
    }
}
