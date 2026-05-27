package Dao;

import Conexion.Conexion;
import entidades.CaracteristicasEquipo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

public class CaracteristicasEquipoDao {

    private final Conexion CON;

    private PreparedStatement ps;

    private ResultSet rs;

    private boolean resp;

    public CaracteristicasEquipoDao() {

        CON = Conexion.getInstancia();
    }

    public List<CaracteristicasEquipo> listar(
            String texto,
            int totalPorPagina,
            int numPagina
    ) {

        List<CaracteristicasEquipo> registros
                = new ArrayList<>();

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT "
                    + "c.ID_caracteristica, "
                    + "c.ID_equipo, "
                    + "e.nombre_equipo, "
                    + "c.procesador, "
                    + "c.ram, "
                    + "c.almacenamiento, "
                    + "c.gpu, "
                    + "c.sistema_operativo, "
                    + "c.serial, "
                    + "c.accesorios "
                    + "FROM Caracteristicas_equipo c "
                    + "INNER JOIN Equipo e "
                    + "ON c.ID_equipo = e.ID_equipo "
                    + "WHERE e.nombre_equipo LIKE ? "
                    + "ORDER BY c.ID_caracteristica ASC "
                    + "LIMIT ? OFFSET ?"
            );

            ps.setString(1, "%" + texto + "%");

            ps.setInt(2, totalPorPagina);

            ps.setInt(3,
                    (numPagina - 1)
                    * totalPorPagina
            );

            rs = ps.executeQuery();

            while (rs.next()) {

                CaracteristicasEquipo obj
                        = new CaracteristicasEquipo();

                obj.setIdCaracteristica(
                        rs.getInt("ID_caracteristica")
                );

                obj.setIdEquipo(
                        rs.getInt("ID_equipo")
                );

                obj.setNombreEquipo(
                        rs.getString("nombre_equipo")
                );

                obj.setProcesador(
                        rs.getString("procesador")
                );

                obj.setRam(
                        rs.getString("ram")
                );

                obj.setAlmacenamiento(
                        rs.getString("almacenamiento")
                );

                obj.setGpu(
                        rs.getString("gpu")
                );

                obj.setSistemaOperativo(
                        rs.getString("sistema_operativo")
                );

                obj.setSerial(
                        rs.getString("serial")
                );

                obj.setAccesorios(
                        rs.getString("accesorios")
                );

                registros.add(obj);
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

    public CaracteristicasEquipo obtenerPorId(int id) {

        CaracteristicasEquipo obj = null;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT "
                    + "c.*, "
                    + "e.nombre_equipo "
                    + "FROM Caracteristicas_equipo c "
                    + "INNER JOIN Equipo e "
                    + "ON c.ID_equipo = e.ID_equipo "
                    + "WHERE c.ID_caracteristica=?"
            );

            ps.setInt(1, id);

            rs = ps.executeQuery();

            if (rs.next()) {

                obj = new CaracteristicasEquipo();

                obj.setIdCaracteristica(
                        rs.getInt("ID_caracteristica")
                );

                obj.setIdEquipo(
                        rs.getInt("ID_equipo")
                );

                obj.setNombreEquipo(
                        rs.getString("nombre_equipo")
                );

                obj.setProcesador(
                        rs.getString("procesador")
                );

                obj.setRam(
                        rs.getString("ram")
                );

                obj.setAlmacenamiento(
                        rs.getString("almacenamiento")
                );

                obj.setGpu(
                        rs.getString("gpu")
                );

                obj.setSistemaOperativo(
                        rs.getString("sistema_operativo")
                );

                obj.setSerial(
                        rs.getString("serial")
                );

                obj.setAccesorios(
                        rs.getString("accesorios")
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            this.desconectar();
        }

        return obj;
    }

    public boolean insertarPorEquipo(int idEquipo) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "INSERT INTO Caracteristicas_equipo "
                    + "(ID_equipo, procesador, ram, almacenamiento, gpu, sistema_operativo, serial, accesorios) "
                    + "VALUES (?, '', '', '', '', '', '', '')"
            );

            ps.setInt(1, idEquipo);

            resp = ps.executeUpdate() > 0;

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());

        } finally {

            this.desconectar();
        }

        return resp;
    }

    public boolean actualizar(CaracteristicasEquipo obj) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "UPDATE Caracteristicas_equipo SET "
                    + "procesador=?, "
                    + "ram=?, "
                    + "almacenamiento=?, "
                    + "gpu=?, "
                    + "sistema_operativo=?, "
                    + "serial=?, "
                    + "accesorios=? "
                    + "WHERE ID_caracteristica=?"
            );

            ps.setString(1, obj.getProcesador());

            ps.setString(2, obj.getRam());

            ps.setString(3, obj.getAlmacenamiento());

            ps.setString(4, obj.getGpu());

            ps.setString(5, obj.getSistemaOperativo());

            ps.setString(6, obj.getSerial());

            ps.setString(7, obj.getAccesorios());

            ps.setInt(8, obj.getIdCaracteristica());

            resp = ps.executeUpdate() > 0;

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

    public boolean insertar(CaracteristicasEquipo obj) {

        throw new UnsupportedOperationException(
                "No se usa insertar manualmente."
        );
    }

    public boolean desactivar(int id) {

        throw new UnsupportedOperationException(
                "No se usa desactivar."
        );
    }

    public boolean activar(int id) {

        throw new UnsupportedOperationException(
                "No se usa activar."
        );
    }

    public int total() {

        int totalRegistros = 0;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT COUNT(ID_caracteristica) "
                    + "FROM Caracteristicas_equipo"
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

    public boolean existe(String texto) {

        resp = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT e.nombre_equipo "
                    + "FROM Caracteristicas_equipo c "
                    + "INNER JOIN Equipo e "
                    + "ON c.ID_equipo = e.ID_equipo "
                    + "WHERE e.nombre_equipo=?"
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

    public boolean existenRegistrosIncompletos() {

        boolean incompleto = false;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT COUNT(*) "
                    + "FROM Caracteristicas_equipo "
                    + "WHERE "
                    + "procesador='' OR "
                    + "ram='' OR "
                    + "almacenamiento='' OR "
                    + "gpu='' OR "
                    + "sistema_operativo='' OR "
                    + "serial='' OR "
                    + "accesorios=''"
            );

            rs = ps.executeQuery();

            if (rs.next()) {

                incompleto = rs.getInt(1) > 0;
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            this.desconectar();
        }

        return incompleto;
    }

    private void desconectar() {

        ps = null;

        rs = null;

        CON.desconectar();
    }
}
