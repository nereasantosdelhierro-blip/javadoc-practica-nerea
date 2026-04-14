package javadoc;

/**
 * Gestiona un conjunto fijo de usuarios usando un array.
 * Permite añadir y buscar usuarios.
 *
 * @author Nerea
 * @version 1.0
 * @since 2026
 */
public class GestorUsuarios {

    /** Array de usuarios. */
    private Usuario[] usuarios;

    /** Número de usuarios almacenados. */
    private int contador;

    /**
     * Crea gestor con capacidad
     * @param capacidad num max de usuarios
     */
    public GestorUsuarios(int capacidad) {
        usuarios = new Usuario[capacidad];
        contador = 0;
    }

    /**
     * Añadir usuario
     * @param usuario usuario añadido
     * @return true si se añadió, false si está lleno
     */
    public boolean agregarUsuario(Usuario usuario) {
        if (contador >= usuarios.length) {
            return false; // no hay espacio
        }
        usuarios[contador] = usuario;
        contador++;
        return true;
    }

    /**
     * Busca usuario por nombre.
     * @param nombre nombre de usuario
     * @return usuario encontrado
     * @throws IllegalArgumentException si no existe
     */
    public Usuario buscarUsuario(String nombre) {
        for (int cont = 0; cont < contador; cont++) {
            if (usuarios[cont].getNombre().equalsIgnoreCase(nombre)) {
                return usuarios[cont];
            }
        }
        throw new IllegalArgumentException("No existe usuario con ese nombre");
    }

    /**
     * Método obsoleto que devuelve cuántos usuarios hay
     * @deprecated usar getTotalUsuarios()
     * @return número de usuarios
     */
    @Deprecated
    public int contarUsuarios() {
        return contador;
    }

    /**
     * Devuelve total de usuarios almacenados.
     * @return cantidad de usuarios
     */
    public int getTotalUsuarios() {
        return contador;
    }
}
