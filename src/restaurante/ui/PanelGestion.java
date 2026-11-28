package restaurante.ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import restaurante.modelo.Cliente;
import restaurante.modelo.Empleado;
import restaurante.modelo.Pedido;
import restaurante.modelo.Plato;
import restaurante.modelo.Registro;
import restaurante.modelo.RepositorioRestaurante;

public final class PanelGestion extends JPanel {
    private final Color fondo = new Color(245, 247, 250);
    private final Color acento = new Color(230, 126, 34);
    private final RepositorioRestaurante repositorio;
    private String tipoActual = "Inicio";

    private final JLabel titulo = new JLabel();
    private final JLabel subtitulo = new JLabel();
    private final JTextField nombre = new JTextField(18);
    private final JTextField descripcion = new JTextField(18);
    private final JTextField valor = new JTextField(18);
    private final JTextField adicional = new JTextField(18);
    private final JLabel etiquetaDescripcion = new JLabel("Descripción");
    private final JLabel etiquetaValor = new JLabel("Valor ($)");
    private final JLabel etiquetaAdicional = new JLabel("Dato adicional");

    private final DefaultTableModel modeloTabla = new DefaultTableModel(
        new Object[]{"ID", "Nombre"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable tabla = new JTable(modeloTabla);
    private final CardLayout tarjetas = new CardLayout();
    private final JPanel contenido = new JPanel(tarjetas);
    private final JPanel panelGestion = new JPanel(new BorderLayout(0, 14));
    private int idSeleccionado = -1;

    public PanelGestion(RepositorioRestaurante repositorio) {
        this.repositorio = repositorio;
        setLayout(new BorderLayout(18, 18));
        setBackground(fondo);
        setBorder(BorderFactory.createEmptyBorder(24, 26, 24, 26));

        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setOpaque(false);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 28));
        titulo.setForeground(new Color(25, 39, 52));
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(100, 110, 120));
        encabezado.add(titulo, BorderLayout.NORTH);
        encabezado.add(subtitulo, BorderLayout.SOUTH);
        add(encabezado, BorderLayout.NORTH);

        panelGestion.setOpaque(false);
        panelGestion.add(crearFormulario(), BorderLayout.NORTH);
        panelGestion.add(crearTabla(), BorderLayout.CENTER);

        contenido.setOpaque(false);
        contenido.add(crearInicio(), "Inicio");
        contenido.add(panelGestion, "Gestion");
        add(contenido, BorderLayout.CENTER);

        tabla.setRowHeight(30);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setGridColor(new Color(225, 230, 235));
        tabla.setShowVerticalLines(false);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) cargarSeleccion();
        });

        cargarTipo("Inicio");
    }

    private JPanel crearInicio() {
        JPanel pagina = new JPanel(new GridBagLayout());
        pagina.setOpaque(false);

        JPanel tarjeta = new JPanel(new BorderLayout(0, 18));
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(225, 230, 235)),
            BorderFactory.createEmptyBorder(35, 40, 35, 40)));

        JLabel saludo = new JLabel("<html><div style='text-align:center'>¡Bienvenido al Sistema de Gestión de Restaurante!</div></html>", SwingConstants.CENTER);
        saludo.setFont(new Font("SansSerif", Font.BOLD, 25));
        saludo.setForeground(new Color(25, 39, 52));

        JLabel detalle = new JLabel(
            "<html><div style='text-align:center; width:520px;'>"
            + "Desde este sistema podrás organizar la información del restaurante.<br><br>"
            + "Selecciona una sección del menú para comenzar a trabajar con "
            + "clientes, empleados, platos o pedidos.<br><br>"
            + "<b>Proyecto de aula · Java Swing</b>"
            + "</div></html>", SwingConstants.CENTER);
        detalle.setFont(new Font("SansSerif", Font.PLAIN, 15));
        detalle.setForeground(new Color(95, 105, 115));

        JLabel icono = new JLabel("🍽", SwingConstants.CENTER);
        icono.setFont(new Font("SansSerif", Font.PLAIN, 58));
        tarjeta.add(icono, BorderLayout.NORTH);
        tarjeta.add(saludo, BorderLayout.CENTER);
        tarjeta.add(detalle, BorderLayout.SOUTH);

        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.NONE;
        c.weightx = 1;
        c.weighty = 1;
        pagina.add(tarjeta, c);
        return pagina;
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(225, 230, 235)),
            BorderFactory.createEmptyBorder(16, 18, 16, 18)));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 6, 5, 6);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;

        JLabel formTitulo = new JLabel("Datos del registro");
        formTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        c.gridx = 0; c.gridy = 0; c.gridwidth = 4;
        panel.add(formTitulo, c);
        c.gridwidth = 1;

        agregarCampo(panel, c, 0, 1, "Nombre", nombre);
        agregarCampo(panel, c, 2, 1, etiquetaDescripcion, descripcion);
        agregarCampo(panel, c, 0, 3, etiquetaValor, valor);
        agregarCampo(panel, c, 2, 3, etiquetaAdicional, adicional);

        JPanel botones = new JPanel();
        botones.setOpaque(false);
        JButton ingresar = boton("＋ Ingresar", acento, Color.WHITE);
        JButton consultar = boton("⌕ Consultar / Limpiar", new Color(52, 73, 94), Color.WHITE);
        JButton modificar = boton("✎ Modificar", new Color(41, 128, 185), Color.WHITE);
        JButton eliminar = boton("✕ Eliminar", new Color(192, 57, 43), Color.WHITE);
        ingresar.addActionListener(e -> ingresar());
        consultar.addActionListener(e -> consultar());
        modificar.addActionListener(e -> modificar());
        eliminar.addActionListener(e -> eliminar());
        botones.add(ingresar); botones.add(consultar); botones.add(modificar); botones.add(eliminar);
        c.gridx = 0; c.gridy = 5; c.gridwidth = 4;
        panel.add(botones, c);
        return panel;
    }

    private void agregarCampo(JPanel panel, GridBagConstraints c, int x, int y, String etiqueta, JTextField campo) {
        agregarCampo(panel, c, x, y, new JLabel(etiqueta), campo);
    }

    private void agregarCampo(JPanel panel, GridBagConstraints c, int x, int y, JLabel etiqueta, JTextField campo) {
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 12));
        c.gridx = x; c.gridy = y; c.weightx = 0;
        panel.add(etiqueta, c);
        campo.setPreferredSize(new Dimension(190, 30));
        campo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        c.gridx = x + 1; c.weightx = 1;
        panel.add(campo, c);
    }

    private JScrollPane crearTabla() {
        JPanel contenedor = new JPanel(new BorderLayout(0, 8));
        contenedor.setOpaque(false);
        JLabel label = new JLabel("Registros guardados");
        label.setFont(new Font("SansSerif", Font.BOLD, 16));
        contenedor.add(label, BorderLayout.NORTH);
        tabla.setFillsViewportHeight(true);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(225, 230, 235)));
        contenedor.add(scroll, BorderLayout.CENTER);
        return new JScrollPane(contenedor);
    }

    private JButton boton(String texto, Color fondoBoton, Color textoColor) {
        JButton b = new JButton(texto);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setForeground(textoColor);
        b.setBackground(fondoBoton);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(10, 13, 10, 13));
        b.setOpaque(true);
        return b;
    }

    public void cargarTipo(String tipo) {
        tipoActual = tipo;
        if ("Inicio".equals(tipo)) {
            titulo.setText("Inicio");
            subtitulo.setText("Bienvenido al sistema de gestión del restaurante.");
            tarjetas.show(contenido, "Inicio");
            return;
        }

        titulo.setText("Gestión de " + tipoActual.toLowerCase());
        subtitulo.setText("Administra la información del restaurante desde un solo lugar.");
        tarjetas.show(contenido, "Gestion");

        if (null == tipo) {
            etiquetaDescripcion.setText("Descripción / mesa");
            etiquetaValor.setText("Total ($)");
            etiquetaAdicional.setText("Estado");
        } else switch (tipo) {
            case "Clientes":
                etiquetaDescripcion.setText("Teléfono");
                etiquetaValor.setText("Documento (opcional)");
                etiquetaAdicional.setText("Correo electrónico");
                break;
            case "Empleados":
                etiquetaDescripcion.setText("Teléfono");
                etiquetaValor.setText("Documento (opcional)");
                etiquetaAdicional.setText("Cargo");
                break;
            case "Platos":
                etiquetaDescripcion.setText("Descripción");
                etiquetaValor.setText("Precio ($)");
                etiquetaAdicional.setText("Categoría");
                break;
            default:
                etiquetaDescripcion.setText("Descripción / mesa");
                etiquetaValor.setText("Total ($)");
                etiquetaAdicional.setText("Estado");
                break;
        }
        configurarColumnas(tipo);
        limpiarCampos();
        refrescarTabla();
    }

    private void configurarColumnas(String tipo) {
        modeloTabla.setRowCount(0);
        if (null == tipo) {
            modeloTabla.setColumnIdentifiers(new Object[]{"ID", "Nombre", "Total ($)", "Descripción / mesa", "Estado"});
        } else switch (tipo) {
            case "Clientes":
                modeloTabla.setColumnIdentifiers(new Object[]{"ID", "Nombre", "Teléfono", "Documento", "Correo electrónico"});
                break;
            case "Empleados":
                modeloTabla.setColumnIdentifiers(new Object[]{"ID", "Nombre", "Teléfono", "Documento", "Cargo"});
                break;
            case "Platos":
                modeloTabla.setColumnIdentifiers(new Object[]{"ID", "Nombre", "Precio ($)", "Descripción", "Categoría"});
                break;
            default:
                modeloTabla.setColumnIdentifiers(new Object[]{"ID", "Nombre", "Total ($)", "Descripción / mesa", "Estado"});
                break;
        }
    }

    private void ingresar() {
        if (nombre.getText().trim().isEmpty()) {
            mensaje("Escribe el nombre antes de ingresar.", JOptionPane.WARNING_MESSAGE); return;
        }
        double v;
        try { v = valor.getText().trim().isEmpty() ? 0.0 : Double.parseDouble(valor.getText().trim()); }
        catch (NumberFormatException ex) {
            mensaje("El valor debe ser numérico. Usa punto para los decimales.", JOptionPane.WARNING_MESSAGE); return;
        }
        int id = repositorio.nuevoId();
        Registro r;
        if (null == tipoActual) {
            r = new Pedido(id, nombre.getText().trim(), descripcion.getText().trim(), v, adicional.getText().trim());
        } else switch (tipoActual) {
            case "Clientes":
                r = new Cliente(id, nombre.getText().trim(), valor.getText().trim(), descripcion.getText().trim(), adicional.getText().trim());
                break;
            case "Empleados":
                r = new Empleado(id, nombre.getText().trim(), valor.getText().trim(), descripcion.getText().trim(), adicional.getText().trim());
                break;
            case "Platos":
                r = new Plato(id, nombre.getText().trim(), descripcion.getText().trim(), v, adicional.getText().trim());
                break;
            default:
                r = new Pedido(id, nombre.getText().trim(), descripcion.getText().trim(), v, adicional.getText().trim());
                break;
        }
        repositorio.agregar(tipoActual, r);
        refrescarTabla(); limpiarCampos();
        mensaje("Registro ingresado correctamente.", JOptionPane.INFORMATION_MESSAGE);
    }

    private void consultar() {
        if (!nombre.getText().trim().isEmpty()) {
            String buscado = nombre.getText().trim().toLowerCase();
            for (int i = 0; i < tabla.getRowCount(); i++) {
                if (String.valueOf(tabla.getValueAt(i, 1)).toLowerCase().contains(buscado)) {
                    tabla.setRowSelectionInterval(i, i);
                    tabla.scrollRectToVisible(tabla.getCellRect(i, 0, true));
                    return;
                }
            }
            mensaje("No se encontró un registro con ese nombre.", JOptionPane.INFORMATION_MESSAGE);
        } else {
            tabla.clearSelection();
            limpiarCampos();
            refrescarTabla();
        }
    }

    private void modificar() {
        if (idSeleccionado < 0) {
            mensaje("Selecciona primero una fila de la tabla para modificarla.", JOptionPane.WARNING_MESSAGE); return;
        }
        Registro r = repositorio.buscar(tipoActual, idSeleccionado);
        if (r == null) { mensaje("El registro ya no existe.", JOptionPane.ERROR_MESSAGE); return; }
        if (nombre.getText().trim().isEmpty()) {
            mensaje("El nombre no puede estar vacío.", JOptionPane.WARNING_MESSAGE); return;
        }
        double v;
        try { v = valor.getText().trim().isEmpty() ? 0.0 : Double.parseDouble(valor.getText().trim()); }
        catch (NumberFormatException ex) {
            mensaje("El valor debe ser numérico.", JOptionPane.WARNING_MESSAGE); return;
        }
        r.setNombre(nombre.getText().trim());
        r.setDescripcion(descripcion.getText().trim());
        r.setValor(v);
        r.setAdicional(adicional.getText().trim());
        if (r instanceof Cliente cliente) cliente.setDocumento(valor.getText().trim());
        if (r instanceof Empleado empleado) empleado.setDocumento(valor.getText().trim());
        refrescarTabla(); limpiarCampos();
        mensaje("Registro modificado correctamente.", JOptionPane.INFORMATION_MESSAGE);
    }

    private void eliminar() {
        if (idSeleccionado < 0) {
            mensaje("Selecciona primero una fila de la tabla para eliminarla.", JOptionPane.WARNING_MESSAGE); return;
        }
        int opcion = JOptionPane.showConfirmDialog(this, "¿Seguro que deseas eliminar el registro seleccionado?",
            "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) {
            repositorio.eliminar(tipoActual, idSeleccionado);
            refrescarTabla(); limpiarCampos();
            mensaje("Registro eliminado.", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void cargarSeleccion() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return;
        idSeleccionado = Integer.parseInt(String.valueOf(tabla.getValueAt(fila, 0)));
        Registro r = repositorio.buscar(tipoActual, idSeleccionado);
        if (r == null) return;
        nombre.setText(r.getNombre());
        descripcion.setText(r.getDescripcion());
        valor.setText(r.getValor() == 0.0 ? "" : String.valueOf(r.getValor()));
        adicional.setText(r.getAdicional());
        if (r instanceof Cliente cliente) valor.setText(cliente.getDocumento());
        if (r instanceof Empleado empleado) valor.setText(empleado.getDocumento());
    }

    private void refrescarTabla() {
        modeloTabla.setRowCount(0);
        List<Registro> registros = repositorio.listar(tipoActual);
        for (Registro r : registros) {
            if (null == tipoActual) {
                modeloTabla.addRow(new Object[]{r.getId(), r.getNombre(),
                    String.format(java.util.Locale.US, "%.2f", r.getValor()), r.getDescripcion(), r.getAdicional()});
            } else switch (tipoActual) {
                case "Clientes":
                    {
                        String documento = r instanceof Cliente ? ((Cliente) r).getDocumento() : "";
                        modeloTabla.addRow(new Object[]{r.getId(), r.getNombre(), r.getDescripcion(), documento, r.getAdicional()});
                        break;
                    }
                case "Empleados":
                    {
                        String documento = r instanceof Empleado ? ((Empleado) r).getDocumento() : "";
                        modeloTabla.addRow(new Object[]{r.getId(), r.getNombre(), r.getDescripcion(), documento, r.getAdicional()});
                        break;
                    }
                case "Platos":
                    modeloTabla.addRow(new Object[]{r.getId(), r.getNombre(),
                        String.format(java.util.Locale.US, "%.2f", r.getValor()), r.getDescripcion(), r.getAdicional()});
                    break;
                default:
                    modeloTabla.addRow(new Object[]{r.getId(), r.getNombre(),
                        String.format(java.util.Locale.US, "%.2f", r.getValor()), r.getDescripcion(), r.getAdicional()});
                    break;
            }
        }
        idSeleccionado = -1;
    }

    private void limpiarCampos() {
        nombre.setText(""); descripcion.setText(""); valor.setText(""); adicional.setText("");
        idSeleccionado = -1;
        tabla.clearSelection();
    }

    private void mensaje(String texto, int tipoMensaje) {
        JOptionPane.showMessageDialog(this, texto, "Sazón | Sistema de restaurante", tipoMensaje);
    }
}
