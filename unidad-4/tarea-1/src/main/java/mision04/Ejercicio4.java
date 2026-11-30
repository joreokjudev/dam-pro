package mision04;

/**
 * Programa de prueba de la misión 4.
 * @author joreokjudev
 * @version 1.0.1
 */
public class Ejercicio4 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 04: proyecto preparado");
        Monedero monedero = new Monedero("Shadow");
        Monedero monedero2 = new Monedero("Carlos");

        monedero.ganarMonedas(50);
        monedero.gastarMonedas(80);
        monedero.gastarMonedas(200);
        monedero.ganarMonedas(-50);

        System.out.println(monedero);

        if (monedero.equals(monedero2)) {
            System.out.println("Son el mismo monedero");
        } else {
            System.out.println("Son monederos diferentes");
        }
    }
}

