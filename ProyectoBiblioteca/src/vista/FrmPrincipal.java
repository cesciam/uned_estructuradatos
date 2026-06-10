package vista;

import gestor.GestorBiblioteca;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Ventana principal de la aplicación.
 * Responsabilidades:
 *   - Construir el sidebar de navegación.
 *   - Instanciar los paneles y mostrarlos con CardLayout.
 *   - NO contiene lógica de negocio; todo pasa por GestorBiblioteca.
 */
public class FrmPrincipal extends JFrame {

    // ── Navegación ────────────────────────────────────────────────────────────
    private static final String[] CARD_IDS = {"registro", "listado", "bibliotecas"};
    private static final String[] NAV_NOMBRES = {
        "＋  Registrar libro",
        "≡  Libros",
        "↺⇅  Bibliotecas"
    };

    private JButton[]  navBtns;
    private CardLayout cardLayout;
    private JPanel     cardPanel;

    // ── Paneles ───────────────────────────────────────────────────────────────
    private PnlRegistro    pnlRegistro;
    private PnlListado     pnlListado;
    private PnlBibliotecas pnlBibliotecas;

    // ── Gestor único compartido por todos los paneles ─────────────────────────
    private final GestorBiblioteca gestor;

    // ══════════════════════════════════════════════════════════════════════════
    public FrmPrincipal() {
        gestor = new GestorBiblioteca();
        gestor.cargarDemostracion();   // datos de prueba

        setTitle("Sistema de Biblioteca");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 720);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        getContentPane().setBackground(EstilosUI.C_BG);
        setLayout(new BorderLayout());

        add(buildSidebar(), BorderLayout.WEST);
        add(buildContenido(), BorderLayout.CENTER);

        navegar(0);   // abrir en Registro
        setVisible(true);
    }

    // ══════════════════════════════════════════════════════════════════════════
    // SIDEBAR
    // ══════════════════════════════════════════════════════════════════════════
    private JPanel buildSidebar() {
        JPanel side = new JPanel();
        side.setBackground(EstilosUI.C_SIDEBAR);
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setPreferredSize(new Dimension(220, 0));
        side.setBorder(new EmptyBorder(24, 0, 24, 0));

        // Logo
        JLabel logo = new JLabel("  📚 Biblioteca");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        logo.setForeground(EstilosUI.C_WHITE);
        logo.setAlignmentX(LEFT_ALIGNMENT);
        logo.setBorder(new EmptyBorder(0, 20, 24, 0));
        side.add(logo);

        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(0x3A3A5C));
        sep.setMaximumSize(new Dimension(220, 1));
        side.add(sep);
        side.add(Box.createVerticalStrut(16));

        // Botones de navegación
        navBtns = new JButton[CARD_IDS.length];
        for (int i = 0; i < CARD_IDS.length; i++) {
            final int idx = i;
            JButton btn = new JButton(NAV_NOMBRES[i]);
            btn.setFont(EstilosUI.F_NAV);
            btn.setForeground(EstilosUI.C_WHITE);
            btn.setBackground(EstilosUI.C_SIDEBAR);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setMaximumSize(new Dimension(220, 44));
            btn.setPreferredSize(new Dimension(220, 44));
            btn.setBorder(new EmptyBorder(0, 20, 0, 0));
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            btn.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    if (!btn.getBackground().equals(EstilosUI.C_ACCENT))
                        btn.setBackground(new Color(0x2E2E46));
                }
                public void mouseExited(MouseEvent e) {
                    if (!btn.getBackground().equals(EstilosUI.C_ACCENT))
                        btn.setBackground(EstilosUI.C_SIDEBAR);
                }
            });
            btn.addActionListener(e -> navegar(idx));
            navBtns[i] = btn;
            side.add(btn);
            side.add(Box.createVerticalStrut(4));
        }

        side.add(Box.createVerticalGlue());
        JLabel ver = new JLabel("  v1.0  •  Java Swing");
        ver.setFont(EstilosUI.F_SMALL);
        ver.setForeground(EstilosUI.C_MUTED);
        ver.setBorder(new EmptyBorder(0, 20, 0, 0));
        side.add(ver);

        return side;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // PANEL DE CONTENIDO
    // ══════════════════════════════════════════════════════════════════════════
    private JPanel buildContenido() {
        cardLayout = new CardLayout();
        cardPanel  = new JPanel(cardLayout);
        cardPanel.setBackground(EstilosUI.C_BG);

        pnlRegistro    = new PnlRegistro(gestor);
        pnlListado     = new PnlListado(gestor);
        pnlBibliotecas = new PnlBibliotecas(gestor);

        cardPanel.add(pnlRegistro,    CARD_IDS[0]);
        cardPanel.add(pnlListado,     CARD_IDS[1]);
        cardPanel.add(pnlBibliotecas, CARD_IDS[2]);

        return cardPanel;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // NAVEGACIÓN
    // ══════════════════════════════════════════════════════════════════════════
    private void navegar(int idx) {
        cardLayout.show(cardPanel, CARD_IDS[idx]);

        // Resaltar botón activo
        for (int i = 0; i < navBtns.length; i++) {
            navBtns[i].setBackground(i == idx ? EstilosUI.C_ACCENT : EstilosUI.C_SIDEBAR);
        }

        // Refrescar listado al navegar a él
        if (idx == 1) pnlListado.refrescarTodos();
    }

    // ══════════════════════════════════════════════════════════════════════════
    // ENTRY POINT
    // ══════════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(FrmPrincipal::new);
    }
}
