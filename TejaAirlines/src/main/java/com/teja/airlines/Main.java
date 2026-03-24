package com.teja.airlines;

import javax.swing.SwingUtilities;
import com.teja.airlines.ui.auth.LoginUI;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new LoginUI();   // This opens your login screen
            }
        });
    }
}