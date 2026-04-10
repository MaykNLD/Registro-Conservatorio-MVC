package miApp.controlador;

import miApp.modelo.IModeloSwing;
import miApp.modelo.RepositorioFichero;
import miApp.vista.VistaPrincipal;
import java.awt.EventQueue;

/**
 * Application entry point for Registro del Conservatorio.
 *
 * <p>Bootstraps the MVC triad in the correct order on the Swing Event
 * Dispatch Thread (EDT):
 * <ol>
 *   <li><b>View</b>  — {@link VistaPrincipal} is created and made visible.</li>
 *   <li><b>Model</b> — {@link RepositorioFichero} is instantiated (no DB needed;
 *       data lives in {@code ./datosPersonas/personas.txt}).</li>
 *   <li><b>Controller</b> — {@link Controlador} is wired to both,
 *       registering all event listeners automatically.</li>
 * </ol>
 *
 * <p><b>How to run</b>
 * <pre>
 *   mvn package
 *   java -jar target/registro-conservatorio-1.2.0-jar-with-dependencies.jar
 * </pre>
 *
 * @author  Michael Lascano
 * @version 1.2.0
 */
public class Main {

    /**
     * Launches the application on the Swing Event Dispatch Thread.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                VistaPrincipal vista      = new VistaPrincipal();
                IModeloSwing   modelo     = new RepositorioFichero();
                Controlador    controlador = new Controlador(vista, modelo);

                vista.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
