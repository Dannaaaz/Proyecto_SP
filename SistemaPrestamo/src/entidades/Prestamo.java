package entidades;

import java.sql.Timestamp;

// La clase Prestamo representa el registro de un préstamo de un equipo a un usuario
// Es una de las entidades principales del sistema, ya que conecta usuarios con equipos
public class Prestamo {

    // Identificador único del préstamo (clave primaria)
    private int idPrestamo;

    // Identificador del equipo prestado (clave foránea hacia Equipo)
    private int idEquipo;

    // Identificador del usuario que realiza el préstamo (clave foránea hacia Registro_usuarios)
    private int idRegistroUsuario;

    // Fecha y hora en que se realiza el préstamo
    private Timestamp horaPrestamo;

    // Fecha y hora límite en la que se debe devolver el equipo
    private Timestamp horaLimiteDevolucion;

    // Fecha y hora en la que realmente se devolvió el equipo
    private Timestamp fechaDevolucion;

    // Estado del préstamo (por ejemplo: "ACTIVO", "DEVUELTO")
    private String estadoPrestamo;

    // Estado en el que se devuelve el equipo (por ejemplo: "BUENO" o "DAÑADO")
    private String estadoEquipoDevuelto;

    // Atributo auxiliar para mostrar el nombre del equipo (no es parte directa de la tabla)
    private String nombreEquipo;

    // Atributo auxiliar para mostrar el nombre del usuario (no es parte directa de la tabla)
    private String nombreUsuario;

    private int idEquipoIndividual;
    private String codigoEquipo;

    

    // Permite crear el objeto sin inicializar sus atributos
    public Prestamo() {
    }

    // Constructor con parámetros
    // Permite crear un objeto Prestamo con valores iniciales
    public Prestamo(int idPrestamo, int idRegistroUsuario, int idEquipo, Timestamp horaPrestamo,
            Timestamp fechaDevolucion, String estadoPrestamo, String estadoEquipoDevuelto) {

        // Se asigna el ID del préstamo
        this.idPrestamo = idPrestamo;

        // Se asigna el ID del usuario
        this.idRegistroUsuario = idRegistroUsuario;

        // Se asigna el ID del equipo
        this.idEquipo = idEquipo;

        // Se asigna la hora del préstamo
        this.horaPrestamo = horaPrestamo;

        // Se asigna la fecha de devolución
        this.fechaDevolucion = fechaDevolucion;

        // Se asigna el estado del préstamo
        this.estadoPrestamo = estadoPrestamo;

        // Se asigna el estado del equipo devuelto
        this.estadoEquipoDevuelto = estadoEquipoDevuelto;
    }

    public int getIdEquipoIndividual() {
        return idEquipoIndividual;
    }

    public void setIdEquipoIndividual(int idEquipoIndividual) {
        this.idEquipoIndividual = idEquipoIndividual;
    }

    public String getCodigoEquipo() {
        return codigoEquipo;
    }

    public void setCodigoEquipo(String codigoEquipo) {
        this.codigoEquipo = codigoEquipo;
    }

    // Getter para obtener el ID del préstamo
    public int getIdPrestamo() {
        return idPrestamo;
    }

    // Setter para asignar el ID del préstamo
    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    // Getter para obtener el ID del equipo
    public int getIdEquipo() {
        return idEquipo;
    }

    // Setter para asignar el ID del equipo
    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    // Getter para obtener el ID del usuario
    public int getIdRegistroUsuario() {
        return idRegistroUsuario;
    }

    // Setter para asignar el ID del usuario
    public void setIdRegistroUsuario(int idRegistroUsuario) {
        this.idRegistroUsuario = idRegistroUsuario;
    }

    // Getter para obtener la hora del préstamo
    public Timestamp getHoraPrestamo() {
        return horaPrestamo;
    }

    // Setter para asignar la hora del préstamo
    public void setHoraPrestamo(Timestamp horaPrestamo) {
        this.horaPrestamo = horaPrestamo;
    }

    // Getter para obtener la hora límite de devolución
    public Timestamp getHoraLimiteDevolucion() {
        return horaLimiteDevolucion;
    }

    // Setter para asignar la hora límite de devolución
    public void setHoraLimiteDevolucion(Timestamp horaLimiteDevolucion) {
        this.horaLimiteDevolucion = horaLimiteDevolucion;
    }

    // Getter para obtener la fecha real de devolución
    public Timestamp getFechaDevolucion() {
        return fechaDevolucion;
    }

    // Setter para asignar la fecha de devolución
    public void setFechaDevolucion(Timestamp fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    // Getter para obtener el estado del préstamo
    public String getEstadoPrestamo() {
        return estadoPrestamo;
    }

    // Setter para asignar el estado del préstamo
    public void setEstadoPrestamo(String estadoPrestamo) {
        this.estadoPrestamo = estadoPrestamo;
    }

    // Getter para obtener el estado del equipo devuelto
    public String getEstadoEquipoDevuelto() {
        return estadoEquipoDevuelto;
    }

    // Setter para asignar el estado del equipo devuelto
    public void setEstadoEquipoDevuelto(String estadoEquipoDevuelto) {
        this.estadoEquipoDevuelto = estadoEquipoDevuelto;
    }

    // Getter para obtener el nombre del equipo (uso en interfaz o reportes)
    public String getNombreEquipo() {
        return nombreEquipo;
    }

    // Setter para asignar el nombre del equipo
    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    // Getter para obtener el nombre del usuario
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    // Setter para asignar el nombre del usuario
    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

}
