package com.bringto.finance.util;

import com.bringto.finance.model.Despesa;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ArquivoUtil {

    private static final String CAMINHO = "despesas.txt";

    public static void salvar(List<Despesa> despesas) throws IOException {

        BufferedWriter writer = new BufferedWriter(new FileWriter(CAMINHO));

        for (Despesa d : despesas) {
            writer.write(
                    d.getDescricao() + ";" +
                            d.getCategoria() + ";" +
                            d.getValor() + ";" +
                            d.getData()
            );
            writer.newLine();
        }

        writer.close();
    }

    public static List<Despesa> carregar() throws IOException {

        List<Despesa> lista = new ArrayList<>();

        File arquivo = new File(CAMINHO);

        if (!arquivo.exists()) {
            return lista;
        }

        BufferedReader reader = new BufferedReader(new FileReader(arquivo));

        String linha;

        while ((linha = reader.readLine()) != null) {

            String[] partes = linha.split(";");

            String descricao = partes[0];
            String categoria = partes[1];
            double valor = Double.parseDouble(partes[2]);
            LocalDate data = LocalDate.parse(partes[3]);

            lista.add(new Despesa(descricao, categoria, valor, data));
        }

        reader.close();

        return lista;
    }
}