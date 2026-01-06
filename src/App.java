import controlador.sistema.SistemaCarRent;
import vista.VentanaPrincipal;

import javax.swing.*;

public class App {
  public static void main(String[] args) {

    SwingUtilities.invokeLater(() -> {
      // Iniciar el sistema para cargar los clientes, vehículos y arriendos
      SistemaCarRent sistema = new SistemaCarRent();
      sistema.cargarDatos();

      // Crear y mostrar el JPanel que envuelve la aplicación
      VentanaPrincipal vp = new VentanaPrincipal(sistema);
      vp.setVisible(true);
    });
  }
}
