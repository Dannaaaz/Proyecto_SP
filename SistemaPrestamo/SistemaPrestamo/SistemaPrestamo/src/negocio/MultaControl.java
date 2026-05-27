package negocio;

import Dao.MultaDao;
import entidades.Multa;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class MultaControl {

    private final MultaDao dao;
    private Multa obj;
    private DefaultTableModel modeloTabla;
    public int registrosMostrados;

    public MultaControl() {
        this.dao = new MultaDao();
        this.obj = new Multa();
    }

    public DefaultTableModel listar(String texto, int totalPorPagina, int numPagina) {

        List<Multa> lista = new ArrayList<>();
        lista.addAll(dao.listar(texto, totalPorPagina, numPagina));

        String[] titulos = {
            "ID",
            "USUARIO",
            "TIPO MULTA",
            "DESCRIPCIÓN",
            "VALOR MULTA",
            "ESTADO",
            "FECHA GENERACIÓN",
            "FECHA PAGO"
        };

        this.modeloTabla = new DefaultTableModel(null, titulos) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        this.registrosMostrados = 0;

        for (Multa item : lista) {

            this.modeloTabla.addRow(new Object[]{
                item.getIdMulta(),
                dao.obtenerNombreUsuario(item.getIdPrestamo()),
                item.getTipoMulta(),
                item.getDescripcion(),
                item.getValorMulta(),
                item.getEstadoMulta(),
                item.getFechaGeneracion(),
                item.getFechaPago()
            });

            this.registrosMostrados++;
        }

        return this.modeloTabla;
    }

    public String insertar(
            int idPrestamo,
            String tipoMulta,
            String descripcion,
            double valorMulta,
            String estadoMulta
    ) {

        obj = new Multa();

        obj.setIdPrestamo(idPrestamo);
        obj.setTipoMulta(tipoMulta);
        obj.setDescripcion(descripcion);
        obj.setValorMulta(valorMulta);
        obj.setEstadoMulta(estadoMulta);

        if (dao.insertar(obj)) {
            return "OK";
        } else {
            return "Error al registrar multa";
        }
    }

    public String editar(
            int idMulta,
            int idPrestamo,
            String tipoMulta,
            String descripcion,
            double valorMulta,
            String estadoMulta
    ) {

        obj = new Multa();

        obj.setIdMulta(idMulta);
        obj.setIdPrestamo(idPrestamo);
        obj.setTipoMulta(tipoMulta);
        obj.setDescripcion(descripcion);
        obj.setValorMulta(valorMulta);
        obj.setEstadoMulta(estadoMulta);

        if (dao.editar(obj)) {
            return "OK";
        } else {
            return "Error al editar multa";
        }
    }

    public String eliminar(int id) {

        if (dao.eliminar(id)) {
            return "OK";
        } else {
            return "Error al eliminar multa";
        }
    }

    public String pagar(int id) {

        if (dao.pagar(id)) {
            return "OK";
        } else {
            return "Error al pagar multa";
        }
    }

    public int total() {
        return dao.total();
    }

    public int totalMostrados() {
        return this.registrosMostrados;
    }
}