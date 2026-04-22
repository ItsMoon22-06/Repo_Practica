
package sigep;

import javax.swing.SwingUtilities;

public class SIGEPApp {

    public static void main(String[] args) {
        // Ejecutar la aplicación iniciando desde el Splash Screen
        SwingUtilities.invokeLater(() -> {
            SplashWindow splash = new SplashWindow();
            splash.setVisible(true);
        });
    }
}