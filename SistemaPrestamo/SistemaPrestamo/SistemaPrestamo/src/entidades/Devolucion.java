package entidades;

// La clase Devolucion representa la información de una devolución de un equipo
// Está relacionada directamente con un préstamo, ya que cada devolución pertenece a un préstamo
public class Devolucion {

    // Identificador único de la devolución (clave primaria en la base de datos)
    private int idDevolucion;

    // Identificador del préstamo asociado a esta devolución (clave foránea)
    private int idPrestamo;

    // Estado en el que se devuelve el equipo (por ejemplo: "BUENO" o "DAÑADO")
    private String estadoEquipo;
    
    // Constructor vacío
    // Permite crear un objeto sin inicializar sus atributos
    public Devolucion(){
        
    }
    
    // Constructor con parámetros
    // Permite crear un objeto Devolucion con todos sus atributos inicializados
    public Devolucion(int idDevolucion, int idPrestamo, String estadoEquipo){
        this.idDevolucion = idDevolucion;   // Se asigna el ID de la devolución
        this.idPrestamo = idPrestamo;       // Se asigna el ID del préstamo
        this.estadoEquipo = estadoEquipo;   // Se asigna el estado del equipo
    }

    // Método getter para obtener el ID de la devolución
    public int getIdDevolucion() {
        return idDevolucion;
    }

    // Método setter para asignar el ID de la devolución
    public void setIdDevolucion(int idDevolucion) {
        this.idDevolucion = idDevolucion;
    }

    // Método getter para obtener el ID del préstamo asociado
    public int getIdPrestamo() {
        return idPrestamo;
    }

    // Método setter para asignar el ID del préstamo
    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    // Método getter para obtener el estado del equipo devuelto
    public String getEstadoEquipo() {
        return estadoEquipo;
    }

    // Método setter para asignar el estado del equipo
    public void setEstadoEquipo(String estadoEquipo) {
        this.estadoEquipo = estadoEquipo;
    }
    
    
}