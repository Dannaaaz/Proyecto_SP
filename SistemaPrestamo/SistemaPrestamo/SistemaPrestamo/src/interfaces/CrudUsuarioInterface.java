package interfaces;

import java.util.List;

// Interfaz genérica para operaciones CRUD de usuarios
// Define las acciones básicas que se pueden realizar sobre la entidad Usuario
public interface CrudUsuarioInterface<T> {

    // Listar usuarios con filtro de búsqueda y paginación
    // texto: criterio de búsqueda (nombre, documento, etc.)
    // totalPorPagina: cantidad de registros por página
    // numPagina: número de página actual
    public List<T> listar(String texto, int totalPorPagina, int numPagina);

    // Insertar un nuevo usuario en la base de datos
    // Retorna true si se registró correctamente
    boolean insertar(T obj);

    // Editar (actualizar) los datos de un usuario existente
    boolean editar(T obj);

    // Eliminar un usuario por su ID (eliminación física en este caso)
    boolean eliminar(int id);

    // Obtener el total de usuarios registrados
    int total();

    // Verificar si existe un usuario según algún dato (ej: documento)
    boolean existe(String texto);
}