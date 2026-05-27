package interfaces;

import java.util.List;

// Interfaz genérica para manejar operaciones CRUD de préstamos
// Incluye métodos específicos como devolución de equipos
public interface CrudPrestamoInterface<T> {

    // Listar préstamos con búsqueda y paginación
    // texto: filtro (puede ser nombre de usuario, equipo, etc.)
    // totalPorPagina: cantidad de registros por página
    // numPagina: número de página actual
    public List<T> listar(String texto, int totalPorPagina, int numPagina);

    // Registrar un nuevo préstamo
    // Retorna true si se insertó correctamente
    boolean insertar(T obj);

    // Actualizar información de un préstamo
    // (por ejemplo, cambiar el equipo asignado)
    boolean actualizar(T obj);

    // Registrar la devolución de un equipo
    // id: ID del préstamo
    // estadoEquipo: condición en la que se devuelve (ej: BUENO, DAÑADO)
    boolean devolver(int id, String estadoEquipo);

    // Activar un préstamo (puede usarse para reactivar registros si aplica)
    boolean activar(int id);

    // Obtener el total de registros de préstamos
    int total();

    // Verificar si existe un préstamo según algún criterio
    boolean existe(String texto);
}