package entidades;

// La clase Administrador representa a un tipo especial de usuario del sistema
// Hereda de la clase Usuario, lo que significa que tiene todos sus atributos
// (nombre, correo, documento, etc.) y además añade atributos propios
public class Administrador extends Usuario {

    // Atributo que identifica de forma única al administrador en la tabla Administrador
    private int idAdministrador;

    // Atributo que almacena la contraseña del administrador
    private String clave;

    // Constructor vacío (necesario para instanciar objetos sin inicializar valores)
    public Administrador() {

    }
    
    // Constructor con parámetros
    // Permite crear un administrador con todos sus datos desde el inicio
    public Administrador(String nombre, String tipoUsuario, String correo,
            String telefono, String tipoDocumento, String documento, String clave) {

        // Se llama al constructor de la clase padre (Usuario)
        // Se fuerza el tipoUsuario como "Administrador"
        super(nombre, "Administrador", correo, telefono, tipoDocumento, documento);

        // Se asigna la contraseña al atributo clave
        this.clave = clave;
    }

    // Método getter para obtener el ID del administrador
    public int getIdAdministrador() {
        return idAdministrador;
    }

    // Método setter para asignar el ID del administrador
    public void setIdAdministrador(int idAdministrador) {
        this.idAdministrador = idAdministrador;
    }

    // Método getter para obtener la contraseña
    public String getClave() {
        return clave;
    }

    // Método setter para asignar la contraseña
    public void setClave(String clave) {
        this.clave = clave;
    }
    
    
}