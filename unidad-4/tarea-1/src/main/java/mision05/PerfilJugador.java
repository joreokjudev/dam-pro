package mision05;

/**
 * Representa el perfil de un jugador del videojuego.
 * @author joreokjudev
 * @version 1.0.1
 */
public class PerfilJugador {
    private String nombre;
    private int nivel;
    private int experiencia;

    /**
     * Contructor por defecto
     */
    public PerfilJugador() {}

    /**
     * Constructor de la clase
     * @param nombre String con el nombre del perfil del jugador
     */
    public PerfilJugador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre pude estar nulo o vacio");
        }
        this.nombre = nombre.trim();
        this.experiencia = 0;
        this.nivel = 1;
    }
    public void ganarExperiencia(int cantidad) {

    }

    public void subirNivel() {

    }

    public void mostrarPerfil() {

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    @Override
    public String toString() {
        return getNombre();
    }

    @Override
    public boolean equals(Object object) {
        return super.equals(object);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
