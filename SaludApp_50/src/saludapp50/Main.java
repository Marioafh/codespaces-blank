package saludapp50;

import javax.swing.SwingUtilities;

// Clase principal que lanza la aplicacion
public class Main {

    public static void main(String[] args) {
        // Lanzar la interfaz grafica en el hilo de eventos de Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                VentanaPrincipal ventana = new VentanaPrincipal();
                ventana.setVisible(true);
            }
        });
    }
}
