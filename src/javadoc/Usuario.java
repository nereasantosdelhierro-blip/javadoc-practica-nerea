package javadoc;

/**
 * Representa un usuario del sistema
 * @author Nerea
 * @version 1.0
 * @since 2026
 */
public class Usuario {

    private String nombre;
    private int edad;

    /**
     * Crear nuevo usuario
     * @param nombre nombre usuario
     * @param edad edad usuario
     */
    public Usuario(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    /**
     * Devuelve nombre de usuario
     * @return nombre de usuario
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve edad del usuario.
     * @return edad del usuario
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Método obsoleto, devuelve descripción simple.
     * @deprecated usar getNombre() o getEdad()
     * @return texto con el nombre
     */
    @Deprecated
    public String descripcionSimple() {
        return "Usuario: " + nombre;
    }

}