package modelo.clientes;

import javax.swing.JOptionPane;

public class Cliente {
  // 1. Atributos
  private String cedula;
  private String nombre;
  private boolean vigente;

  // 2. Constructor
  public Cliente(String cedula, String nombre, boolean vigente) {
    this.cedula = cedula;
    this.nombre = nombre;
    this.vigente = vigente;
  }

  // 3. Getters
  public String getCedula() {
    return cedula;
  }

  public String getNombre() {
    return nombre;
  }

  public boolean isVigente() {
    return vigente;
  }

  // 4. Setters

  // 5. Métodos
  public boolean validarNombre(String nombre) {
    return nombre != null && !nombre.trim().isEmpty();
  }

  public boolean validarCedula(String cedula) {
    return cedula != null && cedula.matches("\\d{8,10}");
  }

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

  @Override
  public String toString() {
    return cedula + " - " + nombre + (vigente ? " (Vigente)" : " (No Vigente)");
  }

}
