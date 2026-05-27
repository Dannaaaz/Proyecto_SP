package entidades;

public class EquipoIndividual {
    private int idEquipoIndividual;
    private int idEquipo;
    private String codigo;
    private String estado;

    public EquipoIndividual() {
    }

    public EquipoIndividual(
            int idEquipoIndividual,
            int idEquipo,
            String codigo,
            String estado
    ) {
        this.idEquipoIndividual = idEquipoIndividual;
        this.idEquipo = idEquipo;
        this.codigo = codigo;
        this.estado = estado;
    }

    public int getIdEquipoIndividual() {
        return idEquipoIndividual;
    }

    public void setIdEquipoIndividual(int idEquipoIndividual) {
        this.idEquipoIndividual = idEquipoIndividual;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    
}
