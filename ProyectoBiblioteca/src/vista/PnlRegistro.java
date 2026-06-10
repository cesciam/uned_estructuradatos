package vista;

import gestor.GestorBiblioteca;
import modelo.Libro;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Panel de registro de nuevos libros.
 * Solo se encarga de capturar y validar la entrada; delega el guardado al GestorBiblioteca.
 */
public class PnlRegistro extends JPanel {

    private final GestorBiblioteca gestor;

    private JTextField txtTitulo;
    private JTextField txtAutor;
    private JTextField txtFecha;
    private JTextField txtBiblioteca;
    private JLabel     lblMensaje;

    public PnlRegistro(GestorBiblioteca gestor) {
        this.gestor = gestor;
        setBackground(EstilosUI.C_BG);
        setLayout(new BorderLayout(0, 16));
        setBorder(new EmptyBorder(28, 28, 20, 28));
        initUI();
    }

    private void initUI() {
        add(EstilosUI.titulo("Registrar nuevo libro"), BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(EstilosUI.C_WHITE);
        form.setBorder(EstilosUI.bordeRedondeado());
        GridBagConstraints g = EstilosUI.gbc();

        // ID automático (informativo)
        g.gridx = 0; g.gridy = 0;
        form.add(EstilosUI.etiqueta("ID (automático)"), g);
        g.gridx = 1;
        JLabel lblId = new JLabel("Se asignará al guardar");
        lblId.setFont(EstilosUI.F_LABEL);
        lblId.setForeground(EstilosUI.C_MUTED);
        form.add(lblId, g);

        g.gridx = 0; g.gridy = 1; form.add(EstilosUI.etiqueta("Título *"), g);
        g.gridx = 1; txtTitulo = EstilosUI.campo(); form.add(txtTitulo, g);

        g.gridx = 0; g.gridy = 2; form.add(EstilosUI.etiqueta("Autor *"), g);
        g.gridx = 1; txtAutor = EstilosUI.campo(); form.add(txtAutor, g);

        g.gridx = 0; g.gridy = 3; form.add(EstilosUI.etiqueta("Fecha publicación * (dd/MM/yyyy)"), g);
        g.gridx = 1; txtFecha = EstilosUI.campo(); form.add(txtFecha, g);

        g.gridx = 0; g.gridy = 4; form.add(EstilosUI.etiqueta("Biblioteca *"), g);
        g.gridx = 1; txtBiblioteca = EstilosUI.campo(); form.add(txtBiblioteca, g);

        g.gridx = 1; g.gridy = 5;
        JButton btnGuardar = EstilosUI.botonPrimario("Guardar libro");
        btnGuardar.addActionListener(e -> registrar());
        form.add(btnGuardar, g);

        g.gridx = 0; g.gridy = 6; g.gridwidth = 2;
        lblMensaje = EstilosUI.labelMensaje();
        form.add(lblMensaje, g);

        // Centrar el formulario
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT));
        wrapper.setOpaque(false);
        wrapper.add(form);
        add(wrapper, BorderLayout.CENTER);
    }

    private void registrar() {
        String titulo    = txtTitulo.getText().trim();
        String autor     = txtAutor.getText().trim();
        String fechaStr  = txtFecha.getText().trim();
        String biblioteca = txtBiblioteca.getText().trim();

        if (titulo.isEmpty() || autor.isEmpty() || fechaStr.isEmpty() || biblioteca.isEmpty()) {
            EstilosUI.setMensaje(lblMensaje, "⚠  Todos los campos son obligatorios.", EstilosUI.C_ERR);
            return;
        }

        LocalDate fecha;
        try {
            fecha = LocalDate.parse(fechaStr, modelo.Libro.FORMATTER);
        } catch (DateTimeParseException ex) {
            EstilosUI.setMensaje(lblMensaje, "⚠  Fecha inválida. Use el formato dd/MM/yyyy.", EstilosUI.C_ERR);
            return;
        }

        Libro nuevo = gestor.registrarLibro(titulo, autor, fecha, biblioteca);

        // Limpiar formulario
        txtTitulo.setText("");
        txtAutor.setText("");
        txtFecha.setText("");
        txtBiblioteca.setText("");

        EstilosUI.setMensaje(lblMensaje,
            "✓  Libro registrado con ID " + nuevo.getId() + ".",
            EstilosUI.C_SUCCESS);
    }
}
