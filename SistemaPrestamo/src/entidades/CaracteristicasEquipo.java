package entidades;

// Clase entidad que representa las características de un equipo
public class CaracteristicasEquipo {

    // Atributo que almacena el id de la característica
    private int idCaracteristica;

    // Atributo que almacena el id del equipo
    private int idEquipo;

    // Atributo que almacena el procesador del equipo
    private String procesador;

    // Atributo que almacena la memoria RAM del equipo
    private String ram;

    // Atributo que almacena el tipo o capacidad de almacenamiento
    private String almacenamiento;

    // Atributo que almacena la tarjeta gráfica del equipo
    private String gpu;

    // Atributo que almacena el sistema operativo del equipo
    private String sistemaOperativo;

    // Atributo que almacena el serial del equipo
    private String serial;

    // Atributo que almacena los accesorios del equipo
    private String accesorios;

    // Atributo que almacena el nombre del equipo
    private String nombreEquipo;

    // Método getter para obtener el id de la característica
    public int getIdCaracteristica() {
        return idCaracteristica;
    }

    // Método getter para obtener el nombre del equipo
    public String getNombreEquipo() {
        return nombreEquipo;
    }

    // Método setter para establecer el nombre del equipo
    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    // Método setter para establecer el id de la característica
    public void setIdCaracteristica(int idCaracteristica) {
        this.idCaracteristica = idCaracteristica;
    }

    // Método getter para obtener el id del equipo
    public int getIdEquipo() {
        return idEquipo;
    }

    // Método setter para establecer el id del equipo
    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    // Método getter para obtener el procesador
    public String getProcesador() {
        return procesador;
    }

    // Método setter para establecer el procesador
    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    // Método getter para obtener la memoria RAM
    public String getRam() {
        return ram;
    }

    // Método setter para establecer la memoria RAM
    public void setRam(String ram) {
        this.ram = ram;
    }

    // Método getter para obtener el almacenamiento
    public String getAlmacenamiento() {
        return almacenamiento;
    }

    // Método setter para establecer el almacenamiento
    public void setAlmacenamiento(String almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    // Método getter para obtener la tarjeta gráfica
    public String getGpu() {
        return gpu;
    }

    // Método setter para establecer la tarjeta gráfica
    public void setGpu(String gpu) {
        this.gpu = gpu;
    }

    // Método getter para obtener el sistema operativo
    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    // Método setter para establecer el sistema operativo
    public void setSistemaOperativo(String sistemaOperativo) {
        this.sistemaOperativo = sistemaOperativo;
    }

    // Método getter para obtener el serial del equipo
    public String getSerial() {
        return serial;
    }

    // Método setter para establecer el serial del equipo
    public void setSerial(String serial) {
        this.serial = serial;
    }

    // Método getter para obtener los accesorios del equipo
    public String getAccesorios() {
        return accesorios;
    }

    // Método setter para establecer los accesorios del equipo
    public void setAccesorios(String accesorios) {
        this.accesorios = accesorios;
    }
}