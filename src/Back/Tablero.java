package Back;
import java.awt.Color;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JFrame;

public class Tablero {
    private Color colorBotones;
    private String nombre;
    private JFrame esqueleto;
    private int ancho;
    private int alto;
    private ArrayList<GamePanel> paneles;
    
    public Tablero() {
    }
    // optimizar clase tablero
    

    public Tablero( GamePanel gamePanel, String nombre, int ancho, int alto,Color colorBotones) {
        esqueleto = new JFrame(nombre);
        this.colorBotones = colorBotones;
        this.ancho = ancho;
        this.alto = alto;
        esqueleto.setSize(ancho, alto);
        esqueleto.setTitle(nombre);
        paneles = new ArrayList<>(); 
        paneles.add(0, gamePanel);
        esqueleto.add(paneles.get(0).getEsqueleto());
        for (int i = 0; i < paneles.get(0).getBotones().length; i++) {
            for (int j = 0; j < paneles.get(0).getBotones()[i].length; j++) {
                paneles.get(0).getBoton(i, j).setColor(colorBotones);
                paneles.get(0).getBoton(i, j).getEsqueleto().setBorder(BorderFactory.createLineBorder(Color.BLACK));
                paneles.get(0).getEsqueleto().add(paneles.get(0).getBoton(i,j).getEsqueleto());
            }
        }
        
    }
    public Color getColorBotones() {
        return colorBotones;
    }

    public void setColorBotones(Color colorBotones) {
        this.colorBotones = colorBotones;
    }
    public int getAncho() {
        return ancho;
    }

    public void setAncho(int ancho) {
        this.ancho = ancho;
    }

    public int getAlto() {
        return alto;
    }

    public void setAlto(int alto) {
        this.alto = alto;
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public JFrame getEsqueleto() {
        return esqueleto;
    }

    public void setEsqueleto(JFrame esqueleto) {
        this.esqueleto = esqueleto;
    }

    public ArrayList<GamePanel> getPaneles() {
        return paneles;
    }

    public void setPaneles(ArrayList<GamePanel> paneles) {
        this.paneles = paneles;
    }

 

 

}
