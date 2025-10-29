import com.acceso.controller.ControladorAcceso;
import com.acceso.model.Acceso;
import com.acceso.view.VistaLogin;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Asegura que la GUI se ejecute en el hilo de despacho de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            Acceso modelo = new Acceso();
            VistaLogin vista = new VistaLogin();

            ControladorAcceso controlador = new ControladorAcceso(modelo, vista);
            controlador.iniciarAplicacion();
        });
    }
}