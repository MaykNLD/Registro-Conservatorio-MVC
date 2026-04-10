package miApp.modelo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Concrete implementation of {@link IModeloSwing} using a pipe-delimited
 * flat file as the persistence layer.
 *
 * <p><b>Storage format</b> (one record per line):
 * <pre>
 *   nombre|apellido|dni|anosExp|edad|nivel|instrumento
 * </pre>
 *
 * <p><b>Why a flat file?</b> This project intentionally avoids an external
 * database to demonstrate that core MVC architecture is independent of the
 * storage engine. Swapping this class for a JDBC/JPA implementation requires
 * no changes to the controller or view layers.
 *
 * <p><b>File location:</b> {@code ./datosPersonas/personas.txt} relative to
 * the working directory where the JAR is launched. To change it, update the
 * {@code PATH} constant below.
 *
 * @author  Michael Lascano
 * @version 1.2.0
 * @see IModeloSwing
 */
public class RepositorioFichero implements IModeloSwing {

    // ── Configuration ─────────────────────────────────────────────────────────

    /**
     * Cross-platform path to the persistence file (MEJORA-005).
     * {@code Paths.get} uses the correct separator for each OS automatically.
     */
    private static final String PATH =
            Paths.get("datosPersonas", "personas.txt").toString();

    // ── State ─────────────────────────────────────────────────────────────────

    private final File      fichero    = new File(PATH);
    private List<Persona>   lstPersonas = new ArrayList<>();

    // ── Constructor ───────────────────────────────────────────────────────────

    public RepositorioFichero() { }

    // ── IModeloSwing implementation ───────────────────────────────────────────

    /**
     * {@inheritDoc}
     * Appends the student to the flat file immediately.
     */
    @Override
    public void crear(Persona p) {
        escribirFichero(p);
    }

    /**
     * {@inheritDoc}
     * Reads the file fresh on every call to guarantee up-to-date data.
     */
    @Override
    public List<Persona> leer() {
        lstPersonas = new ArrayList<>();
        leerFichero();
        return lstPersonas;
    }

    /**
     * {@inheritDoc}
     * Updates the in-memory record at {@code selectIndex} then rewrites the
     * entire file so the change is persisted.
     */
    @Override
    public void modificar(Persona p, int selectIndex) {
        if (lstPersonas.isEmpty()) {
            leerFichero();
        }
        if (selectIndex < 0 || selectIndex >= lstPersonas.size()) {
            return;
        }

        Persona existente = lstPersonas.get(selectIndex);
        existente.setNombre(p.getNombre());
        existente.setApellido(p.getApellido());
        existente.setDni(p.getDni());
        existente.setEdad(p.getEdad());
        existente.setAnosExp(p.getAnosExp());
        existente.setNivel(p.getNivel());
        existente.setInstrumento(p.getInstrumento());

        reescribirFichero();
    }

    /**
     * {@inheritDoc}
     * Removes the in-memory record at {@code selectIndex}, then rewrites the
     * file filtering out the row whose DNI matches.
     */
    @Override
    public void eliminar(int selectIndex, String dni) {
        lstPersonas.remove(selectIndex);
        eliminarLineaFichero(dni);
    }

    // ── File I/O (private — implementation detail, not part of the contract) ──

    /**
     * Appends one student record to the flat file.
     * Creates the file (and parent directories) if they do not exist yet.
     */
    private void escribirFichero(Persona p) {
        try {
            if (!fichero.exists()) {
                fichero.getParentFile().mkdirs();
                fichero.createNewFile();
            }
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichero, true))) {
                bw.write(formatLinea(p) + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Reads all records from the flat file into {@link #lstPersonas}.
     * Silently skips malformed lines instead of crashing.
     */
    private void leerFichero() {
        if (!fichero.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;

                String[] campos = linea.split("\\|");
                if (campos.length < 7) continue; // skip corrupted lines

                String nombre      = campos[0];
                String apellido    = campos[1];
                String dni         = campos[2];
                double anosExp     = parseDoubleSafe(campos[3]);
                String edad        = campos[4];
                String nivel       = campos[5];
                String instrumento = campos[6];

                lstPersonas.add(new Persona(nombre, apellido, dni,
                                            anosExp, edad, nivel, instrumento));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /** Rewrites the entire file from the current in-memory list. */
    private void reescribirFichero() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichero))) {
            for (Persona p : lstPersonas) {
                bw.write(formatLinea(p) + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Rewrites the file omitting the record whose DNI matches {@code dni}.
     */
    private void eliminarLineaFichero(String dni) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichero))) {
            for (Persona p : lstPersonas) {
                if (!p.getDni().equals(dni)) {
                    bw.write(formatLinea(p) + "\n");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Serialises a {@link Persona} to its pipe-delimited file representation.
     *
     * @param p student to serialise
     * @return formatted string ready to be written to the file
     */
    private String formatLinea(Persona p) {
        return p.getNombre()     + "|"
             + p.getApellido()   + "|"
             + p.getDni()        + "|"
             + p.getAnosExp()    + "|"
             + p.getEdad()       + "|"
             + p.getNivel()      + "|"
             + p.getInstrumento();
    }

    /**
     * Parses a string to double without throwing on malformed input.
     *
     * @param val string to parse
     * @return parsed value, or {@code 0.0} if the string is not a valid number
     */
    private double parseDoubleSafe(String val) {
        try {
            return Double.parseDouble(val);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}
