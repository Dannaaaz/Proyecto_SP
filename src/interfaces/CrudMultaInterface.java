package interfaces;

import java.util.List;

public interface CrudMultaInterface<T> {
    
    public List<T> listar(String texto, int totalPorPagina, int numPagina);

    boolean insertar(T obj);

    boolean editar(T obj);

    boolean eliminar(int id);

    boolean pagar(int id);

    int total();

    boolean existe(String texto);
}