package Back;
import java.awt.Color;

import javax.swing.JButton;

public class Boton {
    private JButton esqueleto;
    private Coordenada Posicion;
    private boolean Estado;
    private Color color;
    private Coordenada Partner;
    private boolean condicion;
    private boolean tocabilidad;


    public Boton(){}
    public Boton(JButton esqueleto, Coordenada posicion, boolean estado, Color color, Coordenada partner,boolean condicion) {
        this.esqueleto = esqueleto;
        Posicion = posicion;
        Estado = estado;
        this.color = color;
        Partner = partner;
        tocabilidad = true;
        this.condicion = condicion;
        esqueleto.setBackground(color);

    }
    public JButton getEsqueleto() {
        return esqueleto;
    }

    public void setEsqueleto(JButton esqueleto) {
        this.esqueleto = esqueleto;
    }

    public Coordenada getPosicion() {
        return Posicion;
    }

    public void setPosicion(Coordenada posicion) {
        Posicion = posicion;
    }

    public boolean getEstado() {
        return Estado;
    }

    public void setEstado(boolean estado) {
        Estado = estado;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Coordenada getPartner() {
        return Partner;
    }

    public void setPartner(Coordenada partner) {
        Partner = partner;
    }

    public boolean getCondicion() {
        return condicion;
    }

    public void setCondicion(boolean condicion) {
        this.condicion = condicion;
    }
    public boolean getTocabilidad() {
        return tocabilidad;
    }
    public void setTocabilidad(boolean tocabilidad) {
        this.tocabilidad = tocabilidad;
    }

}
