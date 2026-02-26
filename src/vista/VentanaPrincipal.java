package vista;

import lista.ListaCircularTareas;
import modelo.Tarea;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.List;

public class VentanaPrincipal extends JFrame {
    private ListaCircularTareas listaTareas;
    
    // Colores del tema oscuro profesional
    private final Color COLOR_FONDO = new Color(30, 30, 30);
    private final Color COLOR_FONDO_SECUNDARIO = new Color(45, 45, 45);
    private final Color COLOR_TEXTO = new Color(220, 220, 220);
    private final Color COLOR_TEXTO_SECUNDARIO = new Color(180, 180, 180);
    private final Color COLOR_BORDE = new Color(60, 60, 60);
    private final Color COLOR_ACTIVE = new Color(75, 110, 175);
    private final Color COLOR_SUCCESS = new Color(46, 125, 50);
    private final Color COLOR_DANGER = new Color(198, 40, 40);
    private final Color COLOR_INFO = new Color(2, 136, 209);
    private final Color COLOR_WARNING = new Color(255, 111, 0);
    private final Color COLOR_PURPLE = new Color(106, 27, 154);
    
    // Componentes de la interfaz
    private JTextField txtId;
    private JTextField txtDescripcion;
    private JComboBox<String> cmbPrioridad;
    private JButton btnAgregar;
    private JButton btnEliminar;
    private JButton btnBuscar;
    private JButton btnMostrarTodas;
    private JButton btnMostrarAltas;
    private JButton btnLimpiar;
    private JButton btnSalir;
    private JTable tablaTareas;
    private DefaultTableModel modeloTabla;
    private TableRowSorter<DefaultTableModel> sorter;
    private JLabel lblEstado;
    private JLabel lblTitulo;
    private JPanel panelEstadisticas;
    private JLabel lblTotalTareas;
    private JLabel lblTareasAltas;
    private JLabel lblTareasMedias;
    private JLabel lblTareasBajas;
    
    public VentanaPrincipal() {
        listaTareas = new ListaCircularTareas();
        initComponents();
        configurarVentana();
        actualizarTabla();
        actualizarEstadisticas();
    }
    
    private void configurarVentana() {
        setTitle("Sistema de Gestion de Tareas - Lista Circular v2.0");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1300, 800);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1000, 600));
    }
    
    private void initComponents() {
        // Configurar look and feel moderno
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Panel principal con fondo oscuro
        JPanel panelPrincipal = new JPanel(new BorderLayout(15, 15));
        panelPrincipal.setBackground(COLOR_FONDO);
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Panel superior con título
        JPanel panelSuperior = crearPanelSuperior();
        
        // Panel de entrada de datos
        JPanel panelEntrada = crearPanelEntrada();
        
        // Panel de botones
        JPanel panelBotones = crearPanelBotones();
        
        // Panel de tabla
        JPanel panelTabla = crearPanelTabla();
        
        // Panel de estadísticas
        panelEstadisticas = new JPanel(new GridLayout(1, 4, 15, 0));
        panelEstadisticas.setBackground(COLOR_FONDO);
        panelEstadisticas.setBorder(new EmptyBorder(15, 10, 5, 10));
        
        // Crear tarjetas de estadísticas
        lblTotalTareas = crearTarjetaEstadistica("TOTAL TAREAS", "0", new Color(75, 110, 175));
        lblTareasAltas = crearTarjetaEstadistica("PRIORIDAD ALTA", "0", COLOR_DANGER);
        lblTareasMedias = crearTarjetaEstadistica("PRIORIDAD MEDIA", "0", COLOR_WARNING);
        lblTareasBajas = crearTarjetaEstadistica("PRIORIDAD BAJA", "0", COLOR_SUCCESS);
        
        // Panel central combinado
        JPanel panelCentral = new JPanel(new BorderLayout(15, 15));
        panelCentral.setBackground(COLOR_FONDO);
        
        JPanel panelNorte = new JPanel(new BorderLayout(15, 15));
        panelNorte.setBackground(COLOR_FONDO);
        panelNorte.add(panelEntrada, BorderLayout.CENTER);
        panelNorte.add(panelBotones, BorderLayout.SOUTH);
        
        panelCentral.add(panelNorte, BorderLayout.NORTH);
        panelCentral.add(panelTabla, BorderLayout.CENTER);
        
        // Ensamblar todo
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelCentral, BorderLayout.CENTER);
        panelPrincipal.add(panelEstadisticas, BorderLayout.SOUTH);
        
        add(panelPrincipal);
        
        // Configurar atajos de teclado
        configurarAtajosTeclado();
    }
    
    private JPanel crearPanelSuperior() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(new EmptyBorder(0, 0, 15, 0));
        
        // Título
        lblTitulo = new JLabel("GESTION DE TAREAS - LISTA CIRCULAR");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(COLOR_ACTIVE);
        lblTitulo.setBorder(new EmptyBorder(5, 10, 5, 10));
        
        panel.add(lblTitulo, BorderLayout.WEST);
        
        return panel;
    }
    
    private JPanel crearPanelEntrada() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(COLOR_FONDO_SECUNDARIO);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_BORDE, 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // ID
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.05;
        JLabel lblId = new JLabel("ID:");
        lblId.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblId.setForeground(COLOR_TEXTO);
        panel.add(lblId, gbc);
        
        txtId = new JTextField(10);
        txtId.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtId.setToolTipText("Ingrese un ID numerico unico");
        txtId.setBackground(COLOR_FONDO);
        txtId.setForeground(COLOR_TEXTO);
        txtId.setCaretColor(COLOR_ACTIVE);
        txtId.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_BORDE, 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.2;
        panel.add(txtId, gbc);
        
        // Descripción
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0.05;
        JLabel lblDesc = new JLabel("Descripcion:");
        lblDesc.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblDesc.setForeground(COLOR_TEXTO);
        panel.add(lblDesc, gbc);
        
        txtDescripcion = new JTextField(30);
        txtDescripcion.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtDescripcion.setToolTipText("Ingrese la descripcion de la tarea");
        txtDescripcion.setBackground(COLOR_FONDO);
        txtDescripcion.setForeground(COLOR_TEXTO);
        txtDescripcion.setCaretColor(COLOR_ACTIVE);
        txtDescripcion.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_BORDE, 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        gbc.gridx = 3;
        gbc.gridy = 0;
        gbc.weightx = 0.5;
        panel.add(txtDescripcion, gbc);
        
        // Prioridad
        gbc.gridx = 4;
        gbc.gridy = 0;
        gbc.weightx = 0.05;
        JLabel lblPrioridad = new JLabel("Prioridad:");
        lblPrioridad.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblPrioridad.setForeground(COLOR_TEXTO);
        panel.add(lblPrioridad, gbc);
        
        cmbPrioridad = new JComboBox<>(new String[]{"Alta", "Media", "Baja"});
        cmbPrioridad.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbPrioridad.setToolTipText("Seleccione la prioridad de la tarea");
        cmbPrioridad.setBackground(COLOR_FONDO);
        cmbPrioridad.setForeground(COLOR_TEXTO);
        ((JLabel) cmbPrioridad.getRenderer()).setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 5;
        gbc.gridy = 0;
        gbc.weightx = 0.15;
        panel.add(cmbPrioridad, gbc);
        
        return panel;
    }
    
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(new EmptyBorder(5, 0, 5, 0));
        
        btnAgregar = crearBotonModerno("Agregar Tarea", COLOR_SUCCESS, new Color(46, 125, 50));
        btnEliminar = crearBotonModerno("Eliminar por ID", COLOR_DANGER, new Color(198, 40, 40));
        btnBuscar = crearBotonModerno("Buscar por ID", COLOR_INFO, new Color(2, 136, 209));
        btnMostrarTodas = crearBotonModerno("Mostrar Todas", COLOR_PURPLE, new Color(106, 27, 154));
        btnMostrarAltas = crearBotonModerno("Prioridad Alta", COLOR_WARNING, new Color(255, 111, 0));
        btnLimpiar = crearBotonModerno("Limpiar Campos", COLOR_FONDO_SECUNDARIO, new Color(80, 80, 80));
        btnSalir = crearBotonModerno("Salir", COLOR_FONDO_SECUNDARIO, new Color(80, 80, 80));
        
        panel.add(btnAgregar);
        panel.add(btnEliminar);
        panel.add(btnBuscar);
        panel.add(btnMostrarTodas);
        panel.add(btnMostrarAltas);
        panel.add(btnLimpiar);
        panel.add(btnSalir);
        
        // Configurar acciones
        btnAgregar.addActionListener(e -> agregarTarea());
        btnEliminar.addActionListener(e -> eliminarTarea());
        btnBuscar.addActionListener(e -> buscarTarea());
        btnMostrarTodas.addActionListener(e -> actualizarTabla());
        btnMostrarAltas.addActionListener(e -> mostrarTareasAltas());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnSalir.addActionListener(e -> salir());
        
        return panel;
    }
    
    private JButton crearBotonModerno(String texto, Color colorFondo, Color colorHover) {
        JButton boton = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2.setColor(colorFondo.darker().darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(colorHover);
                } else {
                    g2.setColor(colorFondo);
                }
                
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));
                g2.dispose();
                
                super.paintComponent(g);
            }
        };
        
        boton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setContentAreaFilled(false);
        boton.setOpaque(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(new EmptyBorder(12, 25, 12, 25));
        
        return boton;
    }
    
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO_SECUNDARIO);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_BORDE, 1, true),
            new EmptyBorder(15, 15, 15, 15)
        ));
        
        // Título de la tabla
        JLabel lblTablaTitulo = new JLabel("LISTA DE TAREAS REGISTRADAS");
        lblTablaTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTablaTitulo.setForeground(COLOR_ACTIVE);
        lblTablaTitulo.setBorder(new EmptyBorder(0, 0, 10, 0));
        panel.add(lblTablaTitulo, BorderLayout.NORTH);
        
        // Crear modelo de tabla no editable
        modeloTabla = new DefaultTableModel(
            new String[]{"ID", "Descripcion", "Prioridad"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
            
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0) return Integer.class;
                return String.class;
            }
        };
        
        tablaTareas = new JTable(modeloTabla);
        tablaTareas.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablaTareas.setRowHeight(35);
        tablaTareas.setBackground(new Color(60, 60, 60));
        tablaTareas.setForeground(COLOR_TEXTO);
        tablaTareas.setSelectionBackground(new Color(75, 110, 175, 100));
        tablaTareas.setSelectionForeground(Color.WHITE);
        tablaTareas.setShowGrid(true);
        tablaTareas.setGridColor(COLOR_BORDE);
        tablaTareas.setIntercellSpacing(new Dimension(10, 5));
        
        // Configurar el header de la tabla
        JTableHeader header = tablaTareas.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(45, 45, 45));
        header.setForeground(COLOR_ACTIVE);
        header.setBorder(new LineBorder(COLOR_BORDE, 1));
        
        // Configurar el sorter
        sorter = new TableRowSorter<>(modeloTabla);
        tablaTareas.setRowSorter(sorter);
        
        // Configurar ancho de columnas
        tablaTareas.getColumnModel().getColumn(0).setPreferredWidth(100);
        tablaTareas.getColumnModel().getColumn(0).setMaxWidth(150);
        tablaTareas.getColumnModel().getColumn(1).setPreferredWidth(600);
        tablaTareas.getColumnModel().getColumn(2).setPreferredWidth(150);
        
        // Renderer personalizado para la columna de prioridad
        tablaTareas.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (!isSelected) {
                    String prioridad = value.toString();
                    if (prioridad.contains("Alta")) {
                        c.setBackground(new Color(198, 40, 40, 50));
                    } else if (prioridad.contains("Media")) {
                        c.setBackground(new Color(255, 111, 0, 50));
                    } else {
                        c.setBackground(new Color(46, 125, 50, 50));
                    }
                }
                
                setHorizontalAlignment(SwingConstants.CENTER);
                return c;
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(tablaTareas);
        scrollPane.setBorder(new LineBorder(COLOR_BORDE, 1));
        scrollPane.setBackground(COLOR_FONDO_SECUNDARIO);
        scrollPane.getViewport().setBackground(COLOR_FONDO_SECUNDARIO);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JLabel crearTarjetaEstadistica(String titulo, String valor, Color color) {
        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBackground(COLOR_FONDO_SECUNDARIO);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(color, 1, true),
            new EmptyBorder(10, 15, 10, 15)
        ));
        
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblTitulo.setForeground(COLOR_TEXTO_SECUNDARIO);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblValor.setForeground(color);
        lblValor.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        tarjeta.add(lblTitulo);
        tarjeta.add(Box.createRigidArea(new Dimension(0, 5)));
        tarjeta.add(lblValor);
        
        panelEstadisticas.add(tarjeta);
        
        return lblValor;
    }
    
    private void configurarAtajosTeclado() {
        // Atajos de teclado
        getRootPane().registerKeyboardAction(e -> agregarTarea(),
            KeyStroke.getKeyStroke("ctrl ENTER"), JComponent.WHEN_IN_FOCUSED_WINDOW);
        
        getRootPane().registerKeyboardAction(e -> limpiarCampos(),
            KeyStroke.getKeyStroke("ctrl L"), JComponent.WHEN_IN_FOCUSED_WINDOW);
        
        getRootPane().registerKeyboardAction(e -> salir(),
            KeyStroke.getKeyStroke("ESCAPE"), JComponent.WHEN_IN_FOCUSED_WINDOW);
    }
    
    private void agregarTarea() {
        try {
            // Validaciones
            String idTexto = txtId.getText().trim();
            if (idTexto.isEmpty()) {
                mostrarError("El ID es obligatorio", "Campo requerido");
                txtId.requestFocus();
                return;
            }
            
            int id;
            try {
                id = Integer.parseInt(idTexto);
                if (id <= 0) {
                    mostrarError("El ID debe ser un numero positivo", "ID invalido");
                    txtId.selectAll();
                    txtId.requestFocus();
                    return;
                }
            } catch (NumberFormatException e) {
                mostrarError("El ID debe ser un numero valido", "Formato incorrecto");
                txtId.selectAll();
                txtId.requestFocus();
                return;
            }
            
            String descripcion = txtDescripcion.getText().trim();
            if (descripcion.isEmpty()) {
                mostrarError("La descripcion es obligatoria", "Campo requerido");
                txtDescripcion.requestFocus();
                return;
            }
            
            if (descripcion.length() < 3) {
                mostrarError("La descripcion debe tener al menos 3 caracteres", "Texto muy corto");
                txtDescripcion.selectAll();
                txtDescripcion.requestFocus();
                return;
            }
            
            String prioridadTexto = (String) cmbPrioridad.getSelectedItem();
            Tarea.Prioridad prioridad = Tarea.Prioridad.fromString(prioridadTexto);
            
            Tarea tarea = new Tarea(id, descripcion, prioridad);
            listaTareas.agregarTarea(tarea);
            
            actualizarTabla();
            actualizarEstadisticas();
            limpiarCampos();
            
            mostrarMensajeExito("Tarea agregada exitosamente", "Operacion exitosa");
            
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage(), "Error de validacion");
        }
    }
    
    private void eliminarTarea() {
        String idTexto = JOptionPane.showInputDialog(this,
            "<html><body style='width: 300px; padding: 10px;'>" +
            "<b style='font-size: 14px;'>Ingrese el ID de la tarea a eliminar:</b>" +
            "</body></html>",
            "Eliminar Tarea",
            JOptionPane.QUESTION_MESSAGE);
        
        if (idTexto != null && !idTexto.trim().isEmpty()) {
            try {
                int id = Integer.parseInt(idTexto.trim());
                Tarea tarea = listaTareas.buscarTareaPorId(id);
                
                if (tarea != null) {
                    int confirmacion = JOptionPane.showConfirmDialog(
                        this,
                        String.format(
                            "<html><body style='width: 350px; padding: 15px;'>" +
                            "<h3 style='color: #ff4444; margin-top: 0;'>¿Confirmar eliminacion?</h3>" +
                            "<p><b>ID:</b> %d<br>" +
                            "<b>Prioridad:</b> %s<br>" +
                            "<b>Descripcion:</b> %s</p>" +
                            "<p style='color: #888; font-size: 11px; margin-top: 15px;'>" +
                            "Esta accion no se puede deshacer</p>" +
                            "</body></html>",
                            tarea.getId(), tarea.getPrioridad().getValor(), tarea.getDescripcion()
                        ),
                        "Confirmar Eliminacion",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                    );
                    
                    if (confirmacion == JOptionPane.YES_OPTION) {
                        if (listaTareas.eliminarTareaPorId(id)) {
                            actualizarTabla();
                            actualizarEstadisticas();
                            mostrarMensajeExito("Tarea eliminada exitosamente", "Operacion exitosa");
                        }
                    }
                } else {
                    mostrarError("No se encontro una tarea con el ID: " + id, "Tarea no encontrada");
                }
            } catch (NumberFormatException e) {
                mostrarError("ID invalido. Debe ser un numero.", "Error de formato");
            }
        }
    }
    
    private void buscarTarea() {
        String idTexto = JOptionPane.showInputDialog(this,
            "<html><body style='width: 300px; padding: 10px;'>" +
            "<b style='font-size: 14px;'>Ingrese el ID de la tarea a buscar:</b>" +
            "</body></html>",
            "Buscar Tarea",
            JOptionPane.QUESTION_MESSAGE);
        
        if (idTexto != null && !idTexto.trim().isEmpty()) {
            try {
                int id = Integer.parseInt(idTexto.trim());
                Tarea tarea = listaTareas.buscarTareaPorId(id);
                
                if (tarea != null) {
                    String prioridadColor = tarea.getPrioridad() == Tarea.Prioridad.ALTA ? "#ff4444" :
                                           tarea.getPrioridad() == Tarea.Prioridad.MEDIA ? "#ff8800" : "#00C851";
                    
                    JOptionPane.showMessageDialog(this,
                        String.format(
                            "<html><body style='width: 400px; padding: 20px; font-family: Segoe UI;'>" +
                            "<div style='background: linear-gradient(135deg, #2c3e50, #3498db); " +
                            "padding: 10px; border-radius: 5px; margin-bottom: 15px;'>" +
                            "<h2 style='color: white; margin: 0; text-align: center;'>TAREA ENCONTRADA</h2>" +
                            "</div>" +
                            "<table style='width: 100%%; border-collapse: collapse;'>" +
                            "<tr><td style='padding: 8px; background: #f5f5f5;'><b>ID:</b></td>" +
                            "<td style='padding: 8px;'>%d</td></tr>" +
                            "<tr><td style='padding: 8px; background: #f5f5f5;'><b>Prioridad:</b></td>" +
                            "<td style='padding: 8px; color: %s;'><b>%s</b></td></tr>" +
                            "<tr><td style='padding: 8px; background: #f5f5f5;'><b>Descripcion:</b></td>" +
                            "<td style='padding: 8px;'>%s</td></tr>" +
                            "</table></body></html>",
                            tarea.getId(), prioridadColor, tarea.getPrioridad().getValor(), tarea.getDescripcion()
                        ),
                        "Resultado de Busqueda",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                } else {
                    mostrarError("No se encontro una tarea con el ID: " + id, "Tarea no encontrada");
                }
            } catch (NumberFormatException e) {
                mostrarError("ID invalido. Debe ser un numero.", "Error de formato");
            }
        }
    }
    
    private void mostrarTareasAltas() {
        List<Tarea> tareasAltas = listaTareas.obtenerTareasPrioridadAlta();
        
        if (tareasAltas.isEmpty()) {
            mostrarMensajeInfo("No hay tareas de prioridad alta registradas", "Informacion");
            return;
        }
        
        // Limpiar tabla y mostrar solo tareas altas
        modeloTabla.setRowCount(0);
        for (Tarea tarea : tareasAltas) {
            modeloTabla.addRow(new Object[]{
                tarea.getId(),
                tarea.getDescripcion(),
                tarea.getPrioridad().getValor()
            });
        }
        
        mostrarMensajeInfo(
            String.format("Se encontraron %d tarea(s) de prioridad alta", tareasAltas.size()),
            "Filtro aplicado"
        );
    }
    
    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        List<Tarea> tareas = listaTareas.obtenerTodasLasTareas();
        
        for (Tarea tarea : tareas) {
            modeloTabla.addRow(new Object[]{
                tarea.getId(),
                tarea.getDescripcion(),
                tarea.getPrioridad().getValor()
            });
        }
    }
    
    private void actualizarEstadisticas() {
        List<Tarea> todas = listaTareas.obtenerTodasLasTareas();
        List<Tarea> altas = listaTareas.obtenerTareasPrioridadAlta();
        
        int total = todas.size();
        int altasCount = altas.size();
        int mediasCount = 0;
        int bajasCount = 0;
        
        for (Tarea t : todas) {
            if (t.getPrioridad() == Tarea.Prioridad.MEDIA) mediasCount++;
            if (t.getPrioridad() == Tarea.Prioridad.BAJA) bajasCount++;
        }
        
        lblTotalTareas.setText(String.valueOf(total));
        lblTareasAltas.setText(String.valueOf(altasCount));
        lblTareasMedias.setText(String.valueOf(mediasCount));
        lblTareasBajas.setText(String.valueOf(bajasCount));
    }
    
    private void limpiarCampos() {
        txtId.setText("");
        txtDescripcion.setText("");
        cmbPrioridad.setSelectedIndex(0);
        txtId.requestFocus();
    }
    
    private void salir() {
        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            "<html><body style='width: 300px; padding: 15px; text-align: center;'>" +
            "<h3 style='color: #ff4444; margin-top: 0;'>¿Salir de la aplicacion?</h3>" +
            "<p>¿Esta seguro de que desea cerrar el programa?</p>" +
            "</body></html>",
            "Confirmar Salida",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }
    
    private void mostrarError(String mensaje, String titulo) {
        JOptionPane.showMessageDialog(this,
            "<html><body style='width: 300px; padding: 15px;'>" +
            "<p style='color: #ff4444; font-size: 14px;'>" + mensaje + "</p>" +
            "</body></html>",
            titulo,
            JOptionPane.ERROR_MESSAGE);
    }
    
    private void mostrarMensajeExito(String mensaje, String titulo) {
        JOptionPane.showMessageDialog(this,
            "<html><body style='width: 300px; padding: 15px;'>" +
            "<p style='color: #00C851; font-size: 14px;'>" + mensaje + "</p>" +
            "</body></html>",
            titulo,
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void mostrarMensajeInfo(String mensaje, String titulo) {
        JOptionPane.showMessageDialog(this,
            "<html><body style='width: 300px; padding: 15px;'>" +
            "<p style='color: #33b5e5; font-size: 14px;'>" + mensaje + "</p>" +
            "</body></html>",
            titulo,
            JOptionPane.INFORMATION_MESSAGE);
    }
}