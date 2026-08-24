package com.rocha.itau.desafioItau.controller;

import com.rocha.itau.desafioItau.model.EstatisticaResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.rocha.itau.desafioItau.service.TransacaoService;
import com.rocha.itau.desafioItau.model.Transacao;

import java.util.List;


@RestController
@RequestMapping("/transacao")
public class TransacaoController {

    private final TransacaoService transacaoService;

    public TransacaoController(TransacaoService transacaoService){
        this.transacaoService = transacaoService;
    }

    @PostMapping
    public ResponseEntity<Void> adicionar(@RequestBody Transacao transacao){
        transacaoService.novaTransacao(transacao);
        return ResponseEntity.status(HttpStatus.CREATED).build();

    }

    @DeleteMapping
    public ResponseEntity<Void> delete(){
        transacaoService.limparTransacoes();
        return ResponseEntity.ok().build();
    }
}
