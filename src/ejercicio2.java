// Ejercicio 2: Números pares
// Pregunta cuántos números se van a ingresar.
// Usa un for para leer cada número.
// Muestra cuántos números pares se ingresaron.

import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("¿Cuántos números quieres ingresar?: ");
        int cantidad = input.nextInt();
        int pares = 0;
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingresa el número " + (i + 1) + ": ");
            int numero = input.nextInt();
            if (numero % 2 == 0) {
                pares++;
            }
        }
        System.out.println("Números pares ingresados: " + pares);
    }
}
