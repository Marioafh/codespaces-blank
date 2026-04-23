package saludapp100;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

// Ventana principal de la aplicacion Monitor de Salud - VERSION COMPLETA 100%
public class VentanaPrincipal extends JFrame {

    // Lista doblemente enlazada para el historial de registros
    private ListaDoblementeEnlazada historial;

    // --- Campos del formulario: datos basicos ---
    private JTextField txtNombre;
    private JTextField txtEdad;
    private JTextField txtPeso;
    private JTextField txtAltura;
    private JComboBox<String> cboGenero;

    // --- Campos del formulario: medidas corporales ---
    private JTextField txtCintura;
    private JTextField txtCuello;
    private JTextField txtCadera;
    private JLabel lblCadera;

    // --- Botones principales ---
    private JButton btnCalcular;
    private JButton btnGuardar;
    private JButton btnLimpiar;

    // --- Etiquetas de resultados IMC ---
    private JLabel lblIMCNumero;
    private JLabel lblIMCEstado;
    private JLabel lblPesoIdeal;
    private JLabel lblRangoPeso;
    private JPanel panelIMC;

    // --- Etiquetas de resultados Grasa ---
    private JLabel lblGrasaNumero;
    private JLabel lblGrasaEstado;
    private JLabel lblCalorias;
    private JPanel panelGrasa;

    // --- Historial y navegacion ---
    private JList<String> lstHistorial;
    private DefaultListModel<String> modeloHistorial;
    private JButton btnPrimero;
    private JButton btnAnterior;
    private JButton btnSiguiente;
    private JButton btnUltimo;
    private JLabel lblPosicion;

    public VentanaPrincipal() {
        historial = new ListaDoblementeEnlazada();
        construirVentana();
        configurarEventos();
        actualizarBotonesNavegacion();
    }

    // =========================================================
    //  CONSTRUCCION DE LA INTERFAZ
    // =========================================================

    private void construirVentana() {
        setTitle("Monitor de Salud  -  IMC y Grasa Corporal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 680);
        setMinimumSize(new Dimension(850, 600));
        setLocationRelativeTo(null);

        JPanel raiz = new JPanel(new BorderLayout(8, 8));
        raiz.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        raiz.setBackground(new Color(240, 242, 245));

        raiz.add(crearHeader(),      BorderLayout.NORTH);
        raiz.add(crearCentro(),      BorderLayout.CENTER);
        raiz.add(crearHistorial(),   BorderLayout.SOUTH);

        add(raiz);
    }

    // Barra superior azul con el titulo
    private JPanel crearHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(25, 118, 210));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));

        JLabel titulo = new JLabel("  Monitor de Salud Basica");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);

        JLabel sub = new JLabel("Calculo de IMC y Grasa Corporal  |  Metodo de la Marina de EE.UU.   ");
        sub.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        sub.setForeground(new Color(180, 215, 255));

        panel.add(titulo, BorderLayout.WEST);
        panel.add(sub,    BorderLayout.EAST);
        return panel;
    }

    // Panel central: formulario a la izquierda, resultados a la derecha
    private JPanel crearCentro() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 8, 0));
        panel.setBackground(new Color(240, 242, 245));

        panel.add(crearFormulario());
        panel.add(crearResultados());
        return panel;
    }

    // Panel izquierdo con todos los campos de entrada
    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new BorderLayout(5, 8));
        panel.setBackground(new Color(240, 242, 245));

        // --- Datos basicos ---
        JPanel panelBasicos = new JPanel(new GridBagLayout());
        panelBasicos.setBackground(Color.WHITE);
        panelBasicos.setBorder(crearBorde("Datos del Paciente"));

        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5, 8, 5, 8);

        txtNombre = new JTextField();
        txtEdad   = new JTextField();
        txtPeso   = new JTextField();
        txtAltura = new JTextField();
        cboGenero = new JComboBox<>(new String[]{"Masculino", "Femenino"});

        agregarFila(panelBasicos, g, 0, "Nombre:",        txtNombre);
        agregarFila(panelBasicos, g, 1, "Edad (anos):",   txtEdad);
        agregarFila(panelBasicos, g, 2, "Genero:",        cboGenero);
        agregarFila(panelBasicos, g, 3, "Peso (kg):",     txtPeso);
        agregarFila(panelBasicos, g, 4, "Altura (cm):",   txtAltura);

        // --- Medidas corporales ---
        JPanel panelMedidas = new JPanel(new GridBagLayout());
        panelMedidas.setBackground(Color.WHITE);
        panelMedidas.setBorder(crearBorde("Medidas Corporales (cm)"));

        g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5, 8, 5, 8);

        txtCintura = new JTextField();
        txtCuello  = new JTextField();
        txtCadera  = new JTextField();
        lblCadera  = new JLabel("Cadera (solo mujer):");

        agregarFila(panelMedidas, g, 0, "Cintura:", txtCintura);
        agregarFila(panelMedidas, g, 1, "Cuello:",  txtCuello);

        // La cadera se agrega manualmente porque tiene etiqueta especial
        g.gridx = 0; g.gridy = 2; g.weightx = 0.35;
        panelMedidas.add(lblCadera, g);
        g.gridx = 1; g.weightx = 0.65;
        panelMedidas.add(txtCadera, g);

        // Nota informativa sobre las medidas
        g.gridx = 0; g.gridy = 3; g.gridwidth = 2;
        JLabel nota = new JLabel("<html><font color='gray' size='2'>"
                + "Cintura: a nivel del ombligo<br>"
                + "Cuello: debajo de la nuez de adan<br>"
                + "Cadera: parte mas ancha (solo mujeres)</font></html>");
        panelMedidas.add(nota, g);

        // --- Botones ---
        JPanel panelBotones = new JPanel(new GridLayout(1, 3, 6, 0));
        panelBotones.setBackground(new Color(240, 242, 245));

        btnCalcular = crearBoton("Calcular",  new Color(25, 118, 210));
        btnGuardar  = crearBoton("Guardar",   new Color(46, 160, 67));
        btnLimpiar  = crearBoton("Limpiar",   new Color(120, 130, 140));

        panelBotones.add(btnCalcular);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);

        // Ensamblar formulario
        JPanel contenedor = new JPanel(new GridLayout(2, 1, 0, 8));
        contenedor.setBackground(new Color(240, 242, 245));
        contenedor.add(panelBasicos);
        contenedor.add(panelMedidas);

        panel.add(contenedor,   BorderLayout.CENTER);
        panel.add(panelBotones, BorderLayout.SOUTH);

        return panel;
    }

    // Panel derecho con los resultados de IMC y grasa corporal
    private JPanel crearResultados() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 0, 8));
        panel.setBackground(new Color(240, 242, 245));

        // ---- Cuadro de IMC ----
        panelIMC = new JPanel(new GridBagLayout());
        panelIMC.setBackground(Color.WHITE);
        panelIMC.setBorder(crearBorde("Indice de Masa Corporal (IMC)"));

        lblIMCNumero = new JLabel("--", JLabel.CENTER);
        lblIMCNumero.setFont(new Font("Segoe UI", Font.BOLD, 60));
        lblIMCNumero.setForeground(Color.LIGHT_GRAY);

        lblIMCEstado = new JLabel("Ingresa tus datos y presiona Calcular", JLabel.CENTER);
        lblIMCEstado.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblIMCEstado.setForeground(Color.GRAY);

        lblPesoIdeal = new JLabel("Peso ideal: --", JLabel.CENTER);
        lblPesoIdeal.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblPesoIdeal.setForeground(Color.DARK_GRAY);

        lblRangoPeso = new JLabel("Rango saludable: --", JLabel.CENTER);
        lblRangoPeso.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblRangoPeso.setForeground(Color.DARK_GRAY);

        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.weightx = 1; g.fill = GridBagConstraints.HORIZONTAL;
        g.gridy = 0; panelIMC.add(lblIMCNumero, g);
        g.gridy = 1; panelIMC.add(lblIMCEstado, g);
        g.gridy = 2; panelIMC.add(Box.createVerticalStrut(8), g);
        g.gridy = 3; panelIMC.add(lblPesoIdeal, g);
        g.gridy = 4; panelIMC.add(lblRangoPeso, g);

        // ---- Cuadro de Grasa Corporal ----
        panelGrasa = new JPanel(new GridBagLayout());
        panelGrasa.setBackground(Color.WHITE);
        panelGrasa.setBorder(crearBorde("Porcentaje de Grasa Corporal"));

        lblGrasaNumero = new JLabel("--", JLabel.CENTER);
        lblGrasaNumero.setFont(new Font("Segoe UI", Font.BOLD, 60));
        lblGrasaNumero.setForeground(Color.LIGHT_GRAY);

        lblGrasaEstado = new JLabel("Requiere medidas corporales", JLabel.CENTER);
        lblGrasaEstado.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblGrasaEstado.setForeground(Color.GRAY);

        lblCalorias = new JLabel("Metabolismo basal: --", JLabel.CENTER);
        lblCalorias.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblCalorias.setForeground(Color.DARK_GRAY);

        g = new GridBagConstraints();
        g.gridx = 0; g.weightx = 1; g.fill = GridBagConstraints.HORIZONTAL;
        g.gridy = 0; panelGrasa.add(lblGrasaNumero, g);
        g.gridy = 1; panelGrasa.add(lblGrasaEstado, g);
        g.gridy = 2; panelGrasa.add(Box.createVerticalStrut(8), g);
        g.gridy = 3; panelGrasa.add(lblCalorias, g);

        panel.add(panelIMC);
        panel.add(panelGrasa);
        return panel;
    }

    // Panel inferior con el historial y botones de navegacion
    private JPanel crearHistorial() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(Color.WHITE);
        panel.setBorder(crearBorde("Historial de Registros  (navega con los botones)"));
        panel.setPreferredSize(new Dimension(0, 160));

        modeloHistorial = new DefaultListModel<>();
        lstHistorial    = new JList<>(modeloHistorial);
        lstHistorial.setFont(new Font("Monospaced", Font.PLAIN, 12));
        lstHistorial.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        panel.add(new JScrollPane(lstHistorial), BorderLayout.CENTER);

        // Barra de navegacion
        JPanel nav = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 6));
        nav.setBackground(Color.WHITE);

        btnPrimero   = new JButton("|<  Primero");
        btnAnterior  = new JButton("<  Anterior");
        lblPosicion  = new JLabel("Sin registros");
        lblPosicion.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblPosicion.setPreferredSize(new Dimension(130, 24));
        lblPosicion.setHorizontalAlignment(JLabel.CENTER);
        btnSiguiente = new JButton("Siguiente  >");
        btnUltimo    = new JButton("Ultimo  >|");

        nav.add(btnPrimero);
        nav.add(btnAnterior);
        nav.add(lblPosicion);
        nav.add(btnSiguiente);
        nav.add(btnUltimo);

        panel.add(nav, BorderLayout.SOUTH);
        return panel;
    }

    // =========================================================
    //  EVENTOS (lo que pasa cuando el usuario hace click)
    // =========================================================

    private void configurarEventos() {
        btnCalcular.addActionListener(e -> accionCalcular());
        btnGuardar.addActionListener(e  -> accionGuardar());
        btnLimpiar.addActionListener(e  -> accionLimpiar());

        btnPrimero.addActionListener(e   -> accionNavegar("primero"));
        btnAnterior.addActionListener(e  -> accionNavegar("anterior"));
        btnSiguiente.addActionListener(e -> accionNavegar("siguiente"));
        btnUltimo.addActionListener(e    -> accionNavegar("ultimo"));

        // Cuando cambia el genero, habilitamos o deshabilitamos el campo cadera
        cboGenero.addActionListener(e -> actualizarCampoCadera());
    }

    private void accionCalcular() {
        try {
            // Leer y validar los datos
            String nombre = txtNombre.getText().trim();
            if (nombre.isEmpty()) {
                mostrarError("Por favor ingresa el nombre del paciente.");
                txtNombre.requestFocus();
                return;
            }

            int    edad   = Integer.parseInt(txtEdad.getText().trim());
            double peso   = Double.parseDouble(txtPeso.getText().trim());
            double altura = Double.parseDouble(txtAltura.getText().trim());
            String genero = (String) cboGenero.getSelectedItem();

            double cintura = Double.parseDouble(txtCintura.getText().trim());
            double cuello  = Double.parseDouble(txtCuello.getText().trim());
            double cadera  = 0;
            if (genero.equals("Femenino")) {
                cadera = Double.parseDouble(txtCadera.getText().trim());
            }

            // Validaciones de rango
            if (edad < 1 || edad > 120) {
                mostrarError("La edad debe estar entre 1 y 120 anos.");
                return;
            }
            if (peso < 10 || peso > 600) {
                mostrarError("El peso no parece valido. Verifiqualo.");
                return;
            }
            if (altura < 50 || altura > 270) {
                mostrarError("La altura debe estar entre 50 y 270 cm.");
                return;
            }
            if (cintura <= cuello) {
                mostrarError("La cintura debe ser mayor que el cuello.");
                return;
            }

            // Crear registro y calcular
            RegistroSalud reg = new RegistroSalud(nombre, edad, peso, altura,
                    genero, cintura, cuello, cadera);

            // Actualizar panel de IMC
            Color colorIMC = CalculadoraSalud.getColorIMC(reg.imc);
            lblIMCNumero.setText(String.format("%.1f", reg.imc));
            lblIMCNumero.setForeground(colorIMC);
            lblIMCEstado.setText(reg.getEstadoIMC());
            lblIMCEstado.setForeground(colorIMC);

            double pesoIdeal = CalculadoraSalud.calcularPesoIdeal(altura, genero);
            lblPesoIdeal.setText(String.format("Peso ideal (Lorentz): %.1f kg", pesoIdeal));
            lblRangoPeso.setText("Rango normal: " + CalculadoraSalud.getRangoIMCSaludable(altura));

            // Actualizar panel de Grasa
            Color colorGrasa = CalculadoraSalud.getColorGrasa(reg.porcentajeGrasa, genero);
            lblGrasaNumero.setText(String.format("%.1f%%", reg.porcentajeGrasa));
            lblGrasaNumero.setForeground(colorGrasa);
            lblGrasaEstado.setText(reg.getEstadoGrasa());
            lblGrasaEstado.setForeground(colorGrasa);

            double kcal = CalculadoraSalud.calcularMetabolismoBasal(peso, altura, edad, genero);
            lblCalorias.setText(String.format("Metabolismo basal: %.0f kcal/dia", kcal));

        } catch (NumberFormatException ex) {
            mostrarError("Algunos campos numericos tienen valores incorrectos.\n"
                    + "Usa el punto (.) como separador decimal. Ejemplo: 70.5");
        }
    }

    private void accionGuardar() {
        if (lblIMCNumero.getText().equals("--")) {
            mostrarError("Primero presiona 'Calcular' antes de guardar.");
            return;
        }

        try {
            String nombre  = txtNombre.getText().trim();
            int    edad    = Integer.parseInt(txtEdad.getText().trim());
            double peso    = Double.parseDouble(txtPeso.getText().trim());
            double altura  = Double.parseDouble(txtAltura.getText().trim());
            String genero  = (String) cboGenero.getSelectedItem();
            double cintura = Double.parseDouble(txtCintura.getText().trim());
            double cuello  = Double.parseDouble(txtCuello.getText().trim());
            double cadera  = genero.equals("Femenino")
                    ? Double.parseDouble(txtCadera.getText().trim()) : 0;

            RegistroSalud reg = new RegistroSalud(nombre, edad, peso, altura,
                    genero, cintura, cuello, cadera);

            historial.agregar(reg);
            modeloHistorial.addElement(reg.toString());

            // Seleccionar el ultimo elemento en la lista visual
            int idx = modeloHistorial.size() - 1;
            lstHistorial.setSelectedIndex(idx);
            lstHistorial.ensureIndexIsVisible(idx);

            actualizarBotonesNavegacion();

            JOptionPane.showMessageDialog(this,
                    "Registro guardado correctamente.\n"
                    + "Total en historial: " + historial.getTamano() + " registros.",
                    "Guardado exitoso",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            mostrarError("No se pudo guardar. Verifica que los datos sean correctos.");
        }
    }

    private void accionLimpiar() {
        txtNombre.setText("");
        txtEdad.setText("");
        txtPeso.setText("");
        txtAltura.setText("");
        txtCintura.setText("");
        txtCuello.setText("");
        txtCadera.setText("");
        cboGenero.setSelectedIndex(0);

        // Resetear resultados a estado inicial
        lblIMCNumero.setText("--");
        lblIMCNumero.setForeground(Color.LIGHT_GRAY);
        lblIMCEstado.setText("Ingresa tus datos y presiona Calcular");
        lblIMCEstado.setForeground(Color.GRAY);
        lblPesoIdeal.setText("Peso ideal: --");
        lblRangoPeso.setText("Rango saludable: --");
        panelIMC.setBackground(Color.WHITE);

        lblGrasaNumero.setText("--");
        lblGrasaNumero.setForeground(Color.LIGHT_GRAY);
        lblGrasaEstado.setText("Requiere medidas corporales");
        lblGrasaEstado.setForeground(Color.GRAY);
        lblCalorias.setText("Metabolismo basal: --");
        panelGrasa.setBackground(Color.WHITE);

        txtNombre.requestFocus();
    }

    private void accionNavegar(String direccion) {
        if (historial.estaVacia()) {
            return;
        }

        RegistroSalud reg = null;
        switch (direccion) {
            case "primero":   reg = historial.irAlPrimero();    break;
            case "anterior":  reg = historial.moverAnterior();  break;
            case "siguiente": reg = historial.moverSiguiente(); break;
            case "ultimo":    reg = historial.irAlUltimo();     break;
        }

        if (reg != null) {
            cargarEnFormulario(reg);
            actualizarBotonesNavegacion();
        }
    }

    // Carga un registro guardado de vuelta al formulario y actualiza los resultados
    private void cargarEnFormulario(RegistroSalud reg) {
        txtNombre.setText(reg.nombre);
        txtEdad.setText(String.valueOf(reg.edad));
        txtPeso.setText(String.valueOf(reg.peso));
        txtAltura.setText(String.valueOf(reg.altura));
        cboGenero.setSelectedItem(reg.genero);
        txtCintura.setText(String.valueOf(reg.cintura));
        txtCuello.setText(String.valueOf(reg.cuello));
        txtCadera.setText(String.valueOf(reg.cadera));
        actualizarCampoCadera();

        // Mostrar resultados del registro cargado
        Color colorIMC = CalculadoraSalud.getColorIMC(reg.imc);
        lblIMCNumero.setText(String.format("%.1f", reg.imc));
        lblIMCNumero.setForeground(colorIMC);
        lblIMCEstado.setText(reg.getEstadoIMC());
        lblIMCEstado.setForeground(colorIMC);

        double pesoIdeal = CalculadoraSalud.calcularPesoIdeal(reg.altura, reg.genero);
        lblPesoIdeal.setText(String.format("Peso ideal (Lorentz): %.1f kg", pesoIdeal));
        lblRangoPeso.setText("Rango normal: " + CalculadoraSalud.getRangoIMCSaludable(reg.altura));

        Color colorGrasa = CalculadoraSalud.getColorGrasa(reg.porcentajeGrasa, reg.genero);
        lblGrasaNumero.setText(String.format("%.1f%%", reg.porcentajeGrasa));
        lblGrasaNumero.setForeground(colorGrasa);
        lblGrasaEstado.setText(reg.getEstadoGrasa());
        lblGrasaEstado.setForeground(colorGrasa);

        double kcal = CalculadoraSalud.calcularMetabolismoBasal(reg.peso, reg.altura, reg.edad, reg.genero);
        lblCalorias.setText(String.format("Metabolismo basal: %.0f kcal/dia", kcal));

        // Resaltar el registro en la lista
        int pos = historial.getPosicionActual();
        if (pos > 0) {
            lstHistorial.setSelectedIndex(pos - 1);
            lstHistorial.ensureIndexIsVisible(pos - 1);
        }
    }

    // Habilita/deshabilita el campo cadera segun el genero seleccionado
    private void actualizarCampoCadera() {
        boolean esMujer = "Femenino".equals(cboGenero.getSelectedItem());
        txtCadera.setEnabled(esMujer);
        lblCadera.setEnabled(esMujer);
        if (!esMujer) {
            txtCadera.setText("0");
        } else if (txtCadera.getText().equals("0")) {
            txtCadera.setText("");
        }
    }

    // Actualiza el texto y el estado habilitado de los botones de navegacion
    private void actualizarBotonesNavegacion() {
        int total = historial.getTamano();
        if (total == 0) {
            lblPosicion.setText("Sin registros");
            btnPrimero.setEnabled(false);
            btnAnterior.setEnabled(false);
            btnSiguiente.setEnabled(false);
            btnUltimo.setEnabled(false);
        } else {
            int pos = historial.getPosicionActual();
            lblPosicion.setText("Registro  " + pos + " / " + total);
            btnAnterior.setEnabled(historial.tieneAnterior());
            btnSiguiente.setEnabled(historial.tieneSiguiente());
            btnPrimero.setEnabled(historial.tieneAnterior());
            btnUltimo.setEnabled(historial.tieneSiguiente());
        }
    }

    // =========================================================
    //  METODOS DE APOYO PARA CREAR COMPONENTES
    // =========================================================

    // Agrega una fila etiqueta + campo al panel con GridBagLayout
    private void agregarFila(JPanel panel, GridBagConstraints g,
            int fila, String etiqueta, JComponent campo) {
        g.gridx = 0; g.gridy = fila; g.weightx = 0.38;
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        panel.add(lbl, g);

        g.gridx = 1; g.weightx = 0.62;
        panel.add(campo, g);
    }

    // Crea un boton con el estilo de la aplicacion
    private JButton crearBoton(String texto, Color fondo) {
        JButton btn = new JButton(texto);
        btn.setBackground(fondo);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // Crea un borde con titulo azul
    private TitledBorder crearBorde(String titulo) {
        return BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(25, 118, 210), 1),
                titulo, TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION,
                new Font("Segoe UI", Font.BOLD, 12), new Color(25, 118, 210));
    }

    // Muestra un dialogo de error
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
