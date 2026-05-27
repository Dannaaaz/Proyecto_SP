package negocio;

import Dao.EquipoDao;
import entidades.Equipo;

import java.util.List;

import javax.swing.JOptionPane;

public class EquipoControl {

    private final EquipoDao dao;

    public EquipoControl() {

        this.dao = new EquipoDao();

        new Equipo();
    }

    public List<Equipo> listar(String texto, int totalPorPagina, int numPagina) {

        return dao.listar(texto, totalPorPagina, numPagina);
    }

    public int total() {

        return dao.total();
    }

    public String insertar(String nombre,
            String descripcion,
            String estado,
            int cantidad
            ) {

        if (nombre.isEmpty() || nombre.length() > 100) {

            return "Debes ingresar un nombre válido (máx 100 caracteres).";
        }

        if (descripcion.isEmpty()) {

            return "Debes ingresar una descripción.";
        }

        if (cantidad <= 0) {

            return "La cantidad debe ser mayor a 0.";
        }

        Equipo equipoExistente
                = dao.obtenerPorNombre(nombre);

        if (equipoExistente != null) {

            if (dao.sumarCantidad(
                    equipoExistente.getIdEquipo(),
                    cantidad
            )) {

                return "OK";

            } else {

                return "Error al incrementar la cantidad del equipo existente.";
            }

        } else {

            Equipo nuevo = new Equipo();

            nuevo.setNombreEquipo(nombre);

            nuevo.setDescripcion(descripcion);

            nuevo.setEstado(estado);

            nuevo.setCantidad(cantidad);

            nuevo.setCantidadInicial(cantidad);

            if (dao.insertar(nuevo)) {

                return "OK";

            } else {

                return "Error al registrar el nuevo equipo.";
            }
        }
    }

    public String actualizar(int id,
            String nombre,
            String descripcion,
            String estado,
            int cantidad,
            int cantidadInicial) {

        if (nombre.isEmpty()) {

            return "Debes ingresar un nombre.";
        }

        if (descripcion.isEmpty()) {

            return "Debes ingresar una descripción.";
        }

        if (cantidad < 0) {

            return "La cantidad no puede ser negativa.";
        }

        Equipo e = new Equipo(
                id,
                nombre,
                descripcion,
                estado,
                cantidad,
                cantidadInicial
        );

        if (dao.actualizar(e)) {

            return "OK";

        } else {

            return "Error al actualizar el equipo.";
        }
    }

    public boolean desactivar(int id) {

        if (dao.desactivar(id)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Equipo desactivado correctamente."
            );

            return true;
        }

        return false;
    }

    public boolean activar(int id) {

        if (dao.activar(id)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Equipo activado correctamente."
            );

            return true;
        }

        return false;
    }

    public List<Equipo> listarIndividuales() {
        return dao.listarIndividuales();
    }
    
    public boolean existe(String nombre) {

    return dao.existe(nombre);
}
}
