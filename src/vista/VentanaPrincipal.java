package vista;

import controlador.sistema.SistemaCarRent;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

  private SistemaCarRent sistema;

  private JPanel panelCentral;
  private PanelBienvenida panelBienvenida;
  private PanelArriendosCuotas panelArriendos;
  private PanelPagarCuotas panelPagos;
  private PanelCrearCliente panelCrearCliente;
  private PanelCrearVehiculo panelCrearVehiculo;

  public VentanaPrincipal(SistemaCarRent sistema) {
    this.sistema = sistema;
    initPaneles();
    initMenu();
    mostrarPanel("BIENVENIDA");

    // Configura la ventana JPanel
    setTitle("Car Rent - Sistema de Arriendo de Autos");
    setSize(600, 400);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    pack();
    setLocationRelativeTo(null);
  }

  private void initPaneles() {
    panelCentral = new JPanel(new CardLayout());

    // Definir los paneles a mostrar
    panelBienvenida = new PanelBienvenida();
    panelArriendos = new PanelArriendosCuotas(sistema);
    panelPagos = new PanelPagarCuotas(sistema.getClientes(), sistema.getArriendos());
    panelCrearCliente = new PanelCrearCliente(sistema);
    panelCrearVehiculo = new PanelCrearVehiculo(sistema);

    // Agregar los paneles con identificadores para poder llamarlos
    panelCentral.add(panelBienvenida, "BIENVENIDA");
    panelCentral.add(panelArriendos, "ARRIENDOS");
    panelCentral.add(panelPagos, "PAGOS");
    panelCentral.add(panelCrearCliente, "CREAR_CLIENTE");
    panelCentral.add(panelCrearVehiculo, "CREAR_VEHICULO");

    add(panelCentral);
  }

  private void initMenu() {
    // Agrega el menú superior
    JMenuBar barra = new JMenuBar();

    // Crea los elementos para el menú
    JMenuItem menuInicio = new JMenuItem("Inicio");
    JMenuItem menuArrendar = new JMenuItem("Arrendar con cuotas");
    JMenuItem menuPagar = new JMenuItem("Pagar cuota");
    JMenuItem menuSalir = new JMenuItem("Salir");

    // Agrega los elementos al menú
    barra.add(menuInicio);
    barra.add(menuArrendar);
    barra.add(menuPagar);
    barra.add(menuSalir);

    // Establece la barra de menú en la ventana
    setJMenuBar(barra);

    // Agrega los listeners para cambiar de panel (POE)
    menuInicio.addActionListener(e -> mostrarPanel("BIENVENIDA"));
    menuArrendar.addActionListener(e -> mostrarPanelExterno("ARRIENDOS"));
    menuPagar.addActionListener(e -> mostrarPanelExterno("PAGOS"));
    menuSalir.addActionListener(e -> {
      int confirmacion = JOptionPane.showConfirmDialog(
          this,
          "¿Está seguro que desea salir de la aplicación?",
          "Confirmar salida",
          JOptionPane.YES_NO_OPTION,
          JOptionPane.QUESTION_MESSAGE);

      if (confirmacion == JOptionPane.YES_OPTION) {
        System.exit(0);
      }
    });
  }

  private void mostrarPanel(String nombre) {
    CardLayout cl = (CardLayout) panelCentral.getLayout();
    cl.show(panelCentral, nombre);
  }

  public void mostrarPanelExterno(String nombre) {
    // Actualizar antes de volver al panel de arriendos o pagos
    if (nombre.equals("ARRIENDOS")) {
      panelArriendos = new PanelArriendosCuotas(sistema);
      panelCentral.add(panelArriendos, "ARRIENDOS");
    } else if (nombre.equals("PAGOS")) {
      panelPagos = new PanelPagarCuotas(sistema.getClientes(), sistema.getArriendos());
      panelCentral.add(panelPagos, "PAGOS");
    }
    CardLayout cl = (CardLayout) panelCentral.getLayout();
    cl.show(panelCentral, nombre);
  }
}
