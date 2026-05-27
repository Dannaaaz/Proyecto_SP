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
                    "SELECT * FROM Equipo "
                    + "WHERE nombre_equipo LIKE ? "
                    + "ORDER BY ID_equipo ASC "
                    + "LIMIT ? OFFSET ?"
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

            // BUSCAR SI YA EXISTE
            Equipo existente
                    = obtenerPorNombre(
                            obj.getNombreEquipo()
                    );

            // SI YA EXISTE → SOLO SUMAR
            if (existente != null) {

                int nuevaCantidad
                        = existente.getCantidad()
                        + obj.getCantidad();

                int nuevaCantidadInicial
                        = existente.getCantidadInicial()
                        + obj.getCantidad();

                String estado = nuevaCantidad <= 0
                        ? "INACTIVO"
                        : "DISPONIBLE";

                ps = CON.conectar().prepareStatement(
                        "UPDATE Equipo "
                        + "SET cantidad=?, "
                        + "cantidad_inicial=?, "
                        + "estado=? "
                        + "WHERE ID_equipo=?"
                );

                ps.setInt(1, nuevaCantidad);

                ps.setInt(2, nuevaCantidadInicial);

                ps.setString(3, estado);

                ps.setInt(4,
                        existente.getIdEquipo());

                if (ps.executeUpdate() > 0) {

                    reconstruirEquiposIndividuales(
                            existente.getIdEquipo(),
                            existente.getNombreEquipo(),
                            nuevaCantidad
                    );

                    resp = true;
                }

                return resp;
            }

            // SI NO EXISTE → CREAR NORMAL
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

            ps.setInt(5, obj.getCantidad());

            if (ps.executeUpdate() > 0) {

                rs = ps.getGeneratedKeys();

                if (rs.next()) {

                    int idEquipoGenerado
                            = rs.getInt(1);

                    crearEquiposIndividuales(
                            idEquipoGenerado,
                            obj.getNombreEquipo(),
                            obj.getCantidad()
                    );

                    CaracteristicasEquipoDao caracteristicasDao
                            = new CaracteristicasEquipoDao();

                    caracteristicasDao.insertarPorEquipo(
                            idEquipoGenerado
                    );
                }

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
    public boolean actualizar(Equipo obj) {

        resp = false;

        Connection con = null;

        try {

            con = CON.conectar();

            // OBTENER DATOS ACTUALES
            Equipo actual = obtenerPorId(obj.getIdEquipo());

            if (actual == null) {

                JOptionPane.showMessageDialog(
                        null,
                        "No se encontró el equipo."
                );

                return false;
            }

            int diferencia
                    = obj.getCantidad()
                    - actual.getCantidad();

            // NUEVO STOCK HISTORICO
            int nuevaCantidadInicial
                    = actual.getCantidadInicial()
                    + diferencia;

            // VALIDAR
            if (nuevaCantidadInicial < 0) {

                JOptionPane.showMessageDialog(
                        null,
                        "La cantidad inicial no puede ser negativa."
                );

                return false;
            }

            // VALIDAR REDUCCION
            if (!puedeReducirCantidad(
                    obj.getIdEquipo(),
                    obj.getCantidad()
            )) {

                return false;
            }

            String estado = (obj.getCantidad() <= 0)
                    ? "INACTIVO"
                    : "DISPONIBLE";

            ps = con.prepareStatement(
                    "UPDATE Equipo SET "
                    + "nombre_equipo=?, "
                    + "descripcion=?, "
                    + "cantidad=?, "
                    + "cantidad_inicial=?, "
                    + "estado=? "
                    + "WHERE ID_equipo=?"
            );

            ps.setString(1, obj.getNombreEquipo());

            ps.setString(2, obj.getDescripcion());

            ps.setInt(3, obj.getCantidad());

            ps.setInt(4, nuevaCantidadInicial);

            ps.setString(5, estado);

            ps.setInt(6, obj.getIdEquipo());

            if (ps.executeUpdate() > 0) {

                reconstruirEquiposIndividuales(
                        obj.getIdEquipo(),
                        obj.getNombreEquipo(),
                        obj.getCantidad()
                );

                resp = true;
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            try {

                if (ps != null) {
                    ps.close();
                }

                if (rs != null) {
                    rs.close();
                }

                if (con != null) {
                    con.close();
                }

            } catch (SQLException e) {
            }

            this.desconectar();
        }

        return resp;
    }

    private void reconstruirEquiposIndividuales(
            int idEquipo,
            String nombreEquipo,
            int cantidadNueva
    ) {

        String prefijo = nombreEquipo
                .substring(0, 2)
                .toUpperCase();

        Connection con = null;

        PreparedStatement psEliminar = null;
        PreparedStatement psInsertar = null;
        ResultSet rsPrestados = null;

        try {

            con = CON.conectar();

            // ✅ 1. CONTAR EQUIPOS EN USO
            ps = con.prepareStatement(
                    "SELECT COUNT(*) AS total "
                    + "FROM Equipo_individual ei "
                    + "WHERE ei.ID_equipo=? "
                    + "AND ("
                    + "     ei.ID_equipoIndividual IN (SELECT ID_equipoIndividual FROM Prestamo) "
                    + "  OR ei.ID_equipoIndividual IN (SELECT ID_equipoIndividual FROM Mantenimiento_equipo)"
                    + ")"
            );

            ps.setInt(1, idEquipo);
            rsPrestados = ps.executeQuery();

            int ocupados = 0;

            if (rsPrestados.next()) {
                ocupados = rsPrestados.getInt("total");
            }

            // ✅ VALIDACIÓN
            if (cantidadNueva < ocupados) {

                JOptionPane.showMessageDialog(
                        null,
                        "No puedes poner una cantidad menor a "
                        + ocupados
                        + " porque hay equipos en uso."
                );
                return;
            }

            // ✅ 2. ELIMINAR SOLO LOS QUE NO ESTAN EN USO
            psEliminar = con.prepareStatement(
                    "DELETE FROM Equipo_individual "
                    + "WHERE ID_equipo=? "
                    + "AND estado='DISPONIBLE' "
                    + "AND ID_equipoIndividual NOT IN (SELECT ID_equipoIndividual FROM Prestamo) "
                    + "AND ID_equipoIndividual NOT IN (SELECT ID_equipoIndividual FROM Mantenimiento_equipo)"
            );

            psEliminar.setInt(1, idEquipo);
            psEliminar.executeUpdate();

            // ✅ 3. CODIGOS TEMPORALES
            ps = con.prepareStatement(
                    "UPDATE Equipo_individual "
                    + "SET codigo = 'TMP-' || ID_equipoIndividual "
                    + "WHERE ID_equipo=?"
            );

            ps.setInt(1, idEquipo);
            ps.executeUpdate();

            // ✅ 4. OBTENER IDS REALES
            List<Integer> ids = new ArrayList<>();

            ps = con.prepareStatement(
                    "SELECT ID_equipoIndividual "
                    + "FROM Equipo_individual "
                    + "WHERE ID_equipo=? "
                    + "ORDER BY ID_equipoIndividual ASC"
            );

            ps.setInt(1, idEquipo);
            rs = ps.executeQuery();

            while (rs.next()) {
                ids.add(rs.getInt("ID_equipoIndividual"));
            }

            // ✅ 5. REENUMERAR CORRECTAMENTE
            for (int i = 0; i < ids.size(); i++) {

                int idIndividual = ids.get(i);

                String nuevoCodigo = prefijo + "-"
                        + String.format("%03d", i + 1);

                PreparedStatement psActualizar
                        = con.prepareStatement(
                                "UPDATE Equipo_individual "
                                + "SET codigo=? "
                                + "WHERE ID_equipoIndividual=?"
                        );

                psActualizar.setString(1, nuevoCodigo);
                psActualizar.setInt(2, idIndividual);
                psActualizar.executeUpdate();

                psActualizar.close();
            }

            // ✅ 6. INSERTAR SOLO SI FALTA
            int cantidadActual = ids.size();

            if (cantidadActual < cantidadNueva) {

                psInsertar = con.prepareStatement(
                        "INSERT INTO Equipo_individual "
                        + "(ID_equipo, codigo, estado) "
                        + "VALUES (?, ?, 'DISPONIBLE')"
                );

                for (int i = cantidadActual + 1; i <= cantidadNueva; i++) {

                    String codigo = prefijo + "-"
                            + String.format("%03d", i);

                    psInsertar.setInt(1, idEquipo);
                    psInsertar.setString(2, codigo);
                    psInsertar.executeUpdate();
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());

        } finally {

            try {

                if (psEliminar != null) {
                    psEliminar.close();
                }
                if (psInsertar != null) {
                    psInsertar.close();
                }
                if (rsPrestados != null) {
                    rsPrestados.close();
                }

            } catch (SQLException e) {
            }
        }
    }

    private boolean puedeReducirCantidad(int idEquipo, int nuevaCantidad) {

        int ocupados = 0;

        try {

            Connection con = CON.conectar();

            ps = con.prepareStatement(
                    "SELECT COUNT(*) AS total "
                    + "FROM Equipo_individual ei "
                    + "WHERE ei.ID_equipo=? "
                    + "AND ("
                    + "     ei.ID_equipoIndividual IN (SELECT ID_equipoIndividual FROM Prestamo) "
                    + "  OR ei.ID_equipoIndividual IN (SELECT ID_equipoIndividual FROM Mantenimiento_equipo)"
                    + ")"
            );

            ps.setInt(1, idEquipo);
            rs = ps.executeQuery();

            if (rs.next()) {
                ocupados = rs.getInt("total");
            }

            if (nuevaCantidad < ocupados) {

                JOptionPane.showMessageDialog(
                        null,
                        "No puedes poner una cantidad menor a "
                        + ocupados
                        + " porque hay equipos en uso."
                );

                return false;
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }

        return true;
    }

    private void crearEquiposIndividuales(
            int idEquipo,
            String nombreEquipo,
            int cantidad
    ) {

        Connection con = null;

        try {

            con = CON.conectar();

            // LIMPIAR ESPACIOS
            String nombreLimpio = nombreEquipo
                    .replaceAll("\\s+", "")
                    .toUpperCase();

            int longitud = 2;

            String prefijo;

            boolean existe;

            do {

                if (longitud > nombreLimpio.length()) {

                    longitud = nombreLimpio.length();
                }

                prefijo = nombreLimpio.substring(0, longitud);

                PreparedStatement psValidar
                        = con.prepareStatement(
                                "SELECT COUNT(*) "
                                + "FROM Equipo_individual "
                                + "WHERE codigo LIKE ?"
                        );

                psValidar.setString(1, prefijo + "-%");

                ResultSet rsValidar
                        = psValidar.executeQuery();

                existe = false;

                if (rsValidar.next()) {

                    existe = rsValidar.getInt(1) > 0;
                }

                rsValidar.close();

                psValidar.close();

                longitud++;

            } while (existe && longitud <= nombreLimpio.length());

            String sql
                    = "INSERT INTO Equipo_individual "
                    + "(ID_equipo, codigo, estado) "
                    + "VALUES (?, ?, 'DISPONIBLE')";

            PreparedStatement psInsertar
                    = con.prepareStatement(sql);

            for (int i = 1; i <= cantidad; i++) {

                String codigo = prefijo + "-"
                        + String.format("%03d", i);

                psInsertar.setInt(1, idEquipo);

                psInsertar.setString(2, codigo);

                psInsertar.executeUpdate();
            }

            psInsertar.close();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }

    public boolean sumarCantidad(int id, int cantidadSumar) {

        resp = false;

        try {
            // Primero obtienes los datos actuales
            ps = CON.conectar().prepareStatement(
                    "SELECT nombre_equipo, cantidad, cantidad_inicial "
                    + "FROM Equipo "
                    + "WHERE ID_equipo=?"
            );

            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                String nombreEquipo = rs.getString("nombre_equipo");

                int cantidadActual = rs.getInt("cantidad");
                int cantidadInicialActual = rs.getInt("cantidad_inicial");

                int nuevaCantidad = cantidadActual + cantidadSumar;
                int nuevaCantidadInicial = cantidadInicialActual + cantidadSumar;

                String estado = nuevaCantidad <= 0 ? "INACTIVO" : "DISPONIBLE";

                // Ahora actualizas ambas columnas
                ps = CON.conectar().prepareStatement(
                        "UPDATE Equipo "
                        + "SET cantidad=?, cantidad_inicial=?, estado=? "
                        + "WHERE ID_equipo=?"
                );

                ps.setInt(1, nuevaCantidad);
                ps.setInt(2, nuevaCantidadInicial);
                ps.setString(3, estado);
                ps.setInt(4, id);

                if (ps.executeUpdate() > 0) {
                    // Reconstruyes los equipos individuales con la nueva cantidad
                    reconstruirEquiposIndividuales(id, nombreEquipo, nuevaCantidad);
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

    public List<Equipo> listarIndividuales() {

        List<Equipo> registros = new ArrayList<>();

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT "
                    + "ei.ID_equipoIndividual, "
                    + "e.nombre_equipo, "
                    + "ei.codigo "
                    + "FROM Equipo_individual ei "
                    + "INNER JOIN Equipo e "
                    + "ON ei.ID_equipo = e.ID_equipo "
                    + "WHERE ei.estado = 'DISPONIBLE' "
                    + "OR ei.estado = 'MANTENIMIENTO' "
                    + "ORDER BY e.nombre_equipo ASC"
            );

            rs = ps.executeQuery();

            while (rs.next()) {

                Equipo obj = new Equipo();

                obj.setIdEquipoIndividual(
                        rs.getInt("ID_equipoIndividual")
                );

                obj.setNombreEquipo(
                        rs.getString("nombre_equipo")
                );

                obj.setCodigo(
                        rs.getString("codigo")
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

    public int obtenerIdEquipoPorIndividual(int idEquipoIndividual) {

        int idEquipo = 0;

        try {

            ps = CON.conectar().prepareStatement(
                    "SELECT ID_equipo "
                    + "FROM Equipo_individual "
                    + "WHERE ID_equipoIndividual=?"
            );

            ps.setInt(1, idEquipoIndividual);

            rs = ps.executeQuery();

            if (rs.next()) {

                idEquipo = rs.getInt("ID_equipo");
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());

        } finally {

            this.desconectar();
        }

        return idEquipo;
    }

    public boolean actualizarCantidad(int idEquipo, int nuevaCantidad) {

        boolean resp = false;

        try {

            String estado = nuevaCantidad <= 0
                    ? "INACTIVO"
                    : "DISPONIBLE";

            ps = CON.conectar().prepareStatement(
                    "UPDATE Equipo "
                    + "SET cantidad=?, estado=? "
                    + "WHERE ID_equipo=?"
            );

            ps.setInt(1, nuevaCantidad);

            ps.setString(2, estado);

            ps.setInt(3, idEquipo);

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

    private void desconectar() {

        ps = null;

        rs = null;

        CON.desconectar();
    }
}
