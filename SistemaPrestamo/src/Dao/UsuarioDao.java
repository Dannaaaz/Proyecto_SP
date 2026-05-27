package Dao; // Define el paquete donde se ubica esta clase (capa de acceso a datos)

import Conexion.Conexion; // Clase que maneja la conexión a la base de datos
import entidades.Usuario; // Entidad que representa un usuario del sistema
import interfaces.CrudUsuarioInterface; // Interfaz que define operaciones CRUD para usuarios
import java.sql.PreparedStatement; // Permite ejecutar consultas SQL con parámetros
import java.sql.ResultSet; // Almacena resultados de consultas SELECT
import java.sql.SQLException; // Manejo de errores SQL
import java.util.ArrayList; // Implementación de lista dinámica
import java.util.List; // Interfaz de lista
import javax.swing.JOptionPane; // Para mostrar mensajes en interfaz gráfica

// Clase DAO encargada de todas las operaciones sobre la tabla Registro_usuarios
public class UsuarioDao implements CrudUsuarioInterface<Usuario> {

    // Atributos de conexión y ejecución SQL
    private final Conexion CON; // Instancia única de conexión (Singleton)
    private PreparedStatement ps; // Objeto para consultas preparadas
    private ResultSet rs; // Resultado de consultas
    private boolean resp; // Variable de respuesta para operaciones booleanas

    // Constructor
    public UsuarioDao() {
        CON = Conexion.getInstancia(); // Obtiene la instancia de conexión
    }

    // Método para listar usuarios con filtro y paginación
    @Override
    public List<Usuario> listar(String texto, int totalPorPagina, int numPagina) {

        List<Usuario> registros = new ArrayList<>();

        try {
            // Se añade la condición: tipo_usuario IN ('Profesor', 'Estudiante')
            // Es vital el uso de paréntesis en los filtros OR para que no interfieran con el filtro de tipo
            ps = CON.conectar().prepareStatement(
                    "SELECT * FROM Registro_usuarios "
                    + "WHERE (tipo_usuario = 'Profesor' OR tipo_usuario = 'Estudiante') "
                    + "AND (nombre LIKE ? OR documento LIKE ?) "
                    + "ORDER BY ID_registroUsuario DESC LIMIT ? OFFSET ?"
            );

            // Parámetros de búsqueda y paginación
            ps.setString(1, "%" + texto + "%"); // Filtro por nombre
            ps.setString(2, "%" + texto + "%"); // Filtro por documento
            ps.setInt(3, totalPorPagina); // Cantidad de registros
            ps.setInt(4, (numPagina - 1) * totalPorPagina); // Offset

            rs = ps.executeQuery();

            while (rs.next()) {
                Usuario u = new Usuario();

                u.setIdRegistroUsuario(rs.getInt("ID_registroUsuario"));
                u.setNombre(rs.getString("nombre"));
                u.setTipoUsuario(rs.getString("tipo_usuario"));
                u.setCorreo(rs.getString("correo"));
                u.setTelefono(rs.getString("telefono"));
                u.setTipoDocumento(rs.getString("tipo_documento"));
                u.setDocumento(rs.getString("documento"));

                registros.add(u);
            }

            ps.close();
            rs.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al listar usuarios: " + e.getMessage());
        } finally {
            ps = null;
            rs = null;
            CON.desconectar();
        }

        return registros;
    }

    // Método insertar (usa el método registrar)
    @Override
    public boolean insertar(Usuario u) {
        return registrar(u); // Reutiliza lógica de registro
    }

    // Método para editar un usuario existente
    @Override
    public boolean editar(Usuario u) {

        resp = false;

        try {
            ps = CON.conectar().prepareStatement(
                    "UPDATE Registro_usuarios SET nombre=?, tipo_usuario=?, correo=?, telefono=?, tipo_documento=?, documento=? "
                    + "WHERE ID_registroUsuario=?"
            );

            // Asignación de parámetros
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getTipoUsuario());
            ps.setString(3, u.getCorreo());
            ps.setString(4, u.getTelefono());
            ps.setString(5, u.getTipoDocumento());
            ps.setString(6, u.getDocumento());
            ps.setInt(7, u.getIdRegistroUsuario());

            // Ejecuta el UPDATE
            resp = ps.executeUpdate() > 0;

            ps.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al editar usuario: " + e.getMessage());
        } finally {
            ps = null;
            CON.desconectar();
        }

        return resp;
    }

    // Método para eliminar un usuario
    @Override
    public boolean eliminar(int id) {

        resp = false;

        try {
            ps = CON.conectar().prepareStatement(
                    "DELETE FROM Registro_usuarios WHERE ID_registroUsuario=?"
            );

            ps.setInt(1, id); // ID del usuario a eliminar

            resp = ps.executeUpdate() > 0;

            ps.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar usuario: " + e.getMessage());
        } finally {
            ps = null;
            CON.desconectar();
        }

        return resp;
    }

    // Método para contar total de usuarios
    @Override
    public int total() {

        int total = 0;

        try {
            ps = CON.conectar().prepareStatement(
                    "SELECT COUNT(ID_registroUsuario) FROM Registro_usuarios"
            );

            rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getInt(1); // Obtiene el total
            }

            ps.close();
            rs.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            ps = null;
            rs = null;
            CON.desconectar();
        }

        return total;
    }

    // Método para verificar si un usuario existe por documento
    @Override
    public boolean existe(String texto) {

        resp = false;

        try {
            ps = CON.conectar().prepareStatement(
                    "SELECT ID_registroUsuario FROM Registro_usuarios WHERE documento=?"
            );

            ps.setString(1, texto);
            rs = ps.executeQuery();

            if (rs.next()) {
                resp = true; // Existe
            }

            ps.close();
            rs.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            ps = null;
            rs = null;
            CON.desconectar();
        }

        return resp;
    }

    // Método para registrar un usuario
    public boolean registrar(Usuario u) {

        resp = false;

        try {
            ps = CON.conectar().prepareStatement(
                    "INSERT INTO Registro_usuarios (nombre, tipo_usuario, correo, telefono, tipo_documento, documento) VALUES (?, ?, ?, ?, ?, ?)"
            );

            // Asignación de valores
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getTipoUsuario());
            ps.setString(3, u.getCorreo());
            ps.setString(4, u.getTelefono());
            ps.setString(5, u.getTipoDocumento());
            ps.setString(6, u.getDocumento());

            resp = ps.executeUpdate() > 0;

            ps.close();

        } catch (SQLException e) {

            // Manejo de error por duplicado
            if (e.getErrorCode() == 19) {
                JOptionPane.showMessageDialog(null, "Dato duplicado");
            } else {
                JOptionPane.showMessageDialog(null, "Error al registrar usuario");
            }

        } finally {
            ps = null;
            CON.desconectar();
        }

        return resp;
    }

    // Método para buscar usuario por documento
    public Usuario buscarPorDocumento(String documento) {

        Usuario u = null;

        try {
            ps = CON.conectar().prepareStatement(
                    "SELECT ID_registroUsuario, nombre, tipo_usuario FROM Registro_usuarios WHERE documento=?"
            );

            ps.setString(1, documento);
            rs = ps.executeQuery();

            if (rs.next()) {
                u = new Usuario();
                u.setIdRegistroUsuario(rs.getInt(1));
                u.setNombre(rs.getString(2));
                u.setTipoUsuario(rs.getString(3));
            }

            ps.close();
            rs.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar usuario");
        } finally {
            ps = null;
            rs = null;
            CON.desconectar();
        }

        return u;
    }

    public List<Usuario> listarSoloPersonal(String texto, int totalPorPagina, int numPagina) {
        List<Usuario> registros = new ArrayList<>();
        try {
            // La clave es el "AND tipo_usuario NOT IN ('Profesor', 'Estudiante')"
            String sql = "SELECT * FROM Registro_usuarios "
                    + "WHERE (nombre LIKE ? OR documento LIKE ?) "
                    + "AND tipo_usuario NOT IN ('Profesor', 'Estudiante') "
                    + "ORDER BY ID_registroUsuario DESC LIMIT ? OFFSET ?";

            ps = CON.conectar().prepareStatement(sql);

            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");
            ps.setInt(3, totalPorPagina);
            ps.setInt(4, (numPagina - 1) * totalPorPagina);

            rs = ps.executeQuery();

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setIdRegistroUsuario(rs.getInt("ID_registroUsuario"));
                u.setNombre(rs.getString("nombre"));
                u.setTipoUsuario(rs.getString("tipo_usuario"));
                u.setCorreo(rs.getString("correo"));
                u.setTelefono(rs.getString("telefono"));
                u.setTipoDocumento(rs.getString("tipo_documento"));
                u.setDocumento(rs.getString("documento"));
                registros.add(u);
            }

            ps.close();
            rs.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al filtrar personal: " + e.getMessage());
        } finally {
            ps = null;
            rs = null;
            CON.desconectar();
        }
        return registros;
    }

}
