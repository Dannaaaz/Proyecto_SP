package negocio;

public class Sesion {
    public static String nombre;
    public static String tipoUsuario;
    
    public static void limpiar() {
        nombre = null;
        tipoUsuario = null;
    }
}
