package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class TresEnRayaSwing extends JFrame {
    private final JButton[] celdas = new JButton[9];
    private String[] tablero = {"_","_","_","_","_","_","_","_","_"};
    private String turno = "X";
    private boolean gameOver = false;
    private final JLabel estado = new JLabel("Turno: X");
    private final JButton reiniciarBtn = new JButton("Reiniciar");

    public TresEnRayaSwing() {
        super("Tres en Raya");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Barra superior: estado + reiniciar
        JPanel top = new JPanel(new BorderLayout(10, 10));
        estado.setHorizontalAlignment(SwingConstants.CENTER);
        estado.setFont(estado.getFont().deriveFont(Font.BOLD, 16f));
        top.add(estado, BorderLayout.CENTER);
        reiniciarBtn.addActionListener(e -> reiniciar());
        top.add(reiniciarBtn, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        // Tablero 3x3
        JPanel grid = new JPanel(new GridLayout(3, 3, 6, 6));
        Font f = new Font(Font.SANS_SERIF, Font.BOLD, 40);
        for (int i = 0; i < 9; i++) {
            JButton b = new JButton("");
            b.setFont(f);
            b.setFocusPainted(false);
            b.setBackground(Color.WHITE);
            final int idx = i;
            b.addActionListener((ActionEvent e) -> clickCelda(idx));
            celdas[i] = b;
            grid.add(b);
        }
        add(grid, BorderLayout.CENTER);

        setSize(360, 420);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void clickCelda(int i) {
        if (gameOver) return;
        if (!tablero[i].equals("_")) return;           // ya ocupada

        tablero[i] = turno;
        celdas[i].setText(turno);

        // ¿Ganó?
        if (evaluateWin(tablero)) {
            estado.setText("¡Gana " + turno + "!");
            gameOver = true;
            resaltarLineaGanadora();                   // opcional (si detectamos cuál)
            return;
        }

        // ¿Empate?
        if (esEmpate()) {
            estado.setText("Empate");
            gameOver = true;
            return;
        }

        // Cambiar turno
        turno = turno.equals("X") ? "O" : "X";
        estado.setText("Turno: " + turno);
    }

    private boolean esEmpate() {
        for (String s : tablero) if (s.equals("_")) return false;
        return true;
    }

    // Resaltado simple: marca todas las celdas ocupadas por el ganador (opcional)
    private void resaltarLineaGanadora() {
        for (int i = 0; i < 9; i++) {
            if (!tablero[i].equals("_")) {
                celdas[i].setBackground(new Color(220, 255, 220));
            }
        }
    }

    private void reiniciar() {
        tablero = new String[]{"_","_","_","_","_","_","_","_","_"};
        turno = "X";
        gameOver = false;
        estado.setText("Turno: X");
        for (JButton b : celdas) {
            b.setText("");
            b.setBackground(Color.WHITE);
        }
    }

    // ---- Reutilizamos tu evaluateWin tal cual ----
    static boolean evaluateWin(String [] tablero ){
        if(tablero[0].equals(tablero[1]) && (tablero[0].equals(tablero[2]) && !tablero[0].equals("_"))){
            return true;
        } else if (tablero[3].equals(tablero[4]) && (tablero[3].equals(tablero[5]) && !tablero[3].equals("_"))) {
            return  true;
        }else if (tablero[6].equals(tablero[7]) && (tablero[6].equals(tablero[8]) && !tablero[6].equals("_"))) {
            return  true;
        }else if (tablero[0].equals(tablero[3]) && (tablero[0].equals(tablero[6]) && !tablero[0].equals("_"))) {
            return true;
        }else if (tablero[1].equals(tablero[4]) && (tablero[1].equals(tablero[7]) && !tablero[1].equals("_"))) {
            return true;
        }else if (tablero[2].equals(tablero[5]) && (tablero[2].equals(tablero[8]) && !tablero[2].equals("_"))) {
            return true;
        }
        else if (tablero[0].equals(tablero[4]) && (tablero[0].equals(tablero[8]) && !tablero[0].equals("_"))) {
            return true;
        }
        else if (tablero[6].equals(tablero[4]) && (tablero[6].equals(tablero[2]) && !tablero[6].equals("_"))) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(TresEnRayaSwing::new);
    }
}
