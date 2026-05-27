package negocio;

import Dao.EquipoDao;
import Dao.MantenimientoDao;
import entidades.Equipo;
import entidades.Mantenimiento;
import java.sql.Timestamp;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class MantenimientoControl {

    private final MantenimientoDao dao;
    private final EquipoDao daoEquipo;
    private final Mantenimiento obj;
    private DefaultTableModel modeloTabla;

    // Constructor
    public MantenimientoControl() {

        this.dao = new MantenimientoDao();
        this.daoEquipo = new EquipoDao();
        this.obj = new Mantenimiento();
    }

    // LISTAR MANTENIMIENTOS
    public List<Mantenimiento> listar(
            String texto,
            int totalPorPagina,
            int numPagina
    ) {

        return dao.listar(
                texto,
                totalPorPagina,
                numPagina
        );
    }

    // TOTAL DE REGISTROS
    public int total() {

        return dao.total();
    }

    // INSERTAR MANTENIMIENTO
    public String insertar(
            int idEquipo,
            String estado,
            String descripcionDanio,
            String solucion
    ) {

        // Validación ID equipo
        if (idEquipo <= 0) {

            return "Debes seleccionar un equipo válido.";
        }

        // Validación estado
        if (estado.isEmpty()) {

            return "Debes seleccionar un estado.";
        }

        // Crear objeto mantenimiento
        Mantenimiento m = new Mantenimiento();

        m.setIdEquipo(idEquipo);
        m.setEstado(estado);
        m.setDescripcion(descripcionDanio);
        m.setSolucion(solucion);

        // Insertar en BD
        if (dao.insertar(m)) {
            Equipo e = daoEquipo.obtenerPorId(idEquipo);

            if (e.getCantidad() <= 0) {

                return "No hay equipos disponibles para enviar a mantenimiento.";
            }

            // Nueva cantidad
            int nuevaCantidad = e.getCantidad() - 1;

            // Evitar negativos
            if (nuevaCantidad < 0) {
                nuevaCantidad = 0;
            }

            // Actualizar cantidad
            e.setCantidad(nuevaCantidad);

            // Guardar equipo
            daoEquipo.actualizar(e);

            return "OK";

        } else {

            return "Error al registrar mantenimiento.";
        }
    }

    // ACTUALIZAR MANTENIMIENTO
    public String actualizar(
            int idMantenimiento,
            int idEquipo,
            String estado,
            String descripcion,
            String solucion
    ) {

        // Validación ID
        if (idMantenimiento <= 0) {

            return "ID de mantenimiento inválido.";
        }

        // Validación estado
        if (estado.isEmpty()) {

            return "Debes seleccionar un estado.";
        }

        // Si está reparado validar datos
        if (estado.equalsIgnoreCase("REPARADO")) {

            if (descripcion.isEmpty()) {

                return "Debes escribir la descripción del daño.";
            }

            if (solucion.isEmpty()) {

                return "Debes escribir la solución aplicada.";
            }
        }

        // Crear objeto mantenimiento
        Mantenimiento m = new Mantenimiento();

        m.setIdMantenimiento(idMantenimiento);
        m.setEstado(estado);
        m.setDescripcion(descripcion);
        m.setSolucion(solucion);

        // Fecha automática si está reparado
        if (estado.equalsIgnoreCase("REPARADO")) {

            m.setFechaReparacion(
                    new Timestamp(System.currentTimeMillis())
            );

        } else {

            m.setFechaReparacion(null);
        }

        // Actualizar mantenimiento
        if (dao.actualizar(m)) {

            // Si quedó reparado
            if (estado.equalsIgnoreCase("REPARADO")) {

                // Buscar equipo
                Equipo e = daoEquipo.obtenerPorId(idEquipo);

                // Aumentar stock
                int nuevaCantidad = e.getCantidad() + 1;

                e.setCantidad(nuevaCantidad);

                // Actualizar equipo
                daoEquipo.actualizar(e);
            }

            return "OK";

        } else {

            return "Error al actualizar mantenimiento.";
        }
    }

    // DESACTIVAR MANTENIMIENTO
    public boolean desactivar(int id) {

        if (dao.desactivar(id)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Mantenimiento cancelado correctamente."
            );

            return true;
        }

        return false;
    }

    // ACTIVAR MANTENIMIENTO
    public boolean activar(int id) {

        if (dao.activar(id)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Mantenimiento activado correctamente."
            );

            return true;
        }

        return false;
    }
}
