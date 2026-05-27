package Dao;

import Conexion.Conexion;
import entidades.EquipoIndividual;
import interfaces.CrudPaginadoInterface;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

public class EquipoIndividualDao implements CrudPaginadoInterface<EquipoIndividual> {

    private final Conexion CON;

    private PreparedStatement ps;

    private ResultSet rs;

    public EquipoIndividualDao() {

        CON = Conexion.getInstancia();
    }

    @Override
    public List<EquipoIndividual> listar(
            String texto,
            int totalPorPagina,
            int numPagina
    ) {

        List<EquipoIndividual> lista = new ArrayList<>();

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT * FROM Equipo_individual "
                    + "WHERE codigo LIKE ? "
                    + "ORDER BY codigo ASC "
                    + "LIMIT ? OFFSET ?"
            );

            ps.setString(
                    1,
                    "%" + texto + "%"
            );

            ps.setInt(
                    2,
                    totalPorPagina
            );

            ps.setInt(
                    3,
                    (numPagina - 1) * totalPorPagina
            );

            rs = ps.executeQuery();

            while (rs.next()) {

                EquipoIndividual obj
                        = new EquipoIndividual();

                obj.setIdEquipoIndividual(
                        rs.getInt("ID_equipoIndividual")
                );

                obj.setIdEquipo(
                        rs.getInt("ID_equipo")
                );

                obj.setCodigo(
                        rs.getString("codigo")
                );

                obj.setEstado(
                        rs.getString("estado")
                );

                lista.add(obj);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            desconectar();
        }

        return lista;
    }

    // LISTAR EQUIPOS INDIVIDUALES DE UN EQUIPO ESPECIFICO
    public List<EquipoIndividual> listarPorEquipo(
            int idEquipo,
            String texto,
            int totalPorPagina,
            int numPagina
    ) {

        List<EquipoIndividual> lista = new ArrayList<>();

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT * FROM Equipo_individual "
                    + "WHERE ID_equipo=? "
                    + "AND codigo LIKE ? "
                    + "ORDER BY codigo ASC "
                    + "LIMIT ? OFFSET ?"
            );

            ps.setInt(
                    1,
                    idEquipo
            );

            ps.setString(
                    2,
                    "%" + texto + "%"
            );

            ps.setInt(
                    3,
                    totalPorPagina
            );

            ps.setInt(
                    4,
                    (numPagina - 1) * totalPorPagina
            );

            rs = ps.executeQuery();

            while (rs.next()) {

                EquipoIndividual obj
                        = new EquipoIndividual();

                obj.setIdEquipoIndividual(
                        rs.getInt("ID_equipoIndividual")
                );

                obj.setIdEquipo(
                        rs.getInt("ID_equipo")
                );

                obj.setCodigo(
                        rs.getString("codigo")
                );

                obj.setEstado(
                        rs.getString("estado")
                );

                lista.add(obj);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            desconectar();
        }

        return lista;
    }

    @Override
    public boolean insertar(EquipoIndividual obj) {

        boolean resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "INSERT INTO Equipo_individual("
                    + "ID_equipo,"
                    + "codigo,"
                    + "estado"
                    + ") "
                    + "VALUES(?,?,?)"
            );

            ps.setInt(
                    1,
                    obj.getIdEquipo()
            );

            ps.setString(
                    2,
                    obj.getCodigo()
            );

            ps.setString(
                    3,
                    obj.getEstado()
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

            desconectar();
        }

        return resp;
    }

    @Override
    public boolean actualizar(EquipoIndividual obj) {

        boolean resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "UPDATE Equipo_individual "
                    + "SET "
                    + "ID_equipo=?, "
                    + "codigo=?, "
                    + "estado=? "
                    + "WHERE ID_equipoIndividual=?"
            );

            ps.setInt(
                    1,
                    obj.getIdEquipo()
            );

            ps.setString(
                    2,
                    obj.getCodigo()
            );

            ps.setString(
                    3,
                    obj.getEstado()
            );

            ps.setInt(
                    4,
                    obj.getIdEquipoIndividual()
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

            desconectar();
        }

        return resp;
    }

    @Override
    public boolean desactivar(int id) {

        return cambiarEstado(
                id,
                "INACTIVO"
        );
    }

    @Override
    public boolean activar(int id) {

        return cambiarEstado(
                id,
                "DISPONIBLE"
        );
    }

    @Override
    public int total() {

        int total = 0;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT COUNT(*) total "
                    + "FROM Equipo_individual"
            );

            rs = ps.executeQuery();

            if (rs.next()) {

                total = rs.getInt("total");
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            desconectar();
        }

        return total;
    }

    public int totalPorEquipo(int idEquipo) {

        int total = 0;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT COUNT(*) total "
                    + "FROM Equipo_individual "
                    + "WHERE ID_equipo=?"
            );

            ps.setInt(1, idEquipo);

            rs = ps.executeQuery();

            if (rs.next()) {

                total = rs.getInt("total");
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            desconectar();
        }

        return total;
    }

    @Override
    public boolean existe(String texto) {

        boolean existe = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT codigo "
                    + "FROM Equipo_individual "
                    + "WHERE codigo=?"
            );

            ps.setString(
                    1,
                    texto
            );

            rs = ps.executeQuery();

            if (rs.next()) {

                existe = true;
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            desconectar();
        }

        return existe;
    }

    public List<EquipoIndividual> listarDisponibles() {

        List<EquipoIndividual> lista = new ArrayList<>();

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT * FROM Equipo_individual "
                    + "WHERE estado='DISPONIBLE'"
            );

            rs = ps.executeQuery();

            while (rs.next()) {

                EquipoIndividual obj
                        = new EquipoIndividual();

                obj.setIdEquipoIndividual(
                        rs.getInt("ID_equipoIndividual")
                );

                obj.setIdEquipo(
                        rs.getInt("ID_equipo")
                );

                obj.setCodigo(
                        rs.getString("codigo")
                );

                obj.setEstado(
                        rs.getString("estado")
                );

                lista.add(obj);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            desconectar();
        }

        return lista;
    }

    public boolean cambiarEstado(
        int idEquipoIndividual,
        String estado
) {

    boolean resp = false;

    ResultSet rs = null;

    try {

        // =========================================
        // OBTENER ESTADO ACTUAL E ID DEL EQUIPO
        // =========================================

        ps = CON.conectar().prepareStatement(
                "SELECT estado, ID_equipo "
                + "FROM Equipo_individual "
                + "WHERE ID_equipoIndividual=?"
        );

        ps.setInt(1, idEquipoIndividual);

        rs = ps.executeQuery();

        String estadoActual = "";
        int idEquipo = 0;

        if (rs.next()) {

            estadoActual = rs.getString("estado");

            idEquipo = rs.getInt("ID_equipo");
        }

        // =========================================
        // ACTUALIZAR ESTADO
        // =========================================

        ps = CON.conectar().prepareStatement(
                "UPDATE Equipo_individual "
                + "SET estado=? "
                + "WHERE ID_equipoIndividual=?"
        );

        ps.setString(
                1,
                estado
        );

        ps.setInt(
                2,
                idEquipoIndividual
        );

        if (ps.executeUpdate() > 0) {

            resp = true;

            // =========================================
            // ACTUALIZAR STOCK
            // =========================================

            // DISPONIBLE -> INACTIVO
            if (estadoActual.equals("DISPONIBLE")
                    && estado.equals("INACTIVO")) {

                PreparedStatement psStock;

                psStock = CON.conectar().prepareStatement(
                        "UPDATE Equipo "
                        + "SET cantidad = cantidad - 1 "
                        + "WHERE ID_equipo=? "
                        + "AND cantidad > 0"
                );

                psStock.setInt(1, idEquipo);

                psStock.executeUpdate();
            }

            // INACTIVO -> DISPONIBLE
            if (estadoActual.equals("INACTIVO")
                    && estado.equals("DISPONIBLE")) {

                PreparedStatement psStock;

                psStock = CON.conectar().prepareStatement(
                        "UPDATE Equipo "
                        + "SET cantidad = cantidad + 1 "
                        + "WHERE ID_equipo=?"
                );

                psStock.setInt(1, idEquipo);

                psStock.executeUpdate();
            }
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
                null,
                e.getMessage()
        );

    } finally {

        desconectar();
    }

    return resp;
}

    public EquipoIndividual obtenerPorId(int id) {

        EquipoIndividual obj = null;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT * FROM Equipo_individual "
                    + "WHERE ID_equipoIndividual=?"
            );

            ps.setInt(
                    1,
                    id
            );

            rs = ps.executeQuery();

            if (rs.next()) {

                obj = new EquipoIndividual();

                obj.setIdEquipoIndividual(
                        rs.getInt("ID_equipoIndividual")
                );

                obj.setIdEquipo(
                        rs.getInt("ID_equipo")
                );

                obj.setCodigo(
                        rs.getString("codigo")
                );

                obj.setEstado(
                        rs.getString("estado")
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            desconectar();
        }

        return obj;
    }

    private void desconectar() {

        ps = null;

        rs = null;

        CON.desconectar();
    }
}
