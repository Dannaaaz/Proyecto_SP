/*
    Clase PrestamoDao
 */
package Dao;

import java.sql.Connection;
import Conexion.Conexion;
import entidades.Prestamo;
import interfaces.CrudPrestamoInterface;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import java.sql.Timestamp;

public class PrestamoDao implements CrudPrestamoInterface<Prestamo> {

    private final Conexion CON;
    private PreparedStatement ps;
    private ResultSet rs;
    private boolean resp;

    public PrestamoDao() {
        CON = Conexion.getInstancia();
    }

    @Override
    public List<Prestamo> listar(String texto, int totalPorPagina, int numPagina) {

        List<Prestamo> registros = new ArrayList<>();

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT p.ID_prestamo, p.ID_equipo, e.nombre_equipo, "
                    + "p.ID_registroUsuario, u.nombre, p.hora_prestamo, "
                    + "p.hora_limite_devolucion, p.fecha_devolucion, p.estado_prestamo, "
                    + "p.estado_equipo_devuelto "
                    + "FROM Prestamo p "
                    + "INNER JOIN Equipo e ON p.ID_equipo = e.ID_equipo "
                    + "INNER JOIN Registro_usuarios u ON p.ID_registroUsuario = u.ID_registroUsuario "
                    + "WHERE e.nombre_equipo LIKE ? OR u.nombre LIKE ? "
                    + "ORDER BY p.ID_prestamo DESC LIMIT ?, ?"
            );

            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");

            ps.setInt(3, (numPagina - 1) * totalPorPagina);
            ps.setInt(4, totalPorPagina);

            rs = ps.executeQuery();

            while (rs.next()) {

                Prestamo obj = new Prestamo();

                obj.setIdPrestamo(rs.getInt(1));
                obj.setIdEquipo(rs.getInt(2));
                obj.setNombreEquipo(rs.getString(3));
                obj.setIdRegistroUsuario(rs.getInt(4));
                obj.setNombreUsuario(rs.getString(5));
                obj.setHoraPrestamo(rs.getTimestamp(6));
                obj.setHoraLimiteDevolucion(rs.getTimestamp(7));
                obj.setFechaDevolucion(rs.getTimestamp(8));
                obj.setEstadoPrestamo(rs.getString(9));
                obj.setEstadoEquipoDevuelto(rs.getString(10));

                registros.add(obj);
            }

            ps.close();
            rs.close();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, "Error en listar: " + e.getMessage());

        } finally {

            ps = null;
            rs = null;
            CON.desconectar();
        }

        return registros;
    }

    @Override
    public boolean insertar(Prestamo obj) {

        resp = false;
        Connection conn = null;

        try {

            conn = CON.conectar();
            conn.setAutoCommit(false);

            // VALIDAR SI YA TIENE PRÉSTAMO ACTIVO
            ps = conn.prepareStatement(
                    "SELECT 1 FROM Prestamo "
                    + "WHERE ID_registroUsuario = ? "
                    + "AND estado_prestamo = 'ACTIVO' "
                    + "LIMIT 1"
            );

            ps.setInt(1, obj.getIdRegistroUsuario());

            rs = ps.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(null,
                        "El usuario ya tiene un préstamo activo.");

                conn.rollback();
                return false;
            }

            // INSERTAR PRÉSTAMO
            ps = conn.prepareStatement(
                    "INSERT INTO Prestamo "
                    + "(ID_equipo, ID_registroUsuario, hora_prestamo, "
                    + "hora_limite_devolucion, estado_prestamo) "
                    + "VALUES (?,?,NOW(),DATE_ADD(NOW(), INTERVAL 4 HOUR), ?)"
            );

            ps.setInt(1, obj.getIdEquipo());
            ps.setInt(2, obj.getIdRegistroUsuario());
            ps.setString(3, "ACTIVO");

            int filasPrestamo = ps.executeUpdate();

            // BAJAR STOCK
            ps = conn.prepareStatement(
                    "UPDATE Equipo "
                    + "SET cantidad = cantidad - 1, "
                    + "estado = CASE "
                    + "WHEN cantidad - 1 <= 0 THEN 'INACTIVO' "
                    + "ELSE 'DISPONIBLE' "
                    + "END "
                    + "WHERE ID_equipo = ?"
            );

            ps.setInt(1, obj.getIdEquipo());

            int filasEquipo = ps.executeUpdate();

            if (filasPrestamo == 1 && filasEquipo == 1) {

                conn.commit();
                resp = true;

            } else {

                conn.rollback();
            }

        } catch (SQLException e) {

            try {

                if (conn != null) {
                    conn.rollback();
                }

                JOptionPane.showMessageDialog(null,
                        "Error en transacción: " + e.getMessage());

            } catch (SQLException ex) {

                Logger.getLogger(PrestamoDao.class.getName())
                        .log(Level.SEVERE, null, ex);
            }

        } finally {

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

                Logger.getLogger(PrestamoDao.class.getName())
                        .log(Level.SEVERE, null, ex);
            }
        }

        return resp;
    }

    @Override
    public boolean devolver(int id, String estadoEquipo) {

        resp = false;
        Connection conn = null;

        try {

            conn = CON.conectar();
            conn.setAutoCommit(false);

            int idEquipo = 0;
            Timestamp horaLimite = null;

            // OBTENER DATOS DEL PRÉSTAMO
            ps = conn.prepareStatement(
                    "SELECT ID_equipo, hora_limite_devolucion "
                    + "FROM Prestamo "
                    + "WHERE ID_prestamo=?"
            );

            ps.setInt(1, id);

            rs = ps.executeQuery();

            if (rs.next()) {

                idEquipo = rs.getInt("ID_equipo");
                horaLimite = rs.getTimestamp("hora_limite_devolucion");
            }

            if (idEquipo == 0) {

                conn.rollback();

                JOptionPane.showMessageDialog(null,
                        "No se encontró el préstamo");

                return false;
            }

            // ACTUALIZAR PRÉSTAMO
            ps = conn.prepareStatement(
                    "UPDATE Prestamo "
                    + "SET estado_prestamo='DEVUELTO', "
                    + "fecha_devolucion=NOW(), "
                    + "estado_equipo_devuelto=? "
                    + "WHERE ID_prestamo=?"
            );

            ps.setString(1, estadoEquipo);
            ps.setInt(2, id);

            int filasP = ps.executeUpdate();

            int filasE = 0;

            // SI EL EQUIPO ESTÁ BUENO
            if (estadoEquipo.equalsIgnoreCase("BUENO")) {

                ps = conn.prepareStatement(
                        "UPDATE Equipo "
                        + "SET cantidad = cantidad + 1, "
                        + "estado='DISPONIBLE' "
                        + "WHERE ID_equipo=?"
                );

                ps.setInt(1, idEquipo);

                filasE = ps.executeUpdate();

            } // SI EL EQUIPO ESTÁ DAÑADO
            else if (estadoEquipo.equalsIgnoreCase("DAÑADO")) {

                // INSERTAR EN MANTENIMIENTO
                ps = conn.prepareStatement(
                        "INSERT INTO Mantenimiento_equipo "
                        + "(ID_equipo, estado) "
                        + "VALUES (?, 'PENDIENTE')"
                );

                ps.setInt(1, idEquipo);

                ps.executeUpdate();

                // CREAR MULTA POR DAÑO
                ps = conn.prepareStatement(
                        "INSERT INTO Multa "
                        + "(ID_prestamo, tipo_multa, descripcion, "
                        + "valor_multa, estado_multa) "
                        + "VALUES (?, ?, ?, ?, ?)"
                );

                ps.setInt(1, id);
                ps.setString(2, "Daño equipo");
                ps.setString(3,
                        "Multa generada automáticamente por daño en el equipo.");
                ps.setDouble(4, 0);
                ps.setString(5, "PENDIENTE");

                ps.executeUpdate();

                filasE = 1;
            }

            // VALIDAR RETRASO
            if (horaLimite != null) {

                Timestamp ahora = new Timestamp(System.currentTimeMillis());

                if (ahora.after(horaLimite)) {

                    long diferencia = ahora.getTime() - horaLimite.getTime();

                    long horasRetraso = diferencia / (1000 * 60 * 60);

                    double valorMulta;

                    if (horasRetraso < 2) {

                        valorMulta = 5000;

                    } else if (horasRetraso <= 4) {

                        valorMulta = 15000;

                    } else {

                        valorMulta = 30000;
                    }

                    // INSERTAR MULTA POR RETRASO
                    ps = conn.prepareStatement(
                            "INSERT INTO Multa "
                            + "(ID_prestamo, tipo_multa, descripcion, "
                            + "valor_multa, estado_multa) "
                            + "VALUES (?, ?, ?, ?, ?)"
                    );

                    ps.setInt(1, id);
                    ps.setString(2, "Retraso");
                    ps.setString(3,
                            "Multa generada automáticamente por retraso en la devolución.");
                    ps.setDouble(4, valorMulta);
                    ps.setString(5, "PENDIENTE");

                    ps.executeUpdate();
                }
            }

            if (filasP == 1 && filasE == 1) {

                conn.commit();
                resp = true;

            } else {

                conn.rollback();
            }

        } catch (SQLException e) {

            try {

                if (conn != null) {
                    conn.rollback();
                }

            } catch (SQLException ex) {
            }

            JOptionPane.showMessageDialog(null, e.getMessage());

        } finally {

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
            }
        }

        return resp;
    }

    @Override
    public int total() {

        int totalRegistros = 0;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT COUNT(ID_prestamo) FROM Prestamo"
            );

            rs = ps.executeQuery();

            if (rs.next()) {
                totalRegistros = rs.getInt(1);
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

        return totalRegistros;
    }

    @Override
    public boolean existe(String texto) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT cantidad FROM Equipo WHERE ID_equipo=?"
            );

            ps.setString(1, texto);

            rs = ps.executeQuery();

            if (rs.next()) {

                int cantidad = rs.getInt("cantidad");

                if (cantidad <= 0) {
                    resp = true;
                }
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

    public int obtenerEquipoDisponiblePorTipo(String tipoEquipo) {

        int idEquipo = 0;

        try {

            String sql = "SELECT ID_equipo FROM Equipo "
                    + "WHERE estado = 'DISPONIBLE' "
                    + "AND cantidad > 0 "
                    + "AND descripcion = ? "
                    + "ORDER BY RAND() LIMIT 1";

            ps = CON.conectar().prepareStatement(sql);

            ps.setString(1, tipoEquipo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                idEquipo = rs.getInt("ID_equipo");
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }

        return idEquipo;
    }

    public boolean actualizarEquipoPrestamo(int idPrestamo, int nuevoIdEquipo) {

        boolean resp = false;
        Connection conn = null;

        try {

            conn = CON.conectar();
            conn.setAutoCommit(false);

            int idEquipoAnterior = 0;

            // OBTENER EQUIPO ACTUAL
            ps = conn.prepareStatement(
                    "SELECT ID_equipo "
                    + "FROM Prestamo "
                    + "WHERE ID_prestamo=?"
            );

            ps.setInt(1, idPrestamo);

            rs = ps.executeQuery();

            if (rs.next()) {

                idEquipoAnterior = rs.getInt("ID_equipo");
            }

            // DEVOLVER EQUIPO ANTERIOR
            ps = conn.prepareStatement(
                    "UPDATE Equipo "
                    + "SET cantidad = cantidad + 1, "
                    + "estado='DISPONIBLE' "
                    + "WHERE ID_equipo=?"
            );

            ps.setInt(1, idEquipoAnterior);

            ps.executeUpdate();

            // DESCONTAR NUEVO EQUIPO
            ps = conn.prepareStatement(
                    "UPDATE Equipo "
                    + "SET cantidad = cantidad - 1, "
                    + "estado = CASE "
                    + "WHEN cantidad - 1 <= 0 THEN 'INACTIVO' "
                    + "ELSE 'DISPONIBLE' "
                    + "END "
                    + "WHERE ID_equipo=?"
            );

            ps.setInt(1, nuevoIdEquipo);

            ps.executeUpdate();

            // ACTUALIZAR PRÉSTAMO
            ps = conn.prepareStatement(
                    "UPDATE Prestamo "
                    + "SET ID_equipo=? "
                    + "WHERE ID_prestamo=?"
            );

            ps.setInt(1, nuevoIdEquipo);
            ps.setInt(2, idPrestamo);

            int filas = ps.executeUpdate();

            if (filas == 1) {

                conn.commit();
                resp = true;

            } else {

                conn.rollback();
            }

        } catch (Exception e) {

            try {

                if (conn != null) {
                    conn.rollback();
                }

            } catch (Exception ex) {
            }

            System.out.println(e.getMessage());

        } finally {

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

            } catch (Exception e) {
            }
        }

        return resp;
    }

    @Override
    public boolean actualizar(Prestamo obj) {
        return false;
    }

    @Override
    public boolean activar(int id) {
        return false;
    }
}