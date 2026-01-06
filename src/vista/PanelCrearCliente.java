package vista;

import modelo.clientes.Cliente;
import controlador.sistema.SistemaCarRent;

import javax.swing.*;
import java.awt.*;

public class PanelCrearCliente extends JPanel {

  private JTextField txtCedula;
  private JTextField txtNombre;
  private JCheckBox chkVigente;
  private JButton btnAgregar;

  private SistemaCarRent sistema;

  public PanelCrearCliente(SistemaCarRent sistema) {
    this.sistema = sistema;
    initComponents();
    initEventos();
  }

  private void initComponents() {
    setLayout(new BorderLayout());

    JPanel pnlContenido = new JPanel(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(5, 5, 5, 5);
    gbc.anchor = GridBagConstraints.WEST;

    JLabel lblTitulo = new JLabel("CLIENTES", SwingConstants.CENTER);
    lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 16f));

    JLabel lblCedula = new JLabel("Cédula (sin punto ni guión):");
    JLabel lblNombre = new JLabel("Nombre y Apellido:");
    JLabel lblVigente = new JLabel("¿Vigente?:");

    txtCedula = new JTextField(15);
    txtNombre = new JTextField(20);
    chkVigente = new JCheckBox("True");
    chkVigente.setSelected(true);

    btnAgregar = new JButton("Agregar");
    btnAgregar.setFont(btnAgregar.getFont().deriveFont(Font.BOLD, 14f));

    // Cédula
    gbc.gridx = 0;
    gbc.gridy = 0;
    pnlContenido.add(lblCedula, gbc);
    gbc.gridx = 1;
    pnlContenido.add(txtCedula, gbc);

    // Nombre y Apellido
    gbc.gridx = 0;
    gbc.gridy = 1;
    pnlContenido.add(lblNombre, gbc);
    gbc.gridx = 1;
    pnlContenido.add(txtNombre, gbc);

    // Vigencia
    gbc.gridx = 0;
    gbc.gridy = 2;
    pnlContenido.add(lblVigente, gbc);
    gbc.gridx = 1;
    pnlContenido.add(chkVigente, gbc);

    // Botón
    gbc.gridx = 1;
    gbc.gridy = 3;
    gbc.anchor = GridBagConstraints.CENTER;
    pnlContenido.add(btnAgregar, gbc);

    add(lblTitulo, BorderLayout.NORTH);
    add(pnlContenido, BorderLayout.CENTER);
  }

  private void initEventos() {
    btnAgregar.addActionListener(e -> {
      String ced = txtCedula.getText().trim();
      String nom = txtNombre.getText().trim();
      boolean vig = chkVigente.isSelected();

      Cliente cliente = new Cliente(ced, nom, vig);

      // Validación y mensajes
      if (!cliente.validarCedula(ced) || !cliente.validarNombre(nom)) {
        cliente.mostrarMensaje("Datos de cliente inválidos", "error");
        return;
      }

      sistema.agregarCliente(cliente);
      cliente.mostrarMensaje("Cliente agregado correctamente", "success");

      // Limpiar campos
      txtCedula.setText("");
      txtNombre.setText("");
      chkVigente.setSelected(true);

      // Volver al panel de arriendos
      VentanaPrincipal ventana = (VentanaPrincipal) SwingUtilities.getWindowAncestor(this);
      if (ventana != null) {
        ventana.mostrarPanelExterno("ARRIENDOS");
      }
    });
  }
}
