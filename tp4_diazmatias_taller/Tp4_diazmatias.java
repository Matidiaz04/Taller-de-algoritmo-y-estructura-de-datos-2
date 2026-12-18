/**
 * Implementación de un Algoritmo Genético Simple en Java para la resolución del problema planteado.
 * * Objetivo: Llegar a la cadena óptima compuesta por veinte dígitos '1' (H(x) = 40).
 */

import java.util.Random;

public class AlgoritmoGenetico {

    // Constantes del problema
    private static final int LONGITUD_CADENA = 20;
    private static final int APTITUD_MAXIMA = 40;

    public static void main(String[] args) {
        Random random = new Random();
        
        // 1. Generar la primera cadena de caracteres de forma aleatoria (Cadena Principal)
        int[] cadenaPrincipal = generarCadenaAleatoria(random);
        int aptitudPrincipal = calcularAptitud(cadenaPrincipal);
        
        int numeroCruces = 0;
        int iteracionesTotales = 1; // Contador de generaciones/intentos

        System.out.println("======================================================================");
        System.out.println("SIMULACIÓN DE ALGORITMO GENÉTICO");
        System.out.println("======================================================================");
        System.out.println("Generación Inicial (Muestra 1):");
        imprimirCadena(cadenaPrincipal, aptitudPrincipal);
        System.out.println("----------------------------------------------------------------------");

        // Ciclo principal hasta encontrar la solución óptima (H(x) = 40)
        while (aptitudPrincipal < APTITUD_MAXIMA) {
            iteracionesTotales++;
            
            // 2. Generar una segunda cadena aleatoria para realizar el cruce
            int[] segundaCadena = generarCadenaAleatoria(random);
            
            // 3. Aplicar la regla de cruce (Dígitos iguales = 1, Dígitos diferentes = 0)
            int[] cadenaResultante = realizarCruce(cadenaPrincipal, segundaCadena);
            int aptitudResultante = calcularAptitud(cadenaResultante);
            
            numeroCruces++;

            // 4. Evaluar si la nueva cadena es más apta (Criterio de aceptación)
            if (aptitudResultante > aptitudPrincipal) {
                // Se acepta la nueva cadena como la cadena principal
                cadenaPrincipal = cadenaResultante;
                aptitudPrincipal = aptitudResultante;
                
                System.out.println("-> ¡Nueva cadena apta encontrada en Cruce #" + numeroCruces + " (Iteración " + iteracionesTotales + ")!");
                imprimirCadena(cadenaPrincipal, aptitudPrincipal);
                System.out.println("----------------------------------------------------------------------");
            }
            // Si es igual o menor, se descarta implícitamente y se continúa el ciclo
        }

        // Fin de la simulación
        System.out.println("======================================================================");
        System.out.println("SOLUCIÓN ÓPTIMA ALCANZADA");
        System.out.println("======================================================================");
        System.out.println("Número total de cruces realizados: " + numeroCruces);
        System.out.println("Número total de iteraciones: " + iteracionesTotales);
        System.out.print("Cadena Óptima Resultante: ");
        for (int digito : cadenaPrincipal) {
            System.out.print(digito + " ");
        }
        System.out.println("\nH(x) Final = " + aptitudPrincipal);
        System.out.println("======================================================================");
    }

    /**
     * Genera un arreglo de enteros con valores binarios (0 o 1) de forma aleatoria utilizando un objeto Random.
     */
    private static int[] generarCadenaAleatoria(Random random) {
        int[] cadena = new int[LONGITUD_CADENA];
        for (int i = 0; i < LONGITUD_CADENA; i++) {
            cadena[i] = random.nextInt(2); // Genera 0 o 1
        }
        return cadena;
    }

    /**
     * Evalúa la función de aptitud H(x) = ∑ (x * 2) para cada posición de la cadena.
     */
    private static int calcularAptitud(int[] cadena) {
        int suma = 0;
        for (int digito : cadena) {
            suma += (digito * 2);
        }
        return suma;
    }

    /**
     * Realiza el cruce entre dos cadenas según la regla lógica:
     * Dígitos iguales -> 1
     * Dígitos diferentes -> 0
     * (Equivalente a una operación lógica XNOR)
     */
    private static int[] realizarCruce(int[] cadenaA, int[] cadenaB) {
        int[] resultado = new int[LONGITUD_CADENA];
        for (int i = 0; i < LONGITUD_CADENA; i++) {
            if (cadenaA[i] == cadenaB[i]) {
                resultado[i] = 1;
            } else {
                resultado[i] = 0;
            }
        }
        return resultado;
    }

    /**
     * Método auxiliar para imprimir de forma clara la estructura de la cadena y su aptitud.
     */
    private static void imprimirCadena(int[] cadena, int aptitud) {
        System.out.print("Cadena: ");
        for (int digito : cadena) {
            System.out.print(digito + " ");
        }
        System.out.println(" | H(x) = " + aptitud);
    }
}
