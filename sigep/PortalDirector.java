
package sigep;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Portal del Director — arquitectura idéntica al StudentDashboard del compañero.
 * Usa UIUtils, RoundedPanel y CardLayout para navegar entre paneles.
 */
public class PortalDirector extends JFrame {
 
    // ── CardLayout ──
    private JPanel      mainContentPanel;
    private CardLayout  cardLayout;
 
    // ── Sidebar colapsable ──
    private boolean     sidebarExpanded   = true;
    private static final int SIDEBAR_EXPANDED  = 260;
    private static final int SIDEBAR_COLLAPSED = 62;
 
    private JPanel      sidebar;
    private JLabel      lblSigep;
    private JLabel      lblPortal;
    private JLabel      lblLogout;
    private final List<JLabel> menuLabels = new ArrayList<>();
 
    // ── Menú del Director ──
    private static final String[] ICONOS = {
        "\u002B\u20DD",   // ⊕  Crear Práctica
        "\uD83D\uDCCB",   // 📋 Práctica
        "\uD83D\uDC65",   // 👥 Gestionar usuarios
        "\u23F2\uFE0F",   // ⏲  Historial de Prácticas
        "\u2753",         // ❓ Banco de Preguntas
        "\uD83D\uDC64"    // 👤 Perfil
    };
    private static final String[] TEXTOS = {
        "Crear Práctica",
        "Práctica",
        "Gestionar usuarios",
        "Historial de Prácticas",
        "Banco de Preguntas",
        "Perfil"
    };
    private static final String[] CARDS = {
        "CrearPractica",
        "Practica",
        "GestionarUsuarios",
        "Historial",
        "BancoPreguntas",
        "Perfil"
    };
 
    public PortalDirector() {
        setTitle("SIGEP - Portal Director");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
 
        // ── SIDEBAR ──────────────────────────────────────────────────────────
        sidebar = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, Color.BLACK, 0, getHeight(), new Color(30, 30, 30));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        sidebar.setPreferredSize(new Dimension(SIDEBAR_EXPANDED, getHeight()));
 
        // Header del sidebar
        JPanel sidebarHeader = new JPanel(new BorderLayout());
        sidebarHeader.setOpaque(false);
        sidebarHeader.setBorder(new EmptyBorder(12, 15, 12, 12));
 
        JPanel sidebarTitles = new JPanel();
        sidebarTitles.setLayout(new BoxLayout(sidebarTitles, BoxLayout.Y_AXIS));
        sidebarTitles.setOpaque(false);
 
        lblSigep = new JLabel("SIGEP");
        lblSigep.setForeground(Color.WHITE);
        lblSigep.setFont(new Font("SansSerif", Font.BOLD, 22));
 
        lblPortal = new JLabel("Portal Director");
        lblPortal.setForeground(Color.LIGHT_GRAY);
        lblPortal.setFont(new Font("SansSerif", Font.PLAIN, 12));
 
        sidebarTitles.add(lblSigep);
        sidebarTitles.add(lblPortal);
 
        JLabel menuToggle = new JLabel("\u2261"); // ≡
        menuToggle.setFont(new Font("SansSerif", Font.BOLD, 26));
        menuToggle.setForeground(Color.WHITE);
        menuToggle.setCursor(new Cursor(Cursor.HAND_CURSOR));
        menuToggle.setVerticalAlignment(SwingConstants.CENTER);
        menuToggle.setHorizontalAlignment(SwingConstants.CENTER);
 
        sidebarHeader.add(sidebarTitles, BorderLayout.CENTER);
        sidebarHeader.add(menuToggle, BorderLayout.EAST);
        sidebar.add(sidebarHeader, BorderLayout.NORTH);
 
        // Items del menú
        JPanel menuItemsPanel = new JPanel();
        menuItemsPanel.setLayout(new BoxLayout(menuItemsPanel, BoxLayout.Y_AXIS));
        menuItemsPanel.setOpaque(false);
        menuItemsPanel.setBorder(new EmptyBorder(10, 0, 0, 0));
 
        for (int i = 0; i < ICONOS.length; i++) {
            JLabel lbl = crearEtiquetaMenu(ICONOS[i], TEXTOS[i]);
            menuLabels.add(lbl);
            final String card = CARDS[i];
            lbl.addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) {
                    lbl.setOpaque(true);
                    lbl.setBackground(new Color(60, 60, 60));
                    lbl.repaint();
                }
                @Override public void mouseExited(MouseEvent e) {
                    lbl.setOpaque(false);
                    lbl.repaint();
                }
                @Override public void mouseClicked(MouseEvent e) {
                    cardLayout.show(mainContentPanel, card);
                }
            });
            menuItemsPanel.add(lbl);
            menuItemsPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        }
        sidebar.add(menuItemsPanel, BorderLayout.CENTER);
 
        // Cerrar Sesión
        JPanel logoutPanel = new JPanel(new BorderLayout());
        logoutPanel.setOpaque(false);
        logoutPanel.setBorder(new EmptyBorder(10, 0, 20, 0));
        lblLogout = crearEtiquetaMenu("\uD83D\uDEAA", "Cerrar Sesión");
        lblLogout.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                dispose();
                new LoginWindow().setVisible(true);
            }
        });
        logoutPanel.add(lblLogout, BorderLayout.CENTER);
        sidebar.add(logoutPanel, BorderLayout.SOUTH);
 
        add(sidebar, BorderLayout.WEST);
 
        // Toggle colapsar/expandir
        menuToggle.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                sidebarExpanded = !sidebarExpanded;
                actualizarSidebar();
            }
        });
 
        // ── TOP BAR ──────────────────────────────────────────────────────────
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(242, 242, 242));
        topBar.setBorder(new EmptyBorder(8, 20, 8, 20));
 
        JPanel profilePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        profilePanel.setOpaque(false);
 
        JLabel directorNameLabel = new JLabel("Nombre Director");
        directorNameLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
 
        // Avatar circular (igual que StudentDashboard)
        JLabel profileCircle = new JLabel("\uD83D\uDC64", SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(60, 60, 60));
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(40, 40, 40));
                g2.setStroke(new BasicStroke(2));
                g2.drawOval(1, 1, getWidth() - 2, getHeight() - 2);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        profileCircle.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
        profileCircle.setForeground(Color.WHITE);
        profileCircle.setPreferredSize(new Dimension(36, 36));
        profileCircle.setOpaque(false);
 
        profilePanel.add(directorNameLabel);
        profilePanel.add(profileCircle);
        topBar.add(profilePanel, BorderLayout.EAST);
 
        // ── ÁREA DE CONTENIDO (CardLayout) ───────────────────────────────────
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);
        mainContentPanel.setBackground(new Color(242, 242, 242));
 
        // Panel de Bienvenida (logo central, igual que el compañero)
        JPanel panelBienvenida = new JPanel(new GridBagLayout());
        panelBienvenida.setBackground(new Color(242, 242, 242));
        JPanel logoContainer = new JPanel(new BorderLayout());
        logoContainer.setOpaque(false);
        logoContainer.add(UIUtils.crearLogo(120, 60), BorderLayout.CENTER);
        JLabel mainTitle = new JLabel("SIGEP", SwingConstants.CENTER);
        mainTitle.setFont(new Font("SansSerif", Font.BOLD, 65));
        mainTitle.setForeground(new Color(50, 50, 50));
        logoContainer.add(mainTitle, BorderLayout.SOUTH);
        panelBienvenida.add(logoContainer);
        mainContentPanel.add(panelBienvenida, "Bienvenida");
 
        // Placeholders para cada sección (reemplaza con tus paneles reales)
        mainContentPanel.add(crearPanelPlaceholder("Crear Práctica"),        "CrearPractica");
        mainContentPanel.add(crearPanelPlaceholder("Práctica"),              "Practica");
        mainContentPanel.add(crearPanelPlaceholder("Gestionar usuarios"),    "GestionarUsuarios");
        mainContentPanel.add(crearPanelPlaceholder("Historial de Prácticas"),"Historial");
        mainContentPanel.add(crearPanelPlaceholder("Banco de Preguntas"),    "BancoPreguntas");
        mainContentPanel.add(crearPanelPlaceholder("Perfil"),                "Perfil");
 
        // Panel derecho = topBar + contenido
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(topBar, BorderLayout.NORTH);
        rightPanel.add(mainContentPanel, BorderLayout.CENTER);
 
        add(rightPanel, BorderLayout.CENTER);
 
        // Mostrar bienvenida al abrir
        cardLayout.show(mainContentPanel, "Bienvenida");
    }
 
    // ── COLAPSAR / EXPANDIR SIDEBAR ──────────────────────────────────────────
 
    private void actualizarSidebar() {
        if (sidebarExpanded) {
            sidebar.setPreferredSize(new Dimension(SIDEBAR_EXPANDED, getHeight()));
            lblSigep.setVisible(true);
            lblPortal.setVisible(true);
            for (int i = 0; i < menuLabels.size(); i++) {
                menuLabels.get(i).setText(ICONOS[i] + "   " + TEXTOS[i]);
                menuLabels.get(i).setBorder(new EmptyBorder(12, 25, 12, 20));
                menuLabels.get(i).setHorizontalAlignment(SwingConstants.LEFT);
            }
            lblLogout.setText("\uD83D\uDEAA   Cerrar Sesión");
            lblLogout.setBorder(new EmptyBorder(12, 25, 12, 20));
            lblLogout.setHorizontalAlignment(SwingConstants.LEFT);
        } else {
            sidebar.setPreferredSize(new Dimension(SIDEBAR_COLLAPSED, getHeight()));
            lblSigep.setVisible(false);
            lblPortal.setVisible(false);
            for (int i = 0; i < menuLabels.size(); i++) {
                menuLabels.get(i).setText(ICONOS[i]);
                menuLabels.get(i).setBorder(new EmptyBorder(12, 0, 12, 0));
                menuLabels.get(i).setHorizontalAlignment(SwingConstants.CENTER);
            }
            lblLogout.setText("\uD83D\uDEAA");
            lblLogout.setBorder(new EmptyBorder(12, 0, 12, 0));
            lblLogout.setHorizontalAlignment(SwingConstants.CENTER);
        }
        sidebar.revalidate();
        sidebar.repaint();
        revalidate();
        repaint();
    }
 
    // ── MÉTODOS AUXILIARES ───────────────────────────────────────────────────
 
    private JLabel crearEtiquetaMenu(String icono, String texto) {
        JLabel label = new JLabel(icono + "   " + texto);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("SansSerif", Font.PLAIN, 14));
        label.setBorder(new EmptyBorder(12, 25, 12, 20));
        label.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        label.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return label;
    }
 
    private JPanel crearPanelPlaceholder(String nombre) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(new Color(242, 242, 242));
        JLabel lbl = new JLabel("Sección: " + nombre);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 22));
        lbl.setForeground(new Color(180, 180, 180));
        p.add(lbl);
        return p;
    }
}
