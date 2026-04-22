package sigep;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class StudentDashboard extends JFrame {

    private JPanel mainContentPanel;
    private CardLayout cardLayout;

    // ── Estado del sidebar ──
    private boolean sidebarExpanded = true;
    private static final int SIDEBAR_EXPANDED  = 260;
    private static final int SIDEBAR_COLLAPSED = 62;

    // Iconos y textos de cada opción del menú
    private static final String[] ICONOS = {
        "\uD83D\uDCD6", "\uD83D\uDCCB", "\uD83D\uDCCE", "\u23F2\uFE0F", "\uD83D\uDC64"
    };
    private static final String[] TEXTOS = {
        "Mi Práctica", "Bitacora", "Evidencias", "Historial de Prácticas", "Perfil"
    };
    private static final String[] CARDS = {
        "MiPractica", "Bitacora", "Evidencias", "Historial", "Perfil"
    };

    // Referencias para actualizar al colapsar/expandir
    private JPanel   sidebar;
    private JLabel   lblSigep;
    private JLabel   lblPortal;
    private JLabel   lblLogout;
    private final List<JLabel> menuLabels = new ArrayList<>();

    public StudentDashboard() {
        setTitle("SIGEP - Portal Estudiante");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ==========================================
        // 2. SIDEBAR
        // ==========================================
        sidebar = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, Color.BLACK, 0, getHeight(), new Color(30, 30, 30));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        sidebar.setPreferredSize(new Dimension(SIDEBAR_EXPANDED, getHeight()));

        // ── Header: SIGEP/Portal a la izq, ≡ a la der — sin padding superior (pegado arriba) ──
        JPanel sidebarHeader = new JPanel(new BorderLayout());
        sidebarHeader.setOpaque(false);
        sidebarHeader.setBorder(new EmptyBorder(12, 15, 12, 12)); // top reducido = sube hasta arriba

        JPanel sidebarTitles = new JPanel();
        sidebarTitles.setLayout(new BoxLayout(sidebarTitles, BoxLayout.Y_AXIS));
        sidebarTitles.setOpaque(false);

        lblSigep = new JLabel("SIGEP");
        lblSigep.setForeground(Color.WHITE);
        lblSigep.setFont(new Font("SansSerif", Font.BOLD, 22));

        lblPortal = new JLabel("Portal Estudiante");
        lblPortal.setForeground(Color.LIGHT_GRAY);
        lblPortal.setFont(new Font("SansSerif", Font.PLAIN, 12));

        sidebarTitles.add(lblSigep);
        sidebarTitles.add(lblPortal);

        JLabel menuToggle = new JLabel("≡");
        menuToggle.setFont(new Font("SansSerif", Font.BOLD, 26));
        menuToggle.setForeground(Color.WHITE);
        menuToggle.setCursor(new Cursor(Cursor.HAND_CURSOR));
        menuToggle.setVerticalAlignment(SwingConstants.CENTER);
        menuToggle.setHorizontalAlignment(SwingConstants.CENTER);

        sidebarHeader.add(sidebarTitles, BorderLayout.CENTER);
        sidebarHeader.add(menuToggle, BorderLayout.EAST);
        sidebar.add(sidebarHeader, BorderLayout.NORTH);

        // ── Items del menú ──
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
                    lbl.setBackground(new Color(0, 0, 0, 0));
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

        // ── Cerrar Sesión ──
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

        // ── Toggle: expandir / colapsar a solo iconos ──
        menuToggle.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                sidebarExpanded = !sidebarExpanded;
                actualizarSidebar();
            }
        });

        // ==========================================
        // 1. TOP BAR — solo nombre + perfil circular
        // ==========================================
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(242, 242, 242));
        topBar.setBorder(new EmptyBorder(8, 20, 8, 20));

        JPanel profilePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        profilePanel.setOpaque(false);

        JLabel studentNameLabel = new JLabel("Nombre Estudiante");
        studentNameLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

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

        profilePanel.add(studentNameLabel);
        profilePanel.add(profileCircle);
        topBar.add(profilePanel, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        // ==========================================
        // 3. ÁREA DE CONTENIDO (CardLayout)
        // ==========================================
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);
        mainContentPanel.setBackground(new Color(242, 242, 242));

        // Bienvenida
        JPanel panelBienvenida = new JPanel(new GridBagLayout());
        panelBienvenida.setBackground(new Color(242, 242, 242));
        JPanel logoContainer = new JPanel(new BorderLayout());
        logoContainer.setOpaque(false);
        logoContainer.add(UIUtils.crearLogo(120, 60), BorderLayout.CENTER);
        JLabel mainTitle = new JLabel("SIGEP", SwingConstants.CENTER);
        mainTitle.setFont(new Font("SansSerif", Font.BOLD, 70));
        mainTitle.setForeground(new Color(60, 60, 60));
        logoContainer.add(mainTitle, BorderLayout.SOUTH);
        panelBienvenida.add(logoContainer);
        mainContentPanel.add(panelBienvenida, "Bienvenida");

        // Mi Práctica
        CardLayout miPracticaCardLayout = new CardLayout();
        JPanel miPracticaContainer = new JPanel(miPracticaCardLayout);
        miPracticaContainer.setBackground(new Color(242, 242, 242));
        miPracticaContainer.add(new PanelMiPractica(miPracticaCardLayout, miPracticaContainer),    "MI_PRACTICA");
        miPracticaContainer.add(new PanelUnirsePractica(miPracticaCardLayout, miPracticaContainer), "UNIRSE_PRACTICA");
        miPracticaCardLayout.show(miPracticaContainer, "MI_PRACTICA");
        mainContentPanel.add(miPracticaContainer, "MiPractica");

        mainContentPanel.add(crearPanelPlaceholder("Bitácora"),               "Bitacora");
        mainContentPanel.add(crearPanelPlaceholder("Evidencias"),             "Evidencias");
        mainContentPanel.add(crearPanelPlaceholder("Historial de Prácticas"), "Historial");
        mainContentPanel.add(crearPanelPlaceholder("Perfil"),                 "Perfil");

        // ==========================================
        // NUEVO ORDEN PARA QUE EL MENÚ SUBA
        // ==========================================
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(topBar, BorderLayout.NORTH);
        rightPanel.add(mainContentPanel, BorderLayout.CENTER);
        
        add(rightPanel, BorderLayout.CENTER);

       
    // Aquí termina tu constructor public StudentDashboard()
        cardLayout.show(mainContentPanel, "Bienvenida");
    }

    // ==========================================
    // COLAPSAR / EXPANDIR SIDEBAR
    // ==========================================
    private void actualizarSidebar() {
        if (sidebarExpanded) {
            // ── EXPANDIDO: mostrar texto completo ──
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
            // ── COLAPSADO: solo iconos centrados ──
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

    // ==========================================
    // MÉTODOS AUXILIARES
    // ==========================================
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