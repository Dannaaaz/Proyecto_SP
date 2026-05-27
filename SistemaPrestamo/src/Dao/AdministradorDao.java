package Dao;

import Conexion.Conexion;
import entidades.Administrador;
import interfaces.CrudUsuarioInterface;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.*;
import javax.swing.JOptionPane;

public class AdministradorDao implements CrudUsuarioInterface<Administrador> {

    private static final Logger LOG = Logger.getLogger(AdministradorDao.class.getName());
    private PreparedStatement ps;
    private ResultSet rs;
    private Connection con;

    @Override
    public List<Administrador> listar(String texto, int totalPorPagina, int numPagina) {
        List<Administrador> registros = new ArrayList<>();
        try {
            con = Conexion.getInstancia().conectar();
            // Filtramos para que NO aparezcan Estudiantes ni Profesores
            String sql = "SELECT * FROM Registro_usuarios WHERE (nombre LIKE ? OR documento LIKE ?) "
                    + "AND tipo_usuario NOT IN ('Estudiante', 'Profesor') "
                    + "ORDER BY id_registroUsuario DESC LIMIT ? OFFSET ?";

            ps = con.prepareStatement(sql);
            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");
            ps.setInt(3, totalPorPagina);
            ps.setInt(4, (numPagina - 1) * totalPorPagina);

            rs = ps.executeQuery();
            while (rs.next()) {
                Administrador a = new Administrador();
                a.setIdRegistroUsuario(rs.getInt("id_registroUsuario"));
                a.setNombre(rs.getString("nombre"));
                a.setTipoUsuario(rs.getString("tipo_usuario"));
                a.setCorreo(rs.getString("correo"));
                a.setTelefono(rs.getString("telefono"));
                a.setTipoDocumento(rs.getString("tipo_documento"));
                a.setDocumento(rs.getString("documento"));
                registros.add(a);
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "Error al listar personal", e);
        } finally {
            cerrarRecursos(con);
        }
        return registros;
    }

    @Override
    public boolean insertar(Administrador obj) {
        boolean resp = false;
        Connection conn = null;

        // VALIDAR LÍMITE DE ROLES
        if (!rolDisponible(obj.getTipoUsuario())) {

            JOptionPane.showMessageDialog(
                    null,
                    "El rol '" + obj.getTipoUsuario() + "' ya alcanzó el límite permitido."
            );

            return false;
        }

        try {
            conn = Conexion.getInstancia().conectar();
            conn.setAutoCommit(false);

            // 1. Insertar en Registro_usuarios
            String sqlUsuario = "INSERT INTO Registro_usuarios "
                    + "(nombre, tipo_usuario, correo, telefono, tipo_documento, documento) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            ps = conn.prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, obj.getNombre());
            ps.setString(2, obj.getTipoUsuario());
            ps.setString(3, obj.getCorreo());
            ps.setString(4, obj.getTelefono());
            ps.setString(5, obj.getTipoDocumento());
            ps.setString(6, obj.getDocumento());

            ps.executeUpdate();

            // Obtener ID generado
            rs = ps.getGeneratedKeys();

            int idGenerado = 0;

            if (rs.next()) {
                idGenerado = rs.getInt(1);
            }

            // 2. Insertar en Administrador
            String sqlAdmin = "INSERT INTO Administrador "
                    + "(ID_registroUsuario, contrasena) VALUES (?, ?)";

            ps = conn.prepareStatement(sqlAdmin);

            ps.setInt(1, idGenerado);
            ps.setString(2, obj.getClave());

            ps.executeUpdate();

            conn.commit();

            resp = true;
            LOG.info("Administrador insertado OK - correo=" + obj.getCorreo() + " tipo=" + obj.getTipoUsuario());

        } catch (SQLException e) {

            if (conn != null) {

                try {
                    conn.rollback();

                } catch (SQLException ex) {
                    LOG.log(Level.SEVERE, null, ex);
                }
            }

            manejarErrorSql(e);

        } finally {
            cerrarRecursos(conn);
        }

        return resp;
    }

    @Override
    public boolean editar(Administrador obj) {
        boolean resp = false;
        try {
            con = Conexion.getInstancia().conectar();
            // Solo editamos la tabla base. Si quisieras cambiar la clave, 
            // necesitarías otro método o un UPDATE en la tabla Administrador.
            String sql = "UPDATE Registro_usuarios SET nombre=?, tipo_usuario=?, correo=?, telefono=?, tipo_documento=?, documento=? WHERE id_registroUsuario=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, obj.getNombre());
            ps.setString(2, obj.getTipoUsuario());
            ps.setString(3, obj.getCorreo());
            ps.setString(4, obj.getTelefono());
            ps.setString(5, obj.getTipoDocumento());
            ps.setString(6, obj.getDocumento());
            ps.setInt(7, obj.getIdRegistroUsuario());

            if (ps.executeUpdate() > 0) {
                resp = true;
            }
        } catch (SQLException e) {
            manejarErrorSql(e);
        } finally {
            cerrarRecursos(con);
        }
        return resp;
    }

    @Override
    public boolean eliminar(int id) {
        boolean resp = false;
        Connection conn = null;
        try {
            conn = Conexion.getInstancia().conectar();
            conn.setAutoCommit(false);

            // 1. Borrar de Administrador (por la llave foránea)
            String sqlAdmin = "DELETE FROM Administrador WHERE ID_registroUsuario=?";
            ps = conn.prepareStatement(sqlAdmin);
            ps.setInt(1, id);
            ps.executeUpdate();

            // 2. Borrar de Registro_usuarios
            String sqlUsuario = "DELETE FROM Registro_usuarios WHERE id_registroUsuario=?";
            ps = conn.prepareStatement(sqlUsuario);
            ps.setInt(1, id);
            ps.executeUpdate();

            conn.commit();
            resp = true;
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    LOG.log(Level.SEVERE, null, ex);
                }
            }
            JOptionPane.showMessageDialog(null, "No se puede eliminar: el usuario tiene préstamos asociados.");
        } finally {
            cerrarRecursos(conn);
        }
        return resp;
    }

    @Override
    public int total() {
        int totalReg = 0;
        try {
            con = Conexion.getInstancia().conectar();
            String sql = "SELECT COUNT(id_registroUsuario) FROM Registro_usuarios WHERE tipo_usuario NOT IN ('Estudiante', 'Profesor')";
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                totalReg = rs.getInt(1);
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "Error al contar personal", e);
        } finally {
            cerrarRecursos(con);
        }
        return totalReg;
    }

    @Override
    public boolean existe(String texto) {
        boolean existe = false;
        try {
            con = Conexion.getInstancia().conectar();
            String sql = "SELECT id_registroUsuario FROM Registro_usuarios WHERE correo = ? OR documento = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, texto);
            ps.setString(2, texto);
            rs = ps.executeQuery();
            if (rs.next()) {
                existe = true;
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "Error al verificar existencia", e);
        } finally {
            cerrarRecursos(con);
        }
        return existe;
    }

    // --- MÉTODO ADICIONAL PARA LOGIN ---
    public Administrador login(String correo) {
        Administrador a = null;
        try {
            con = Conexion.getInstancia().conectar();
            String sql = "SELECT u.*, a.contrasena, a.ID_Administrador FROM Registro_usuarios u "
                    + "INNER JOIN Administrador a ON u.ID_registroUsuario = a.ID_registroUsuario "
                    + "WHERE u.correo = ? AND u.tipo_usuario NOT IN ('Estudiante', 'Profesor')";
            ps = con.prepareStatement(sql);
            ps.setString(1, correo);
            rs = ps.executeQuery();
            if (rs.next()) {
                a = new Administrador();
                a.setIdRegistroUsuario(rs.getInt("id_registroUsuario"));
                a.setNombre(rs.getString("nombre"));
                a.setTipoUsuario(rs.getString("tipo_usuario"));
                a.setCorreo(rs.getString("correo"));
                a.setClave(rs.getString("contrasena"));
                a.setIdAdministrador(rs.getInt("ID_Administrador"));
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "Error en Login DAO - correo=" + correo + ": " + e.getMessage(), e);
        } finally {
            cerrarRecursos(con);
        }
        return a;
    }

    private void manejarErrorSql(SQLException e) {
        if (e.getErrorCode() == 19) {
            JOptionPane.showMessageDialog(null, "Error: El correo o documento ya están registrados.");
        } else {
            JOptionPane.showMessageDialog(null, "Error de Base de Datos: " + e.getMessage());
        }
    }

    private void cerrarRecursos(Connection conn) {
        try {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException ex) {
            LOG.log(Level.SEVERE, "Error cerrando recursos", ex);
        }
    }

    public boolean existeDato(String nombreColumna, String valor) {
        boolean existe = false;
        String sql = "SELECT COUNT(*) FROM Registro_usuarios WHERE " + nombreColumna + " = ?";
        try {
            con = Conexion.getInstancia().conectar();
            ps = con.prepareStatement(sql);
            ps.setString(1, valor);
            rs = ps.executeQuery();
            if (rs.next()) {
                existe = rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error al validar duplicado: " + e.getMessage());
        } finally {
            // Asegúrate de tener tu método para cerrar conexión
            cerrarRecursos(con);
        }
        return existe;
    }

    public boolean rolDisponible(String rol) {
        boolean disponible = true;

        try {
            con = Conexion.getInstancia().conectar();

            int limite = 0;

            switch (rol) {
                case "Creador":
                    limite = 3;
                    break;

                case "Superadministrador":
                case "Gerente":
                case "Administrador TI":
                    limite = 1;
                    break;

                default:
                    return true;
            }

            String sql = "SELECT COUNT(*) FROM Registro_usuarios WHERE tipo_usuario = ?";

            ps = con.prepareStatement(sql);
            ps.setString(1, rol);

            rs = ps.executeQuery();

            if (rs.next()) {
                int cantidad = rs.getInt(1);

                if (cantidad >= limite) {
                    disponible = false;
                }
            }

        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "Error al validar rol", e);
        } finally {
            cerrarRecursos(con);
        }

        return disponible;
    }
}
