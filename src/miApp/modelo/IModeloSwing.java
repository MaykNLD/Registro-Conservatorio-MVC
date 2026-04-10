package miApp.modelo;

import java.util.List;

/**
 * Contract for the data-access layer of the Conservatorio application.
 *
 * <p>Follows the Repository / DAO pattern: the controller depends on this
 * interface, not on a concrete implementation. This makes it trivial to swap
 * the underlying storage engine (flat file, SQLite, REST API, etc.) without
 * touching the controller or the view.
 *
 * <p>CRUD mapping:
 * <ul>
 *   <li>{@link #crear}    → INSERT</li>
 *   <li>{@link #leer}     → SELECT ALL</li>
 *   <li>{@link #modificar}→ UPDATE</li>
 *   <li>{@link #eliminar} → DELETE</li>
 * </ul>
 *
 * @author  Michael Lascano
 * @version 1.2.0
 */
public interface IModeloSwing {

    /**
     * Persists a new student record.
     *
     * @param p the student to persist; must not be {@code null}
     */
    void crear(Persona p);

    /**
     * Returns all stored student records.
     *
     * @return a list of Persona; returns an empty list if no records exist
     */
    List<Persona> leer();

    /**
     * Replaces an existing record at the given list position.
     *
     * @param p           updated student data
     * @param selectIndex zero-based index of the record to replace
     */
    void modificar(Persona p, int selectIndex);

    /**
     * Removes the record at the given index, identified by DNI.
     *
     * @param selectIndex zero-based index in the in-memory list
     * @param dni         unique identifier used to locate the row in the file
     */
    void eliminar(int selectIndex, String dni);
}
