package com.rocha.itau.desafioItau.model;

public record EstatisticaResponse (
    long count,
    double sum,
    double avg,
    double min,
    double max
){}
