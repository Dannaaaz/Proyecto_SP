package Dao;

import Conexion.Conexion;
import entidades.Multa;
import interfaces.CrudMultaInterface;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class MultaDao implements CrudMultaInterface<Multa> {

    private final Conexion CON;
    private PreparedStatement ps;
    private ResultSet rs;
    private boolean resp;

    public MultaDao() {

        CON = Conexion.getInstancia();
    }

    @Override
    public List<Multa> listar(
            String texto,
            int totalPorPagina,
            int numPagina
    ) {

        List<Multa> registros = new ArrayList<>();

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT "
                    + "m.ID_multa, "
                    + "m.ID_prestamo, "
                    + "m.tipo_multa, "
                    + "m.descripcion, "
                    + "m.valor_multa, "
                    + "m.estado_multa, "
                    + "m.fecha_generacion, "
                    + "m.fecha_pago, "
                    + "e.nombre_equipo, "
                    + "ei.codigo "
                    + "FROM Multa m "
                    + "INNER JOIN Prestamo p "
                    + "ON m.ID_prestamo = p.ID_prestamo "
                    + "INNER JOIN Equipo_individual ei "
                    + "ON p.ID_equipoIndividual = ei.ID_equipoIndividual "
                    + "INNER JOIN Equipo e "
                    + "ON ei.ID_equipo = e.ID_equipo "
                    + "INNER JOIN Registro_usuarios r "
                    + "ON p.ID_registroUsuario = r.ID_registroUsuario "
                    + "WHERE r.nombre LIKE ? "
                    + "ORDER BY m.ID_multa ASC "
                    + "LIMIT ? OFFSET ?"
            );

            ps.setString(
                    1,
                    "%" + texto + "%"
            );

            ps.setInt(2, totalPorPagina);

            ps.setInt(3, (numPagina - 1) * totalPorPagina);

            rs = ps.executeQuery();

            while (rs.next()) {

                Multa m = new Multa(
                        rs.getInt("ID_multa"),
                        rs.getInt("ID_prestamo"),
                        rs.getString("tipo_multa"),
                        rs.getString("descripcion"),
                        rs.getDouble("valor_multa"),
                        rs.getString("estado_multa"),
                        rs.getTimestamp("fecha_generacion"),
                        rs.getTimestamp("fecha_pago")
                );

                // EQUIPO
                m.setNombreEquipo(
                        rs.getString("nombre_equipo")
                );

                m.setCodigoEquipo(
                        rs.getString("codigo")
                );

                registros.add(m);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            this.desconectar();
        }

        return registros;
    }

    @Override
    public boolean insertar(Multa obj) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "INSERT INTO Multa "
                    + "(ID_prestamo, tipo_multa, descripcion, "
                    + "valor_multa, estado_multa, fecha_pago) "
                    + "VALUES (?, ?, ?, ?, ?, ?)"
            );

            ps.setInt(
                    1,
                    obj.getIdPrestamo()
            );

            ps.setString(
                    2,
                    obj.getTipoMulta()
            );

            ps.setString(
                    3,
                    obj.getDescripcion()
            );

            ps.setDouble(
                    4,
                    obj.getValorMulta()
            );

            ps.setString(
                    5,
                    obj.getEstadoMulta()
            );

            // ✅ FECHA PAGO
            ps.setTimestamp(
                    6,
                    obj.getFechaPago()
            );

            if (ps.executeUpdate() > 0) {

                resp = true;
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            this.desconectar();
        }

        return resp;
    }

    @Override
    public boolean editar(Multa obj) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "UPDATE Multa SET "
                    + "ID_prestamo=?, "
                    + "tipo_multa=?, "
                    + "descripcion=?, "
                    + "valor_multa=?, "
                    + "estado_multa=?, "
                    + "fecha_pago=? "
                    + "WHERE ID_multa=?"
            );

            ps.setInt(
                    1,
                    obj.getIdPrestamo()
            );

            ps.setString(
                    2,
                    obj.getTipoMulta()
            );

            ps.setString(
                    3,
                    obj.getDescripcion()
            );

            ps.setDouble(
                    4,
                    obj.getValorMulta()
            );

            ps.setString(
                    5,
                    obj.getEstadoMulta()
            );

            // ✅ FECHA PAGO
            ps.setTimestamp(
                    6,
                    obj.getFechaPago()
            );

            ps.setInt(
                    7,
                    obj.getIdMulta()
            );

            if (ps.executeUpdate() > 0) {

                resp = true;
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            this.desconectar();
        }

        return resp;
    }

    @Override
    public boolean eliminar(int id) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "DELETE FROM Multa WHERE ID_multa=?"
            );

            ps.setInt(1, id);

            if (ps.executeUpdate() > 0) {

                resp = true;
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            this.desconectar();
        }

        return resp;
    }

    @Override
    public boolean pagar(int id) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "UPDATE Multa SET "
                    + "estado_multa='PAGADO', "
                    + "fecha_pago=? "
                    + "WHERE ID_multa=?"
            );

            ps.setTimestamp(
                    1,
                    new Timestamp(System.currentTimeMillis())
            );

            ps.setInt(2, id);

            if (ps.executeUpdate() > 0) {

                resp = true;
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            this.desconectar();
        }

        return resp;
    }

    @Override
    public int total() {

        int totalRegistros = 0;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT COUNT(ID_multa) FROM Multa"
            );

            rs = ps.executeQuery();

            if (rs.next()) {

                totalRegistros = rs.getInt(1);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            this.desconectar();
        }

        return totalRegistros;
    }

    @Override
    public boolean existe(String texto) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT tipo_multa "
                    + "FROM Multa "
                    + "WHERE tipo_multa=?"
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

            this.desconectar();
        }

        return resp;
    }

    public String obtenerNombreUsuario(int idPrestamo) {

        String nombre = "";

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT r.nombre "
                    + "FROM Prestamo p "
                    + "INNER JOIN Registro_usuarios r "
                    + "ON p.ID_registroUsuario = r.ID_registroUsuario "
                    + "WHERE p.ID_prestamo=?"
            );

            ps.setInt(1, idPrestamo);

            rs = ps.executeQuery();

            if (rs.next()) {

                nombre = rs.getString("nombre");
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            this.desconectar();
        }

        return nombre;
    }

    public String obtenerCorreoUsuario(int idMulta) {

        String correo = "";

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT r.correo "
                    + "FROM Multa m "
                    + "INNER JOIN Prestamo p "
                    + "ON m.ID_prestamo = p.ID_prestamo "
                    + "INNER JOIN Registro_usuarios r "
                    + "ON p.ID_registroUsuario = r.id_registroUsuario "
                    + "WHERE m.ID_multa=?"
            );

            ps.setInt(1, idMulta);

            rs = ps.executeQuery();

            if (rs.next()) {

                correo = rs.getString("correo");

            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            this.desconectar();
        }

        return correo;
    }

    private void desconectar() {

        ps = null;
        rs = null;

        CON.desconectar();
    }
}
