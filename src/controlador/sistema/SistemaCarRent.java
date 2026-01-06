package controlador.sistema;

import modelo.arriendos.ArriendoCuota;
import modelo.clientes.Cliente;
import modelo.vehiculos.Vehiculo;

import java.io.*;
import java.util.ArrayList;

public class SistemaCarRent {

  private ArrayList<Cliente> clientes = new ArrayList<>();
  private ArrayList<Vehiculo> vehiculos = new ArrayList<>();
  private ArrayList<ArriendoCuota> arriendos = new ArrayList<>();

  private static final String ARCH_CLIENTES = "clientes.txt";
  private static final String ARCH_VEHICULOS = "vehiculos.txt";
  private static final String ARCH_ARRIENDOS = "arriendosCuota.txt";

  public ArrayList<Cliente> getClientes() {
    return clientes;
  }

  public ArrayList<Vehiculo> getVehiculos() {
    return vehiculos;
  }

  public ArrayList<ArriendoCuota> getArriendos() {
    return arriendos;
  }

  public void cargarDatos() {
    crearArchivos();
    cargarClientes();
    cargarVehiculos();
    cargarArriendos();
  }

  private void crearArchivos() {
    File fileClientes = new File(ARCH_CLIENTES);
    File fileVehiculos = new File(ARCH_VEHICULOS);
    File fileArriendos = new File(ARCH_ARRIENDOS);

    try {
      if (!fileClientes.exists()) {
        fileClientes.createNewFile();
        System.out.println("Archivo " + ARCH_CLIENTES + " creado.");
      }
      if (!fileVehiculos.exists()) {
        fileVehiculos.createNewFile();
        System.out.println("Archivo " + ARCH_VEHICULOS + " creado.");
      }
      if (!fileArriendos.exists()) {
        fileArriendos.createNewFile();
        System.out.println("Archivo " + ARCH_ARRIENDOS + " creado.");
      }
    } catch (IOException e) {
      System.out.println("Error al crear archivos: " + e.getMessage());
    }
  }

  private void cargarClientes() {
    try (BufferedReader br = new BufferedReader(new FileReader(ARCH_CLIENTES))) {
      String linea;
      while ((linea = br.readLine()) != null) {
        String[] p = linea.split(";");
        String ced = p[0];
        String nom = p[1];
        boolean vig = Boolean.parseBoolean(p[2]);
        clientes.add(new Cliente(ced, nom, vig));
      }
    } catch (IOException e) {
      System.out.println("No se pudo leer clientes: " + e.getMessage());
    }
  }

  private void cargarVehiculos() {
    try (BufferedReader br = new BufferedReader(new FileReader(ARCH_VEHICULOS))) {
      String linea;
      while ((linea = br.readLine()) != null) {
        String[] p = linea.split(";");
        String pat = p[0];
        char cond = p[1].charAt(0);
        vehiculos.add(new Vehiculo(pat, cond));
      }
    } catch (IOException e) {
      System.out.println("No se pudo leer vehiculos: " + e.getMessage());
    }
  }

  private void cargarArriendos() {
    try (BufferedReader br = new BufferedReader(new FileReader(ARCH_ARRIENDOS))) {
      String linea;
      while ((linea = br.readLine()) != null) {
        String[] p = linea.split(";");
        int numA = Integer.parseInt(p[0]);
        String fecha = p[1];
        int dias = Integer.parseInt(p[2]);
        String cedCli = p[3];
        String patVeh = p[4];
        int cantCuotas = Integer.parseInt(p[5]);

        Cliente c = buscarClientePorCedula(cedCli);
        Vehiculo v = buscarVehiculoPorPatente(patVeh);

        if (c != null && v != null) {
          ArriendoCuota a = new ArriendoCuota(numA, fecha, dias,
              cantCuotas, c, v);
          arriendos.add(a);
        }
      }
    } catch (IOException e) {
      System.out.println("No se pudo leer arriendos: " + e.getMessage());
    }
  }

  private Cliente buscarClientePorCedula(String ced) {
    return clientes.stream()
        .filter(c -> c.getCedula().equals(ced))
        .findFirst().orElse(null);
  }

  private Vehiculo buscarVehiculoPorPatente(String pat) {
    return vehiculos.stream()
        .filter(v -> v.getPatente().equals(pat))
        .findFirst().orElse(null);
  }

  // Guardar arriendo nuevo (ArrayList + archivo)
  public void agregarArriendoCuota(ArriendoCuota a, int precioDia) {
    arriendos.add(a);
    guardarArriendoEnArchivo(a, precioDia);
  }

  // Guardar cliente nuevo (ArrayList + archivo)
  public void agregarCliente(Cliente c) {
    clientes.add(c);
    guardarClienteEnArchivo(c);
  }

  // Guardar vehículo nuevo (ArrayList + archivo)
  public void agregarVehiculo(Vehiculo v) {
    vehiculos.add(v);
    guardarVehiculoEnArchivo(v);
  }

  private void guardarClienteEnArchivo(Cliente c) {
    try (PrintWriter pw = new PrintWriter(new FileWriter(ARCH_CLIENTES, true))) {
      pw.printf("%s;%s;%b%n",
          c.getCedula(),
          c.getNombre(),
          c.isVigente());
    } catch (IOException e) {
      System.out.println("Error al guardar cliente: " + e.getMessage());
    }
  }

  private void guardarVehiculoEnArchivo(Vehiculo v) {
    try (PrintWriter pw = new PrintWriter(new FileWriter(ARCH_VEHICULOS, true))) {
      pw.printf("%s;%c%n",
          v.getPatente(),
          v.getCondicion());
    } catch (IOException e) {
      System.out.println("Error al guardar vehículo: " + e.getMessage());
    }
  }

  private void guardarArriendoEnArchivo(ArriendoCuota a, int precioDia) {
    try (PrintWriter pw = new PrintWriter(
        new FileWriter(ARCH_ARRIENDOS, true))) {

      int total = a.obtenerMontoApagar(precioDia);

      pw.printf("%d;%s;%d;%s;%s;%d;%d%n",
          a.getNumArriendo(),
          a.getFecArr(),
          a.getDiasArriendo(),
          a.getCliente().getCedula(),
          a.getVehiculo().getPatente(),
          a.getCantCuotas(),
          total);
    } catch (IOException e) {
      System.out.println("Error al guardar arriendo: " + e.getMessage());
    }
  }
}
