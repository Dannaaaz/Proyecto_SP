package negocio;

import Dao.EquipoIndividualDao;
import entidades.EquipoIndividual;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.DefaultTableModel;

public class EquipoIndividualControl {

    private final EquipoIndividualDao dao;

    private EquipoIndividual obj;

    private DefaultTableModel modeloTabla;

    public int registrosMostrados;

    public EquipoIndividualControl() {

        this.dao = new EquipoIndividualDao();

        this.obj = new EquipoIndividual();
    }

    public DefaultTableModel listar(
            String texto,
            int totalPorPagina,
            int numPagina
    ) {

        List<EquipoIndividual> lista = new ArrayList<>();

        lista.addAll(
                dao.listar(
                        texto,
                        totalPorPagina,
                        numPagina
                )
        );

        String[] titulos = {
            "ID",
            "ID EQUIPO",
            "CÓDIGO",
            "ESTADO"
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

        for (EquipoIndividual item : lista) {

            this.modeloTabla.addRow(
                    new Object[]{
                        item.getIdEquipoIndividual(),
                        item.getIdEquipo(),
                        item.getCodigo(),
                        item.getEstado()
                    }
            );

            this.registrosMostrados++;
        }

        return this.modeloTabla;
    }

    public DefaultTableModel listarPorEquipo(
            int idEquipo,
            String texto,
            int totalPorPagina,
            int numPagina
    ) {

        List<EquipoIndividual> lista = new ArrayList<>();

        lista.addAll(
                dao.listarPorEquipo(
                        idEquipo,
                        texto,
                        totalPorPagina,
                        numPagina
                )
        );

        String[] titulos = {
            "ID",
            "CÓDIGO",
            "ESTADO"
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

        for (EquipoIndividual item : lista) {

            this.modeloTabla.addRow(
                    new Object[]{
                        item.getIdEquipoIndividual(),
                        item.getCodigo(),
                        item.getEstado()
                    }
            );

            this.registrosMostrados++;
        }

        return this.modeloTabla;
    }

    public DefaultTableModel listarDisponibles() {

        List<EquipoIndividual> lista = new ArrayList<>();

        lista.addAll(
                dao.listarDisponibles()
        );

        String[] titulos = {
            "ID",
            "ID EQUIPO",
            "CÓDIGO",
            "ESTADO"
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

        for (EquipoIndividual item : lista) {

            this.modeloTabla.addRow(
                    new Object[]{
                        item.getIdEquipoIndividual(),
                        item.getIdEquipo(),
                        item.getCodigo(),
                        item.getEstado()
                    }
            );

            this.registrosMostrados++;
        }

        return this.modeloTabla;
    }

    public String insertar(
            int idEquipo,
            String codigo,
            String estado
    ) {

        obj = new EquipoIndividual();

        obj.setIdEquipo(idEquipo);

        obj.setCodigo(codigo);

        obj.setEstado(estado);

        if (dao.existe(codigo)) {

            return "El código ya existe";
        }

        if (dao.insertar(obj)) {

            return "OK";

        } else {

            return "Error al registrar equipo individual";
        }
    }

    public String editar(
            int idEquipoIndividual,
            int idEquipo,
            String codigo,
            String estado
    ) {

        obj = new EquipoIndividual();

        obj.setIdEquipoIndividual(
                idEquipoIndividual
        );

        obj.setIdEquipo(idEquipo);

        obj.setCodigo(codigo);

        obj.setEstado(estado);

        if (dao.actualizar(obj)) {

            return "OK";

        } else {

            return "Error al editar equipo individual";
        }
    }

    public String activar(
            int idEquipoIndividual
    ) {

        if (dao.activar(idEquipoIndividual)) {

            return "OK";

        } else {

            return "Error al activar equipo individual";
        }
    }

    public String desactivar(
            int idEquipoIndividual
    ) {

        if (dao.desactivar(idEquipoIndividual)) {

            return "OK";

        } else {

            return "Error al desactivar equipo individual";
        }
    }

    public String cambiarEstado(
            int idEquipoIndividual,
            String estado
    ) {

        if (dao.cambiarEstado(
                idEquipoIndividual,
                estado
        )) {

            return "OK";

        } else {

            return "Error al cambiar estado";
        }
    }

    public EquipoIndividual obtenerPorId(
            int id
    ) {

        return dao.obtenerPorId(id);
    }

    public int total() {

        return dao.total();
    }

    public int totalPorEquipo(int idEquipo) {

        return dao.totalPorEquipo(idEquipo);
    }

    public int totalMostrados() {

        return this.registrosMostrados;
    }
}
