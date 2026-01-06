package modelo.arriendos;

public class CuotaArriendo {
  // 1. Atributos
  private int numCuota;
  private int valorCuota;
  private boolean pagada;

  // 2. Constructor
  public CuotaArriendo(int numCuota, int valorCuota) {
    this.numCuota = numCuota;
    this.valorCuota = valorCuota;
    this.pagada = false;
  }

  // 3. Getters
  public int getNumCuota() {
    return numCuota;
  }

  public int getValorCuota() {
    return valorCuota;
  }

  public boolean isPagada() {
    return pagada;
  }

  // 4. Setters

  // 5. Métodos
  public boolean pagarCuota() {
    if (pagada)
      return false;
    pagada = true;
    return true;
  }

}
