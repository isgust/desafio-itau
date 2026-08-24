package com.rocha.itau.desafioItau.service;

import com.rocha.itau.desafioItau.model.EstatisticaResponse;
import org.springframework.stereotype.Service;
import com.rocha.itau.desafioItau.model.Transacao;
import com.rocha.itau.desafioItau.model.EstatisticaResponse;
import com.rocha.itau.desafioItau.exception.TransacaoInvalidException;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class TransacaoService {
    private List<Transacao> transacoes = new CopyOnWriteArrayList<>();

    public void novaTransacao(Transacao transacao){
        validarTransacao(transacao);
        transacoes.add(transacao);
    }

    public void validarTransacao(Transacao transacao){
        //Tenham os campos valor e dataHora preenchidos
        if (transacao.valor() == null || transacao.dataHora() == null){
            throw new TransacaoInvalidException("Um dos campos não foi preenchido");
        }
        //A transação NÃO DEVE acontecer no futuro
        if(transacao.dataHora().isAfter(OffsetDateTime.now())){
            throw new TransacaoInvalidException("Transferencia invalida por questão de data futura");
        }
        // Já atende a 4 e a 5
        if (transacao.valor() < 0 ){
            throw  new TransacaoInvalidException("Valor negativo");
        }
    }

    public void limparTransacoes(){
        transacoes.clear();
    }

    public EstatisticaResponse estatistica(){
        //Logica de Count e soma
        int contador = 0;
        double valorSoma = 0;
        double avg = 0;
        double maiorValor = 0;
        double menorValor = Double.MAX_VALUE;
        OffsetDateTime limiteTempo = OffsetDateTime.now().minusSeconds(60);
        for (Transacao t : transacoes){
            if (t.dataHora().isAfter(limiteTempo)){
                //Count
                contador++;
                //Sum
                valorSoma = valorSoma + t.valor();
                // Maior valor
                if(t.valor() > maiorValor) {
                    maiorValor = t.valor();
                }
                if (t.valor() < menorValor) {
                    menorValor = t.valor();
                }

            }

        }
        if(contador == 0){
            menorValor = 0;
        }

        //Avg
        if (valorSoma > 0) {
            avg = valorSoma / contador;
        }

        List<Double> estatisticas = new ArrayList<>();

        return new EstatisticaResponse(contador, valorSoma, avg,  menorValor, maiorValor);
    }

    public List<Transacao> buscarTransacoes(){
        return transacoes;
    }
}
