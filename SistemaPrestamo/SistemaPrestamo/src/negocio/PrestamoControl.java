package negocio; // Define que esta clase pertenece a la capa de negocio (lógica del sistema)

import Dao.PrestamoDao; // Importa el DAO que maneja la base de datos de préstamos
import entidades.Prestamo; // Importa la entidad Prestamo
import java.util.ArrayList; // Permite crear listas dinámicas
import java.util.List; // Interfaz de listas
import javax.swing.table.DefaultTableModel; // Modelo para tablas (JTable en la interfaz)

// Clase de control que maneja la lógica de préstamos
public class PrestamoControl {

    private final PrestamoDao dao; // DAO para acceder a base de datos
    private Prestamo obj; // Objeto auxiliar de tipo Prestamo
    private DefaultTableModel modeloTabla; // Modelo de tabla para mostrar datos en la vista
    public int registrosMostrados; // Contador de registros mostrados en la tabla

    // Constructor: inicializa DAO y objeto
    public PrestamoControl() {
        this.dao = new PrestamoDao();
        this.obj = new Prestamo();
    }

    // Método para listar préstamos y devolverlos en formato de tabla (para JTable)
    public DefaultTableModel listar(String texto, int totalPorPagina, int numPagina) {

        List<Prestamo> lista = new ArrayList<>();
        lista.addAll(dao.listar(texto, totalPorPagina, numPagina));

        String[] titulos = {"ID", "EQUIPO", "USUARIO", "PRESTADO", "LIMITE", "DEVUELTO", "ESTADO", "ESTADO EQUIPO"};

        this.modeloTabla = new DefaultTableModel(null, titulos) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        this.registrosMostrados = 0;

        for (Prestamo item : lista) {

            String fechaDev = (item.getFechaDevolucion() == null)
                    ? ""
                    : item.getFechaDevolucion().toString();

            String estadoEquipo = (item.getEstadoEquipoDevuelto() == null)
                    ? ""
                    : item.getEstadoEquipoDevuelto();

            this.modeloTabla.addRow(new Object[]{
                item.getIdPrestamo(),
                item.getNombreEquipo(),
                item.getNombreUsuario(),
                item.getHoraPrestamo(),
                item.getHoraLimiteDevolucion(),
                fechaDev,
                item.getEstadoPrestamo(),
                estadoEquipo
            });

            this.registrosMostrados++;
        }

        return this.modeloTabla;

    }

    // Método para registrar un nuevo préstamo
    public String insertar(String tipoEquipo, int idUsuario) {

        // Busca un equipo disponible según el tipo
        int idEquipo = dao.obtenerEquipoDisponiblePorTipo(tipoEquipo);

        // Si no hay equipos disponibles
        if (idEquipo == 0) {
            return "No hay equipos disponibles de ese tipo";
        }

        // Se asignan los datos al objeto préstamo
        obj.setIdEquipo(idEquipo);
        obj.setIdRegistroUsuario(idUsuario);

        // Se intenta insertar en la base de datos
        if (dao.insertar(obj)) {
            return "OK"; // Éxito
        } else {
            return "Error al registrar el préstamo";
        }
    }

    // Método para procesar la devolución de un préstamo
    public String devolver(int idPrestamo, String estadoEquipo) {

        // Llama al DAO para ejecutar la lógica de devolución
        if (dao.devolver(idPrestamo, estadoEquipo)) {
            return "OK";
        } else {
            return "No se pudo procesar la devolución.";
        }
    }

    // Método para editar un préstamo (cambiar el equipo asignado)
    public String editar(int idPrestamo, String tipoEquipo) {

        // Busca un nuevo equipo disponible del mismo tipo
        int nuevoEquipo = dao.obtenerEquipoDisponiblePorTipo(tipoEquipo);

        // Si no hay equipos disponibles
        if (nuevoEquipo == 0) {
            return "No hay equipos disponibles de ese tipo";
        }

        // Se actualiza el préstamo con el nuevo equipo
        if (dao.actualizarEquipoPrestamo(idPrestamo, nuevoEquipo)) {
            return "OK";
        } else {
            return "Error al editar el préstamo";
        }
    }

    // Método que retorna el total de préstamos en la base de datos
    public int total() {
        return dao.total();
    }

    // Método que retorna cuántos registros se están mostrando actualmente
    public int totalMostrados() {
        return this.registrosMostrados;
    }
}
