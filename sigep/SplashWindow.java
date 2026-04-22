package sigep;

import javax.swing.*;
import java.awt.*;

public class SplashWindow extends JWindow {

    public SplashWindow() {
        setSize(800, 500); 
        setLocationRelativeTo(null); 

        JPanel splashPanel = new JPanel(new GridBagLayout());
        splashPanel.setBackground(new Color(242, 242, 242)); 

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        
        // Llamamos al logo desde nuestra clase utilitaria
        splashPanel.add(UIUtils.crearLogo(110, 55), gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(10, 0, 0, 0);
        JLabel title = new JLabel("SIGEP");
        title.setFont(new Font("SansSerif", Font.BOLD, 60));
        title.setForeground(new Color(30, 30, 30));
        splashPanel.add(title, gbc);

        add(splashPanel);

        // Temporizador para cerrar el Splash y abrir el Login después de 3 segundos
        Timer timer = new Timer(3000, e -> {
            dispose();
            new LoginWindow().setVisible(true);
        });
        timer.setRepeats(false);
        timer.start();
    }
}