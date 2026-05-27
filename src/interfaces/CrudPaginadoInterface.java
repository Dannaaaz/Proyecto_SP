package interfaces;

import java.util.List;

// Interfaz genérica para operaciones CRUD con paginación
// <T> permite reutilizarla con cualquier entidad (Equipo, Usuario, etc.)
public interface CrudPaginadoInterface<T> {

    // Método para listar registros con:
    // - texto: filtro de búsqueda
    // - totalPorPagina: cantidad de registros por página
    // - numPagina: número de página actual
    public List<T> listar(String texto, int totalPorPagina, int numPagina);

    // Inserta un nuevo objeto en la base de datos
    // Retorna true si se guardó correctamente
    boolean insertar(T obj);

    // Actualiza un objeto existente
    // Retorna true si se actualizó correctamente
    boolean actualizar(T obj);

    // Desactiva un registro (cambia su estado, no lo elimina físicamente)
    boolean desactivar(int id);

    // Activa nuevamente un registro
    boolean activar(int id);

    // Retorna el total de registros en la tabla
    int total();

    // Verifica si existe un registro según algún criterio (ej: nombre o documento)
    boolean existe(String texto);
}