package sigep;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PanelMiPractica extends JPanel {

    private final String ICON_ENTRAR = "\u21A6";

    // Recibe el CardLayout y el Contenedor principal
    public PanelMiPractica(CardLayout cardLayout, JPanel parentPanel) {
        setLayout(new BorderLayout());
        setOpaque(false);
        setBorder(new EmptyBorder(20, 40, 40, 40));

        // --- CABECERA DE LA PANTALLA ---
        JPanel topArea = new JPanel();
        topArea.setLayout(new BoxLayout(topArea, BoxLayout.Y_AXIS));
        topArea.setOpaque(false);

        JLabel title = new JLabel("Mi Práctica Pedagógica");
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Botón "Unirse a una practica"
        RoundedPanel btnUnirse = new RoundedPanel(15, new Color(210, 210, 210));
        btnUnirse.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 8));
        btnUnirse.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnUnirse.setMaximumSize(new Dimension(220, 40));
        btnUnirse.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JLabel plusIcon = new JLabel("+");
        plusIcon.setFont(new Font("SansSerif", Font.PLAIN, 20));
        JLabel btnText = new JLabel("Unirse a una practica");
        btnText.setFont(new Font("SansSerif", Font.PLAIN, 14));
        
        btnUnirse.add(plusIcon);
        btnUnirse.add(btnText);
        
        // INTERACCIÓN CON EL CARDLAYOUT
        btnUnirse.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                cardLayout.show(parentPanel, "UNIRSE_PRACTICA");
            }
        });

        topArea.add(title);
        topArea.add(Box.createVerticalStrut(20));
        topArea.add(btnUnirse);
        topArea.add(Box.createVerticalStrut(30));

        add(topArea, BorderLayout.NORTH);

        // --- TARJETA BLANCA DE INFORMACIÓN ---
        RoundedPanel card = new RoundedPanel(25, Color.WHITE);
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(25, 30, 25, 30));

        // Header de la tarjeta
        JPanel cardHeader = new JPanel(new BorderLayout());
        cardHeader.setOpaque(false);
        
        JLabel infoTitle = new JLabel("Información de Práctica");
        infoTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        statusPanel.setOpaque(false);
        JLabel statusLabel = new JLabel("Estado");
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        
        RoundedPanel badge = new RoundedPanel(15, new Color(178, 235, 242)); 
        badge.setBorder(new EmptyBorder(5, 15, 5, 15));
        JLabel badgeText = new JLabel("Activo");
        badgeText.setFont(new Font("SansSerif", Font.PLAIN, 14));
        badge.add(badgeText);
        
        statusPanel.add(statusLabel);
        statusPanel.add(badge);
        
        cardHeader.add(infoTitle, BorderLayout.WEST);
        cardHeader.add(statusPanel, BorderLayout.EAST);

        // Grid de Información
        JPanel gridInfo = new JPanel(new GridLayout(3, 3, 20, 30));
        gridInfo.setOpaque(false);
        gridInfo.setBorder(new EmptyBorder(30, 0, 30, 0));

        gridInfo.add(createInfoBlock("Nombre Practica", "Nombre de la practica"));
        gridInfo.add(createInfoBlock("Tutor Asignado", "---"));
        gridInfo.add(createInfoBlock("Horas de la practica", "45 / 120 Horas"));
        
        gridInfo.add(createInfoBlock("Institución", "Nombre Institucón"));
        gridInfo.add(new JLabel("")); 
        gridInfo.add(createInfoBlock("Semestre", "Primer semestre"));
        
        gridInfo.add(createInfoBlock("Nombre Programa", "Nombre programa"));
        gridInfo.add(createInfoBlock("Fecha", "17/04/2026"));
        gridInfo.add(createInfoBlock("Código de la practica", "A2B4C6"));

        // Footer de la tarjeta
        JPanel cardFooter = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        cardFooter.setOpaque(false);
        
        RoundedPanel btnEntrar = new RoundedPanel(10, Color.BLACK);
        btnEntrar.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 8));
        btnEntrar.setPreferredSize(new Dimension(110, 40));
        btnEntrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JLabel entrarIcon = new JLabel(ICON_ENTRAR);
        entrarIcon.setForeground(Color.WHITE);
        entrarIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
        JLabel entrarText = new JLabel("Entrar");
        entrarText.setForeground(Color.WHITE);
        entrarText.setFont(new Font("SansSerif", Font.PLAIN, 14));
        
        btnEntrar.add(entrarIcon);
        btnEntrar.add(entrarText);
        cardFooter.add(btnEntrar);

        card.add(cardHeader, BorderLayout.NORTH);
        card.add(gridInfo, BorderLayout.CENTER);
        card.add(cardFooter, BorderLayout.SOUTH);

        add(card, BorderLayout.CENTER);
    }

    private JPanel createInfoBlock(String titleStr, String valueStr) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setOpaque(false);
        JLabel t = new JLabel(titleStr);
        t.setFont(new Font("SansSerif", Font.BOLD, 14));
        JLabel v = new JLabel(valueStr);
        v.setFont(new Font("SansSerif", Font.PLAIN, 14));
        v.setBorder(new EmptyBorder(5, 0, 0, 0));
        p.add(t);
        p.add(v);
        return p;
    }
}