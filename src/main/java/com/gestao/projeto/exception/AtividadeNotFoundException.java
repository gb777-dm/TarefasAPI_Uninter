package com.gestao.projeto.exception;

public class AtividadeNotFoundException extends RuntimeException {
    
    public AtividadeNotFoundException(String message) {
        super(message);
    }
    
    public AtividadeNotFoundException(Long id) {
        super("Atividade não encontrada com o ID: " + id);
    }
} 