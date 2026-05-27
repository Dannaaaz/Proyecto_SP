package negocio;

import Dao.AdministradorDao;
import entidades.Administrador;
import java.security.*;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class AdministradorControl {

    private final AdministradorDao dao;
    private static final int ITERATIONS = 65536;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_BYTES = 16;

    public AdministradorControl() {
        this.dao = new AdministradorDao();
    }

    /**
     * Prepara el modelo de la tabla para el FrmEmpleados. Filtra
     * automáticamente para mostrar solo personal administrativo.
     */
    public DefaultTableModel listar(String texto, int totalPorPagina, int numPagina) {
        List<Administrador> lista = dao.listar(texto, totalPorPagina, numPagina);
        String[] titulos = {"ID", "NOMBRE", "ROL", "CORREO", "TELEFONO", "TIPO DOCUMENTO", "DOCUMENTO"};

        DefaultTableModel modelo = new DefaultTableModel(null, titulos) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        String[] registro = new String[7];
        for (Administrador item : lista) {
            registro[0] = String.valueOf(item.getIdRegistroUsuario());
            registro[1] = item.getNombre();
            registro[2] = item.getTipoUsuario();
            registro[3] = item.getCorreo();
            registro[4] = item.getTelefono();
            registro[5] = item.getTipoDocumento();
            registro[6] = item.getDocumento();
            modelo.addRow(registro);
        }
        return modelo;
    }

    public String insertar(Administrador a) {
        if (dao.existeDato("documento", a.getDocumento())) {
            return "El número de documento ya está registrado.";
        }

        // 2. Validar Correo (asumiendo que la columna en SQL se llama "correo")
        if (dao.existeDato("correo", a.getCorreo())) {
            return "El correo electrónico ya está registrado.";
        }

        // 3. Validar Teléfono (asumiendo que la columna en SQL se llama "telefono")
        if (dao.existeDato("telefono", a.getTelefono())) {
            return "El número de teléfono ya está registrado.";
        }

        // --- Si pasó las validaciones, procedemos con la seguridad ---
        // Encriptar clave antes de guardar
        String hash = hashPassword(a.getClave());
        if (hash == null) {
            return "Error al procesar la seguridad de la contraseña.";
        }
        a.setClave(hash);

        // 4. Intento de inserción final
        if (dao.insertar(a)) {
            return "OK";
        } else {
            return "Error en el registro del administrador.";
        }
    }

    public String editar(Administrador a) {
        // En el editar usualmente no cambiamos la clave en este formulario simple
        if (dao.editar(a)) {
            return "OK";
        } else {
            return "Error al actualizar los datos.";
        }
    }

    public String eliminar(int id) {
        if (dao.eliminar(id)) {
            return "OK";
        } else {
            return "No se pudo eliminar el registro.";
        }
    }

    public int total() {
        return dao.total();
    }

    public boolean login(String correo, String claveIngresada) {

        if (correo.isEmpty() || claveIngresada.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese sus credenciales.");
            return false;
        }

        // 2. Llamada al DAO (el que ya tienes que busca por correo)
        Administrador a = dao.login(correo);

        if (a != null) {
            LOG.info("Login: usuario encontrado - " + a.getCorreo() + " tipo=" + a.getTipoUsuario() + " claveLong=" + (a.getClave() != null ? a.getClave().length() : "null"));
            // 3. Verificación de la contraseña hasheada
            if (verificarPassword(claveIngresada, a.getClave())) {

                // --- AQUÍ GUARDAMOS LOS DATOS EN LA SESIÓN ---
                Sesion.nombre = a.getNombre();
                Sesion.tipoUsuario = a.getTipoUsuario();
                // ---------------------------------------------

                JOptionPane.showMessageDialog(null, "Bienvenido " + a.getNombre());
                return true;
            } else {
                LOG.warning("Login: password incorrecta para " + correo);
            }
        } else {
            LOG.warning("Login: no se encontro usuario con correo " + correo);
        }

        // 4. Mensaje de error si falla el usuario o la clave
        JOptionPane.showMessageDialog(null, "Credenciales incorrectas o acceso denegado.");
        return false;
    }

    // --- MÉTODOS DE SEGURIDAD (PBKDF2) ---
    private String hashPassword(String password) {
        try {
            SecureRandom random = new SecureRandom();
            byte[] salt = new byte[SALT_BYTES];
            random.nextBytes(salt);
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, KEY_LENGTH);
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] hash = factory.generateSecret(spec).getEncoded();
            return ITERATIONS + ":" + bytesToHex(salt) + ":" + bytesToHex(hash);
        } catch (Exception e) {
            return null;
        }
    }

    private static final java.util.logging.Logger LOG = java.util.logging.Logger.getLogger(AdministradorControl.class.getName());

    private boolean verificarPassword(String password, String storedHash) {
        try {
            if (storedHash == null || storedHash.isEmpty()) {
                LOG.severe("verificarPassword: storedHash es null o vacio");
                return false;
            }
            String[] parts = storedHash.split(":");
            if (parts.length != 3) {
                LOG.severe("verificarPassword: hash con formato incorrecto, partes=" + parts.length);
                return false;
            }
            int iterations = Integer.parseInt(parts[0]);
            byte[] salt = hexToBytes(parts[1]);
            byte[] hash = hexToBytes(parts[2]);
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, iterations, hash.length * 8);
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] testHash = factory.generateSecret(spec).getEncoded();
            return MessageDigest.isEqual(hash, testHash);
        } catch (Exception e) {
            LOG.severe("verificarPassword: excepcion - " + e.getClass().getName() + ": " + e.getMessage());
            return false;
        }
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    private byte[] hexToBytes(String hex) {
        byte[] bytes = new byte[hex.length() / 2];
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) Integer.parseInt(hex.substring(i * 2, i * 2 + 2), 16);
        }
        return bytes;
    }
}
