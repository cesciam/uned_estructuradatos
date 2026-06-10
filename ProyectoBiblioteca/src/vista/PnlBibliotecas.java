package vista;

import gestor.GestorBiblioteca;
import modelo.Libro;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panel con dos tabs:
 *  - "Bibliotecas invertidas" : recursividad
 *  - "Ordenamiento"           : Insertion Sort (asc) y Merge Sort (desc)
 */
public class PnlBibliotecas extends JPanel {

    private final GestorBiblioteca gestor;

    // ── Invertidas ────────────────────────────────────────────────────────────
    private DefaultTableModel modeloInv;
    private JLabel            lblInvMsg;

    // ── Ordenamiento ──────────────────────────────────────────────────────────
    private LibroTableModel modeloOrd;
    private JTable          tablaOrd;
    private JLabel          lblOrdMsg;

    public PnlBibliotecas(GestorBiblioteca gestor) {
        this.gestor = gestor;
        setBackground(EstilosUI.C_BG);
        setLayout(new BorderLayout(0, 16));
        setBorder(new EmptyBorder(28, 28, 20, 28));
        initUI();
    }

    private void initUI() {
        add(EstilosUI.titulo("Análisis de bibliotecas"), BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(EstilosUI.F_BOLD);
        tabs.setBackground(EstilosUI.C_BG);
        tabs.addTab("↺  Nombres invertidos", buildTabInvertidas());
        tabs.addTab("⇅  Ordenamiento",       buildTabOrdenamiento());

        add(tabs, BorderLayout.CENTER);
    }

    // ══════════════════════════════════════════════════════════════════════════
    // TAB 1 — BIBLIOTECAS INVERTIDAS
    // ══════════════════════════════════════════════════════════════════════════
    private JPanel buildTabInvertidas() {
        JPanel p = new JPanel(new BorderLayout(0, 10));
        p.setBackground(EstilosUI.C_BG);
        p.setBorder(new EmptyBorder(12, 0, 0, 0));

        String[] cols = {"Biblioteca original", "Nombre invertido (recursivo)"};
        modeloInv = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tablaInv = EstilosUI.tablaEstilizada(modeloInv);

        p.add(EstilosUI.scrollPane(tablaInv), BorderLayout.CENTER);

        lblInvMsg = EstilosUI.labelMensaje();
        JButton btnGen = EstilosUI.botonPrimario("↺  Generar lista");
        btnGen.addActionListener(e -> generarInvertidas());

        JPanel bot = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        bot.setOpaque(false);
        bot.add(btnGen);
        bot.add(lblInvMsg);
        p.add(bot, BorderLayout.SOUTH);
        return p;
    }

    private void generarInvertidas() {
        modeloInv.setRowCount(0);
        ArrayList<String> unicas = gestor.obtenerBibliotecasUnicas();

        if (unicas.isEmpty()) {
            EstilosUI.setMensaje(lblInvMsg, "ℹ  No hay bibliotecas registradas.", EstilosUI.C_MUTED);
            return;
        }
        for (String bib : unicas) {
            String inv = GestorBiblioteca.invertirRecursivo(bib);
            modeloInv.addRow(new Object[]{bib, inv});
        }
        EstilosUI.setMensaje(lblInvMsg,
            "✓  " + unicas.size() + " biblioteca(s).", EstilosUI.C_SUCCESS);
    }

    // ══════════════════════════════════════════════════════════════════════════
    // TAB 2 — ORDENAMIENTO
    // ══════════════════════════════════════════════════════════════════════════
    private JPanel buildTabOrdenamiento() {
        JPanel p = new JPanel(new BorderLayout(0, 10));
        p.setBackground(EstilosUI.C_BG);
        p.setBorder(new EmptyBorder(12, 0, 0, 0));

        modeloOrd = new LibroTableModel(new ArrayList<>());
        tablaOrd  = EstilosUI.tablaEstilizada(modeloOrd);

        p.add(EstilosUI.scrollPane(tablaOrd), BorderLayout.CENTER);

        lblOrdMsg = EstilosUI.labelMensaje();
        JButton btnAsc  = EstilosUI.botonPrimario("↑  Ascendente (Insertion Sort)");
        JButton btnDesc = EstilosUI.botonSecundario("↓  Descendente (Merge Sort)");
        btnAsc.addActionListener(e  -> ordenarAsc());
        btnDesc.addActionListener(e -> ordenarDesc());

        JPanel bot = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        bot.setOpaque(false);
        bot.add(btnAsc); bot.add(btnDesc); bot.add(lblOrdMsg);
        p.add(bot, BorderLayout.SOUTH);
        return p;
    }

    private void ordenarAsc() {
        if (gestor.totalLibros() == 0) {
            EstilosUI.setMensaje(lblOrdMsg, "ℹ  No hay libros registrados.", EstilosUI.C_MUTED);
            return;
        }
        modeloOrd.setDatos(gestor.ordenarAscendente());
        EstilosUI.setMensaje(lblOrdMsg,
            "✓  Ascendente: Biblioteca → Fecha (Insertion Sort).", EstilosUI.C_SUCCESS);
    }

    private void ordenarDesc() {
        if (gestor.totalLibros() == 0) {
            EstilosUI.setMensaje(lblOrdMsg, "ℹ  No hay libros registrados.", EstilosUI.C_MUTED);
            return;
        }
        modeloOrd.setDatos(gestor.ordenarDescendente());
        EstilosUI.setMensaje(lblOrdMsg,
            "✓  Descendente: Biblioteca → Fecha (Merge Sort).", EstilosUI.C_SUCCESS);
    }
}
