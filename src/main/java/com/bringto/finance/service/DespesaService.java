package com.bringto.finance.service;

import com.bringto.finance.model.Despesa;
import java.util.ArrayList;
import java.util.List;

public class DespesaService {

    private final List<Despesa> despesas = new ArrayList<>();

    public void adicionar(Despesa despesa) {
        despesas.add(despesa);
    }

    public List<Despesa> listar() {
        return despesas;
    }

    public void remover(int indice) {
        despesas.remove(indice);
    }

    public double totalGasto() {
        double total = 0;
        for (Despesa d : despesas) {
            total += d.getValor();
        }
        return total;
    }

    public double totalPorCategoria(String categoria) {
        double total = 0;
        for (Despesa d : despesas) {
            if (d.getCategoria().equalsIgnoreCase(categoria)) {
                total += d.getValor();
            }
        }
        return total;
    }
}