package pos3b;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 * Interfaz Grafica de Punto de Venta (POS) estilo Tiendas 3B
 * Todos los botones cuentan con letras en negro y alto contraste garantizado en Windows/Mac/Linux.
 */
public class VentanaPOS3B extends JFrame {

    private static final Color ROJO_3B = new Color(211, 20, 28);
    private static final Color AMARILLO_3B = new Color(255, 209, 0);
    private static final Color AMARILLO_HOVER = new Color(245, 190, 0);
    private static final Color VERDE_CLARO_COBRAR = new Color(74, 222, 128);
    private static final Color VERDE_CLARO_HOVER = new Color(34, 197, 94);
    private static final Color FONDO_APP = new Color(243, 244, 246);
    private static final Color PANEL_BLANCO = Color.WHITE;
    private static final Color TEXTO_OSCURO = new Color(17, 24, 39);

    // Colores pastel/brillantes de alto contraste para texto NEGRO en botones
    private static final Color BTN_AZUL_CLARO = new Color(191, 219, 254);
    private static final Color BTN_AMBAR_CLARO = new Color(253, 230, 138);
    private static final Color BTN_ROJO_CLARO = new Color(254, 202, 202);
    private static final Color BTN_GRIS_CLARO = new Color(229, 231, 235);
    private static final Color BTN_MENTA_CLARO = new Color(167, 243, 208);

    private final List<Producto> catalogo = new ArrayList<>();
    private final List<ItemTicket> carrito = new ArrayList<>();
    private int folioActual = 1001;
    private final String nombreCajero = "Alejandro M. (Caja 01)";

    private JTextField txtBusqueda;
    private JTable tablaTicket;
    private DefaultTableModel modeloTicket;
    private JLabel lblTotalValor;
    private JLabel lblSubtotalValor;
    private JLabel lblIvaValor;
    private JLabel lblArticulosCount;
    private JLabel lblReloj;
    private JLabel lblFolio;

    public VentanaPOS3B() {
        cargarCatalogoInicial();
        inicializarComponentes();
        iniciarReloj();
        configurarAtajosTeclado();
    }

    private void cargarCatalogoInicial() {
        catalogo.add(new Producto("7501001", "Leche Entera Vaca Blanca 1L", 21.50, 50));
        catalogo.add(new Producto("7501002", "Huevo Blanco Granja 18 pzas", 46.00, 30));
        catalogo.add(new Producto("7501003", "Pan Blanco Grande 680g", 34.00, 25));
        catalogo.add(new Producto("7501004", "Arroz Super Extra 1kg", 22.00, 40));
        catalogo.add(new Producto("7501005", "Frijol Negro Queretaro 1kg", 31.50, 35));
        catalogo.add(new Producto("7501006", "Aceite Vegetal Comestible 900ml", 36.00, 28));
        catalogo.add(new Producto("7501007", "Atun en Agua Aleta Amarilla 140g", 16.50, 60));
        catalogo.add(new Producto("7501008", "Papel Higienico 4 Rollos Doble Hoja", 24.00, 45));
        catalogo.add(new Producto("7501009", "Refresco Cola 2.5L No Retornable", 27.00, 50));
        catalogo.add(new Producto("7501010", "Galletas Maria Tradicional 170g", 13.50, 70));
        catalogo.add(new Producto("7501011", "Jabon Lavanderia Azul 400g", 18.00, 40));
        catalogo.add(new Producto("7501012", "Cafe Soluble Clasico Frasco 100g", 44.50, 20));
        catalogo.add(new Producto("7501013", "Agua Purificada Garrafon 20L", 19.00, 15));
        catalogo.add(new Producto("7501014", "Pechuga de Pollo Congelada 1kg", 89.00, 18));
        catalogo.add(new Producto("7501015", "Tortillas de Maiz Paquete 1kg", 15.00, 30));
    }

    private void inicializarComponentes() {
        setTitle("Punto de Venta - Tiendas 3B (Bueno, Bonito y Barato)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1180, 720);
        setMinimumSize(new Dimension(1024, 650));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 0));
        getContentPane().setBackground(FONDO_APP);

        // 1. BARRA SUPERIOR
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(ROJO_3B);
        panelHeader.setBorder(new EmptyBorder(10, 20, 10, 20));

        JPanel panelLogo = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        panelLogo.setOpaque(false);

        JLabel lblBadge3B = new JLabel(" 3B ");
        lblBadge3B.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblBadge3B.setForeground(ROJO_3B);
        lblBadge3B.setBackground(AMARILLO_3B);
        lblBadge3B.setOpaque(true);
        lblBadge3B.setBorder(new LineBorder(Color.WHITE, 2));

        JLabel lblTituloApp = new JLabel("TIENDAS 3B  |  TERMINAL PUNTO DE VENTA");
        lblTituloApp.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTituloApp.setForeground(Color.WHITE);

        panelLogo.add(lblBadge3B);
        panelLogo.add(lblTituloApp);

        JPanel panelInfoSesion = new JPanel(new GridLayout(2, 1));
        panelInfoSesion.setOpaque(false);

        lblFolio = new JLabel("Ticket: #" + String.format("%06d", folioActual) + "  |  Cajero: " + nombreCajero, SwingConstants.RIGHT);
        lblFolio.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblFolio.setForeground(AMARILLO_3B);

        lblReloj = new JLabel("Cargando hora...", SwingConstants.RIGHT);
        lblReloj.setFont(new Font("Monospaced", Font.PLAIN, 13));
        lblReloj.setForeground(Color.WHITE);

        panelInfoSesion.add(lblFolio);
        panelInfoSesion.add(lblReloj);

        panelHeader.add(panelLogo, BorderLayout.WEST);
        panelHeader.add(panelInfoSesion, BorderLayout.EAST);
        add(panelHeader, BorderLayout.NORTH);

        // 2. ZONA CENTRAL
        JPanel panelCentral = new JPanel(new BorderLayout(15, 15));
        panelCentral.setBackground(FONDO_APP);
        panelCentral.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel panelIzquierdo = new JPanel(new BorderLayout(0, 12));
        panelIzquierdo.setOpaque(false);

        JPanel panelBuscador = new JPanel(new BorderLayout(8, 0));
        panelBuscador.setBackground(PANEL_BLANCO);
        panelBuscador.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(209, 213, 219), 1),
                new EmptyBorder(10, 12, 10, 12)
        ));

        JLabel lblInstruccion = new JLabel("Codigo / Producto: ");
        lblInstruccion.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblInstruccion.setForeground(TEXTO_OSCURO);

        txtBusqueda = new JTextField();
        txtBusqueda.setFont(new Font("SansSerif", Font.PLAIN, 16));
        txtBusqueda.setToolTipText("Escriba el codigo de barras o nombre y presione ENTER");
        txtBusqueda.addActionListener(e -> procesarEntradaRapida());

        // Boton Buscar con Lupa NEGRA y letras NEGRAS sobre fondo Amarillo 3B
        JButton btnLupa = new JButton(" Buscar [F2]");
        btnLupa.setIcon(crearIconoLupa(18, Color.BLACK));
        estilizarBotonTextoNegro(btnLupa, AMARILLO_3B, new Font("SansSerif", Font.BOLD, 14));
        btnLupa.setPreferredSize(new Dimension(150, 38));
        btnLupa.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) { btnLupa.setBackground(AMARILLO_HOVER); }
            @Override
            public void mouseExited(MouseEvent e) { btnLupa.setBackground(AMARILLO_3B); }
        });
        btnLupa.addActionListener(e -> abrirDialogoLupa());

        panelBuscador.add(lblInstruccion, BorderLayout.WEST);
        panelBuscador.add(txtBusqueda, BorderLayout.CENTER);
        panelBuscador.add(btnLupa, BorderLayout.EAST);

        String[] columnas = {"Codigo", "Descripcion del Producto", "Cant.", "Precio Unit.", "Importe"};
        modeloTicket = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaTicket = new JTable(modeloTicket);
        tablaTicket.setRowHeight(34);
        tablaTicket.setFont(new Font("SansSerif", Font.PLAIN, 15));
        tablaTicket.setSelectionBackground(new Color(254, 226, 226));
        tablaTicket.setSelectionForeground(TEXTO_OSCURO);
        tablaTicket.setGridColor(new Color(229, 231, 235));

        JTableHeader headerTabla = tablaTicket.getTableHeader();
        headerTabla.setFont(new Font("SansSerif", Font.BOLD, 14));
        headerTabla.setBackground(new Color(31, 41, 55));
        headerTabla.setForeground(Color.WHITE);
        headerTabla.setPreferredSize(new Dimension(0, 36));

        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        tablaTicket.getColumnModel().getColumn(0).setPreferredWidth(95);
        tablaTicket.getColumnModel().getColumn(1).setPreferredWidth(320);
        tablaTicket.getColumnModel().getColumn(2).setPreferredWidth(65);
        tablaTicket.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
        tablaTicket.getColumnModel().getColumn(3).setPreferredWidth(105);
        tablaTicket.getColumnModel().getColumn(3).setCellRenderer(rightRenderer);
        tablaTicket.getColumnModel().getColumn(4).setPreferredWidth(115);
        tablaTicket.getColumnModel().getColumn(4).setCellRenderer(rightRenderer);

        JScrollPane scrollTabla = new JScrollPane(tablaTicket);
        scrollTabla.setBorder(new LineBorder(new Color(209, 213, 219), 1));
        scrollTabla.getViewport().setBackground(Color.WHITE);

        panelIzquierdo.add(panelBuscador, BorderLayout.NORTH);
        panelIzquierdo.add(scrollTabla, BorderLayout.CENTER);

        // 3. PANEL DERECHO
        JPanel panelDerecho = new JPanel(new BorderLayout(0, 12));
        panelDerecho.setPreferredSize(new Dimension(360, 0));
        panelDerecho.setOpaque(false);

        JPanel panelControles = new JPanel(new GridLayout(3, 2, 8, 8));
        panelControles.setBackground(PANEL_BLANCO);
        panelControles.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(209, 213, 219), 1),
                new EmptyBorder(12, 12, 12, 12)
        ));

        JButton btnSumar = crearBotonAccion("+1 Cantidad [+]", BTN_AZUL_CLARO);
        btnSumar.addActionListener(e -> modificarCantidadSeleccionada(1));

        JButton btnRestar = crearBotonAccion("-1 Cantidad [-]", BTN_AMBAR_CLARO);
        btnRestar.addActionListener(e -> modificarCantidadSeleccionada(-1));

        JButton btnEliminar = crearBotonAccion("Quitar Linea [SUPR]", BTN_ROJO_CLARO);
        btnEliminar.addActionListener(e -> eliminarLineaSeleccionada());

        JButton btnCancelarVenta = crearBotonAccion("Cancelar Todo [ESC]", BTN_GRIS_CLARO);
        btnCancelarVenta.addActionListener(e -> cancelarVentaCompleta());

        JButton btnCatalogo = crearBotonAccion("Ver Catalogo (Lupa)", AMARILLO_3B);
        btnCatalogo.addActionListener(e -> abrirDialogoLupa());

        JButton btnDemoRapida = crearBotonAccion("Cargar Ejemplo", BTN_MENTA_CLARO);
        btnDemoRapida.addActionListener(e -> cargarProductosDemo());

        panelControles.add(btnSumar);
        panelControles.add(btnRestar);
        panelControles.add(btnEliminar);
        panelControles.add(btnCancelarVenta);
        panelControles.add(btnCatalogo);
        panelControles.add(btnDemoRapida);

        JPanel panelResumenPago = new JPanel(new BorderLayout(0, 12));
        panelResumenPago.setBackground(PANEL_BLANCO);
        panelResumenPago.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(209, 213, 219), 1),
                new EmptyBorder(15, 15, 15, 15)
        ));

        JPanel panelDesglose = new JPanel(new GridLayout(3, 2, 5, 8));
        panelDesglose.setOpaque(false);

        lblArticulosCount = new JLabel("0 articulos");
        lblArticulosCount.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblArticulosCount.setForeground(new Color(107, 114, 128));

        lblSubtotalValor = new JLabel("$0.00", SwingConstants.RIGHT);
        lblSubtotalValor.setFont(new Font("SansSerif", Font.PLAIN, 15));

        lblIvaValor = new JLabel("$0.00", SwingConstants.RIGHT);
        lblIvaValor.setFont(new Font("SansSerif", Font.PLAIN, 15));

        panelDesglose.add(new JLabel("Articulos en banda:"));
        panelDesglose.add(lblArticulosCount);
        panelDesglose.add(new JLabel("Subtotal (sin IVA):"));
        panelDesglose.add(lblSubtotalValor);
        panelDesglose.add(new JLabel("IVA (16% incluido):"));
        panelDesglose.add(lblIvaValor);

        JPanel cajaTotal = new JPanel(new BorderLayout());
        cajaTotal.setBackground(new Color(17, 24, 39));
        cajaTotal.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel lblTextoTotal = new JLabel("TOTAL A PAGAR");
        lblTextoTotal.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTextoTotal.setForeground(AMARILLO_3B);

        lblTotalValor = new JLabel("$0.00", SwingConstants.RIGHT);
        lblTotalValor.setFont(new Font("SansSerif", Font.BOLD, 38));
        lblTotalValor.setForeground(Color.WHITE);

        cajaTotal.add(lblTextoTotal, BorderLayout.NORTH);
        cajaTotal.add(lblTotalValor, BorderLayout.CENTER);

        // Boton COBRAR con letras NEGRAS sobre verde brillante
        JButton btnCobrar = new JButton("COBRAR Y GENERAR TICKET [F12]");
        estilizarBotonTextoNegro(btnCobrar, VERDE_CLARO_COBRAR, new Font("SansSerif", Font.BOLD, 16));
        btnCobrar.setPreferredSize(new Dimension(0, 62));
        btnCobrar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) { btnCobrar.setBackground(VERDE_CLARO_HOVER); }
            @Override
            public void mouseExited(MouseEvent e) { btnCobrar.setBackground(VERDE_CLARO_COBRAR); }
        });
        btnCobrar.addActionListener(e -> abrirDialogoCobro());

        panelResumenPago.add(panelDesglose, BorderLayout.NORTH);
        panelResumenPago.add(cajaTotal, BorderLayout.CENTER);
        panelResumenPago.add(btnCobrar, BorderLayout.SOUTH);

        panelDerecho.add(panelControles, BorderLayout.NORTH);
        panelDerecho.add(panelResumenPago, BorderLayout.CENTER);

        panelCentral.add(panelIzquierdo, BorderLayout.CENTER);
        panelCentral.add(panelDerecho, BorderLayout.EAST);

        add(panelCentral, BorderLayout.CENTER);

        SwingUtilities.invokeLater(() -> txtBusqueda.requestFocusInWindow());
    }

    private void procesarEntradaRapida() {
        String texto = txtBusqueda.getText().trim();
        if (texto.isEmpty()) return;

        for (Producto p : catalogo) {
            if (p.getCodigo().equalsIgnoreCase(texto)) {
                agregarProductoAlCarrito(p, 1);
                txtBusqueda.setText("");
                return;
            }
        }

        abrirDialogoLupaConFiltro(texto);
        txtBusqueda.setText("");
    }

    private void abrirDialogoLupa() {
        abrirDialogoLupaConFiltro("");
    }

    private void abrirDialogoLupaConFiltro(String filtroInicial) {
        JDialog dialogo = new JDialog(this, "Buscador de Productos (Lupa) - Tiendas 3B", true);
        dialogo.setSize(680, 460);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(new BorderLayout(10, 10));

        JPanel panelTop = new JPanel(new BorderLayout(8, 8));
        panelTop.setBackground(ROJO_3B);
        panelTop.setBorder(new EmptyBorder(12, 12, 12, 12));

        JLabel lblIcono = new JLabel(" Buscar producto por nombre o codigo:");
        lblIcono.setIcon(crearIconoLupa(18, AMARILLO_3B));
        lblIcono.setForeground(Color.WHITE);
        lblIcono.setFont(new Font("SansSerif", Font.BOLD, 14));

        JTextField txtFiltro = new JTextField(filtroInicial);
        txtFiltro.setFont(new Font("SansSerif", Font.PLAIN, 16));

        panelTop.add(lblIcono, BorderLayout.NORTH);
        panelTop.add(txtFiltro, BorderLayout.CENTER);

        String[] cols = {"Codigo", "Producto", "Precio", "Stock"};
        DefaultTableModel modBusq = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };

        JTable tablaBusq = new JTable(modBusq);
        tablaBusq.setRowHeight(30);
        tablaBusq.setFont(new Font("SansSerif", Font.PLAIN, 14));

        Runnable actualizarTablaBusqueda = () -> {
            modBusq.setRowCount(0);
            String q = txtFiltro.getText().trim().toLowerCase();
            for (Producto p : catalogo) {
                if (q.isEmpty() || p.getNombre().toLowerCase().contains(q) || p.getCodigo().toLowerCase().contains(q)) {
                    modBusq.addRow(new Object[]{
                        p.getCodigo(),
                        p.getNombre(),
                        String.format("$%.2f", p.getPrecio()),
                        p.getStock() + " pzas"
                    });
                }
            }
            if (modBusq.getRowCount() > 0) {
                tablaBusq.setRowSelectionInterval(0, 0);
            }
        };

        actualizarTablaBusqueda.run();

        txtFiltro.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_DOWN && tablaBusq.getRowCount() > 0) {
                    tablaBusq.requestFocus();
                } else if (e.getKeyCode() == KeyEvent.VK_ENTER && tablaBusq.getRowCount() > 0) {
                    int row = tablaBusq.getSelectedRow();
                    String cod = modBusq.getValueAt(row, 0).toString();
                    seleccionarPorCodigo(cod);
                    dialogo.dispose();
                } else {
                    actualizarTablaBusqueda.run();
                }
            }
        });

        tablaBusq.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && tablaBusq.getSelectedRow() != -1) {
                    String cod = modBusq.getValueAt(tablaBusq.getSelectedRow(), 0).toString();
                    seleccionarPorCodigo(cod);
                    dialogo.dispose();
                }
            }
        });

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        JButton btnAgregar = new JButton("Agregar al Ticket [ENTER]");
        estilizarBotonTextoNegro(btnAgregar, VERDE_CLARO_COBRAR, new Font("SansSerif", Font.BOLD, 13));
        btnAgregar.setPreferredSize(new Dimension(210, 36));
        btnAgregar.addActionListener(e -> {
            int row = tablaBusq.getSelectedRow();
            if (row != -1) {
                String cod = modBusq.getValueAt(row, 0).toString();
                seleccionarPorCodigo(cod);
                dialogo.dispose();
            }
        });

        JButton btnCerrar = new JButton("Cerrar [ESC]");
        estilizarBotonTextoNegro(btnCerrar, BTN_GRIS_CLARO, new Font("SansSerif", Font.BOLD, 13));
        btnCerrar.setPreferredSize(new Dimension(120, 36));
        btnCerrar.addActionListener(e -> dialogo.dispose());

        panelBotones.add(btnCerrar);
        panelBotones.add(btnAgregar);

        dialogo.add(panelTop, BorderLayout.NORTH);
        dialogo.add(new JScrollPane(tablaBusq), BorderLayout.CENTER);
        dialogo.add(panelBotones, BorderLayout.SOUTH);

        dialogo.setVisible(true);
        txtBusqueda.requestFocusInWindow();
    }

    private void seleccionarPorCodigo(String codigo) {
        for (Producto p : catalogo) {
            if (p.getCodigo().equals(codigo)) {
                agregarProductoAlCarrito(p, 1);
                break;
            }
        }
    }

    private void agregarProductoAlCarrito(Producto producto, int cantidad) {
        for (ItemTicket item : carrito) {
            if (item.getProducto().getCodigo().equals(producto.getCodigo())) {
                item.setCantidad(item.getCantidad() + cantidad);
                refrescarTablaTicket();
                return;
            }
        }
        carrito.add(new ItemTicket(producto, cantidad));
        refrescarTablaTicket();
    }

    private void refrescarTablaTicket() {
        modeloTicket.setRowCount(0);
        double total = 0;
        int totalPiezas = 0;

        for (ItemTicket item : carrito) {
            double sub = item.getSubtotal();
            total += sub;
            totalPiezas += item.getCantidad();
            modeloTicket.addRow(new Object[]{
                item.getProducto().getCodigo(),
                item.getProducto().getNombre(),
                item.getCantidad(),
                String.format("$%.2f", item.getProducto().getPrecio()),
                String.format("$%.2f", sub)
            });
        }

        double subtotalSinIva = total / 1.16;
        double iva = total - subtotalSinIva;

        lblArticulosCount.setText(totalPiezas + (totalPiezas == 1 ? " articulo" : " articulos"));
        lblSubtotalValor.setText(String.format("$%.2f", subtotalSinIva));
        lblIvaValor.setText(String.format("$%.2f", iva));
        lblTotalValor.setText(String.format("$%.2f", total));
    }

    private void modificarCantidadSeleccionada(int delta) {
        int fila = tablaTicket.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un producto de la lista primero.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        ItemTicket item = carrito.get(fila);
        int nuevaCant = item.getCantidad() + delta;
        if (nuevaCant <= 0) {
            carrito.remove(fila);
        } else {
            item.setCantidad(nuevaCant);
        }
        refrescarTablaTicket();
        if (fila < tablaTicket.getRowCount()) {
            tablaTicket.setRowSelectionInterval(fila, fila);
        }
        txtBusqueda.requestFocusInWindow();
    }

    private void eliminarLineaSeleccionada() {
        int fila = tablaTicket.getSelectedRow();
        if (fila != -1) {
            carrito.remove(fila);
            refrescarTablaTicket();
        }
        txtBusqueda.requestFocusInWindow();
    }

    private void cancelarVentaCompleta() {
        if (carrito.isEmpty()) return;
        int resp = JOptionPane.showConfirmDialog(this,
                "Seguro que deseas cancelar toda la venta actual?",
                "Cancelar Ticket", JOptionPane.YES_NO_OPTION);
        if (resp == JOptionPane.YES_OPTION) {
            carrito.clear();
            refrescarTablaTicket();
        }
        txtBusqueda.requestFocusInWindow();
    }

    private void cargarProductosDemo() {
        agregarProductoAlCarrito(catalogo.get(0), 2);
        agregarProductoAlCarrito(catalogo.get(1), 1);
        agregarProductoAlCarrito(catalogo.get(2), 1);
        agregarProductoAlCarrito(catalogo.get(8), 1);
        txtBusqueda.requestFocusInWindow();
    }

    private void abrirDialogoCobro() {
        if (carrito.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Agrega al menos un producto antes de cobrar.", "Ticket Vacio", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double total = calcularTotal();

        JDialog dialogCobro = new JDialog(this, "Cobrar Venta - Ticket #" + String.format("%06d", folioActual), true);
        dialogCobro.setSize(480, 430);
        dialogCobro.setLocationRelativeTo(this);
        dialogCobro.setLayout(new BorderLayout(10, 10));

        JPanel panelContenido = new JPanel(new GridLayout(5, 2, 10, 12));
        panelContenido.setBorder(new EmptyBorder(20, 20, 10, 20));

        JLabel lblTotalCobro = new JLabel(String.format("$%.2f", total));
        lblTotalCobro.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTotalCobro.setForeground(ROJO_3B);

        String[] metodos = {"Efectivo", "Tarjeta Debito / Credito", "Vales de Despensa"};
        JComboBox<String> cmbMetodo = new JComboBox<>(metodos);
        cmbMetodo.setFont(new Font("SansSerif", Font.PLAIN, 15));

        JTextField txtPagoCon = new JTextField(String.format("%.2f", total));
        txtPagoCon.setFont(new Font("SansSerif", Font.BOLD, 18));

        JLabel lblCambio = new JLabel("$0.00");
        lblCambio.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblCambio.setForeground(new Color(21, 128, 61));

        JPanel panelBilletes = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        int[] billetes = {50, 100, 200, 500};
        for (int b : billetes) {
            JButton btnB = new JButton("$" + b);
            estilizarBotonTextoNegro(btnB, AMARILLO_3B, new Font("SansSerif", Font.BOLD, 12));
            btnB.setPreferredSize(new Dimension(54, 30));
            btnB.addActionListener(e -> {
                txtPagoCon.setText(String.valueOf(b));
                actualizarCambio(total, txtPagoCon, lblCambio);
            });
            panelBilletes.add(btnB);
        }

        txtPagoCon.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                actualizarCambio(total, txtPagoCon, lblCambio);
            }
        });

        panelContenido.add(new JLabel("Total a Pagar:"));
        panelContenido.add(lblTotalCobro);
        panelContenido.add(new JLabel("Metodo de Pago:"));
        panelContenido.add(cmbMetodo);
        panelContenido.add(new JLabel("Billetes Rapidos:"));
        panelContenido.add(panelBilletes);
        panelContenido.add(new JLabel("Efectivo / Monto Recibido:"));
        panelContenido.add(txtPagoCon);
        panelContenido.add(new JLabel("Cambio a Devolver:"));
        panelContenido.add(lblCambio);

        JButton btnConfirmarCobro = new JButton("FINALIZAR COBRO Y VER COMPROBANTE");
        estilizarBotonTextoNegro(btnConfirmarCobro, VERDE_CLARO_COBRAR, new Font("SansSerif", Font.BOLD, 14));
        btnConfirmarCobro.setPreferredSize(new Dimension(0, 48));

        btnConfirmarCobro.addActionListener(e -> {
            try {
                double recibido = Double.parseDouble(txtPagoCon.getText().trim());
                if (recibido < total) {
                    JOptionPane.showMessageDialog(dialogCobro, "El monto recibido es menor al total a pagar.", "Monto Insuficiente", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double cambio = recibido - total;
                String metodo = cmbMetodo.getSelectedItem().toString();
                dialogCobro.dispose();
                mostrarComprobanteYDescargarPDF(total, recibido, cambio, metodo);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialogCobro, "Ingresa una cantidad numerica valida.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel panelSur = new JPanel(new BorderLayout());
        panelSur.setBorder(new EmptyBorder(0, 20, 20, 20));
        panelSur.add(btnConfirmarCobro, BorderLayout.CENTER);

        dialogCobro.add(panelContenido, BorderLayout.CENTER);
        dialogCobro.add(panelSur, BorderLayout.SOUTH);
        dialogCobro.setVisible(true);
    }

    private void actualizarCambio(double total, JTextField txtPago, JLabel lblCambio) {
        try {
            double recibido = Double.parseDouble(txtPago.getText().trim());
            double cambio = recibido - total;
            if (cambio >= 0) {
                lblCambio.setText(String.format("$%.2f", cambio));
                lblCambio.setForeground(new Color(21, 128, 61));
            } else {
                lblCambio.setText("Falta $" + String.format("%.2f", Math.abs(cambio)));
                lblCambio.setForeground(ROJO_3B);
            }
        } catch (NumberFormatException e) {
            lblCambio.setText("$0.00");
        }
    }

    private void mostrarComprobanteYDescargarPDF(double total, double pagoCon, double cambio, String metodoPago) {
        double subtotal = total / 1.16;
        double iva = total - subtotal;
        int folioVenta = folioActual;

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        StringBuilder sb = new StringBuilder();
        sb.append("==========================================\n");
        sb.append("          TIENDAS 3B - SUCURSAL 042       \n");
        sb.append("      BBB - BUENO, BONITO Y BARATO        \n");
        sb.append("==========================================\n");
        sb.append("FOLIO TICKET : #").append(String.format("%06d", folioVenta)).append("\n");
        sb.append("FECHA/HORA   : ").append(sdf.format(new Date())).append("\n");
        sb.append("CAJERO       : ").append(nombreCajero).append("\n");
        sb.append("METODO PAGO  : ").append(metodoPago).append("\n");
        sb.append("------------------------------------------\n");
        for (ItemTicket item : carrito) {
            sb.append(String.format("%-3d %-23s $%8.2f\n",
                    item.getCantidad(),
                    item.getProducto().getNombre().length() > 23
                            ? item.getProducto().getNombre().substring(0, 23)
                            : item.getProducto().getNombre(),
                    item.getSubtotal()));
        }
        sb.append("------------------------------------------\n");
        sb.append(String.format("SUBTOTAL     : $%10.2f\n", subtotal));
        sb.append(String.format("IVA (16%%)    : $%10.2f\n", iva));
        sb.append(String.format("TOTAL PAGADO : $%10.2f\n", total));
        sb.append(String.format("SU PAGO      : $%10.2f\n", pagoCon));
        sb.append(String.format("CAMBIO       : $%10.2f\n", cambio));
        sb.append("==========================================\n");
        sb.append("       GRACIAS POR SU COMPRA EN 3B!       \n");

        JDialog dialogTicket = new JDialog(this, "Comprobante de Venta #" + String.format("%06d", folioVenta), true);
        dialogTicket.setSize(460, 560);
        dialogTicket.setLocationRelativeTo(this);
        dialogTicket.setLayout(new BorderLayout(10, 10));

        JTextArea areaTicket = new JTextArea(sb.toString());
        areaTicket.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaTicket.setEditable(false);
        areaTicket.setBackground(new Color(255, 253, 240));
        areaTicket.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 10, 0));
        panelBotones.setBorder(new EmptyBorder(10, 15, 15, 15));

        JButton btnDescargarPDF = new JButton("Descargar Ticket PDF");
        estilizarBotonTextoNegro(btnDescargarPDF, AMARILLO_3B, new Font("SansSerif", Font.BOLD, 13));
        btnDescargarPDF.setPreferredSize(new Dimension(0, 44));

        List<ItemTicket> itemsVendidos = new ArrayList<>(carrito);

        btnDescargarPDF.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Guardar Comprobante PDF");
            fileChooser.setSelectedFile(new File("Ticket_3B_" + String.format("%06d", folioVenta) + ".pdf"));

            int userSelection = fileChooser.showSaveDialog(dialogTicket);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File archivoDestino = fileChooser.getSelectedFile();
                String ruta = archivoDestino.getAbsolutePath();
                if (!ruta.toLowerCase().endsWith(".pdf")) {
                    ruta += ".pdf";
                }
                try {
                    GeneradorPDF.crearTicketPDF(ruta, folioVenta, nombreCajero, itemsVendidos,
                            subtotal, iva, total, pagoCon, cambio, metodoPago);
                    JOptionPane.showMessageDialog(dialogTicket,
                            "Comprobante PDF guardado exitosamente en:\n" + ruta,
                            "PDF Generado", JOptionPane.INFORMATION_MESSAGE);
                    if (Desktop.isDesktopSupported()) {
                        Desktop.getDesktop().open(new File(ruta));
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialogTicket,
                            "Error al generar el PDF: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JButton btnNuevaVenta = new JButton("Nueva Venta");
        estilizarBotonTextoNegro(btnNuevaVenta, VERDE_CLARO_COBRAR, new Font("SansSerif", Font.BOLD, 13));
        btnNuevaVenta.addActionListener(e -> dialogTicket.dispose());

        panelBotones.add(btnDescargarPDF);
        panelBotones.add(btnNuevaVenta);

        dialogTicket.add(new JScrollPane(areaTicket), BorderLayout.CENTER);
        dialogTicket.add(panelBotones, BorderLayout.SOUTH);

        for (ItemTicket item : carrito) {
            Producto p = item.getProducto();
            p.setStock(Math.max(0, p.getStock() - item.getCantidad()));
        }
        carrito.clear();
        folioActual++;
        lblFolio.setText("Ticket: #" + String.format("%06d", folioActual) + "  |  Cajero: " + nombreCajero);
        refrescarTablaTicket();

        dialogTicket.setVisible(true);
        txtBusqueda.requestFocusInWindow();
    }

    private double calcularTotal() {
        double total = 0;
        for (ItemTicket item : carrito) {
            total += item.getSubtotal();
        }
        return total;
    }

    /**
     * Metodo centralizado que fuerza letras NEGRAS y respeta el color de fondo en Windows/Mac/Linux
     */
    private void estilizarBotonTextoNegro(JButton btn, Color bg, Font fuente) {
        btn.setUI(new BasicButtonUI());
        btn.setFont(fuente);
        btn.setBackground(bg);
        btn.setForeground(Color.BLACK);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(107, 114, 128), 1),
                new EmptyBorder(6, 10, 6, 10)
        ));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private JButton crearBotonAccion(String texto, Color bg) {
        JButton btn = new JButton(texto);
        estilizarBotonTextoNegro(btn, bg, new Font("SansSerif", Font.BOLD, 12));
        return btn;
    }

    private Icon crearIconoLupa(int size, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(2.3f));
                int r = (int) (size * 0.65);
                g2.drawOval(x + 1, y + 1, r, r);
                g2.drawLine(x + r - 1, y + r - 1, x + size - 2, y + size - 2);
                g2.dispose();
            }
            @Override
            public int getIconWidth() { return size; }
            @Override
            public int getIconHeight() { return size; }
        };
    }

    private void iniciarReloj() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy  HH:mm:ss");
        Timer timer = new Timer(1000, e -> lblReloj.setText(sdf.format(new Date())));
        timer.setInitialDelay(0);
        timer.start();
    }

    private void configurarAtajosTeclado() {
        JRootPane root = getRootPane();
        root.registerKeyboardAction(e -> abrirDialogoLupa(),
                KeyStroke.getKeyStroke(KeyEvent.VK_F2, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
        root.registerKeyboardAction(e -> abrirDialogoCobro(),
                KeyStroke.getKeyStroke(KeyEvent.VK_F12, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
        root.registerKeyboardAction(e -> eliminarLineaSeleccionada(),
                KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
        root.registerKeyboardAction(e -> cancelarVentaCompleta(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            new VentanaPOS3B().setVisible(true);
        });
    }
}
