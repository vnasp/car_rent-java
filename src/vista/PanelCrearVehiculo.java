package vista;

import modelo.vehiculos.Vehiculo;
import controlador.sistema.SistemaCarRent;

import javax.swing.*;
import java.awt.*;

public class PanelCrearVehiculo extends JPanel {
  private JTextField txtPatente;
  private JCheckBox txtCondicion;
  private JButton btnAgregar;

  private SistemaCarRent sistema;

  public PanelCrearVehiculo(SistemaCarRent sistema) {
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

    JLabel lblTitulo = new JLabel("VEHÍCULOS", SwingConstants.CENTER);
    lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 16f));

    JLabel lblPatente = new JLabel("Patente (formato ABCD12):");
    JLabel lblCondicion = new JLabel("Condición:");

    txtPatente = new JTextField(15);
    txtCondicion = new JCheckBox("Disponible");

    btnAgregar = new JButton("Agregar");
    btnAgregar.setFont(btnAgregar.getFont().deriveFont(Font.BOLD, 14f));

    // Patente
    gbc.gridx = 0;
    gbc.gridy = 0;
    pnlContenido.add(lblPatente, gbc);
    gbc.gridx = 1;
    pnlContenido.add(txtPatente, gbc);

    // Condición (arrendado o disponible)
    gbc.gridx = 0;
    gbc.gridy = 1;
    pnlContenido.add(lblCondicion, gbc);
    gbc.gridx = 1;
    pnlContenido.add(txtCondicion, gbc);

    // Botón
    gbc.gridx = 1;
    gbc.gridy = 2;
    gbc.anchor = GridBagConstraints.CENTER;
    pnlContenido.add(btnAgregar, gbc);

    add(lblTitulo, BorderLayout.NORTH);
    add(pnlContenido, BorderLayout.CENTER);
  }

  private void initEventos() {
    btnAgregar.addActionListener(e -> {
      String patente = txtPatente.getText().trim();
      char condicion = txtCondicion.isSelected() ? 'D' : 'A';

      Vehiculo vehiculo = new Vehiculo(patente, condicion);

      // Validación y mensajes
      if (!vehiculo.validarPatente(patente) || !vehiculo.validarCondicion(condicion)) {
        vehiculo.mostrarMensaje("Datos de vehículo inválidos", "error");
        return;
      }

      sistema.agregarVehiculo(vehiculo);
      vehiculo.mostrarMensaje("Vehículo agregado correctamente", "success");

      // Limpiar campos
      txtPatente.setText("");
      txtCondicion.setSelected(false);

      // Volver al panel de arriendos
      VentanaPrincipal ventana = (VentanaPrincipal) SwingUtilities.getWindowAncestor(this);
      if (ventana != null) {
        ventana.mostrarPanelExterno("ARRIENDOS");
      }
    });
  }
}
