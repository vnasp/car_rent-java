package modelo.arriendos;

import java.util.ArrayList;

import modelo.clientes.Cliente;
import modelo.vehiculos.Vehiculo;

public class ArriendoCuota extends Arriendo {
  // 1. Atributos
  private int cantCuotas;
  private ArrayList<CuotaArriendo> cuotas;

  // 2. Constructor
  public ArriendoCuota(int numA, String fec, int dias,
      int cantCuotas,
      Cliente cliente, Vehiculo vehiculo) {
    super(numA, fec, dias, cliente, vehiculo);
    this.cantCuotas = cantCuotas;
    this.cuotas = new ArrayList<>();
  }

  // 3. Getters
  public ArrayList<CuotaArriendo> getCuotas() {
    return cuotas;
  }

  // 4. Setters
  public void setCuotas(ArrayList<CuotaArriendo> cuotas) {
    this.cuotas = cuotas;
  }

  // 5. Métodos
  public ArrayList<CuotaArriendo> generarCuotas(int precioDia) {
    ArrayList<CuotaArriendo> lista = new ArrayList<>();

    int total = obtenerMontoApagar(precioDia);
    int valorBase = total / cantCuotas;
    int resto = total % cantCuotas;

    for (int i = 1; i <= cantCuotas; i++) {
      int valor = valorBase;
      // La ultima cuota queda más alta si es que hay resto
      if (i == cantCuotas) {
        valor += resto;
      }
      lista.add(new CuotaArriendo(i, valor));
    }

    return lista;
  }

  public boolean ingresarArriendoConCuotas(int precioDia) {
    // Primero validar arriendo
    if (!evaluarArriendo()) {
      return false;
    }

    // Luego cambiar estado del vehículo a 'A' (arrendado)
    getVehiculo().setCondicion('A');

    // Generar y asignar las cuotas
    this.cuotas = generarCuotas(precioDia);

    return true;
  }

  public boolean pagarCuota(int numCuota) {
    for (CuotaArriendo c : cuotas) {
      if (c.getNumCuota() == numCuota) {
        return c.pagarCuota();
      }
    }
    return false;
  }

  public int getCantCuotas() {
    return cantCuotas;
  }

  @Override
  public String toString() {
    return "Arriendo #" + getNumArriendo() + " - " + getFecArr() +
        " (" + getDiasArriendo() + " días, " + cantCuotas + " cuotas)";
  }

}
