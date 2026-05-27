package negocio;

import Dao.CaracteristicasEquipoDao;
import entidades.CaracteristicasEquipo;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.DefaultTableModel;

// Clase de control encargada de la lógica de características de equipos
public class CaracteristicasEquipoControl {

    // DAO para acceder a la base de datos
    private final CaracteristicasEquipoDao dao;

    // Objeto auxiliar de tipo CaracteristicasEquipo
    private CaracteristicasEquipo obj;

    // Modelo de tabla para mostrar datos
    private DefaultTableModel modeloTabla;

    // Contador de registros mostrados
    public int registrosMostrados;

    // CONSTRUCTOR
    public CaracteristicasEquipoControl() {

        // Inicializa el DAO
        this.dao = new CaracteristicasEquipoDao();

        // Inicializa el objeto CaracteristicasEquipo
        this.obj = new CaracteristicasEquipo();
    }

    // MÉTODO PARA LISTAR CARACTERÍSTICAS
    public DefaultTableModel listar(
            String texto,
            int totalPorPagina,
            int numPagina
    ) {

        // Lista donde se almacenan los resultados
        List<CaracteristicasEquipo> lista
                = new ArrayList<>();

        // Obtiene registros desde el DAO
        lista.addAll(
                dao.listar(
                        texto,
                        totalPorPagina,
                        numPagina
                )
        );

        // Títulos de las columnas
        String[] titulos = {
            "ID",
            "NOMBRE",
            "PROCESADOR",
            "RAM",
            "ALMACENAMIENTO",
            "GPU",
            "SISTEMA OPERATIVO",
            "SERIAL",
            "ACCESORIOS"
        };

        // Crea el modelo de tabla
        this.modeloTabla
                = new DefaultTableModel(
                        null,
                        titulos
                ) {

            // Evita que las celdas sean editables
            @Override
            public boolean isCellEditable(
                    int row,
                    int column
            ) {

                return false;
            }
        };

        // Reinicia contador de registros mostrados
        this.registrosMostrados = 0;

        // Recorre cada registro
        for (CaracteristicasEquipo item : lista) {

            // Agrega fila al modelo de tabla
            this.modeloTabla.addRow(
                    new Object[]{
                        item.getIdCaracteristica(),
                        item.getNombreEquipo(),
                        item.getProcesador(),
                        item.getRam(),
                        item.getAlmacenamiento(),
                        item.getGpu(),
                        item.getSistemaOperativo(),
                        item.getSerial(),
                        item.getAccesorios()
                    }
            );

            // Incrementa contador
            this.registrosMostrados++;
        }

        // Retorna modelo de tabla
        return this.modeloTabla;
    }

    // MÉTODO PARA EDITAR CARACTERÍSTICAS
    public String editar(
            int idCaracteristica,
            String procesador,
            String ram,
            String almacenamiento,
            String gpu,
            String sistemaOperativo,
            String serial,
            String accesorios
    ) {

        // Crea nuevo objeto CaracteristicasEquipo
        obj = new CaracteristicasEquipo();

        // Asigna ID de la característica
        obj.setIdCaracteristica(
                idCaracteristica
        );

        // Asigna procesador
        obj.setProcesador(
                procesador
        );

        // Asigna memoria RAM
        obj.setRam(
                ram
        );

        // Asigna almacenamiento
        obj.setAlmacenamiento(
                almacenamiento
        );

        // Asigna GPU
        obj.setGpu(
                gpu
        );

        // Asigna sistema operativo
        obj.setSistemaOperativo(
                sistemaOperativo
        );

        // Asigna serial
        obj.setSerial(
                serial
        );

        // Asigna accesorios
        obj.setAccesorios(
                accesorios
        );

        // Actualiza en base de datos
        if (dao.actualizar(obj)) {

            return "OK";

        } else {

            return "Error al editar características";
        }
    }

    // MÉTODO PARA VALIDAR SI EXISTEN REGISTROS INCOMPLETOS
    public boolean existenRegistrosIncompletos() {

        // Retorna validación desde el DAO
        return dao.existenRegistrosIncompletos();
    }

    // MÉTODO PARA OBTENER REGISTRO POR ID
    public CaracteristicasEquipo obtenerPorId(
            int id
    ) {

        // Retorna registro encontrado
        return dao.obtenerPorId(id);
    }

    // MÉTODO PARA OBTENER TOTAL DE REGISTROS
    public int total() {

        // Retorna total desde el DAO
        return dao.total();
    }

    // MÉTODO PARA OBTENER TOTAL MOSTRADO
    public int totalMostrados() {

        // Retorna contador de registros mostrados
        return this.registrosMostrados;
    }
}