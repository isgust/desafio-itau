package com.rocha.itau.desafioItau.model;


import java.time.OffsetDateTime;

public record Transacao(
        Double valor,
        OffsetDateTime dataHora)
{

}
