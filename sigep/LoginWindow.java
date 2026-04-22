package sigep;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class LoginWindow extends JFrame {

    // Referencias funcionales para validación
    private JTextField campoUsuario;
    private JTextField campoContrasena;
    private JComboBox<String> comboRol;

    private static final String PH_USUARIO = "Ingresa tu usuario";
    private static final String PH_PASS    = "Ingresa tu contraseña";

    public LoginWindow() {
        setTitle("SIGEP - Inicio de Sesión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);

        // Fondo con degradado
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, Color.BLACK, getWidth(), 0, new Color(50, 50, 50));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        backgroundPanel.setLayout(new GridBagLayout());

        // Panel blanco central con bordes redondeados
        JPanel formPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(Color.WHITE);
                g2d.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
            }
        };
        formPanel.setOpaque(false);
        formPanel.setLayout(new GridBagLayout());
        formPanel.setPreferredSize(new Dimension(380, 600));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.weightx = 1.0;

        // Logo
        gbc.gridy = 0;
        gbc.insets = new Insets(30, 20, 10, 20);
        formPanel.add(UIUtils.crearLogo(75, 38), gbc);

        // Textos
        gbc.gridy++; gbc.insets = new Insets(0, 20, 5, 20);
        JLabel titleLabel = new JLabel("SIGEP", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        formPanel.add(titleLabel, gbc);

        gbc.gridy++; gbc.insets = new Insets(0, 20, 20, 20);
        JLabel subtitleLabel = new JLabel("Sistema de Gestión de Prácticas Pedagógicas", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        formPanel.add(subtitleLabel, gbc);

        // Usuario
        gbc.gridy++; gbc.insets = new Insets(5, 30, 2, 30);
        JLabel userLabel = new JLabel("Usuario");
        userLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        formPanel.add(userLabel, gbc);

        gbc.gridy++; gbc.insets = new Insets(0, 30, 15, 30);
        campoUsuario = UIUtils.crearCampoTextoRedondeado(PH_USUARIO);
        formPanel.add(campoUsuario, gbc);

        // Contraseña
        gbc.gridy++; gbc.insets = new Insets(0, 30, 2, 30);
        JLabel passLabel = new JLabel("Contraseña");
        passLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        formPanel.add(passLabel, gbc);

        gbc.gridy++; gbc.insets = new Insets(0, 30, 15, 30);
        campoContrasena = UIUtils.crearCampoTextoRedondeado(PH_PASS);
        formPanel.add(campoContrasena, gbc);

        // Rol
        gbc.gridy++; gbc.insets = new Insets(0, 30, 2, 30);
        JLabel roleLabel = new JLabel("Rol");
        roleLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        formPanel.add(roleLabel, gbc);

        gbc.gridy++; gbc.insets = new Insets(0, 30, 25, 30);
        JPanel comboWrapper = UIUtils.crearComboBoxRedondeado();
        // Extracción del JComboBox para la lógica
        for (Component c : comboWrapper.getComponents()) {
            if (c instanceof JComboBox) {
                comboRol = (JComboBox<String>) c;
                break;
            }
        }
        formPanel.add(comboWrapper, gbc);

        // Botón Login
        gbc.gridy++; gbc.insets = new Insets(5, 30, 25, 30);
        JButton btnLogin = UIUtils.crearBotonLogin();
        btnLogin.addActionListener(e -> intentarLogin());
        formPanel.add(btnLogin, gbc);

        // Separador
        gbc.gridy++; gbc.insets = new Insets(0, 30, 10, 30);
        JSeparator separator = new JSeparator();
        separator.setForeground(Color.LIGHT_GRAY);
        formPanel.add(separator, gbc);

        // Manual
        gbc.gridy++; gbc.insets = new Insets(0, 30, 30, 30);
        JLabel manualLabel = new JLabel("Manual de Usuario", SwingConstants.CENTER);
        manualLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        manualLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        formPanel.add(manualLabel, gbc);

        backgroundPanel.add(formPanel);
        add(backgroundPanel);
    }

    // Lógica de Validación (No modificada)
    private void intentarLogin() {
        String usuario = campoUsuario.getText().trim();
        String pass    = campoContrasena.getText().trim();
        String rol     = (String) comboRol.getSelectedItem();

        if (usuario.isEmpty() || usuario.equals(PH_USUARIO)) {
            JOptionPane.showMessageDialog(this, "Por favor ingresa tu usuario.", "Campo requerido", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (pass.isEmpty() || pass.equals(PH_PASS)) {
            JOptionPane.showMessageDialog(this, "Por favor ingresa tu contraseña.", "Campo requerido", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (rol == null || rol.equals("Seleccione su rol")) {
            JOptionPane.showMessageDialog(this, "Por favor selecciona tu rol.", "Campo requerido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Simulación de ingreso
        dispose();
        new StudentDashboard().setVisible(true);
    }
}