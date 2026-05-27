package entidades;

// La clase Equipo representa los equipos que se prestan en el sistema
// Contiene la información básica de cada equipo almacenado en la base de datos
public class Equipo {

    // Identificador único del equipo (clave primaria)
    private int idEquipo;

    // Nombre del equipo (por ejemplo: portátil, proyector, etc.)
    private String nombreEquipo;

    // Descripción del equipo (tipo, características, categoría, etc.)
    private String descripcion;

    // Estado del equipo (puede ser "DISPONIBLE" o "INACTIVO")
    private String estado;

    // Cantidad disponible de ese equipo en el inventario
    private int cantidad;
    
    private int cantidadInicial;
    private int idEquipoIndividual;

    private String codigo;
    // Constructor vacío
    // Permite crear un objeto sin inicializar sus atributos
    public Equipo(){
    }
    
    // Constructor con parámetros
    // Permite crear un objeto Equipo con todos sus atributos inicializados
    public Equipo(int idEquipo, String nombreEquipo, String descripcion, String estado, int cantidad, int cantidadInicial){

        // Se asigna el ID del equipo
        this.idEquipo = idEquipo;

        // Se asigna el nombre del equipo
        this.nombreEquipo = nombreEquipo;

        // Se asigna la descripción del equipo
        this.descripcion = descripcion;

        // Se asigna el estado del equipo
        this.estado = estado;

        // Se asigna la cantidad disponible
        this.cantidad = cantidad;
        this.cantidadInicial = cantidadInicial;
    }

    public int getCantidadInicial() {
        return cantidadInicial;
    }

    public void setCantidadInicial(int cantidadInicial) {
        this.cantidadInicial = cantidadInicial;
    }

    public int getIdEquipoIndividual() {
        return idEquipoIndividual;
    }

    public void setIdEquipoIndividual(int idEquipoIndividual) {
        this.idEquipoIndividual = idEquipoIndividual;
    }

    // Método getter para obtener la cantidad disponible del equipo
    public int getCantidad() {
        return cantidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigoEquipo) {
        this.codigo = codigoEquipo;
    }

    // Método setter para asignar la cantidad disponible del equipo
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    // Método getter para obtener el ID del equipo
    public int getIdEquipo() {
        return idEquipo;
    }

    // Método setter para asignar el ID del equipo
    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    // Método getter para obtener el nombre del equipo
    public String getNombreEquipo() {
        return nombreEquipo;
    }

    // Método setter para asignar el nombre del equipo
    public void setNombreEquipo(String nombre) {
        this.nombreEquipo = nombre;
    }

    // Método getter para obtener la descripción del equipo
    public String getDescripcion() {
        return descripcion;
    }

    // Método setter para asignar la descripción del equipo
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // Método getter para obtener el estado del equipo
    public String getEstado() {
        return estado;
    }

    // Método setter para asignar el estado del equipo
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    
}