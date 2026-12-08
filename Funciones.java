import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JPanel;
public class Funciones {

    // Crea un cuadro que cambia de color con el mouse
    public static JPanel crearCuadro() {
        JPanel cuadro = new JPanel();
        cuadro.setBackground(Color.BLUE);

        cuadro.addMouseListener(new MouseListener() {
            // El mouse entra al cuadro
            public void mouseEntered(MouseEvent e) {
                cuadro.setBackground(Color.RED);
            }

            // El mouse sale del cuadro
            public void mouseExited(MouseEvent e) {
                cuadro.setBackground(Color.BLUE);
            }

            // Java pide estos tres, pero no los usamos
            public void mouseClicked(MouseEvent e) { }
            public void mousePressed(MouseEvent e) { }
            public void mouseReleased(MouseEvent e) { }
        });

        return cuadro;
    }
}