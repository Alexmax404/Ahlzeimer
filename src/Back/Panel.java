package Back;
import javax.swing.JPanel;
import java.awt.Color;

public abstract class Panel {

    protected JPanel esqueleto;
    protected String nombre;
    protected Color color;

    public Panel() {
    }

    public Panel(String nombre, Color color) {
        this.nombre = nombre;
        this.color = color;
        this.esqueleto = new JPanel();
        esqueleto.setName(nombre);
        esqueleto.setBackground(color);
        
    }
    
    public JPanel getEsqueleto() {
        return esqueleto;
    }
    public void setEsqueleto(JPanel esqueleto) {
        this.esqueleto = esqueleto;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Color getColor() {
        return color;
    }
    public void setColor(Color color) {
        this.color = color;
    }
    
}
