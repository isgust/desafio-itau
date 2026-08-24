package com.rocha.itau.desafioItau.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
public class TransacaoInvalidException extends RuntimeException{
    public TransacaoInvalidException(String mensagem){
        super(mensagem);
    }

    public TransacaoInvalidException(){
        super();
    }
}

