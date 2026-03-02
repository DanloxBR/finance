package com.bringto.finance.ui;

import com.bringto.finance.model.Despesa;
import com.bringto.finance.service.DespesaService;
import com.bringto.finance.util.ArquivoUtil;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.time.LocalDate;

public class FinanceAppUI extends JFrame {

    private final JTextField campoDescricao;
    private final JTextField campoCategoria;
    private final JTextField campoValor;
    private final JTextArea areaTexto;

    private final DespesaService service;

    public FinanceAppUI() throws IOException {

        service = new DespesaService();
        ArquivoUtil.carregar().forEach(service::adicionar);

        setTitle("Super Mercado");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel painelCampos = new JPanel(new GridLayout(4, 2, 5, 5));

        painelCampos.add(new JLabel("Descrição:"));
        campoDescricao = new JTextField();
        painelCampos.add(campoDescricao);

        painelCampos.add(new JLabel("Categoria:"));
        campoCategoria = new JTextField();
        painelCampos.add(campoCategoria);

        painelCampos.add(new JLabel("Valor:"));
        campoValor = new JTextField();
        painelCampos.add(campoValor);

        JButton btnAdicionar = new JButton("Adicionar");
        JButton btnListar = new JButton("Listar");

        painelCampos.add(btnAdicionar);
        painelCampos.add(btnListar);

        add(painelCampos, BorderLayout.NORTH);

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        add(new JScrollPane(areaTexto), BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel();

        JButton btnTotal = new JButton("Total Geral");
        JButton btnCategoria = new JButton("Total por Categoria");
        JButton btnRemover = new JButton("Remover");

        painelBotoes.add(btnTotal);
        painelBotoes.add(btnCategoria);
        painelBotoes.add(btnRemover);

        add(painelBotoes, BorderLayout.SOUTH);

        btnAdicionar.addActionListener(e -> adicionar());
        btnListar.addActionListener(e -> listar());
        btnTotal.addActionListener(e -> mostrarTotal());
        btnCategoria.addActionListener(e -> totalCategoria());
        btnRemover.addActionListener(e -> remover());

        setVisible(true);
    }

    private void adicionar() {
        try {
            String desc = campoDescricao.getText();
            String cat = campoCategoria.getText();
            double valor = Double.parseDouble(campoValor.getText());

            service.adicionar(new Despesa(desc, cat, valor, LocalDate.now()));

            areaTexto.setText("Despesa adicionada com sucesso!");

            campoDescricao.setText("");
            campoCategoria.setText("");
            campoValor.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao adicionar despesa.");
        }
    }

    private void listar() {
        areaTexto.setText("");

        for (int i = 0; i < service.listar().size(); i++) {
            areaTexto.append(i + " - " + service.listar().get(i) + "\n");
        }
    }

    private void mostrarTotal() {
        areaTexto.setText("Total gasto: R$ " + service.totalGasto());
    }

    private void totalCategoria() {
        String categoria = JOptionPane.showInputDialog(this, "Digite a categoria:");

        if (categoria != null && !categoria.isEmpty()) {
            areaTexto.setText("Total da categoria: R$ " +
                    service.totalPorCategoria(categoria));
        }
    }

    private void remover() {
        try {
            String input = JOptionPane.showInputDialog(this,
                    "Digite o número da despesa que deseja remover:");

            if (input == null) return;

            int indice = Integer.parseInt(input);

            if (indice < 0 || indice >= service.listar().size()) {
                JOptionPane.showMessageDialog(this, "Índice inválido!");
                return;
            }

            service.remover(indice);

            areaTexto.setText("Despesa removida com sucesso!\n\n");
            listar();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao remover despesa.");
        }
    }
}