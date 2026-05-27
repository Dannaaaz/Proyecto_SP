package entidades;

// La clase Usuario representa a cualquier persona registrada en el sistema
// Es una clase base (padre) de la cual pueden heredar otros tipos de usuarios,
// como por ejemplo Administrador
public class Usuario {

    // Identificador único del usuario (clave primaria en la base de datos)
    protected int idRegistroUsuario;

    // Nombre completo del usuario
    protected String nombre;

    // Tipo de usuario (por ejemplo: "Administrador", "Estudiante", etc.)
    protected String tipoUsuario;

    // Correo electrónico del usuario (usado para contacto o login)
    protected String correo;

    // Número de teléfono del usuario
    protected String telefono;

    // Tipo de documento (por ejemplo: CC, TI, pasaporte, etc.)
    protected String tipoDocumento;

    // Número de documento del usuario
    protected String documento;

    // Constructor vacío
    // Permite crear un objeto sin inicializar atributos
    public Usuario() {
    }
    
    // Constructor con todos los atributos incluyendo el ID
    // Se usa normalmente cuando los datos vienen desde la base de datos
    public Usuario(int idRegistroUsuario, String nombre, String tipoUsuario, String correo,
                    String telefono, String tipoDocumento, String documento){

        // Se asigna el ID del usuario
        this.idRegistroUsuario = idRegistroUsuario;

        // Se asigna el nombre
        this.nombre = nombre;

        // Se asigna el tipo de usuario
        this.tipoUsuario = tipoUsuario;

        // Se asigna el correo
        this.correo = correo;

        // Se asigna el teléfono
        this.telefono = telefono;

        // Se asigna el tipo de documento
        this.tipoDocumento = tipoDocumento;

        // Se asigna el número de documento
        this.documento = documento;
    }
    
    // Constructor sin ID
    // Se usa cuando se va a registrar un usuario nuevo (el ID lo genera la base de datos)
    public Usuario(String nombre, String tipoUsuario, String correo,
                    String telefono, String tipoDocumento, String documento){

        this.nombre = nombre;
        this.tipoUsuario = tipoUsuario;
        this.correo = correo;
        this.telefono = telefono;
        this.tipoDocumento = tipoDocumento;
        this.documento = documento;
    }

    // Getter para obtener el ID del usuario
    public int getIdRegistroUsuario() {
        return idRegistroUsuario;
    }

    // Setter para asignar el ID del usuario
    public void setIdRegistroUsuario(int idRegistroUsuario) {
        this.idRegistroUsuario = idRegistroUsuario;
    }

    // Getter para obtener el nombre
    public String getNombre() {
        return nombre;
    }

    // Setter para asignar el nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getter para obtener el tipo de usuario
    public String getTipoUsuario() {
        return tipoUsuario;
    }

    // Setter para asignar el tipo de usuario
    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    // Getter para obtener el correo
    public String getCorreo() {
        return correo;
    }

    // Setter para asignar el correo
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    // Getter para obtener el teléfono
    public String getTelefono() {
        return telefono;
    }

    // Setter para asignar el teléfono
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    // Getter para obtener el tipo de documento
    public String getTipoDocumento() {
        return tipoDocumento;
    }

    // Setter para asignar el tipo de documento
    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    // Getter para obtener el número de documento
    public String getDocumento() {
        return documento;
    }

    // Setter para asignar el número de documento
    public void setDocumento(String documento) {
        this.documento = documento;
    }
    
    
}