package vista;

import modelo.arriendos.ArriendoCuota;
import modelo.arriendos.CuotaArriendo;
import modelo.clientes.Cliente;
import controlador.sistema.SistemaCarRent;
import modelo.vehiculos.Vehiculo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PanelArriendosCuotas extends JPanel {

  private JComboBox<Cliente> cmbClientes;
  private JComboBox<Vehiculo> cmbVehiculos;
  private JButton btnNuevoCliente;
  private JButton btnNuevoVehiculo;

  private JTextField txtFecha;
  private JTextField txtDias;
  private JTextField txtPrecioDia;
  private JTextField txtCantCuotas;
  private JTextField txtMonto;

  private JButton btnGuardarMostrar;

  private JTable tblCuotas;
  private DefaultTableModel modeloCuotas;
  private JButton btnPagarPrimera;

  private SistemaCarRent sistema;
  private List<Cliente> clientes;
  private List<Vehiculo> vehiculos;
  private List<ArriendoCuota> arriendos;

  private ArriendoCuota arriendoActual;

  public PanelArriendosCuotas(List<Cliente> clientes,
      List<Vehiculo> vehiculos,
      List<ArriendoCuota> arriendos) {
    this.sistema = null;
    this.clientes = clientes;
    this.vehiculos = vehiculos;
    this.arriendos = arriendos;
    initComponents();
    initEventos();
  }

  public PanelArriendosCuotas(SistemaCarRent sistema) {
    this.sistema = sistema;
    this.clientes = sistema.getClientes();
    this.vehiculos = sistema.getVehiculos();
    this.arriendos = sistema.getArriendos();
    initComponents();
    initEventos();
  }

  private void initComponents() {
    setLayout(new BorderLayout());

    JPanel arriba = new JPanel(new GridLayout(1, 2, 20, 0));

    // Panel izquierdo: Cliente
    JPanel pnlCliente = new JPanel(new BorderLayout(5, 5));
    JLabel lblCliente = new JLabel("Cliente", SwingConstants.CENTER);
    lblCliente.setFont(lblCliente.getFont().deriveFont(Font.BOLD, 14f));
    cmbClientes = new JComboBox<>(clientes.toArray(new Cliente[0]));
    btnNuevoCliente = new JButton("Ingresar nuevo Cliente");
    btnNuevoCliente.setFont(btnNuevoCliente.getFont().deriveFont(Font.BOLD, 14f));
    pnlCliente.add(lblCliente, BorderLayout.NORTH);
    pnlCliente.add(cmbClientes, BorderLayout.CENTER);
    pnlCliente.add(btnNuevoCliente, BorderLayout.SOUTH);

    // Panel derecho: Vehículo
    JPanel pnlVehiculo = new JPanel(new BorderLayout(5, 5));
    JLabel lblVehiculo = new JLabel("Vehículo", SwingConstants.CENTER);
    lblVehiculo.setFont(lblVehiculo.getFont().deriveFont(Font.BOLD, 14f));
    cmbVehiculos = new JComboBox<>(vehiculos.toArray(new Vehiculo[0]));
    btnNuevoVehiculo = new JButton("Ingresar nuevo Vehículo");
    btnNuevoVehiculo.setFont(btnNuevoVehiculo.getFont().deriveFont(Font.BOLD, 14f));
    pnlVehiculo.add(lblVehiculo, BorderLayout.NORTH);
    pnlVehiculo.add(cmbVehiculos, BorderLayout.CENTER);
    pnlVehiculo.add(btnNuevoVehiculo, BorderLayout.SOUTH);

    arriba.add(pnlCliente);
    arriba.add(pnlVehiculo);

    add(arriba, BorderLayout.NORTH);

    // Panel central con tres columnas
    JPanel centro = new JPanel(new GridLayout(1, 3, 20, 0));

    // Primera columna con datos del arriendo
    JPanel col1 = new JPanel(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(5, 5, 5, 5);
    gbc.anchor = GridBagConstraints.WEST;
    gbc.fill = GridBagConstraints.HORIZONTAL;

    txtFecha = new JTextField(15);
    txtDias = new JTextField(15);
    txtPrecioDia = new JTextField(15);
    txtMonto = new JTextField(15);
    txtMonto.setEditable(false);

    int y = 0;
    gbc.gridx = 0;
    gbc.gridy = y;
    col1.add(new JLabel("Fecha Arriendo (dd/mm/yyyy):"), gbc);
    y++;
    gbc.gridy = y;
    col1.add(txtFecha, gbc);
    y++;

    gbc.gridy = y;
    col1.add(new JLabel("Días:"), gbc);
    y++;
    gbc.gridy = y;
    col1.add(txtDias, gbc);
    y++;

    gbc.gridy = y;
    col1.add(new JLabel("Precio por día:"), gbc);
    y++;
    gbc.gridy = y;
    col1.add(txtPrecioDia, gbc);
    y++;

    gbc.gridy = y;
    col1.add(new JLabel("MONTO A PAGAR:"), gbc);
    y++;
    gbc.gridy = y;
    col1.add(txtMonto, gbc);

    // Segunda columna cantidad de cuotas y botón
    JPanel col2 = new JPanel(new GridBagLayout());
    GridBagConstraints gbc2 = new GridBagConstraints();
    gbc2.insets = new Insets(5, 5, 5, 5);
    gbc2.anchor = GridBagConstraints.WEST;
    gbc2.fill = GridBagConstraints.HORIZONTAL;

    txtCantCuotas = new JTextField(15);
    btnGuardarMostrar = new JButton("Guardar arriendo y mostrar cuotas >>");

    gbc2.gridx = 0;
    gbc2.gridy = 0;
    col2.add(new JLabel("Cantidad de cuotas:"), gbc2);
    gbc2.gridy = 1;
    col2.add(txtCantCuotas, gbc2);
    gbc2.gridy = 2;
    gbc2.insets = new Insets(20, 5, 5, 5);
    col2.add(btnGuardarMostrar, gbc2);

    // Tercera columna con tabla de cuotas
    modeloCuotas = new DefaultTableModel(
        new Object[] { "Número", "Valor", "¿Pagada?" }, 0) {
      @Override
      public Class<?> getColumnClass(int col) {
        return col == 2 ? Boolean.class : Integer.class;
      }

      @Override
      public boolean isCellEditable(int r, int c) {
        return false;
      }
    };
    tblCuotas = new JTable(modeloCuotas);
    JPanel col3 = new JPanel(new BorderLayout());
    JLabel lblCuotas = new JLabel("CUOTAS A PAGAR", SwingConstants.CENTER);
    lblCuotas.setFont(lblCuotas.getFont().deriveFont(Font.BOLD, 14f));
    col3.add(lblCuotas, BorderLayout.NORTH);
    col3.add(new JScrollPane(tblCuotas), BorderLayout.CENTER);

    btnPagarPrimera = new JButton("Pagar Primera Cuota");
    btnPagarPrimera.setFont(btnPagarPrimera.getFont().deriveFont(Font.BOLD, 14f));
    JPanel abajoCol3 = new JPanel();
    abajoCol3.add(btnPagarPrimera);
    col3.add(abajoCol3, BorderLayout.SOUTH);

    centro.add(col1);
    centro.add(col2);
    centro.add(col3);

    add(centro, BorderLayout.CENTER);
  }

  private void initEventos() {
    btnGuardarMostrar.addActionListener(e -> guardarArriendoYMostrarCuotas());
    btnPagarPrimera.addActionListener(e -> pagarPrimeraCuota());
    btnNuevoCliente.addActionListener(e -> mostrarPanelCrearCliente());
    btnNuevoVehiculo.addActionListener(e -> mostrarPanelCrearVehiculo());

    // Para calcular monto cuando cambian días o precio
    txtDias.addKeyListener(new java.awt.event.KeyAdapter() {
      public void keyReleased(java.awt.event.KeyEvent evt) {
        calcularMonto();
      }
    });

    txtPrecioDia.addKeyListener(new java.awt.event.KeyAdapter() {
      public void keyReleased(java.awt.event.KeyEvent evt) {
        calcularMonto();
      }
    });
  }

  private void calcularMonto() {
    try {
      String diasStr = txtDias.getText().trim();
      String precioStr = txtPrecioDia.getText().trim();

      if (!diasStr.isEmpty() && !precioStr.isEmpty()) {
        int dias = Integer.parseInt(diasStr);
        int precioDia = Integer.parseInt(precioStr);
        int monto = dias * precioDia;
        txtMonto.setText(String.valueOf(monto));
      } else {
        txtMonto.setText("");
      }
    } catch (NumberFormatException e) {
      txtMonto.setText("");
    }
  }

  private void mostrarPanelCrearCliente() {
    VentanaPrincipal ventana = (VentanaPrincipal) SwingUtilities.getWindowAncestor(this);
    if (ventana != null) {
      ventana.mostrarPanelExterno("CREAR_CLIENTE");
    }
  }

  private void mostrarPanelCrearVehiculo() {
    VentanaPrincipal ventana = (VentanaPrincipal) SwingUtilities.getWindowAncestor(this);
    if (ventana != null) {
      ventana.mostrarPanelExterno("CREAR_VEHICULO");
    }
  }

  private void guardarArriendoYMostrarCuotas() {
    Cliente cli = (Cliente) cmbClientes.getSelectedItem();
    Vehiculo veh = (Vehiculo) cmbVehiculos.getSelectedItem();
    if (cli == null || veh == null)
      return;

    try {
      String fecha = txtFecha.getText().trim();
      int dias = Integer.parseInt(txtDias.getText().trim());
      int precioDia = Integer.parseInt(txtPrecioDia.getText().trim());
      int cantCuotas = Integer.parseInt(txtCantCuotas.getText().trim());

      // Validar cantidad de cuotas (mínimo 1)
      if (cantCuotas < 1) {
        JOptionPane.showMessageDialog(this,
            "La cantidad de cuotas debe ser al menos 1.",
            "Error", JOptionPane.ERROR_MESSAGE);
        return;
      }

      // Crear arriendo temporal para validar fecha
      int numArriendo = arriendos.size() + 1;
      arriendoActual = new ArriendoCuota(numArriendo, fecha, dias,
          cantCuotas, cli, veh);

      // Validar formato de fecha
      if (!arriendoActual.validarFecha(fecha)) {
        arriendoActual.mostrarMensaje("Formato de fecha inválido. Use dd/mm/yyyy", "error");
        arriendoActual = null;
        return;
      }

      // valida cliente vigente + vehículo disponible, genera cuotas y marca vehículo
      boolean ok = arriendoActual.ingresarArriendoConCuotas(precioDia);

      if (!ok) {
        arriendoActual.mostrarMensaje("No se pudo ingresar el arriendo.", "error");
        arriendoActual = null;
        return;
      }

      // Guardar en el sistema (ArrayList + archivo)
      if (sistema != null) {
        sistema.agregarArriendoCuota(arriendoActual, precioDia);
      } else {
        arriendos.add(arriendoActual);
      }

      int total = arriendoActual.obtenerMontoApagar(precioDia);
      txtMonto.setText(String.valueOf(total));

      cargarCuotasEnTabla();

    } catch (NumberFormatException ex) {
      JOptionPane.showMessageDialog(this,
          "Días, precio y cantidad de cuotas deben ser números enteros.",
          "Error", JOptionPane.ERROR_MESSAGE);
    }
  }

  private void cargarCuotasEnTabla() {
    modeloCuotas.setRowCount(0);
    if (arriendoActual == null)
      return;

    for (CuotaArriendo c : arriendoActual.getCuotas()) {
      modeloCuotas.addRow(new Object[] {
          c.getNumCuota(),
          c.getValorCuota(),
          c.isPagada()
      });
    }
  }

  private void pagarPrimeraCuota() {
    if (arriendoActual == null)
      return;
    boolean ok = arriendoActual.pagarCuota(1);
    if (ok) {
      arriendoActual.mostrarMensaje("Primera cuota pagada.", "success");
      cargarCuotasEnTabla();
    } else {
      arriendoActual.mostrarMensaje("No se pudo pagar la primera cuota.", "error");
    }
  }
}
