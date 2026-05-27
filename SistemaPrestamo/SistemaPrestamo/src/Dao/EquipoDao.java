package Dao;

import Conexion.Conexion;
import entidades.Equipo;
import interfaces.CrudPaginadoInterface;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

public class EquipoDao implements CrudPaginadoInterface<Equipo> {

    private final Conexion CON;
    private PreparedStatement ps;
    private ResultSet rs;
    private boolean resp;

    public EquipoDao() {
        CON = Conexion.getInstancia();
    }

    @Override
    public List<Equipo> listar(String texto, int totalPorPagina, int numPagina) {

        List<Equipo> registros = new ArrayList<>();

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT * FROM Equipo WHERE nombre_equipo LIKE ? "
                    + "ORDER BY ID_equipo ASC LIMIT ? OFFSET ?"
            );

            ps.setString(1, "%" + texto + "%");

            ps.setInt(2, totalPorPagina);

            ps.setInt(3, (numPagina - 1) * totalPorPagina);

            rs = ps.executeQuery();

            while (rs.next()) {

                registros.add(new Equipo(

                        rs.getInt("ID_equipo"),

                        rs.getString("nombre_equipo"),

                        rs.getString("descripcion"),

                        rs.getString("estado"),

                        rs.getInt("cantidad"),

                        rs.getInt("cantidad_inicial")
                ));
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());

        } finally {

            this.desconectar();
        }

        return registros;
    }

    @Override
    public boolean insertar(Equipo obj) {

        resp = false;

        try {

            String estado = (obj.getCantidad() <= 0)
                    ? "INACTIVO"
                    : "DISPONIBLE";

            ps = CON.conectar().prepareStatement(
                    "INSERT INTO Equipo "
                    + "(nombre_equipo, descripcion, estado, cantidad, cantidad_inicial) "
                    + "VALUES (?, ?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, obj.getNombreEquipo());

            ps.setString(2, obj.getDescripcion());

            ps.setString(3, estado);

            ps.setInt(4, obj.getCantidad());

            ps.setInt(5, obj.getCantidadInicial());

            if (ps.executeUpdate() > 0) {

                rs = ps.getGeneratedKeys();

                if (rs.next()) {

                    int idEquipoGenerado = rs.getInt(1);

                    crearEquiposIndividuales(
                            idEquipoGenerado,
                            obj.getNombreEquipo(),
                            obj.getCantidad()
                    );
                }

                resp = true;
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());

        } finally {

            this.desconectar();
        }

        return resp;
    }

    @Override
    public boolean actualizar(Equipo obj) {

        resp = false;

        try {

            String estado = (obj.getCantidad() <= 0)
                    ? "INACTIVO"
                    : "DISPONIBLE";

            ps = CON.conectar().prepareStatement(
                    "UPDATE Equipo SET "
                    + "nombre_equipo=?, "
                    + "descripcion=?, "
                    + "cantidad=?, "
                    + "estado=? "
                    + "WHERE ID_equipo=?"
            );

            ps.setString(1, obj.getNombreEquipo());

            ps.setString(2, obj.getDescripcion());

            ps.setInt(3, obj.getCantidad());

            ps.setString(4, estado);

            ps.setInt(5, obj.getIdEquipo());

            if (ps.executeUpdate() > 0) {

                resp = true;
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());

        } finally {

            this.desconectar();
        }

        return resp;
    }

    private void crearEquiposIndividuales(
            int idEquipo,
            String nombreEquipo,
            int cantidad
    ) {

        String prefijo = nombreEquipo
                .substring(0, 2)
                .toUpperCase();

        String sql = "INSERT INTO Equipo_individual "
                + "(ID_equipo, codigo, estado) "
                + "VALUES (?, ?, 'DISPONIBLE')";

        try (
                Connection con = CON.conectar();
                PreparedStatement psLocal = con.prepareStatement(sql)
        ) {

            for (int i = 1; i <= cantidad; i++) {

                String codigo = prefijo + "-"
                        + String.format("%03d", i);

                psLocal.setInt(1, idEquipo);

                psLocal.setString(2, codigo);

                psLocal.executeUpdate();
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public boolean sumarCantidad(int id, int cantidadSumar) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT cantidad FROM Equipo WHERE ID_equipo=?"
            );

            ps.setInt(1, id);

            rs = ps.executeQuery();

            if (rs.next()) {

                int nuevaCantidad =
                        rs.getInt("cantidad") + cantidadSumar;

                String estado =
                        nuevaCantidad <= 0
                        ? "INACTIVO"
                        : "DISPONIBLE";

                ps = CON.conectar().prepareStatement(
                        "UPDATE Equipo SET cantidad=?, estado=? "
                        + "WHERE ID_equipo=?"
                );

                ps.setInt(1, nuevaCantidad);

                ps.setString(2, estado);

                ps.setInt(3, id);

                if (ps.executeUpdate() > 0) {

                    resp = true;
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());

        } finally {

            this.desconectar();
        }

        return resp;
    }

    public Equipo obtenerPorNombre(String nombre) {

        Equipo obj = null;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT * FROM Equipo WHERE nombre_equipo=?"
            );

            ps.setString(1, nombre);

            rs = ps.executeQuery();

            if (rs.next()) {

                obj = new Equipo(

                        rs.getInt("ID_equipo"),

                        rs.getString("nombre_equipo"),

                        rs.getString("descripcion"),

                        rs.getString("estado"),

                        rs.getInt("cantidad"),

                        rs.getInt("cantidad_inicial")
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());

        } finally {

            this.desconectar();
        }

        return obj;
    }

    public Equipo obtenerPorId(int id) {

        Equipo obj = null;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT * FROM Equipo WHERE ID_equipo=?"
            );

            ps.setInt(1, id);

            rs = ps.executeQuery();

            if (rs.next()) {

                obj = new Equipo();

                obj.setIdEquipo(
                        rs.getInt("ID_equipo")
                );

                obj.setNombreEquipo(
                        rs.getString("nombre_equipo")
                );

                obj.setDescripcion(
                        rs.getString("descripcion")
                );

                obj.setCantidad(
                        rs.getInt("cantidad")
                );

                obj.setCantidadInicial(
                        rs.getInt("cantidad_inicial")
                );

                obj.setEstado(
                        rs.getString("estado")
                );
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

        return obj;
    }

    @Override
    public boolean desactivar(int id) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "UPDATE Equipo SET estado='INACTIVO' "
                    + "WHERE ID_equipo=?"
            );

            ps.setInt(1, id);

            if (ps.executeUpdate() > 0) {

                resp = true;
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());

        } finally {

            this.desconectar();
        }

        return resp;
    }

    @Override
    public boolean activar(int id) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "UPDATE Equipo SET estado='DISPONIBLE' "
                    + "WHERE ID_equipo=?"
            );

            ps.setInt(1, id);

            if (ps.executeUpdate() > 0) {

                resp = true;
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());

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
                    "SELECT COUNT(ID_equipo) FROM Equipo"
            );

            rs = ps.executeQuery();

            if (rs.next()) {

                totalRegistros = rs.getInt(1);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());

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
                    "SELECT nombre_equipo "
                    + "FROM Equipo WHERE nombre_equipo=?"
            );

            ps.setString(1, texto);

            rs = ps.executeQuery();

            if (rs.next()) {

                resp = true;
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());

        } finally {

            this.desconectar();
        }

        return resp;
    }

    private void desconectar() {

        ps = null;

        rs = null;

        CON.desconectar();
    }
}