package entidades;

import java.sql.Timestamp;

public class Mantenimiento {

    private int idMantenimiento;
    private int idEquipo;
    private String nombreEquipo;
    private String estado;
    private String descripcion;
    private String solucion;
    private Timestamp fechaIngreso;
    private Timestamp fechaReparacion;
    private String codigo;

    public Mantenimiento(){
        
    }
    
    public Mantenimiento(int idMantenimiento, int idEquipo, String nombreEquipo,String estado, String descripcion, String solucion,
                        Timestamp fechaIngreso, Timestamp fechaReparacion){
        
        this.idMantenimiento = idMantenimiento;
        this.idEquipo = idEquipo;
        this.nombreEquipo = nombreEquipo;
        this.estado = estado;
        this.descripcion = descripcion;
        this.solucion = solucion;
        this.fechaIngreso = fechaIngreso;
        this.fechaReparacion = fechaReparacion;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public int getIdMantenimiento() {
        return idMantenimiento;
    }

    public void setIdMantenimiento(int idMantenimiento) {
        this.idMantenimiento = idMantenimiento;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getSolucion() {
        return solucion;
    }

    public void setSolucion(String solucion) {
        this.solucion = solucion;
    }

    public Timestamp getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Timestamp fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public Timestamp getFechaReparacion() {
        return fechaReparacion;
    }

    public void setFechaReparacion(Timestamp fechaReparacion) {
        this.fechaReparacion = fechaReparacion;
    }
    
    
}
