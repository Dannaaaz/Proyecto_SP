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

    // CONSTRUCTOR
    public MantenimientoControl() {

        this.dao = new MantenimientoDao();
        this.daoEquipo = new EquipoDao();
        this.obj = new Mantenimiento();
    }

    // LISTAR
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

    // TOTAL
    public int total() {

        return dao.total();
    }

    // INSERTAR MANTENIMIENTO
    public String insertar(
            int idEquipoIndividual,
            String estado,
            String descripcionDanio,
            String solucion
    ) {

        // VALIDAR EQUIPO
        if (idEquipoIndividual <= 0) {

            return "Debes seleccionar un equipo válido.";
        }

        // VALIDAR ESTADO
        if (estado == null || estado.isEmpty()) {

            return "Debes seleccionar un estado.";
        }

        // CREAR OBJETO
        Mantenimiento m = new Mantenimiento();

        // ID DEL EQUIPO INDIVIDUAL
        m.setIdEquipo(idEquipoIndividual);

        m.setEstado(estado);

        m.setDescripcion(descripcionDanio);

        m.setSolucion(solucion);

        // INSERTAR
        if (dao.insertar(m)) {

            // OBTENER ID DEL EQUIPO PRINCIPAL
            int idEquipoPrincipal
                    = daoEquipo.obtenerIdEquipoPorIndividual(
                            idEquipoIndividual
                    );

            // OBTENER EQUIPO GENERAL
            Equipo e = daoEquipo.obtenerPorId(idEquipoPrincipal);

            // BAJAR STOCK
            if (e != null) {

                int nuevaCantidad = e.getCantidad() - 1;

                if (nuevaCantidad < 0) {

                    nuevaCantidad = 0;
                }

                daoEquipo.actualizarCantidad(
                        e.getIdEquipo(),
                        nuevaCantidad
                );
            }

            return "OK";

        } else {

            return "Error al registrar mantenimiento.";
        }
    }

    // ACTUALIZAR MANTENIMIENTO
    public String actualizar(
            int idMantenimiento,
            int idEquipoIndividual,
            String estado,
            String descripcion,
            String solucion
    ) {

        // VALIDAR ID
        if (idMantenimiento <= 0) {

            return "ID de mantenimiento inválido.";
        }

        // VALIDAR ESTADO
        if (estado == null || estado.isEmpty()) {

            return "Debes seleccionar un estado.";
        }

        // VALIDACIONES SI ES REPARADO
        if (estado.equalsIgnoreCase("REPARADO")) {

            if (descripcion == null
                    || descripcion.trim().isEmpty()) {

                return "Debes escribir la descripción del daño.";
            }

            if (solucion == null
                    || solucion.trim().isEmpty()) {

                return "Debes escribir la solución aplicada.";
            }
        }

        // CREAR OBJETO
        Mantenimiento m = new Mantenimiento();

        m.setIdMantenimiento(idMantenimiento);

        m.setEstado(estado);

        m.setDescripcion(descripcion);

        m.setSolucion(solucion);

        // FECHA REPARACIÓN
        if (estado.equalsIgnoreCase("REPARADO")) {

            m.setFechaReparacion(
                    new Timestamp(System.currentTimeMillis())
            );

        } else {

            m.setFechaReparacion(null);
        }

        // ACTUALIZAR
        if (dao.actualizar(m)) {

            // DEVOLVER STOCK SI SE REPARÓ
            if (estado.equalsIgnoreCase("REPARADO")) {

                int idEquipoPrincipal
                        = daoEquipo.obtenerIdEquipoPorIndividual(
                                idEquipoIndividual
                        );

                Equipo e = daoEquipo.obtenerPorId(idEquipoPrincipal);

                if (e != null) {

                    int nuevaCantidad
                            = e.getCantidad() + 1;

                    daoEquipo.actualizarCantidad(
                            e.getIdEquipo(),
                            nuevaCantidad
                    );
                }
            }

            return "OK";

        } else {

            return "Error al actualizar mantenimiento.";
        }
    }

    // DESACTIVAR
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

    // ACTIVAR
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