package restaurante.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import restaurante.modelo.RepositorioRestaurante;

public class VentanaPrincipal extends JFrame {
    private final Color fondo = new Color(245, 247, 250);
    private final Color oscuro = new Color(25, 39, 52);
    private final Color acento = new Color(230, 126, 34);
    private final RepositorioRestaurante repositorio = new RepositorioRestaurante();
    private final PanelGestion panelGestion = new PanelGestion(repositorio);

    public VentanaPrincipal() {
        setTitle("Sazón | Sistema de Gestión de Restaurante");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1120, 700);
        setMinimumSize(new Dimension(950, 600));
        setLocationRelativeTo(null);
        getContentPane().setBackground(fondo);
        setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setBackground(oscuro);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(7, 14, 7, 14);

        JLabel logo = new JLabel("<html><div style='text-align:center'>🍽 SAZÓN<br><span style='font-size:10px;color:#cbd5e1'>GESTIÓN RESTAURANTE</span></div></html>", SwingConstants.CENTER);
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("SansSerif", Font.BOLD, 22));
        c.gridy = 0; c.insets = new Insets(26, 12, 30, 12);
        sidebar.add(logo, c);
        c.insets = new Insets(7, 14, 7, 14);

        String[] tipos = {"Inicio", "Clientes", "Empleados", "Platos", "Pedidos"};
        for (int i = 0; i < tipos.length; i++) {
            final String tipo = tipos[i];
            JButton b = new JButton((i == 0 ? "⌂  " : "▸  ") + tipo);
            b.setHorizontalAlignment(SwingConstants.LEFT);
            b.setFocusPainted(false);
            b.setForeground(Color.WHITE);
            b.setBackground(i == 0 ? acento : oscuro);
            b.setFont(new Font("SansSerif", Font.PLAIN, 15));
            b.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 10));
            b.setOpaque(true);
            b.addActionListener(e -> {
                panelGestion.cargarTipo(tipo);
            });
            c.gridy++;
            sidebar.add(b, c);
        }

        c.gridy++; c.weighty = 1; sidebar.add(new JLabel(" "), c);
        JLabel pie = new JLabel("<html><center>Proyecto de aula<br>Java Swing · CRUD</center></html>", SwingConstants.CENTER);
        pie.setForeground(new Color(190, 200, 210));
        pie.setFont(new Font("SansSerif", Font.PLAIN, 11));
        c.gridy++; c.weighty = 0; c.insets = new Insets(10, 8, 22, 8);
        sidebar.add(pie, c);

        add(sidebar, BorderLayout.WEST);
        add(panelGestion, BorderLayout.CENTER);
    }
}
