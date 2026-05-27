package Dao;

import Conexion.Conexion;
import entidades.Mantenimiento;
import interfaces.CrudPaginadoInterface;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class MantenimientoDao implements CrudPaginadoInterface<Mantenimiento> {

    private final Conexion CON;
    private PreparedStatement ps;
    private ResultSet rs;
    private boolean resp;

    // Constructor
    public MantenimientoDao() {

        CON = Conexion.getInstancia();
    }

    // LISTAR MANTENIMIENTOS
    @Override
    public List<Mantenimiento> listar(
            String texto,
            int totalPorPagina,
            int numPagina
    ) {

        List<Mantenimiento> registros = new ArrayList<>();

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT "
                    + "m.ID_mantenimientoEquipo, "
                    + "m.ID_equipo, "
                    + "e.nombre_equipo, "
                    + "m.estado, "
                    + "m.descripcion, "
                    + "m.solucion, "
                    + "m.fecha_ingreso, "
                    + "m.fecha_reparacion "
                    + "FROM Mantenimiento_equipo m "
                    + "INNER JOIN Equipo e "
                    + "ON m.ID_equipo = e.ID_equipo "
                    + "WHERE m.estado LIKE ? "
                    + "ORDER BY m.ID_mantenimientoEquipo DESC "
                    + "LIMIT ?, ?"
            );

            ps.setString(1, "%" + texto + "%");

            ps.setInt(
                    2,
                    (numPagina - 1) * totalPorPagina
            );

            ps.setInt(3, totalPorPagina);

            rs = ps.executeQuery();

            while (rs.next()) {

                Mantenimiento m = new Mantenimiento();

                m.setIdMantenimiento(
                        rs.getInt("ID_mantenimientoEquipo")
                );

                m.setIdEquipo(
                        rs.getInt("ID_equipo")
                );

                // Nombre del equipo
                m.setNombreEquipo(
                        rs.getString("nombre_equipo")
                );

                m.setEstado(
                        rs.getString("estado")
                );

                m.setDescripcion(
                        rs.getString("descripcion")
                );

                m.setSolucion(
                        rs.getString("solucion")
                );

                m.setFechaIngreso(
                        rs.getTimestamp("fecha_ingreso")
                );

                m.setFechaReparacion(
                        rs.getTimestamp("fecha_reparacion")
                );

                registros.add(m);
            }

            ps.close();
            rs.close();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error al listar mantenimientos: "
                    + e.getMessage()
            );

        } finally {

            ps = null;
            rs = null;

            CON.desconectar();
        }

        return registros;
    }

    // INSERTAR MANTENIMIENTO
    @Override
    public boolean insertar(Mantenimiento m) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "INSERT INTO Mantenimiento_equipo "
                    + "(ID_equipo, estado, descripcion, solucion) "
                    + "VALUES (?, ?, ?, ?)"
            );

            ps.setInt(
                    1,
                    m.getIdEquipo()
            );

            ps.setString(
                    2,
                    m.getEstado()
            );

            ps.setString(
                    3,
                    m.getDescripcion()
            );

            ps.setString(
                    4,
                    m.getSolucion()
            );

            resp = ps.executeUpdate() > 0;

            ps.close();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error al registrar mantenimiento: "
                    + e.getMessage()
            );

        } finally {

            ps = null;

            CON.desconectar();
        }

        return resp;
    }

    // ACTUALIZAR MANTENIMIENTO
    @Override
    public boolean actualizar(Mantenimiento m) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "UPDATE Mantenimiento_equipo SET "
                    + "estado=?, "
                    + "descripcion=?, "
                    + "solucion=?, "
                    + "fecha_reparacion=? "
                    + "WHERE ID_mantenimientoEquipo=?"
            );

            ps.setString(
                    1,
                    m.getEstado()
            );

            ps.setString(
                    2,
                    m.getDescripcion()
            );

            ps.setString(
                    3,
                    m.getSolucion()
            );

            ps.setTimestamp(
                    4,
                    m.getFechaReparacion()
            );

            ps.setInt(
                    5,
                    m.getIdMantenimiento()
            );

            resp = ps.executeUpdate() > 0;

            ps.close();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error al actualizar mantenimiento: "
                    + e.getMessage()
            );

        } finally {

            ps = null;

            CON.desconectar();
        }

        return resp;
    }

    // DESACTIVAR MANTENIMIENTO
    @Override
    public boolean desactivar(int id) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "UPDATE Mantenimiento_equipo "
                    + "SET estado='CANCELADO' "
                    + "WHERE ID_mantenimientoEquipo=?"
            );

            ps.setInt(1, id);

            resp = ps.executeUpdate() > 0;

            ps.close();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error al cancelar mantenimiento"
            );

        } finally {

            ps = null;

            CON.desconectar();
        }

        return resp;
    }

    // ACTIVAR MANTENIMIENTO
    @Override
    public boolean activar(int id) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "UPDATE Mantenimiento_equipo "
                    + "SET estado='PENDIENTE' "
                    + "WHERE ID_mantenimientoEquipo=?"
            );

            ps.setInt(1, id);

            resp = ps.executeUpdate() > 0;

            ps.close();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error al activar mantenimiento"
            );

        } finally {

            ps = null;

            CON.desconectar();
        }

        return resp;
    }

    // TOTAL DE REGISTROS
    @Override
    public int total() {

        int total = 0;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT COUNT(ID_mantenimientoEquipo) "
                    + "FROM Mantenimiento_equipo"
            );

            rs = ps.executeQuery();

            if (rs.next()) {

                total = rs.getInt(1);
            }

            ps.close();
            rs.close();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            ps = null;
            rs = null;

            CON.desconectar();
        }

        return total;
    }

    // VERIFICAR EXISTENCIA
    @Override
    public boolean existe(String texto) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT ID_mantenimientoEquipo "
                    + "FROM Mantenimiento_equipo "
                    + "WHERE descripcion=?"
            );

            ps.setString(1, texto);

            rs = ps.executeQuery();

            if (rs.next()) {

                resp = true;
            }

            ps.close();
            rs.close();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            ps = null;
            rs = null;

            CON.desconectar();
        }

        return resp;
    }
}
