package Back;

import java.awt.Color;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JPanel;

public class GamePanel extends Panel {
    int nFilas;
    int nColumnas;
    Boton[][] botones;

    public GamePanel() {
    }

    public GamePanel(String nombre, Color color, int nFilas, int nColumnas) {
        super(nombre, color);
        this.nFilas = nFilas;
        this.nColumnas = nColumnas;
        botones = new Boton[nFilas][nColumnas];
        botones = new Boton[nFilas][nColumnas];
        for (int i = 0; i < botones.length; i++) {
            for (int j = 0; j < botones[i].length; j++) {
                botones[i][j] = new Boton();
                botones[i][j].setPosicion(new Coordenada(i, j));
                botones[i][j].setEsqueleto(new JButton());
                botones[i][j].getEsqueleto().setBackground(color);
                botones[i][j].setCondicion(false);
                botones[i][j].setEstado(false);
            }
        }
        esqueleto = new JPanel(new GridLayout(nFilas, nColumnas));

    }

    public Color asignarColor(ArrayList<Color> coloresDisponibles) {
        Random random = new Random();
        int indiceAleatorio = random.nextInt(coloresDisponibles.size());
        Color colorAsignado = coloresDisponibles.get(indiceAleatorio);
        coloresDisponibles.remove(indiceAleatorio);
        return colorAsignado;
    }

 public void colorearBotones() {
    ArrayList<Color> colores = new ArrayList<>();
    colores.add(Color.BLACK);
    colores.add(Color.RED);
    colores.add(Color.GREEN);
    colores.add(Color.BLUE);
    colores.add(Color.YELLOW);
    colores.add(Color.ORANGE);
    colores.add(Color.PINK);
    colores.add(Color.MAGENTA);
    colores.add(Color.CYAN);
    colores.add(Color.GRAY);
    colores.add(Color.DARK_GRAY);
    colores.add(Color.LIGHT_GRAY);
    colores.add(Color.BLACK);
    colores.add(Color.RED);
    colores.add(Color.GREEN);
    colores.add(Color.BLUE);
    colores.add(Color.YELLOW);
    colores.add(Color.ORANGE);
    colores.add(Color.PINK);
    colores.add(Color.MAGENTA);
    colores.add(Color.CYAN);
    colores.add(Color.GRAY);
    colores.add(Color.DARK_GRAY);
    colores.add(Color.LIGHT_GRAY);

    for (int i = 0; i < botones.length; i++) {
        for (int j = 0; j < botones[i].length; j++) {
            Color color = asignarColor(colores);
            botones[i][j].setColor(color);

            
            for (int k = 0; k < botones.length; k++) {
                for (int l = 0; l < botones[k].length; l++) {
                    if (botones[k][l] != null && botones[i][j].getColor().equals(botones[k][l].getColor()) && botones[i][j].getPosicion()!=botones[k][l].getPosicion()) {
                        
                        botones[i][j].setPartner(botones[k][l].getPosicion());
                        botones[k][l].setPartner(botones[i][j].getPosicion());

                        
                    }
                }
            }
        }
    }
}


    public int getnFilas() {
        return nFilas;
    }

    public void setnFilas(int nFilas) {
        this.nFilas = nFilas;
    }

    public int getnColumnas() {
        return nColumnas;
    }

    public void setnColumnas(int nColumnas) {
        this.nColumnas = nColumnas;
    }

    public Boton[][] getBotones() {
        return botones;
    }

    public Boton getBoton(int row, int col) {
        return botones[row][col];
    }

    public void setBotones(Boton[][] botones) {
        this.botones = botones;
    }

}
