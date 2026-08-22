package com.academia.academia_api.exception;

public class DadosInconsistentesException extends RuntimeException{
    
    public DadosInconsistentesException(String mensagem){
        super(mensagem);
    }
}
