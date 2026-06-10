package vista;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import javax.swing.table.JTableHeader;

/**
 * Constantes de diseño y métodos helper compartidos por todos los paneles.
 * Centraliza paleta, tipografía y construcción de componentes visuales.
 */
public class EstilosUI {

    // ── Paleta ────────────────────────────────────────────────────────────────
    public static final Color C_BG      = new Color(0xF7F5F0);
    public static final Color C_SIDEBAR = new Color(0x1C1C2E);
    public static final Color C_ACCENT  = new Color(0x7C6AF7);
    public static final Color C_ACCENT2 = new Color(0x4ECDC4);
    public static final Color C_TEXT    = new Color(0x1C1C2E);
    public static final Color C_MUTED   = new Color(0x8A8A9A);
    public static final Color C_WHITE   = Color.WHITE;
    public static final Color C_ERR     = new Color(0xE05C5C);
    public static final Color C_SUCCESS = new Color(0x3DBE73);

    // ── Tipografía ────────────────────────────────────────────────────────────
    public static final Font F_TITLE  = new Font("Segoe UI", Font.BOLD,  22);
    public static final Font F_LABEL  = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font F_BOLD   = new Font("Segoe UI", Font.BOLD,  13);
    public static final Font F_SMALL  = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font F_NAV    = new Font("Segoe UI", Font.BOLD,  13);

    // ── Helpers de componentes ────────────────────────────────────────────────

    public static JLabel titulo(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(F_TITLE);
        l.setForeground(C_TEXT);
        l.setBorder(new EmptyBorder(0, 0, 8, 0));
        return l;
    }

    public static JLabel etiqueta(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(F_LABEL);
        l.setForeground(C_TEXT);
        l.setBorder(new EmptyBorder(0, 0, 0, 10));
        return l;
    }

    public static JTextField campo() {
        JTextField f = new JTextField(22);
        f.setFont(F_LABEL);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0xDDDDE8), 1, true),
            new EmptyBorder(7, 10, 7, 10)));
        return f;
    }

    public static JButton botonPrimario(String texto) {
        JButton b = new JButton(texto);
        b.setFont(F_BOLD);
        b.setBackground(C_ACCENT);
        b.setForeground(C_WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(10, 20, 10, 20));
        return b;
    }

    public static JButton botonSecundario(String texto) {
        JButton b = new JButton(texto);
        b.setFont(F_BOLD);
        b.setBackground(C_ACCENT2);
        b.setForeground(C_WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(10, 20, 10, 20));
        return b;
    }

    public static JLabel labelMensaje() {
        JLabel l = new JLabel(" ");
        l.setFont(F_SMALL);
        return l;
    }

    public static void setMensaje(JLabel lbl, String texto, Color color) {
        lbl.setText(texto);
        lbl.setForeground(color);
    }

    public static Border bordeRedondeado() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0xE5E5EF), 1, true),
            new EmptyBorder(12, 12, 12, 12));
    }

    public static Border bordeConTitulo(String titulo) {
        TitledBorder tb = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0xE5E5EF), 1, true), titulo);
        tb.setTitleFont(F_BOLD);
        tb.setTitleColor(C_TEXT);
        return BorderFactory.createCompoundBorder(tb, new EmptyBorder(8, 12, 12, 12));
    }

    public static JTable tablaEstilizada(javax.swing.table.TableModel model) {
        JTable t = new JTable(model);
        t.setFont(F_LABEL);
        t.setRowHeight(32);
        t.setGridColor(new Color(0xEEEEF5));
        t.setBackground(C_WHITE);
        t.setForeground(C_TEXT);
        t.setSelectionBackground(new Color(0xEDE9FE));
        t.setSelectionForeground(C_TEXT);
        t.setShowHorizontalLines(true);
        t.setShowVerticalLines(false);
        t.setFillsViewportHeight(true);

        JTableHeader h = t.getTableHeader();
        h.setFont(F_BOLD);
        h.setBackground(new Color(0xF3F0FF));
        h.setForeground(C_ACCENT);
        h.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, C_ACCENT));
        h.setReorderingAllowed(false);
        return t;
    }

    public static GridBagConstraints gbc() {
        GridBagConstraints g = new GridBagConstraints();
        g.insets  = new Insets(8, 8, 8, 8);
        g.anchor  = GridBagConstraints.WEST;
        g.fill    = GridBagConstraints.HORIZONTAL;
        g.weightx = 1.0;
        return g;
    }

    public static JScrollPane scrollPane(JTable tabla) {
        JScrollPane sp = new JScrollPane(tabla);
        sp.setBorder(bordeRedondeado());
        sp.getViewport().setBackground(C_WHITE);
        return sp;
    }
}
