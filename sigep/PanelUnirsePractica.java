package sigep;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PanelUnirsePractica extends JPanel {

    private final String ICON_PERFIL = "\uD83D\uDC64";
    private final String ICON_ENTRAR = "\u21A6";

    // Recibe el CardLayout y el Contenedor principal
    public PanelUnirsePractica(CardLayout cardLayout, JPanel parentPanel) {
        setLayout(new BorderLayout());
        setOpaque(false);
        setBorder(new EmptyBorder(20, 40, 40, 40));

        // Top Area
        JPanel topArea = new JPanel();
        topArea.setLayout(new BoxLayout(topArea, BoxLayout.Y_AXIS));
        topArea.setOpaque(false);

        JLabel title = new JLabel("Unirse a una practica");
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Info Usuario Local
        JPanel userInfo = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        userInfo.setOpaque(false);
        userInfo.setAlignmentX(Component.LEFT_ALIGNMENT);
        userInfo.setBorder(new EmptyBorder(20, 0, 30, 0));
        
        JLabel profileIcon = new JLabel(ICON_PERFIL);
        profileIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        
        JPanel textInfo = new JPanel();
        textInfo.setLayout(new BoxLayout(textInfo, BoxLayout.Y_AXIS));
        textInfo.setOpaque(false);
        JLabel name = new JLabel("Nombre Estudiante");
        name.setFont(new Font("SansSerif", Font.BOLD, 14));
        JLabel email = new JLabel("Correo del estudiante");
        email.setFont(new Font("SansSerif", Font.PLAIN, 12));
        textInfo.add(name);
        textInfo.add(email);
        
        userInfo.add(profileIcon);
        userInfo.add(textInfo);

        topArea.add(title);
        topArea.add(userInfo);
        add(topArea, BorderLayout.NORTH);

        // Center Area (Input + Instrucciones)
        JPanel centerArea = new JPanel();
        centerArea.setLayout(new BoxLayout(centerArea, BoxLayout.Y_AXIS));
        centerArea.setOpaque(false);
        
        RoundedPanel inputCard = new RoundedPanel(20, Color.WHITE);
        inputCard.setLayout(new BoxLayout(inputCard, BoxLayout.Y_AXIS));
        inputCard.setBorder(new EmptyBorder(20, 20, 20, 20));
        inputCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        inputCard.setMaximumSize(new Dimension(800, 120));
        
        JLabel instructionLabel = new JLabel("Pídele a tu Director o Tutor el código de la practica y, luego, ingrésalo aquí.");
        instructionLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        instructionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        RoundedPanel inputFieldBg = new RoundedPanel(10, new Color(170, 170, 170)); 
        inputFieldBg.setLayout(new BorderLayout());
        inputFieldBg.setBorder(new EmptyBorder(10, 15, 10, 15));
        inputFieldBg.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextField inputField = new JTextField("Código de la clase");
        inputField.setOpaque(false);
        inputField.setBorder(null);
        inputField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        inputFieldBg.add(inputField, BorderLayout.CENTER);
        
        inputCard.add(instructionLabel);
        inputCard.add(Box.createVerticalStrut(15));
        inputCard.add(inputFieldBg);
        
        // Instrucciones abajo
        JPanel rulesPanel = new JPanel();
        rulesPanel.setLayout(new BoxLayout(rulesPanel, BoxLayout.Y_AXIS));
        rulesPanel.setOpaque(false);
        rulesPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        rulesPanel.setBorder(new EmptyBorder(30, 0, 0, 0));
        
        JLabel ruleTitle = new JLabel("Para acceder con un código de la practica");
        ruleTitle.setFont(new Font("SansSerif", Font.PLAIN, 16));
        JLabel rule1 = new JLabel("• Usa una cuenta autorizada por el director");
        rule1.setFont(new Font("SansSerif", Font.PLAIN, 14));
        rule1.setBorder(new EmptyBorder(10, 20, 5, 0));
        JLabel rule2 = new JLabel("• Usa un código de la practica que tenga 6 letras o números, sin espacios ni símbolos");
        rule2.setFont(new Font("SansSerif", Font.PLAIN, 14));
        rule2.setBorder(new EmptyBorder(0, 20, 0, 0));
        
        rulesPanel.add(ruleTitle);
        rulesPanel.add(rule1);
        rulesPanel.add(rule2);

        centerArea.add(inputCard);
        centerArea.add(rulesPanel);
        add(centerArea, BorderLayout.CENTER);

        // Bottom Right Button
        JPanel bottomArea = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomArea.setOpaque(false);
        
        RoundedPanel btnSubmit = new RoundedPanel(10, Color.BLACK);
        btnSubmit.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 8));
        btnSubmit.setPreferredSize(new Dimension(120, 40));
        btnSubmit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JLabel submitIcon = new JLabel(ICON_ENTRAR);
        submitIcon.setForeground(Color.WHITE);
        submitIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
        JLabel submitText = new JLabel("Unirse");
        submitText.setForeground(Color.WHITE);
        submitText.setFont(new Font("SansSerif", Font.PLAIN, 14));
        
        btnSubmit.add(submitIcon);
        btnSubmit.add(submitText);
        
        // INTERACCIÓN CON EL CARDLAYOUT (Volver a Mi Práctica)
        btnSubmit.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(null, "¡Código enviado!");
                cardLayout.show(parentPanel, "MI_PRACTICA");
            }
        });
        
        bottomArea.add(btnSubmit);
        add(bottomArea, BorderLayout.SOUTH);
    }
}