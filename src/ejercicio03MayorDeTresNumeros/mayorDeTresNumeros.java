package ejercicio03;

import java.util.Scanner;

/**
 * Clase mayorDeTresNumeros.
 * 
 * Objetivo: Determinar el mayor entre tres números decimales.
 * 
 * Contenido temático:
 * - Condicionales anidados: permiten comparar progresivamente los valores
 *   y actualizar el mayor encontrado.
 * - Variable auxiliar: almacena el mayor hasta el momento, evitando repetir lógica.
 * - Entrada con Scanner: captura los números ingresados por el usuario.
 * - Salida con System.out: muestra el resultado final en pantalla.
 * 
 * Ejemplo:
 * Ingrese: 4,5  9,2  7,5 → Resultado: El mayor es 9.2
 * 
 * @author Cristian Alexis Lucio Narvaéz
 */
public class mayorDeTresNumeros {

    /**
     * Método principal que ejecuta el programa.
     * 
     * Este método solicita tres números reales,
     * los compara usando condicionales anidados
     * y muestra cuál es el mayor.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingrese el primer número decimal(,): ");
        double primerNumero = teclado.nextDouble();
        System.out.println("Ingrese el segundo número decimal(,): ");
        double segundoNumero = teclado.nextDouble();
        System.out.println("Ingrese el tercer número decimal(,): ");
        double tercerNumero = teclado.nextDouble();

        // Se usa una variable auxiliar para almacenar el mayor encontrado
        double numeroMayor = primerNumero;

        if (segundoNumero > numeroMayor) {
            numeroMayor = segundoNumero;
        }
        if (tercerNumero > numeroMayor) {
            numeroMayor = tercerNumero;
        }

        // Se muestra el resultado final
        System.out.println("El mayor es: " + numeroMayor);

        teclado.close(); // Se cierra el recurso Scanner
    }
}
