# Registro del Conservatorio

![Estado](https://img.shields.io/badge/estado-activo-brightgreen)
![Stack](https://img.shields.io/badge/stack-Java%2011%20%2B%20Swing-blue)
![Patron](https://img.shields.io/badge/patron-MVC-orange)
![Version](https://img.shields.io/badge/version-1.2.0-informational)
![Build](https://img.shields.io/badge/build-Maven-red)

Sistema de gestion administrativa para instituciones musicales. Permite registrar, consultar, modificar y eliminar alumnos de un conservatorio, con persistencia en fichero local sin dependencias externas.

---

## Para el reclutador tecnico

> Este proyecto demuestra:
> - **Patron MVC** aplicado en Java puro: capas Model, View y Controller 100% desacopladas.
> - **Programacion orientada a interfaces** (`IModeloSwing`): el controlador no depende de la implementacion concreta del modelo.
> - **Persistencia lightweight**: lectura/escritura de fichero plano con manejo correcto de excepciones y recursos (`try-with-resources`).
> - **Swing (GUI)**: construccion de interfaces de escritorio con `JFrame`, `JList`, `JSpinner` y `JComboBox`.
> - **Gestion de eventos**: patron Observer implementado via `ActionListener`.

---

## Stack tecnologico

| Capa        | Tecnologia                  | Version |
|-------------|----------------------------|---------|
| Lenguaje    | Java                        | 11      |
| GUI         | Java Swing                  | JDK 11  |
| Build       | Apache Maven                | 3.x     |
| Empaquetado | maven-assembly-plugin (Fat JAR) | 3.3.0 |
| Persistencia| Fichero plano (`.txt`)       | —       |

---

## Arquitectura MVC

```
src/miApp/
├── controlador/
│   ├── Main.java              ← Entry point. Instancia y conecta las tres capas.
│   └── Controlador.java       ← Controlador. Recibe eventos, valida, delega al modelo.
├── modelo/
│   ├── IModeloSwing.java      ← Interfaz CRUD (Repository pattern).
│   ├── RepositorioFichero.java← Implementacion con persistencia en fichero .txt.
│   └── Persona.java           ← Entidad de dominio (alumno del conservatorio).
└── vista/
    └── VistaPrincipal.java    ← Vista Swing. Solo renderiza; zero logica de negocio.
```

**Flujo de una operacion Guardar:**
```
Usuario rellena formulario
    → Controlador.guardar()              [valida campos]
        → RepositorioFichero.crear()     [persiste en fichero]
            → escribirFichero()          [append a personas.txt]
```

---

## Ejecucion rapida (sin IDE)

### Requisitos previos
- Java 11+ instalado (`java -version`)
- Maven 3.x instalado (`mvn -version`)

### 1. Clonar y compilar
```bash
git clone https://github.com/TU_USUARIO/registro-conservatorio.git
cd registro-conservatorio

mvn package -DskipTests
```
Maven generara el fichero `target/registro-conservatorio-1.0.0-ENTERPRISE-jar-with-dependencies.jar`.

### 2. Ejecutar
```bash
java -jar target/registro-conservatorio-1.2.0-jar-with-dependencies.jar
```

Se abrira la ventana de gestion del conservatorio. Los datos se guardan automaticamente en `./datosPersonas/personas.txt` (se crea al primer guardado si no existe).

### 3. Usar la aplicacion
| Accion    | Como hacerlo |
|-----------|-------------|
| **Crear** | Rellenar formulario → boton **Guardar** |
| **Leer**  | Boton **Datos** → aparece lista de alumnos |
| **Editar**| Seleccionar alumno en lista → modificar campos → boton **Modificar** |
| **Borrar**| Seleccionar alumno en lista → boton **Eliminar** |
| **Limpiar**| Boton **Limpiar** → vacia la lista visual (no borra datos) |

> Los datos persisten entre sesiones. Para empezar desde cero, borra el fichero `datosPersonas/personas.txt`.

---

## Compilacion desde Eclipse / IntelliJ

Si prefieres usar un IDE en lugar de Maven:

1. Importa el proyecto como **Maven Project**.
2. Ejecuta la clase `miApp.controlador.MiMainPruebas3` como aplicacion Java.

---

## Estructura de versiones

| Carpeta              | Descripcion |
|----------------------|-------------|
| `src/`               | Version final estable (v1.1.0) con MVC completo y persistencia |
| `versiones-anteriores/` | Prototipos iniciales de la interfaz (referencia historica) |

---

## Autor

**Michael Lascano** — Desarrollador Backend / Java  
[GitHub](https://github.com/TU_USUARIO) · [LinkedIn](https://linkedin.com/in/TU_PERFIL)

> ⚠️ **PENDIENTE**: Reemplaza `TU_USUARIO` y `TU_PERFIL` con tus links reales antes de publicar.
