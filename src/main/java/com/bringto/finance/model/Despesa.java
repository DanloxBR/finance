package com.bringto.finance.model;

import java.time.LocalDate;

public class Despesa {
    private final String descricao;
    private final String categoria;
    private final double valor;
    private final LocalDate data;

    public Despesa(String descricao, String categoria, double valor, LocalDate data) {
        this.descricao = descricao;
        this.categoria = categoria;
        this.valor = valor;
        this.data = data;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getValor() {
        return valor;
    }

    public LocalDate getData() {
        return data;
    }

    @Override
    public String toString() {
        return descricao + " | " + categoria + " | R$ " + valor + " | " + data;
    }
}
