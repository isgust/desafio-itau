package com.rocha.itau.desafioItau.controller;

import com.rocha.itau.desafioItau.model.EstatisticaResponse;
import com.rocha.itau.desafioItau.model.Transacao;
import com.rocha.itau.desafioItau.service.TransacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/estatistica")
public class EstatisticaController {

    private final TransacaoService transacaoService;

    public EstatisticaController(TransacaoService transacaoService){
        this.transacaoService = transacaoService;
    }

    @GetMapping
    public ResponseEntity<EstatisticaResponse> listarEstatistica(){
        EstatisticaResponse estatistica =  transacaoService.estatistica();
        return ResponseEntity.ok(estatistica);
    }




}
