package Conexion;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

// Clase Conexion - Gestiona la conexion a la base de datos MySQL.
public class Conexion {

    // Logger para registrar errores internos sin interrumpir la ejecucion
    private static final Logger LOG = Logger.getLogger(Conexion.class.getName());

    // Parametros de conexion leidos desde db.properties
    private final String driver;
    private final String url;
    private final String db;
    private final String user;
    private final String password;

    // Objeto que representa la conexion activa a la BD
    private Connection cadena;

    // Instancia unica del Singleton (static: pertenece a la clase, no a un objeto)
    private static Conexion instancia;

    /**
     * Constructor privado: solo puede llamarse desde dentro de esta misma
     * clase. Lee el archivo db.properties y carga los parametros de conexion.
     * Si el archivo no existe, usa valores por defecto hardcodeados.
     */
    private Conexion() {
        Properties props = new Properties();
        // try-with-resources: cierra el InputStream automaticamente al terminar
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("db.properties")) {
            if (in != null) {
                props.load(in); // Carga todas las propiedades del archivo
            } else {
                LOG.warning("No se encontro db.properties, usando valores por defecto.");
            }
        } catch (IOException e) {
            LOG.log(Level.WARNING, "Error al leer db.properties", e);
        }
        // Asigna cada propiedad; el segundo parametro es el valor por defecto si no existe en el archivo
        this.driver = props.getProperty("db.driver", "com.mysql.cj.jdbc.Driver");
        this.url = props.getProperty("db.url", "jdbc:mysql://localhost:3306/");
        this.db = props.getProperty("db.name", "sistemaprestamos");
        this.user = props.getProperty("db.user", "root");
        this.password = props.getProperty("db.password", "");
        this.cadena = null; // Sin conexion activa al inicio
    }

    /**
     * Abre y devuelve una conexion activa a la base de datos. Registra el
     * driver JDBC mediante reflexion y crea la conexion con la URL completa
     * (url + nombre de BD).
     *
     * @return objeto Connection listo para ejecutar sentencias SQL, o null si
     * ocurrio un error de conexion.
     */
    public Connection conectar() {
        try {
            Class.forName(driver); // Registra el driver MySQL en el DriverManager de Java
            this.cadena = DriverManager.getConnection(url + db, user, password);
        } catch (ClassNotFoundException | SQLException e) {
            LOG.log(Level.SEVERE, "Error al conectar a la base de datos", e);
            JOptionPane.showMessageDialog(null,
                    "No se pudo conectar a la base de datos. Verifique la configuracion.");
        }
        return this.cadena;
    }

    /**
     * Cierra la conexion activa si esta abierta. Se debe llamar siempre en el
     * bloque finally de los DAOs para liberar correctamente los recursos de la
     * base de datos.
     */
    public void desconectar() {
        try {
            if (this.cadena != null && !this.cadena.isClosed()) {
                this.cadena.close();
            }
        } catch (SQLException e) {
            LOG.log(Level.WARNING, "Error al desconectar", e);
        }
    }

    /**
     * Metodo de acceso global al Singleton. Devuelve la unica instancia de
     * Conexion de la aplicacion. La palabra "synchronized" evita que dos hilos
     * creen instancias al mismo tiempo (thread-safe).
     *
     * @return la instancia unica de Conexion
     */
    public synchronized static Conexion getInstancia() {
        if (instancia == null) {
            instancia = new Conexion(); // Primera llamada: crea la instancia
        }
        return instancia; // Llamadas posteriores: devuelve la ya existente
    }
}
