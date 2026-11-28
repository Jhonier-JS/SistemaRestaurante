package restaurante;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import restaurante.ui.VentanaPrincipal;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }
            new VentanaPrincipal().setVisible(true);
        });
    }
}
