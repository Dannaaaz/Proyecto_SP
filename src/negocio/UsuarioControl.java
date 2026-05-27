package negocio; // Define que esta clase pertenece a la capa de negocio (lógica del sistema)

import Dao.UsuarioDao; // Importa el DAO encargado de acceder a la base de datos de usuarios
import entidades.Usuario; // Importa la entidad Usuario
import java.util.ArrayList; // Permite crear listas dinámicas
import java.util.List; // Interfaz de listas
import javax.swing.table.DefaultTableModel; // Modelo de tabla para mostrar datos en JTable

// Clase de control que maneja la lógica de negocio para usuarios
public class UsuarioControl {

    private final UsuarioDao dao; // Objeto DAO para interactuar con la base de datos
    private Usuario obj; // Objeto auxiliar de tipo Usuario
    private DefaultTableModel modeloTabla; // Modelo de tabla para la interfaz gráfica
    public int registrosMostrados; // Contador de registros mostrados en la tabla

    // Constructor: inicializa el DAO y el objeto
    public UsuarioControl() {
        this.dao = new UsuarioDao();
        this.obj = new Usuario();
    }

    // Método para listar usuarios y devolverlos en formato de tabla
    public DefaultTableModel listar(String texto, int totalPorPagina, int numPagina) {

        // Lista donde se almacenan los resultados de la consulta
        List<Usuario> lista = new ArrayList<>();
        lista.addAll(dao.listar(texto, totalPorPagina, numPagina));

        // Definición de los títulos de las columnas
        String[] titulos = {
            "ID", "NOMBRE", "TIPO USUARIO", "CORREO",
            "TELÉFONO", "TIPO DOCUMENTO", "DOCUMENTO"
        };

        // Se crea el modelo de la tabla
        this.modeloTabla = new DefaultTableModel(null, titulos) {

            // Se sobrescribe para evitar que las celdas sean editables
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Inicializa contador de registros
        this.registrosMostrados = 0;

        // Recorre la lista de usuarios
        for (Usuario item : lista) {

            // Agrega cada usuario como una fila en la tabla
            this.modeloTabla.addRow(new Object[]{
                item.getIdRegistroUsuario(),
                item.getNombre(),
                item.getTipoUsuario(),
                item.getCorreo(),
                item.getTelefono(),
                item.getTipoDocumento(),
                item.getDocumento()
            });

            // Incrementa el contador
            this.registrosMostrados++;
        }

        // Retorna el modelo listo para usar en la vista
        return this.modeloTabla;
    }

    // Método para insertar un nuevo usuario
    public String insertar(String nombre, String tipoUsuario,
            String correo, String telefono,
            String tipoDocumento, String documento) {

        // Se crea un nuevo objeto Usuario
        obj = new Usuario();

        // Se asignan los datos recibidos
        obj.setNombre(nombre);
        obj.setTipoUsuario(tipoUsuario);
        obj.setCorreo(correo);
        obj.setTelefono(telefono);
        obj.setTipoDocumento(tipoDocumento);
        obj.setDocumento(documento);

        // Se envía al DAO para guardar en la base de datos
        if (dao.insertar(obj)) {
            return "OK"; // Operación exitosa
        } else {
            return "Error al registrar usuario";
        }
    }

    // Método para editar un usuario existente
    public String editar(int id, String nombre, String tipoUsuario,
            String correo, String telefono,
            String tipoDocumento, String documento) {

        // Se crea un nuevo objeto Usuario
        obj = new Usuario();

        // Se asignan los nuevos valores
        obj.setIdRegistroUsuario(id);
        obj.setNombre(nombre);
        obj.setTipoUsuario(tipoUsuario);
        obj.setCorreo(correo);
        obj.setTelefono(telefono);
        obj.setTipoDocumento(tipoDocumento);
        obj.setDocumento(documento);

        // Se envía al DAO para actualizar en la base de datos
        if (dao.editar(obj)) {
            return "OK";
        } else {
            return "Error al editar usuario";
        }
    }

    // Método para eliminar un usuario por su ID
    public String eliminar(int id) {

        // Llama al DAO para eliminar
        if (dao.eliminar(id)) {
            return "OK";
        } else {
            return "Error al eliminar usuario";
        }
    }

    // Método que retorna el total de usuarios en la base de datos
    public int total() {
        return dao.total();
    }

    // Método que retorna cuántos registros se están mostrando en la tabla
    public int totalMostrados() {
        return this.registrosMostrados;
    }

    // Método para buscar un usuario por su documento
    public Usuario buscarPorDocumento(String documento) {
        return dao.buscarPorDocumento(documento); // Llama al DAO
    }

   // Método para listar solo personal (Administradores, Técnicos, etc.)
    public DefaultTableModel listarPersonal(String texto, int totalPorPagina, int numPagina) {
        
        List<Usuario> lista = new ArrayList<>();
        // Llamamos al nuevo método del DAO que creamos anteriormente
        lista.addAll(dao.listarSoloPersonal(texto, totalPorPagina, numPagina));

        String[] titulos = {
            "ID", "NOMBRE", "TIPO USUARIO", "CORREO",
            "TELÉFONO", "TIPO DOCUMENTO", "DOCUMENTO"
        };

        this.modeloTabla = new DefaultTableModel(null, titulos) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        this.registrosMostrados = 0;

        for (Usuario item : lista) {
            this.modeloTabla.addRow(new Object[]{
                item.getIdRegistroUsuario(),
                item.getNombre(),
                item.getTipoUsuario(),
                item.getCorreo(),
                item.getTelefono(),
                item.getTipoDocumento(),
                item.getDocumento()
            });
            this.registrosMostrados++;
        }

        return this.modeloTabla;
    }
}
