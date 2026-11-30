package mision05;

/**
 * Programa de prueba de la misión 5.
 * @author joreokjudev
 * @version 1.0.1
 */
public class Ejercicio5 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 05: proyecto preparado");
        PerfilJugador perfilJugador = new PerfilJugador("Shadow");
        PerfilJugador perfilJugador2 = new PerfilJugador("Ghost");


        perfilJugador.ganarExperiencia(40);
        perfilJugador.ganarExperiencia(60);
        perfilJugador.subirNivel();
        perfilJugador2.ganarExperiencia(-10);
        perfilJugador2.subirNivel();

        System.out.println(perfilJugador);
        System.out.println(perfilJugador2);
        /**
        if (perfilJugador.equals(perfilJugador2)) {
            System.out.println("Son el mismo perfil de jugador");
        }else {
            System.out.println("Son diferentes perfiles de jugador");
        }
        **/

        if (perfilJugador.equals(perfilJugador2)) {
            System.out.println("A subido de nivel");
        }else {
            System.out.println("No ha subido de nivel");
        }
    }
}
