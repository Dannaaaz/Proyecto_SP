package Conexion;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class Conexion {

    private static final Logger LOG = Logger.getLogger(Conexion.class.getName());

    private static Conexion instancia;

    // Ultima conexion entregada por conectar(), para que desconectar() la cierre
    private Connection ultimaConexion;

    private Conexion() {
        crearBaseSiNoExiste();
    }

    private String obtenerRutaDB() {
        String userHome = System.getProperty("user.home");
        File dir = new File(userHome, "SistemaPrestamo");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return new File(dir, "sistemaprestamos.db").getAbsolutePath();
    }

    private void crearBaseSiNoExiste() {

        String url = "jdbc:sqlite:" + obtenerRutaDB();

        try (Connection conn = DriverManager.getConnection(url); Statement stmt = conn.createStatement()) {

            stmt.execute("PRAGMA journal_mode=WAL");
            stmt.execute("PRAGMA foreign_keys=ON");

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS Registro_usuarios ("
                    + "id_registroUsuario INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "nombre TEXT NOT NULL,"
                    + "tipo_usuario TEXT NOT NULL,"
                    + "correo TEXT UNIQUE NOT NULL,"
                    + "telefono TEXT,"
                    + "tipo_documento TEXT,"
                    + "documento TEXT UNIQUE NOT NULL"
                    + ")"
            );

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS Administrador ("
                    + "ID_Administrador INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "ID_registroUsuario INTEGER NOT NULL UNIQUE,"
                    + "contrasena TEXT NOT NULL,"
                    + "FOREIGN KEY (ID_registroUsuario) "
                    + "REFERENCES Registro_usuarios(id_registroUsuario)"
                    + ")"
            );

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS Equipo ("
                    + "ID_equipo INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "nombre_equipo TEXT NOT NULL,"
                    + "descripcion TEXT,"
                    + "estado TEXT NOT NULL,"
                    + "cantidad INTEGER NOT NULL DEFAULT 0,"
                    + "cantidad_inicial INTEGER NOT NULL DEFAULT 0"
                    + ")"
            );

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS Equipo_individual ("
                    + "ID_equipoIndividual INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "ID_equipo INTEGER NOT NULL,"
                    + "codigo TEXT UNIQUE NOT NULL,"
                    + "estado TEXT NOT NULL DEFAULT 'DISPONIBLE',"
                    + "FOREIGN KEY (ID_equipo) "
                    + "REFERENCES Equipo(ID_equipo)"
                    + ")"
            );

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS Caracteristicas_equipo ("
                    + "ID_caracteristica INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "ID_equipo INTEGER NOT NULL,"
                    + "procesador TEXT,"
                    + "ram TEXT,"
                    + "almacenamiento TEXT,"
                    + "gpu TEXT,"
                    + "sistema_operativo TEXT,"
                    + "serial TEXT,"
                    + "accesorios TEXT,"
                    + "FOREIGN KEY (ID_equipo) "
                    + "REFERENCES Equipo(ID_equipo)"
                    + ")"
            );

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS Prestamo ("
                    + "ID_prestamo INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "ID_equipo INTEGER NOT NULL,"
                    + "ID_equipoIndividual INTEGER NOT NULL,"
                    + "ID_registroUsuario INTEGER NOT NULL,"
                    + "hora_prestamo DATETIME,"
                    + "hora_limite_devolucion DATETIME,"
                    + "fecha_devolucion DATETIME,"
                    + "estado_prestamo TEXT NOT NULL DEFAULT 'ACTIVO',"
                    + "estado_equipo_devuelto TEXT,"
                    + "FOREIGN KEY (ID_equipo) "
                    + "REFERENCES Equipo(ID_equipo),"
                    + "FOREIGN KEY (ID_equipoIndividual) "
                    + "REFERENCES Equipo_individual(ID_equipoIndividual),"
                    + "FOREIGN KEY (ID_registroUsuario) "
                    + "REFERENCES Registro_usuarios(id_registroUsuario)"
                    + ")"
            );

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS Multa ("
                    + "ID_multa INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "ID_prestamo INTEGER NOT NULL,"
                    + "tipo_multa TEXT NOT NULL,"
                    + "descripcion TEXT,"
                    + "valor_multa REAL NOT NULL DEFAULT 0,"
                    + "estado_multa TEXT NOT NULL DEFAULT 'PENDIENTE',"
                    + "fecha_generacion DATETIME DEFAULT (datetime('now')),"
                    + "fecha_pago DATETIME,"
                    + "FOREIGN KEY (ID_prestamo) "
                    + "REFERENCES Prestamo(ID_prestamo)"
                    + ")"
            );

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS Mantenimiento_equipo ("
                    + "ID_mantenimientoEquipo INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "ID_equipoIndividual INTEGER NOT NULL,"
                    + "estado TEXT NOT NULL DEFAULT 'PENDIENTE',"
                    + "descripcion TEXT,"
                    + "solucion TEXT,"
                    + "fecha_ingreso DATETIME DEFAULT (datetime('now')),"
                    + "fecha_reparacion DATETIME,"
                    + "FOREIGN KEY (ID_equipoIndividual) "
                    + "REFERENCES Equipo_individual(ID_equipoIndividual)"
                    + ")"
            );

            LOG.info("Base de datos SQLite verificada/creada: " + url);

        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "Error al crear la base de datos SQLite", e);
            JOptionPane.showMessageDialog(null,
                    "Error al inicializar la base de datos: " + e.getMessage());
        }
    }

    /**
     * Crea y devuelve una conexion nueva a SQLite. Cada llamada retorna una
     * conexion fresca — SQLite no tiene overhead de crear conexiones como
     * MySQL. Se almacena la ultima para que desconectar() pueda cerrarla.
     */
    public Connection conectar() {
        try {
            Connection conn = DriverManager.getConnection("jdbc:sqlite:" + obtenerRutaDB());
            conn.createStatement().execute("PRAGMA foreign_keys=ON");
            ultimaConexion = conn;
            return conn;
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "Error al conectar a la base de datos SQLite", e);
            JOptionPane.showMessageDialog(null,
                    "No se pudo conectar a la base de datos: " + e.getMessage());
            return null;
        }
    }

    /**
     * Cierra la ultima conexion entregada por conectar(). Compatible con los
     * DAOs que usan CON.desconectar(). Los DAOs que cierran sus propias
     * conexiones (cerrarRecursos) no necesitan llamar a este metodo.
     */
    public void desconectar() {
        try {
            if (ultimaConexion != null && !ultimaConexion.isClosed()) {
                ultimaConexion.close();
            }
        } catch (SQLException e) {
            LOG.log(Level.WARNING, "Error al desconectar", e);
        }
    }

    public synchronized static Conexion getInstancia() {
        if (instancia == null) {
            instancia = new Conexion();
        }
        return instancia;
    }
}
