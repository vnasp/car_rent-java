package modelo.arriendos;

import javax.swing.JOptionPane;

import modelo.clientes.Cliente;
import modelo.vehiculos.Vehiculo;

public class Arriendo {
  // 1. Atributos
  private int numArriendo;
  private String fecArr;
  private int diasArriendo;

  private Cliente cliente;
  private Vehiculo vehiculo;

  // 2. Constructor
  public Arriendo(int numA, String fec, int dias,
      Cliente cliente, Vehiculo vehiculo) {
    this.numArriendo = numA;
    this.fecArr = fec;
    this.diasArriendo = dias;
    this.cliente = cliente;
    this.vehiculo = vehiculo;
  }

  // 3. Getters
  public int getNumArriendo() {
    return numArriendo;
  }

  public String getFecArr() {
    return fecArr;
  }

  public int getDiasArriendo() {
    return diasArriendo;
  }

  public Vehiculo getVehiculo() {
    return vehiculo;
  }

  public Cliente getCliente() {
    return cliente;
  }

  // 4. Métodos
  public int obtenerMontoApagar(int precioDia) {
    return precioDia * diasArriendo;
  }

  public boolean evaluarArriendo() {
    // Cliente debe estar vigente
    if (!cliente.isVigente()) {
      return false;
    }

    // Vehículo debe estar disponible (D)
    if (vehiculo.getCondicion() != 'D') {
      return false;
    }

    return true;
  }

  public boolean validarFecha(String fecha) {
    if (fecha == null || fecha.trim().isEmpty()) {
      return false;
    }
    // Validar formato dd/mm/yyyy
    return fecha.matches("\\d{2}/\\d{2}/\\d{4}");
  }

  // 5. Métodos
  public void mostrarMensaje(String mensaje, String tipo) {
    int msgType = JOptionPane.INFORMATION_MESSAGE;

    if ("success".equalsIgnoreCase(tipo)) {
      msgType = JOptionPane.INFORMATION_MESSAGE;
    } else if ("error".equalsIgnoreCase(tipo)) {
      msgType = JOptionPane.ERROR_MESSAGE;
    } else if ("warning".equalsIgnoreCase(tipo)) {
      msgType = JOptionPane.WARNING_MESSAGE;
    }

    JOptionPane.showMessageDialog(null, mensaje, "Car-REnt", msgType);
  }
}
