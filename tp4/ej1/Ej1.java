package tp4.ej1;

import java.util.Arrays;

/**
 * Ejercicio 1 - Oficina de correos por mejora iterativa.
 *
 * Objetivo: encontrar la posicion de la oficina que minimiza la distancia
 * promedio a todos los pueblos (equivale a minimizar la SUMA de distancias).
 *
 * Idea del algoritmo (busqueda local con paso adaptativo):
 *   1. Se parte de una solucion factible: el promedio de las coordenadas.
 *   2. Se prueba mover la oficina un paso a la izquierda y un paso a la derecha.
 *   3. Si alguno de los dos movimientos reduce el costo, se acepta (mejora).
 *   4. Si ninguno mejora, el optimo esta a menos de un paso de distancia
 *      (porque la funcion de costo es convexa), asi que se achica el paso a la mitad.
 *   5. Se repite hasta que el paso es menor que la precision pedida.
 */
public class Ej1 {

    private static final double PASO_INICIAL = 0.1;   // tamanio del primer paso
    private static final double PRECISION = 0.001;    // cuando el paso baja de esto, se corta

    private static double ubicarOficina(int[] coordenadasPueblos) {
        int cantidadPueblos = coordenadasPueblos.length;

        // ---------- Solucion inicial: el promedio de las coordenadas ----------
        double sumaCoordenadas = 0.0;
        for (int i = 0; i < cantidadPueblos; i++) {
            sumaCoordenadas += coordenadasPueblos[i];
        }
        double posicionOficina = sumaCoordenadas / cantidadPueblos;          // solucion actual
        double costoActual = costoTotal(coordenadasPueblos, posicionOficina); // su funcion objetivo

        double tamanioPaso = PASO_INICIAL;

        // ---------- Mejora iterativa ----------
        while (tamanioPaso > PRECISION) {

            // Probar un paso hacia la izquierda
            double costoIzquierda = costoTotal(coordenadasPueblos, posicionOficina - tamanioPaso);

            if (costoIzquierda < costoActual) {
                // Moverse a la izquierda mejora la solucion: se acepta
                posicionOficina -= tamanioPaso;
                costoActual = costoIzquierda;
            } else {
                // Probar un paso hacia la derecha
                double costoDerecha = costoTotal(coordenadasPueblos, posicionOficina + tamanioPaso);

                if (costoDerecha < costoActual) {
                    // Moverse a la derecha mejora la solucion: se acepta
                    posicionOficina += tamanioPaso;
                    costoActual = costoDerecha;
                } else {
                    // Ningun vecino mejora: el optimo esta dentro de [pos - paso, pos + paso].
                    // Se achica el paso para refinar la busqueda.
                    tamanioPaso = tamanioPaso / 2;
                }
            }
        }

        return posicionOficina;
    }

    /**
     * Funcion objetivo: suma de las distancias de la oficina a cada pueblo.
     * Es O(n) porque recorre todos los pueblos.
     */
    private static double costoTotal(int[] coordenadasPueblos, double posicionOficina) {
        double sumaDistancias = 0.0;
        for (int i = 0; i < coordenadasPueblos.length; i++) {
            sumaDistancias += Math.abs(posicionOficina - coordenadasPueblos[i]);
        }
        return sumaDistancias;
    }

    public static void main(String[] args) {
        int[] pueblos = {10, 2, 7, 15, 3, 3, 40};

        double posicion = ubicarOficina(pueblos);
        double costo = costoTotal(pueblos, posicion);

        System.out.println("Pueblos: " + Arrays.toString(pueblos));
        System.out.printf("Oficina en: %.3f%n", posicion);
        System.out.printf("Suma de distancias: %.3f%n", costo);
        System.out.printf("Distancia promedio: %.3f%n", costo / pueblos.length);
    }
}
