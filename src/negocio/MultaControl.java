package negocio;

import Dao.MultaDao;
import entidades.Multa;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class MultaControl {

    private final MultaDao dao;
    private Multa obj;
    private DefaultTableModel modeloTabla;
    public int registrosMostrados;

    public MultaControl() {

        this.dao = new MultaDao();
        this.obj = new Multa();
    }

    public DefaultTableModel listar(
            String texto,
            int totalPorPagina,
            int numPagina
    ) {

        List<Multa> lista = new ArrayList<>();

        lista.addAll(
                dao.listar(
                        texto,
                        totalPorPagina,
                        numPagina
                )
        );

        String[] titulos = {
            "ID",
            "USUARIO",
            "EQUIPO",
            "TIPO MULTA",
            "DESCRIPCIÓN",
            "VALOR MULTA",
            "ESTADO",
            "FECHA GENERACIÓN",
            "FECHA PAGO"
        };

        this.modeloTabla = new DefaultTableModel(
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

        // FORMATO: $10,000.0
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols();
        simbolos.setDecimalSeparator('.');
        simbolos.setGroupingSeparator(',');

        DecimalFormat formato = new DecimalFormat("$#,##0.0", simbolos);

        for (Multa item : lista) {

            this.modeloTabla.addRow(new Object[]{
                item.getIdMulta(),
                dao.obtenerNombreUsuario(
                item.getIdPrestamo()
                ),
                // EQUIPO
                item.getNombreEquipo()
                + " - "
                + item.getCodigoEquipo(),
                item.getTipoMulta(),
                item.getDescripcion(),
                // VALOR MULTA FORMATEADO
                formato.format(item.getValorMulta()),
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

        // ✅ SI YA SE CREA COMO PAGADA
        if (estadoMulta.equalsIgnoreCase("PAGADO")) {

            obj.setFechaPago(
                    new Timestamp(System.currentTimeMillis())
            );

        } else {

            obj.setFechaPago(null);
        }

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

        // ✅ LLENAR FECHA PAGO AUTOMÁTICAMENTE
        if (estadoMulta.equalsIgnoreCase("PAGADO")) {

            obj.setFechaPago(
                    new Timestamp(System.currentTimeMillis())
            );

        } else {

            obj.setFechaPago(null);
        }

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

    public String obtenerCorreoUsuario(int idMulta) {

        return dao.obtenerCorreoUsuario(idMulta);
    }

    public int totalMostrados() {

        return this.registrosMostrados;
    }
}
