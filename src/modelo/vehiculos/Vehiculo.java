package modelo.vehiculos;

import javax.swing.JOptionPane;

public class Vehiculo {
  // 1. Atributos
  private String patente;
  private char condicion; // D para disponible o A para arrendado

  // 2. Constructor
  public Vehiculo(String patente, char condicion) {
    this.patente = patente;
    this.condicion = condicion;
  }

  // 3. Getters
  public String getPatente() {
    return patente;
  }

  public char getCondicion() {
    return condicion;
  }

  // 4. Setters
  public void setCondicion(char condicion) {
    this.condicion = condicion;
  }

  // 5. Métodos
  public boolean validarPatente(String patente) {
    return patente != null && patente.matches("[A-Z0-9]{6,7}");
  }

  public boolean validarCondicion(char condicion) {
    if (condicion == 'D' || condicion == 'A') {
      return true;
    }
    return false;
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
    return patente + " (" + (condicion == 'D' ? "Disponible" : "Arrendado") + ")";
  }

}
