package negocio;

import Dao.CaracteristicasEquipoDao;
import entidades.CaracteristicasEquipo;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.DefaultTableModel;

public class CaracteristicasEquipoControl {

    private final CaracteristicasEquipoDao dao;

    private CaracteristicasEquipo obj;

    private DefaultTableModel modeloTabla;

    public int registrosMostrados;

    public CaracteristicasEquipoControl() {

        this.dao = new CaracteristicasEquipoDao();

        this.obj = new CaracteristicasEquipo();
    }

    public DefaultTableModel listar(
            String texto,
            int totalPorPagina,
            int numPagina
    ) {

        List<CaracteristicasEquipo> lista
                = new ArrayList<>();

        lista.addAll(
                dao.listar(
                        texto,
                        totalPorPagina,
                        numPagina
                )
        );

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

        this.modeloTabla
                = new DefaultTableModel(
                        null,
                        titulos
                ) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column
            ) {

                return false;
            }
        };

        this.registrosMostrados = 0;

        for (CaracteristicasEquipo item : lista) {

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

            this.registrosMostrados++;
        }

        return this.modeloTabla;
    }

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

        obj = new CaracteristicasEquipo();

        obj.setIdCaracteristica(
                idCaracteristica
        );

        obj.setProcesador(
                procesador
        );

        obj.setRam(
                ram
        );

        obj.setAlmacenamiento(
                almacenamiento
        );

        obj.setGpu(
                gpu
        );

        obj.setSistemaOperativo(
                sistemaOperativo
        );

        obj.setSerial(
                serial
        );

        obj.setAccesorios(
                accesorios
        );

        if (dao.actualizar(obj)) {

            return "OK";

        } else {

            return "Error al editar características";
        }
    }

    public boolean existenRegistrosIncompletos() {

        return dao.existenRegistrosIncompletos();
    }

    public CaracteristicasEquipo obtenerPorId(
            int id
    ) {

        return dao.obtenerPorId(id);
    }

    public int total() {

        return dao.total();
    }

    public int totalMostrados() {

        return this.registrosMostrados;
    }
}
