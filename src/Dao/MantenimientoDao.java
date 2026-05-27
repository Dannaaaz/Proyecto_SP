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

    public MantenimientoDao() {
        CON = Conexion.getInstancia();
    }

    // ✅ LISTAR
    @Override
    public List<Mantenimiento> listar(String texto, int totalPorPagina, int numPagina) {

        List<Mantenimiento> registros = new ArrayList<>();

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT "
                    + "m.ID_mantenimientoEquipo, "
                    + "ei.ID_equipoIndividual, "
                    + "e.nombre_equipo, "
                    + "ei.codigo, "
                    + "m.estado, "
                    + "m.descripcion, "
                    + "m.solucion, "
                    + "m.fecha_ingreso, "
                    + "m.fecha_reparacion "
                    + "FROM Mantenimiento_equipo m "
                    + "INNER JOIN Equipo_individual ei "
                    + "ON m.ID_equipoIndividual = ei.ID_equipoIndividual "
                    + "INNER JOIN Equipo e "
                    + "ON ei.ID_equipo = e.ID_equipo "
                    + "WHERE m.estado LIKE ? "
                    + "ORDER BY m.ID_mantenimientoEquipo DESC "
                    + "LIMIT ? OFFSET ?"
            );

            ps.setString(1, "%" + texto + "%");
            ps.setInt(2, totalPorPagina);
            ps.setInt(3, (numPagina - 1) * totalPorPagina);

            rs = ps.executeQuery();

            while (rs.next()) {

                Mantenimiento m = new Mantenimiento();

                m.setIdMantenimiento(
                        rs.getInt("ID_mantenimientoEquipo")
                );

                // 🔥 IMPORTANTE
                m.setIdEquipo(
                        rs.getInt("ID_equipoIndividual")
                );

                String nombreEquipo
                        = rs.getString("nombre_equipo");

                String codigo
                        = rs.getString("codigo");

                m.setNombreEquipo(
                        nombreEquipo + " - " + codigo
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

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error al listar mantenimientos: "
                    + e.getMessage()
            );

        } finally {

            CON.desconectar();
        }

        return registros;
    }

    // ✅ LISTAR EQUIPOS PARA COMBO
    public List<String> listarEquiposDisponibles() {

        List<String> registros = new ArrayList<>();

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT "
                    + "e.nombre_equipo, "
                    + "ei.codigo "
                    + "FROM Equipo_individual ei "
                    + "INNER JOIN Equipo e "
                    + "ON ei.ID_equipo = e.ID_equipo "
                    + "WHERE ei.estado='DISPONIBLE' "
                    + "OR ei.estado='MANTENIMIENTO' "
                    + "ORDER BY e.nombre_equipo ASC"
            );

            rs = ps.executeQuery();

            while (rs.next()) {

                String texto = rs.getString("nombre_equipo")
                        + " - "
                        + rs.getString("codigo");

                registros.add(texto);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            CON.desconectar();
        }

        return registros;
    }

    // ✅ INSERTAR
    @Override
    public boolean insertar(Mantenimiento m) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "INSERT INTO Mantenimiento_equipo "
                    + "(ID_equipoIndividual, estado, descripcion, solucion) "
                    + "VALUES (?, ?, ?, ?)"
            );

            ps.setInt(1, m.getIdEquipo());

            ps.setString(2, m.getEstado());

            ps.setString(3, m.getDescripcion());

            ps.setString(4, m.getSolucion());

            resp = ps.executeUpdate() > 0;

            ps.close();

            PreparedStatement ps2
                    = CON.conectar().prepareStatement(
                            "UPDATE Equipo_individual "
                            + "SET estado='MANTENIMIENTO' "
                            + "WHERE ID_equipoIndividual=?"
                    );

            ps2.setInt(1, m.getIdEquipo());

            ps2.executeUpdate();

            ps2.close();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error al registrar mantenimiento: "
                    + e.getMessage()
            );

        } finally {

            CON.desconectar();
        }

        return resp;
    }

    // ✅ ACTUALIZAR
    @Override
    public boolean actualizar(Mantenimiento m) {

        resp = false;

        try {

            PreparedStatement psEstado
                    = CON.conectar().prepareStatement(
                            "SELECT ID_equipoIndividual "
                            + "FROM Mantenimiento_equipo "
                            + "WHERE ID_mantenimientoEquipo=?"
                    );

            psEstado.setInt(1, m.getIdMantenimiento());

            ResultSet rsEstado = psEstado.executeQuery();

            int idEquipoIndividual = 0;

            if (rsEstado.next()) {

                idEquipoIndividual
                        = rsEstado.getInt("ID_equipoIndividual");
            }

            rsEstado.close();

            psEstado.close();

            PreparedStatement psValidar
                    = CON.conectar().prepareStatement(
                            "SELECT estado "
                            + "FROM Equipo_individual "
                            + "WHERE ID_equipoIndividual=?"
                    );

            psValidar.setInt(1, idEquipoIndividual);

            ResultSet rsValidar
                    = psValidar.executeQuery();

            String estadoEquipo = "";

            if (rsValidar.next()) {

                estadoEquipo
                        = rsValidar.getString("estado");
            }

            rsValidar.close();

            psValidar.close();

            if (m.getEstado().equals("REPARADO")
                    && estadoEquipo.equals("DISPONIBLE")) {

                JOptionPane.showMessageDialog(
                        null,
                        "No puedes marcar como REPARADO "
                        + "un equipo que ya está DISPONIBLE."
                );

                return false;
            }

            ps = CON.conectar().prepareStatement(
                    "UPDATE Mantenimiento_equipo SET "
                    + "estado=?, "
                    + "descripcion=?, "
                    + "solucion=?, "
                    + "fecha_reparacion=? "
                    + "WHERE ID_mantenimientoEquipo=?"
            );

            ps.setString(1, m.getEstado());

            ps.setString(2, m.getDescripcion());

            ps.setString(3, m.getSolucion());

            ps.setTimestamp(4, m.getFechaReparacion());

            ps.setInt(5, m.getIdMantenimiento());

            resp = ps.executeUpdate() > 0;

            ps.close();

            if (m.getEstado().equals("REPARADO")) {

                PreparedStatement ps3
                        = CON.conectar().prepareStatement(
                                "UPDATE Equipo_individual "
                                + "SET estado='DISPONIBLE' "
                                + "WHERE ID_equipoIndividual=? "
                                + "AND estado='MANTENIMIENTO'"
                        );

                ps3.setInt(1, idEquipoIndividual);

                ps3.executeUpdate();

                ps3.close();
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error al actualizar mantenimiento: "
                    + e.getMessage()
            );

        } finally {

            CON.desconectar();
        }

        return resp;
    }

    // ✅ DESACTIVAR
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

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error al cancelar mantenimiento"
            );

        } finally {

            CON.desconectar();
        }

        return resp;
    }

    // ✅ ACTIVAR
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

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error al activar mantenimiento"
            );

        } finally {

            CON.desconectar();
        }

        return resp;
    }

    // ✅ TOTAL
    @Override
    public int total() {

        int total = 0;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT COUNT(*) "
                    + "FROM Mantenimiento_equipo"
            );

            rs = ps.executeQuery();

            if (rs.next()) {

                total = rs.getInt(1);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            CON.desconectar();
        }

        return total;
    }

    // ✅ EXISTE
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

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            CON.desconectar();
        }

        return resp;
    }
}
