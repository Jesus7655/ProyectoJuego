import java.awt.GridLayout;
import javax.swing.JFrame;

public class Principal {
    public static void main(String[] args) {
        // 1. Crear la ventana
        JFrame ventana = new JFrame("Tablero 3x3");
        ventana.setSize(400, 400);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 2. Acomodar en 3 filas y 3 columnas, con 5 pixeles de separacion
        ventana.setLayout(new GridLayout(3, 3, 5, 5));

        // 3. Agregar los 9 cuadros
        // Fila 1
        ventana.add(Funciones.crearCuadro());
        ventana.add(Funciones.crearCuadro());
        ventana.add(Funciones.crearCuadro());
        // Fila 2
        ventana.add(Funciones.crearCuadro());
        ventana.add(Funciones.crearCuadro());
        ventana.add(Funciones.crearCuadro());
        // Fila 3
        ventana.add(Funciones.crearCuadro());
        ventana.add(Funciones.crearCuadro());
        ventana.add(Funciones.crearCuadro());

        // 4. Mostrar la ventana
        ventana.setVisible(true);
    }
}