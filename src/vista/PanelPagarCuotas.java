package vista;

import modelo.clientes.Cliente;
import modelo.arriendos.ArriendoCuota;
import modelo.arriendos.CuotaArriendo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class PanelPagarCuotas extends JPanel {

  private JComboBox<Cliente> cmbClientes;
  private JList<ArriendoCuota> lstArriendos;
  private JButton btnMostrarPagos;
  private JTable tblCuotas;
  private DefaultTableModel modeloCuotas;
  private JButton btnPagar;

  private List<Cliente> clientes;
  private List<ArriendoCuota> arriendos;

  public PanelPagarCuotas(List<Cliente> clientes,
      List<ArriendoCuota> arriendos) {
    this.clientes = clientes;
    this.arriendos = arriendos;
    initComponents();
    initEventos();
  }

  private void initComponents() {
    setLayout(new BorderLayout());

    // Listado de Clientes
    cmbClientes = new JComboBox<>(clientes.toArray(new Cliente[0]));
    JPanel pnlTop = new JPanel(new BorderLayout(10, 10));
    JLabel lblCliente = new JLabel("Seleccione Cliente:", SwingConstants.CENTER);
    lblCliente.setFont(lblCliente.getFont().deriveFont(Font.BOLD, 14f));
    pnlTop.add(lblCliente, BorderLayout.WEST);
    pnlTop.add(cmbClientes, BorderLayout.CENTER);
    add(pnlTop, BorderLayout.NORTH);

    // Tres columnas en el centro
    JPanel centro = new JPanel(new GridLayout(1, 3, 20, 0));

    // Primera columna de Arriendos del cliente
    JPanel col1 = new JPanel(new BorderLayout(5, 5));
    JLabel lblArriendos = new JLabel("Seleccione arriendo:", SwingConstants.CENTER);
    lblArriendos.setFont(lblArriendos.getFont().deriveFont(Font.BOLD, 14f));
    lstArriendos = new JList<>();
    col1.add(lblArriendos, BorderLayout.NORTH);
    col1.add(new JScrollPane(lstArriendos), BorderLayout.CENTER);

    // Segunda columna con botón
    JPanel col2 = new JPanel(new GridBagLayout());
    btnMostrarPagos = new JButton("Mostrar pagos arriendo seleccionado >>");
    btnMostrarPagos.setFont(btnMostrarPagos.getFont().deriveFont(Font.BOLD, 14f));
    col2.add(btnMostrarPagos);

    // Tercera columna con tabla de pagos
    JPanel col3 = new JPanel(new BorderLayout(5, 5));
    JLabel lblPagos = new JLabel("P A G O S", SwingConstants.CENTER);
    lblPagos.setFont(lblPagos.getFont().deriveFont(Font.BOLD, 14f));
    modeloCuotas = new DefaultTableModel(
        new Object[] { "", "Número", "Valor", "¿Pagada?" }, 0) {
      @Override
      public Class<?> getColumnClass(int columnIndex) {
        if (columnIndex == 0)
          return Boolean.class;
        if (columnIndex == 3)
          return Boolean.class;
        return Integer.class;
      }

      @Override
      public boolean isCellEditable(int row, int col) {
        if (col == 0) {
          return !(Boolean) getValueAt(row, 3);
        }
        return false;
      }
    };

    tblCuotas = new JTable(modeloCuotas);

    tblCuotas.getColumnModel().getColumn(0).setMaxWidth(30);
    col3.add(lblPagos, BorderLayout.NORTH);
    col3.add(new JScrollPane(tblCuotas), BorderLayout.CENTER);

    btnPagar = new JButton("Realizar Pago");
    btnPagar.setFont(btnPagar.getFont().deriveFont(Font.BOLD, 14f));
    col3.add(btnPagar, BorderLayout.SOUTH);

    centro.add(col1);
    centro.add(col2);
    centro.add(col3);

    add(centro, BorderLayout.CENTER);
  }

  private void initEventos() {
    // Al cambiar cliente se actualiza la lista de arriendos
    cmbClientes.addActionListener(e -> cargarArriendosCliente());

    btnMostrarPagos.addActionListener(e -> cargarCuotasArriendo());

    btnPagar.addActionListener(e -> pagarCuotaSeleccionada());
  }

  private void cargarArriendosCliente() {
    Cliente seleccionado = (Cliente) cmbClientes.getSelectedItem();
    if (seleccionado == null)
      return;

    List<ArriendoCuota> delCliente = arriendos.stream()
        .filter(a -> a.getCliente().equals(seleccionado))
        .collect(Collectors.toList());

    lstArriendos.setListData(delCliente.toArray(new ArriendoCuota[0]));
  }

  private void cargarCuotasArriendo() {
    ArriendoCuota arr = lstArriendos.getSelectedValue();
    if (arr == null)
      return;

    modeloCuotas.setRowCount(0);
    for (CuotaArriendo c : arr.getCuotas()) {
      modeloCuotas.addRow(new Object[] {
          false,
          c.getNumCuota(),
          c.getValorCuota(),
          c.isPagada()
      });
    }
  }

  private void pagarCuotaSeleccionada() {
    ArriendoCuota arr = lstArriendos.getSelectedValue();
    if (arr == null) {
      JOptionPane.showMessageDialog(this, "Debe seleccionar un arriendo", "Error", JOptionPane.ERROR_MESSAGE);
      return;
    }

    // Buscar cuotas seleccionadas en la tabla
    boolean algunaSeleccionada = false;
    int cuotasPagadas = 0;

    for (int i = 0; i < modeloCuotas.getRowCount(); i++) {
      Boolean seleccionada = (Boolean) modeloCuotas.getValueAt(i, 0);
      Boolean yaPagada = (Boolean) modeloCuotas.getValueAt(i, 3);

      if (seleccionada != null && seleccionada && !yaPagada) {
        algunaSeleccionada = true;
        int numCuota = (int) modeloCuotas.getValueAt(i, 1);

        boolean ok = arr.pagarCuota(numCuota);
        if (ok) {
          cuotasPagadas++;
        }
      }
    }

    if (!algunaSeleccionada) {
      JOptionPane.showMessageDialog(this, "Debe seleccionar al menos una cuota para pagar", "Error",
          JOptionPane.ERROR_MESSAGE);
      return;
    }

    if (cuotasPagadas > 0) {
      cargarCuotasArriendo();
      arr.mostrarMensaje("Se pagaron " + cuotasPagadas + " cuota(s) correctamente", "success");
    }
  }
}
