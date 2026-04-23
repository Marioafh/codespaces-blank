package saludapp100;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

// Punto de entrada de la aplicacion Monitor de Salud - Version completa
public class Main {

    public static void main(String[] args) {
        // Intentar usar el look and feel nativo del sistema operativo
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Si no se puede, queda el look and feel por defecto de Java (Metal)
        }

        // Lanzar la ventana en el hilo correcto para interfaces graficas Swing
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}
