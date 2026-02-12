/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.juegogatopro;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/**
 *
 * @author aneth
 */
public class JuegoGatoPro extends JFrame implements ActionListener{

    JButton[][] botones = new JButton[3][3];
    boolean turnoX = true;
    int puntosX = 0;
    int puntosO = 0;

    JLabel marcador;
    JButton reiniciarBtn;

    public JuegoGatoPro() {

        setTitle("Juego del Gato PRO");
        setSize(450, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel del tablero
        JPanel panelTablero = new JPanel();
        panelTablero.setLayout(new GridLayout(3, 3));

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                botones[i][j] = new JButton("");
                botones[i][j].setFont(new Font("Arial", Font.BOLD, 60));
                botones[i][j].setFocusPainted(false);
                botones[i][j].addActionListener(this);
                panelTablero.add(botones[i][j]);
            }
        }

        // Marcador
        marcador = new JLabel("X: 0   |   O: 0", SwingConstants.CENTER);
        marcador.setFont(new Font("Arial", Font.BOLD, 20));

        // Botón reiniciar
        reiniciarBtn = new JButton("Reiniciar Todo");
        reiniciarBtn.setFont(new Font("Arial", Font.BOLD, 16));
        reiniciarBtn.addActionListener(e -> reiniciarTodo());

        add(marcador, BorderLayout.NORTH);
        add(panelTablero, BorderLayout.CENTER);
        add(reiniciarBtn, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JButton boton = (JButton) e.getSource();

        if (!boton.getText().equals("")) {
            return;
        }

        if (turnoX) {
            boton.setText("X");
            boton.setForeground(Color.BLUE);
        } else {
            boton.setText("O");
            boton.setForeground(Color.RED);
        }

        turnoX = !turnoX;

        verificarGanador();
        verificarEmpate();
    }

    public void verificarGanador() {

        for (int i = 0; i < 3; i++) {
            if (igual(i,0,i,1,i,2)) {
                ganador(botones[i][0].getText());
                pintarLinea(i,0,i,1,i,2);
                return;
            }

            if (igual(0,i,1,i,2,i)) {
                ganador(botones[0][i].getText());
                pintarLinea(0,i,1,i,2,i);
                return;
            }
        }

        if (igual(0,0,1,1,2,2)) {
            ganador(botones[0][0].getText());
            pintarLinea(0,0,1,1,2,2);
        }

        if (igual(0,2,1,1,2,0)) {
            ganador(botones[0][2].getText());
            pintarLinea(0,2,1,1,2,0);
        }
    }

    public boolean igual(int a, int b, int c, int d, int e, int f) {
        return !botones[a][b].getText().equals("") &&
               botones[a][b].getText().equals(botones[c][d].getText()) &&
               botones[c][d].getText().equals(botones[e][f].getText());
    }

    public void ganador(String jugador) {

        if (jugador.equals("X")) {
            puntosX++;
        } else {
            puntosO++;
        }

        marcador.setText("X: " + puntosX + "   |   O: " + puntosO);

        JOptionPane.showMessageDialog(this, "¡Ganó " + jugador + "!");
        reiniciarTablero();
    }

    public void verificarEmpate() {
        boolean lleno = true;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (botones[i][j].getText().equals("")) {
                    lleno = false;
                }
            }
        }

        if (lleno) {
            JOptionPane.showMessageDialog(this, "¡Empate!");
            reiniciarTablero();
        }
    }

    public void pintarLinea(int a,int b,int c,int d,int e,int f){
        botones[a][b].setBackground(Color.GREEN);
        botones[c][d].setBackground(Color.GREEN);
        botones[e][f].setBackground(Color.GREEN);
    }

    public void reiniciarTablero() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                botones[i][j].setText("");
                botones[i][j].setBackground(null);
            }
        }
        turnoX = true;
    }

    public void reiniciarTodo() {
        puntosX = 0;
        puntosO = 0;
        marcador.setText("X: 0   |   O: 0");
        reiniciarTablero();
    }

    public static void main(String[] args) {
        new JuegoGatoPro();
    }
}
