package saludapp50;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Ventana principal de la aplicacion - VERSION INCOMPLETA 50%
// Faltan muchas cosas por implementar
public class VentanaPrincipal extends JFrame {

    // Campos del formulario
    private JTextField txtNombre;
    private JTextField txtEdad;
    private JTextField txtPeso;
    private JTextField txtAltura;
    private JComboBox<String> cboGenero;

    // Botones - falta el boton de limpiar y exportar
    private JButton btnCalcular;
    private JButton btnGuardar;
    // TODO: agregar JButton btnLimpiar
    // TODO: agregar JButton btnExportar

    // Area de resultados
    private JTextArea txtResultados;

    // Lista del historial
    private JList<String> lstHistorial;
    private DefaultListModel<String> modeloLista;

    // Nuestra lista enlazada con los registros
    private ListaSimple listaRegistros;

    public VentanaPrincipal() {
        listaRegistros = new ListaSimple();
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setTitle("Monitor de Salud Basico - v0.5 (En desarrollo)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 520);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Titulo de la aplicacion
        JLabel lblTitulo = new JLabel("Monitor de Salud Basico", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(30, 100, 180));
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // Panel central con formulario y resultados
        JPanel panelCentro = new JPanel(new GridLayout(1, 2, 10, 0));

        // --- Panel del formulario ---
        JPanel panelFormulario = new JPanel(new GridLayout(7, 2, 5, 8));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del Paciente"));

        panelFormulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Edad (anos):"));
        txtEdad = new JTextField();
        panelFormulario.add(txtEdad);

        panelFormulario.add(new JLabel("Peso (kg):"));
        txtPeso = new JTextField();
        panelFormulario.add(txtPeso);

        panelFormulario.add(new JLabel("Altura (cm):"));
        txtAltura = new JTextField();
        panelFormulario.add(txtAltura);

        panelFormulario.add(new JLabel("Genero:"));
        cboGenero = new JComboBox<>(new String[]{"Masculino", "Femenino"});
        panelFormulario.add(cboGenero);

        // Seccion de grasa corporal - aun no funciona
        panelFormulario.add(new JLabel("Grasa Corporal:"));
        JLabel lblProximamente = new JLabel("(Proximamente...)");
        lblProximamente.setForeground(Color.GRAY);
        panelFormulario.add(lblProximamente);
        // TODO: agregar campos de cintura, cuello, cadera para calcular grasa

        btnCalcular = new JButton("Calcular IMC");
        btnGuardar = new JButton("Guardar");
        panelFormulario.add(btnCalcular);
        panelFormulario.add(btnGuardar);

        panelCentro.add(panelFormulario);

        // --- Panel de resultados ---
        JPanel panelResultados = new JPanel(new BorderLayout(5, 5));
        panelResultados.setBorder(BorderFactory.createTitledBorder("Resultados"));

        txtResultados = new JTextArea();
        txtResultados.setEditable(false);
        txtResultados.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtResultados.setText("Los resultados apareceran aqui...\n\n"
                + "Ingresa tus datos y presiona\n'Calcular IMC'");
        txtResultados.setBackground(new Color(250, 250, 255));
        panelResultados.add(new JScrollPane(txtResultados), BorderLayout.CENTER);

        panelCentro.add(panelResultados);
        panelPrincipal.add(panelCentro, BorderLayout.CENTER);

        // --- Panel del historial (abajo) ---
        JPanel panelHistorial = new JPanel(new BorderLayout());
        panelHistorial.setBorder(BorderFactory.createTitledBorder("Historial de Registros"));
        panelHistorial.setPreferredSize(new Dimension(0, 130));

        modeloLista = new DefaultListModel<>();
        lstHistorial = new JList<>(modeloLista);
        panelHistorial.add(new JScrollPane(lstHistorial), BorderLayout.CENTER);

        // TODO: agregar botones de navegacion: Anterior y Siguiente
        // con lista doblemente enlazada se podria navegar entre registros
        JLabel lblNota = new JLabel("  Nota: navegacion entre registros pendiente de implementar");
        lblNota.setForeground(Color.GRAY);
        lblNota.setFont(new Font("Arial", Font.ITALIC, 11));
        panelHistorial.add(lblNota, BorderLayout.SOUTH);

        panelPrincipal.add(panelHistorial, BorderLayout.SOUTH);

        add(panelPrincipal);

        // --- Eventos de los botones ---
        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcularIMC();
            }
        });

        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarRegistro();
            }
        });

        // TODO: agregar evento para seleccionar un registro del historial
        // y mostrarlo en el formulario
    }

    private void calcularIMC() {
        try {
            // Validar que el nombre no este vacio
            String nombre = txtNombre.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Por favor ingresa un nombre.",
                        "Campo requerido",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Convertir los datos
            int edad = Integer.parseInt(txtEdad.getText().trim());
            double peso = Double.parseDouble(txtPeso.getText().trim());
            double altura = Double.parseDouble(txtAltura.getText().trim());
            String genero = (String) cboGenero.getSelectedItem();

            // Crear el registro y calcular
            RegistroSalud reg = new RegistroSalud(nombre, edad, peso, altura, genero);

            // Mostrar resultados
            StringBuilder sb = new StringBuilder();
            sb.append("==============================\n");
            sb.append("     RESULTADOS DE SALUD\n");
            sb.append("==============================\n\n");
            sb.append("Nombre  : ").append(reg.nombre).append("\n");
            sb.append("Edad    : ").append(reg.edad).append(" anos\n");
            sb.append("Peso    : ").append(reg.peso).append(" kg\n");
            sb.append("Altura  : ").append(reg.altura).append(" cm\n");
            sb.append("Genero  : ").append(reg.genero).append("\n\n");
            sb.append("--- INDICE DE MASA CORPORAL ---\n");
            sb.append("IMC     : ").append(String.format("%.2f", reg.imc)).append("\n");
            sb.append("Estado  : ").append(reg.getEstadoIMC()).append("\n\n");
            sb.append("--- GRASA CORPORAL ---\n");
            sb.append("Estado  : (No implementado aun)\n");
            sb.append("         Se necesitan medidas de\n");
            sb.append("         cintura, cuello y cadera\n");
            // TODO: mostrar porcentaje de grasa corporal cuando este implementado

            txtResultados.setText(sb.toString());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Por favor ingresa valores numericos validos.\n"
                    + "Ejemplo: Edad=25, Peso=70.5, Altura=170",
                    "Error en los datos",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void guardarRegistro() {
        // TODO: mejorar este metodo para que verifique que se haya calculado primero
        try {
            String nombre = txtNombre.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Primero ingresa y calcula los datos.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            int edad = Integer.parseInt(txtEdad.getText().trim());
            double peso = Double.parseDouble(txtPeso.getText().trim());
            double altura = Double.parseDouble(txtAltura.getText().trim());
            String genero = (String) cboGenero.getSelectedItem();

            RegistroSalud reg = new RegistroSalud(nombre, edad, peso, altura, genero);
            listaRegistros.agregar(reg);
            modeloLista.addElement(reg.toString());

            JOptionPane.showMessageDialog(this,
                    "Registro guardado correctamente!\n"
                    + "Total de registros: " + listaRegistros.getTamano(),
                    "Guardado exitoso",
                    JOptionPane.INFORMATION_MESSAGE);

            // TODO: limpiar los campos del formulario despues de guardar
            // TODO: actualizar botones de navegacion

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Datos incorrectos. Revisa los campos.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
