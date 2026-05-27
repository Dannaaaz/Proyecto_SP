package entidades;

import java.sql.Timestamp;

// La clase Multa representa una sanción aplicada a un usuario
// cuando devuelve un equipo fuera del tiempo establecido
public class Multa {

    private int idMulta;
    private int idPrestamo;
    private String tipoMulta;
    private String descripcion;
    private double valorMulta;
    private String estadoMulta;
    private Timestamp fechaGeneracion;
    private Timestamp fechaPago;

    private String nombreEquipo;
    private String codigoEquipo;

    // Constructor vacío
    // Permite crear el objeto sin inicializar sus atributos
    public Multa() {

    }

    // Constructor con parámetros
    // Permite crear un objeto Multa con todos sus atributos inicializados
    public Multa(int idMulta, int idPrestamo, String tipoMulta, String descripcion,
            double valorMulta, String estadoMulta, Timestamp fechaGeneracion, Timestamp fechaPago) {

        this.idMulta = idMulta;
        this.idPrestamo = idPrestamo;
        this.tipoMulta = tipoMulta;
        this.descripcion = descripcion;
        this.valorMulta = valorMulta;
        this.estadoMulta = estadoMulta;
        this.fechaGeneracion = fechaGeneracion;
        this.fechaPago = fechaPago;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public String getCodigoEquipo() {
        return codigoEquipo;
    }

    public void setCodigoEquipo(String codigoEquipo) {
        this.codigoEquipo = codigoEquipo;
    }

    public int getIdMulta() {
        return idMulta;
    }

    public void setIdMulta(int idMulta) {
        this.idMulta = idMulta;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public String getTipoMulta() {
        return tipoMulta;
    }

    public void setTipoMulta(String tipoMulta) {
        this.tipoMulta = tipoMulta;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getValorMulta() {
        return valorMulta;
    }

    public void setValorMulta(double valorMulta) {
        this.valorMulta = valorMulta;
    }

    public String getEstadoMulta() {
        return estadoMulta;
    }

    public void setEstadoMulta(String estadoMulta) {
        this.estadoMulta = estadoMulta;
    }

    public Timestamp getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(Timestamp fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public Timestamp getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(Timestamp fechaPago) {
        this.fechaPago = fechaPago;
    }

}
