package Dao;

import Conexion.Conexion;
import entidades.CaracteristicasEquipo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

// Clase DAO encargada de gestionar las operaciones
// relacionadas con las características de los equipos
public class CaracteristicasEquipoDao {

    // Instancia de conexión a la base de datos
    private final Conexion CON;

    // PreparedStatement para ejecutar consultas SQL
    private PreparedStatement ps;

    // ResultSet para almacenar resultados de consultas
    private ResultSet rs;

    // Variable de respuesta para operaciones booleanas
    private boolean resp;

    // Constructor de la clase
    public CaracteristicasEquipoDao() {

        // Obtiene la instancia única de conexión
        CON = Conexion.getInstancia();
    }

    // Método para listar características de equipos con búsqueda y paginación
    public List<CaracteristicasEquipo> listar(
            String texto,
            int totalPorPagina,
            int numPagina
    ) {

        // Lista donde se almacenarán los registros
        List<CaracteristicasEquipo> registros
                = new ArrayList<>();

        try {

            // Consulta SQL para obtener características y nombre del equipo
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

            // Parámetro de búsqueda
            ps.setString(1, "%" + texto + "%");

            // Cantidad de registros por página
            ps.setInt(2, totalPorPagina);

            // Cálculo del OFFSET para paginación
            ps.setInt(3,
                    (numPagina - 1)
                    * totalPorPagina
            );

            // Ejecución de la consulta
            rs = ps.executeQuery();

            // Recorrido de resultados
            while (rs.next()) {

                // Creación del objeto CaracteristicasEquipo
                CaracteristicasEquipo obj
                        = new CaracteristicasEquipo();

                // Asignación de datos obtenidos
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

                // Agrega el objeto a la lista
                registros.add(obj);
            }

        } catch (SQLException e) {

            // Muestra mensaje de error
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            // Cierra conexión y recursos
            this.desconectar();
        }

        return registros;
    }

    // Método para obtener una característica por ID
    public CaracteristicasEquipo obtenerPorId(int id) {

        // Objeto que almacenará el resultado
        CaracteristicasEquipo obj = null;

        try {

            // Consulta SQL para obtener características específicas
            ps = CON.conectar().prepareStatement(
                    "SELECT "
                    + "c.*, "
                    + "e.nombre_equipo "
                    + "FROM Caracteristicas_equipo c "
                    + "INNER JOIN Equipo e "
                    + "ON c.ID_equipo = e.ID_equipo "
                    + "WHERE c.ID_caracteristica=?"
            );

            // Parámetro ID
            ps.setInt(1, id);

            // Ejecución de consulta
            rs = ps.executeQuery();

            // Verifica si existe resultado
            if (rs.next()) {

                // Creación del objeto
                obj = new CaracteristicasEquipo();

                // Asignación de datos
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

            // Muestra mensaje de error
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            // Cierra conexión y recursos
            this.desconectar();
        }

        return obj;
    }

    // Método para insertar un registro vacío de características por equipo
    public boolean insertarPorEquipo(int idEquipo) {

        // Inicializa respuesta en falso
        resp = false;

        try {

            // Consulta SQL de inserción
            ps = CON.conectar().prepareStatement(
                    "INSERT INTO Caracteristicas_equipo "
                    + "(ID_equipo, procesador, ram, almacenamiento, gpu, sistema_operativo, serial, accesorios) "
                    + "VALUES (?, '', '', '', '', '', '', '')"
            );

            // Parámetro ID del equipo
            ps.setInt(1, idEquipo);

            // Ejecuta inserción
            resp = ps.executeUpdate() > 0;

        } catch (SQLException e) {

            // Muestra mensaje de error
            JOptionPane.showMessageDialog(null, e.getMessage());

        } finally {

            // Cierra conexión y recursos
            this.desconectar();
        }

        return resp;
    }

    // Método para actualizar características de un equipo
    public boolean actualizar(CaracteristicasEquipo obj) {

        // Inicializa respuesta en falso
        resp = false;

        try {

            // Consulta SQL de actualización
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

            // Asignación de parámetros
            ps.setString(1, obj.getProcesador());

            ps.setString(2, obj.getRam());

            ps.setString(3, obj.getAlmacenamiento());

            ps.setString(4, obj.getGpu());

            ps.setString(5, obj.getSistemaOperativo());

            ps.setString(6, obj.getSerial());

            ps.setString(7, obj.getAccesorios());

            ps.setInt(8, obj.getIdCaracteristica());

            // Ejecuta actualización
            resp = ps.executeUpdate() > 0;

        } catch (SQLException e) {

            // Muestra mensaje de error
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            // Cierra conexión y recursos
            this.desconectar();
        }

        return resp;
    }

    // Método no utilizado para insertar manualmente
    public boolean insertar(CaracteristicasEquipo obj) {

        throw new UnsupportedOperationException(
                "No se usa insertar manualmente."
        );
    }

    // Método no utilizado para desactivar registros
    public boolean desactivar(int id) {

        throw new UnsupportedOperationException(
                "No se usa desactivar."
        );
    }

    // Método no utilizado para activar registros
    public boolean activar(int id) {

        throw new UnsupportedOperationException(
                "No se usa activar."
        );
    }

    // Método para obtener el total de registros
    public int total() {

        // Variable que almacena el total
        int totalRegistros = 0;

        try {

            // Consulta SQL para contar registros
            ps = CON.conectar().prepareStatement(
                    "SELECT COUNT(ID_caracteristica) "
                    + "FROM Caracteristicas_equipo"
            );

            // Ejecuta consulta
            rs = ps.executeQuery();

            // Obtiene resultado
            if (rs.next()) {

                totalRegistros = rs.getInt(1);
            }

        } catch (SQLException e) {

            // Muestra mensaje de error
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            // Cierra conexión y recursos
            this.desconectar();
        }

        return totalRegistros;
    }

    // Método para verificar si existen características de un equipo
    public boolean existe(String texto) {

        // Inicializa respuesta en falso
        resp = false;

        try {

            // Consulta SQL para validar existencia
            ps = CON.conectar().prepareStatement(
                    "SELECT e.nombre_equipo "
                    + "FROM Caracteristicas_equipo c "
                    + "INNER JOIN Equipo e "
                    + "ON c.ID_equipo = e.ID_equipo "
                    + "WHERE e.nombre_equipo=?"
            );

            // Parámetro de búsqueda
            ps.setString(1, texto);

            // Ejecuta consulta
            rs = ps.executeQuery();

            // Verifica existencia
            if (rs.next()) {

                resp = true;
            }

        } catch (SQLException e) {

            // Muestra mensaje de error
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            // Cierra conexión y recursos
            this.desconectar();
        }

        return resp;
    }

    // Método para validar si existen registros incompletos
    public boolean existenRegistrosIncompletos() {

        // Variable de control
        boolean incompleto = false;

        try {

            // Consulta SQL para validar campos vacíos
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

            // Ejecuta consulta
            rs = ps.executeQuery();

            // Verifica si existen registros incompletos
            if (rs.next()) {

                incompleto = rs.getInt(1) > 0;
            }

        } catch (SQLException e) {

            // Muestra mensaje de error
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        } finally {

            // Cierra conexión y recursos
            this.desconectar();
        }

        return incompleto;
    }

    // Método privado para liberar recursos y cerrar conexión
    private void desconectar() {

        // Libera PreparedStatement
        ps = null;

        // Libera ResultSet
        rs = null;

        // Cierra conexión
        CON.desconectar();
    }
}