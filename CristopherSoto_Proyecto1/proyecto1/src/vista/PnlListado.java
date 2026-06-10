package vista;

import gestor.GestorBiblioteca;
import modelo.Libro;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

/**
 * Panel que combina:
 *  - Tab "Todos los libros"  : listado completo con Iterator
 *  - Tab "Buscar / Editar"   : búsqueda parcial + formulario de edición en línea
 */
public class PnlListado extends JPanel {

    private final GestorBiblioteca gestor;

    // ── Listado completo ──────────────────────────────────────────────────────
    private LibroTableModel modeloTodos;
    private JTable          tablaTodos;

    // ── Búsqueda ──────────────────────────────────────────────────────────────
    private JTextField      txtBusqueda;
    private LibroTableModel modeloBusq;
    private JTable          tablaBusq;
    private ArrayList<Libro> resultados = new ArrayList<>();
    private JLabel           lblBusqMsg;

    // ── Edición ───────────────────────────────────────────────────────────────
    private Libro      libroEditando = null;
    private JLabel     lblEditId;
    private JTextField txtEditTitulo;
    private JTextField txtEditAutor;
    private JTextField txtEditFecha;
    private JTextField txtEditBiblioteca;

    public PnlListado(GestorBiblioteca gestor) {
        this.gestor = gestor;
        setBackground(EstilosUI.C_BG);
        setLayout(new BorderLayout(0, 16));
        setBorder(new EmptyBorder(28, 28, 20, 28));
        initUI();
    }

    private void initUI() {
        add(EstilosUI.titulo("Libros registrados"), BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(EstilosUI.F_BOLD);
        tabs.setBackground(EstilosUI.C_BG);
        tabs.addTab("≡  Todos los libros",  buildTabTodos());
        tabs.addTab("⌕  Buscar y editar",   buildTabBusqueda());

        add(tabs, BorderLayout.CENTER);
    }

    // ══════════════════════════════════════════════════════════════════════════
    // TAB 1 — LISTADO COMPLETO
    // ══════════════════════════════════════════════════════════════════════════
    private JPanel buildTabTodos() {
        JPanel p = new JPanel(new BorderLayout(0, 10));
        p.setBackground(EstilosUI.C_BG);
        p.setBorder(new EmptyBorder(12, 0, 0, 0));

        modeloTodos = new LibroTableModel(new ArrayList<>());
        tablaTodos  = EstilosUI.tablaEstilizada(modeloTodos);

        p.add(EstilosUI.scrollPane(tablaTodos), BorderLayout.CENTER);

        JButton btnRef = EstilosUI.botonPrimario("↻  Refrescar");
        btnRef.addActionListener(e -> refrescarTodos());
        JPanel bot = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bot.setOpaque(false);
        bot.add(btnRef);
        p.add(bot, BorderLayout.SOUTH);
        return p;
    }

    /** Recorre el ArrayList mediante Iterator y recarga la tabla. */
    public void refrescarTodos() {
        modeloTodos.setDatos(gestor.obtenerTodos());
    }

    // ══════════════════════════════════════════════════════════════════════════
    // TAB 2 — BÚSQUEDA + EDICIÓN
    // ══════════════════════════════════════════════════════════════════════════
    private JPanel buildTabBusqueda() {
        JPanel p = new JPanel(new BorderLayout(0, 10));
        p.setBackground(EstilosUI.C_BG);
        p.setBorder(new EmptyBorder(12, 0, 0, 0));

        // Barra de búsqueda
        JPanel barra = new JPanel(new BorderLayout(8, 0));
        barra.setBackground(EstilosUI.C_WHITE);
        barra.setBorder(EstilosUI.bordeRedondeado());
        txtBusqueda = EstilosUI.campo();
        JButton btnBuscar = EstilosUI.botonPrimario("Buscar");
        btnBuscar.addActionListener(e -> buscar());
        txtBusqueda.addActionListener(e -> buscar());
        barra.add(new JLabel("  Biblioteca: "), BorderLayout.WEST);
        barra.add(txtBusqueda, BorderLayout.CENTER);
        barra.add(btnBuscar,   BorderLayout.EAST);

        lblBusqMsg = EstilosUI.labelMensaje();

        JPanel topWrapper = new JPanel(new BorderLayout(0, 6));
        topWrapper.setOpaque(false);
        topWrapper.add(barra,      BorderLayout.NORTH);
        topWrapper.add(lblBusqMsg, BorderLayout.SOUTH);

        // Tabla de resultados
        modeloBusq = new LibroTableModel(resultados);
        tablaBusq  = EstilosUI.tablaEstilizada(modeloBusq);
        tablaBusq.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaBusq.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tablaBusq.getSelectedRow() >= 0) {
                cargarEnFormulario(modeloBusq.getLibroAt(tablaBusq.getSelectedRow()));
            }
        });

        JScrollPane scrollBusq = EstilosUI.scrollPane(tablaBusq);
        scrollBusq.setPreferredSize(new Dimension(0, 200));

        // Formulario de edición
        JPanel formEdit = buildFormularioEdicion();

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scrollBusq, formEdit);
        split.setDividerLocation(210);
        split.setOpaque(false);
        split.setBorder(null);

        p.add(topWrapper, BorderLayout.NORTH);
        p.add(split,      BorderLayout.CENTER);
        return p;
    }

    private JPanel buildFormularioEdicion() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(EstilosUI.C_WHITE);
        form.setBorder(EstilosUI.bordeConTitulo("Editar libro seleccionado"));
        GridBagConstraints g = EstilosUI.gbc();

        g.gridx = 0; g.gridy = 0; form.add(EstilosUI.etiqueta("ID"), g);
        g.gridx = 1;
        lblEditId = new JLabel("—");
        lblEditId.setFont(EstilosUI.F_BOLD);
        lblEditId.setForeground(EstilosUI.C_MUTED);
        form.add(lblEditId, g);

        g.gridx = 0; g.gridy = 1; form.add(EstilosUI.etiqueta("Título *"), g);
        g.gridx = 1; txtEditTitulo = EstilosUI.campo(); form.add(txtEditTitulo, g);

        g.gridx = 0; g.gridy = 2; form.add(EstilosUI.etiqueta("Autor *"), g);
        g.gridx = 1; txtEditAutor = EstilosUI.campo(); form.add(txtEditAutor, g);

        g.gridx = 0; g.gridy = 3; form.add(EstilosUI.etiqueta("Fecha * (dd/MM/yyyy)"), g);
        g.gridx = 1; txtEditFecha = EstilosUI.campo(); form.add(txtEditFecha, g);

        g.gridx = 0; g.gridy = 4; form.add(EstilosUI.etiqueta("Biblioteca *"), g);
        g.gridx = 1; txtEditBiblioteca = EstilosUI.campo(); form.add(txtEditBiblioteca, g);

        g.gridx = 1; g.gridy = 5;
        JButton btnGuardar = EstilosUI.botonPrimario("💾  Guardar cambios");
        btnGuardar.addActionListener(e -> guardarEdicion());
        form.add(btnGuardar, g);

        return form;
    }

    // ── Acciones ──────────────────────────────────────────────────────────────

    private void buscar() {
        String q = txtBusqueda.getText().trim();
        if (q.isEmpty()) {
            EstilosUI.setMensaje(lblBusqMsg,
                "⚠  Ingrese un nombre de biblioteca para buscar.", EstilosUI.C_ERR);
            resultados.clear();
            modeloBusq.setDatos(resultados);
            limpiarFormulario();
            return;
        }
        resultados = gestor.buscarPorBiblioteca(q);
        modeloBusq.setDatos(resultados);

        if (resultados.isEmpty()) {
            EstilosUI.setMensaje(lblBusqMsg,
                "ℹ  Sin coincidencias para \"" + q + "\".", EstilosUI.C_MUTED);
        } else {
            EstilosUI.setMensaje(lblBusqMsg,
                "✓  " + resultados.size() + " resultado(s).", EstilosUI.C_SUCCESS);
        }
        limpiarFormulario();
    }

    private void cargarEnFormulario(Libro l) {
        libroEditando = l;
        lblEditId.setText(String.valueOf(l.getId()));
        txtEditTitulo.setText(l.getTitulo());
        txtEditAutor.setText(l.getAutor());
        txtEditFecha.setText(l.getFechaStr());
        txtEditBiblioteca.setText(l.getBiblioteca());
    }

    private void limpiarFormulario() {
        libroEditando = null;
        lblEditId.setText("—");
        txtEditTitulo.setText("");
        txtEditAutor.setText("");
        txtEditFecha.setText("");
        txtEditBiblioteca.setText("");
    }

    private void guardarEdicion() {
        if (libroEditando == null) {
            EstilosUI.setMensaje(lblBusqMsg,
                "⚠  Seleccione un libro de la tabla para editar.", EstilosUI.C_ERR);
            return;
        }
        String titulo     = txtEditTitulo.getText().trim();
        String autor      = txtEditAutor.getText().trim();
        String fechaStr   = txtEditFecha.getText().trim();
        String biblioteca = txtEditBiblioteca.getText().trim();

        if (titulo.isEmpty() || autor.isEmpty() || fechaStr.isEmpty() || biblioteca.isEmpty()) {
            EstilosUI.setMensaje(lblBusqMsg, "⚠  Todos los campos son obligatorios.", EstilosUI.C_ERR);
            return;
        }
        LocalDate fecha;
        try {
            fecha = LocalDate.parse(fechaStr, modelo.Libro.FORMATTER);
        } catch (DateTimeParseException ex) {
            EstilosUI.setMensaje(lblBusqMsg, "⚠  Fecha inválida. Use dd/MM/yyyy.", EstilosUI.C_ERR);
            return;
        }

        gestor.editarLibro(libroEditando, titulo, autor, fecha, biblioteca);
        modeloBusq.fireTableDataChanged();

        EstilosUI.setMensaje(lblBusqMsg,
            "✓  Libro ID " + libroEditando.getId() + " actualizado.", EstilosUI.C_SUCCESS);
    }
}
