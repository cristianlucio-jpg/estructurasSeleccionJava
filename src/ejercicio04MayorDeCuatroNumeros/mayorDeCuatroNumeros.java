package ejercicio04;

import java.util.Scanner;

/**
 * Clase mayorDeCuatroNumeros.
 * 
 * Objetivo: Determinar el mayor entre cuatro números decimales.
 * 
 * Contenido temático:
 * - Condicionales múltiples.
 * - Uso de variable auxiliar para almacenar el mayor.
 * - Entrada y salida de datos.
 * 
 * Ejemplo:
 * Ingrese: 3,2  12,4  7,5  9,2 → Resultado: El mayor es 12.4
 * 
 * @author Cristian Alexis Lucio Narvaéz
 */
public class mayorDeCuatroNumeros {

    /**
     * Método principal que ejecuta el programa.
     * 
     * Este método solicita cuatro números enteros,
     * los compara usando condicionales múltiples
     * y muestra cuál es el mayor.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // Se leen los cuatro números ingresados por el usuario
        System.out.print("Ingrese el primer número decimal(,): ");
        double primerNumero = teclado.nextDouble();
        System.out.print("Ingrese el segundo número decimal(,): ");
        double segundoNumero = teclado.nextDouble();
        System.out.print("Ingrese el tercer número decimal(,): ");
        double tercerNumero = teclado.nextDouble();
        System.out.print("Ingrese el cuarto número decimal(,): ");
        double cuartoNumero = teclado.nextDouble();

        // Se usa una variable auxiliar para almacenar el mayor encontrado
        double numeroMayor = primerNumero;
        if (segundoNumero > numeroMayor) numeroMayor = segundoNumero;
        if (tercerNumero > numeroMayor) numeroMayor = tercerNumero;
        if (cuartoNumero > numeroMayor) numeroMayor = cuartoNumero;

        // Se muestra el resultado final
        System.out.println("El mayor es: " + numeroMayor);

        teclado.close(); // Se cierra el recurso Scanner
    }
}

