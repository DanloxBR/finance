package com.bringto.finance;

import com.bringto.finance.ui.FinanceAppUI;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            try {
                new FinanceAppUI();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}