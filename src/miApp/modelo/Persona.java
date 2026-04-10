package miApp.modelo;

/**
 * Domain entity representing a student registered at the Conservatorio.
 *
 * <p>Stores personal data and musical profile of each student.
 * Instances are created by the controller and passed to the model layer
 * for persistence.
 *
 * <p>Instrument options: Guitarra, Piano, Violin, Chelo, Flauta, Acordeon.
 * <p>Level options: Principiante, Intermedio, Profesional.
 *
 * @author  Michael Lascano
 * @version 1.2.0
 */
public class Persona {

    // ── Attributes ────────────────────────────────────────────────────────────
    private String nombre;
    private String apellido;
    private String dni;
    private double anosExp;    // years of musical experience
    private String edad;
    private String nivel;
    private String instrumento;

    // ── Constructors ──────────────────────────────────────────────────────────

    /** No-arg constructor required by some framework utilities. */
    public Persona() { }

    /**
     * Full constructor used when saving a new student from the UI form.
     *
     * @param nombre      first name
     * @param apellido    last name
     * @param dni         national ID (unique identifier)
     * @param anosExp     years of musical experience
     * @param edad        age
     * @param nivel       skill level (Principiante / Intermedio / Profesional)
     * @param instrumento instrument played
     */
    public Persona(String nombre, String apellido, String dni,
                   double anosExp, String edad,
                   String nivel, String instrumento) {
        this.nombre      = nombre;
        this.apellido    = apellido;
        this.dni         = dni;
        this.anosExp     = anosExp;
        this.edad        = edad;
        this.nivel       = nivel;
        this.instrumento = instrumento;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────

    public String getNombre()              { return nombre; }
    public void   setNombre(String n)      { this.nombre = n; }

    public String getApellido()            { return apellido; }
    public void   setApellido(String a)    { this.apellido = a; }

    public String getDni()                 { return dni; }
    public void   setDni(String d)         { this.dni = d; }

    public double getAnosExp()             { return anosExp; }
    public void   setAnosExp(double exp)   { this.anosExp = exp; }

    public String getEdad()                { return edad; }
    public void   setEdad(String e)        { this.edad = e; }

    public String getNivel()               { return nivel; }
    public void   setNivel(String n)       { this.nivel = n; }

    public String getInstrumento()              { return instrumento; }
    public void   setInstrumento(String inst)   { this.instrumento = inst; }

    // ── Display ───────────────────────────────────────────────────────────────

    /**
     * Human-readable representation shown in the JList of the main view.
     * Format: "Nombre Apellido | DNI: X | Instrumento (Nivel)"
     */
    @Override
    public String toString() {
        return nombre + " " + apellido
             + " | DNI: " + dni
             + " | " + instrumento
             + " (" + nivel + ")";
    }
}
