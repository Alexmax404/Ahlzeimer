package Front;

import Back.*;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.Timer;

public class App {
    public static Boton boton1;
    public static Boton boton2;
    public static boolean delayActive = false;

    public static void main(String[] args) throws Exception {

        GamePanel panelJuego = new GamePanel("GamePanel", Color.white, 4, 6);
        Tablero tablero = new Tablero(panelJuego, "Ahlzeimer", 600, 400, Color.white);
        tablero.getPaneles().get(0).colorearBotones();
        int[] c = new int[1];
        c[0] = 1;
        tablero.getEsqueleto().setLocationRelativeTo(null);
        tablero.getEsqueleto().setVisible(true);
        JOptionPane.showMessageDialog(null, "bienvenido a ahlzeimer, tendras lo que se necesita para ganar? ", "\u30C4", JOptionPane.INFORMATION_MESSAGE);
        while (c[0] != 0) {
            c[0] = 0;
            for (int i = 0; i < panelJuego.getBotones().length; i++) {
                for (int j = 0; j < panelJuego.getBotones()[i].length; j++) {

                    Boton botonActual = panelJuego.getBotones()[i][j];
                    botonActual.setTocabilidad(true);
                    botonActual.getEsqueleto().addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            if (botonActual.getCondicion() == false && botonActual.getTocabilidad()) {
                                if (boton1 == null) {
                                    if (botonActual.getEstado()) {
                                        botonActual.getEsqueleto().setBackground(Color.white);
                                        botonActual.setEstado(false);
                                    } else {
                                        botonActual.getEsqueleto().setBackground(botonActual.getColor());
                                        botonActual.setEstado(true);
                                        boton1 = botonActual;
                                    }
                                } else {
                                    if (botonActual == boton1) {
                                        botonActual.getEsqueleto().setBackground(Color.white);
                                        botonActual.setEstado(false);
                                        boton1 = null;
                                    } else {
                                        if (botonActual.getPosicion().equals(boton1.getPartner())) {
                                            boton1.setCondicion(true);
                                            botonActual.setCondicion(true);
                                            boton1.getEsqueleto().setBackground(boton1.getColor());
                                            botonActual.getEsqueleto().setBackground(botonActual.getColor());
                                            boton1 = null;
                                        } else {
                                            if (!delayActive) {
                                                delayActive = true;
                                                for (int k = 0; k < panelJuego.getBotones().length; k++) {
                                                    for (int l = 0; l < panelJuego.getBotones()[k].length; l++) {
                                                        panelJuego.getBotones()[k][l].setTocabilidad(false);
                                                    }
                                                }
                                                botonActual.getEsqueleto().setBackground(botonActual.getColor());
                                                Timer timer = new Timer(500, new ActionListener() {
                                                    @Override
                                                    public void actionPerformed(ActionEvent e) {
                                                        botonActual.getEsqueleto().setBackground(Color.white);
                                                        boton1.getEsqueleto().setBackground(Color.white);
                                                        for (int k = 0; k < panelJuego.getBotones().length; k++) {
                                                            for (int l = 0; l < panelJuego.getBotones()[k].length; l++) {
                                                                panelJuego.getBotones()[k][l].setTocabilidad(true);
                                                            }
                                                        }
                                                        boton1 = null;
                                                        delayActive = false;

                                                        if (verificarFinJuego(panelJuego)) {
                                                            tablero.getEsqueleto().setVisible(false);
                                                            c[0] = 0;
                                                        }
                                                    }
                                                });
                                                timer.setRepeats(false);
                                                timer.start();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    });
                    for (int k = 0; k < panelJuego.getBotones().length; k++) {
                        for (int l = 0; l < panelJuego.getBotones()[k].length; l++) {
                            if (!panelJuego.getBotones()[k][l].getCondicion()) {
                                c[0]++;
                            }
                        }
                    }
                }
            }
        }
        JOptionPane.showMessageDialog(null, "Felicidades, has ganado!! gracias por jugar ^^", "\u30C4", JOptionPane.INFORMATION_MESSAGE);
        tablero.getEsqueleto().setVisible(false);
    }

    public static boolean verificarFinJuego(GamePanel panelJuego) {
        for (int i = 0; i < panelJuego.getBotones().length; i++) {
            for (int j = 0; j < panelJuego.getBotones()[i].length; j++) {
                if (!panelJuego.getBotones()[i][j].getCondicion()) {
                    return false;
                }
            }
        }
        
        return true;
        
    }
}
