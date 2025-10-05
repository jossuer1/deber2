//Ejercicio 4 (opcional reto):
//pide nombre, edad y altura.
//Si tiene más de 18 años y mide más de 1.60m, mostrar "Aceptado para el equipo".
//Si no, mostrar "No cumple los requisitos".


import java.util.Scanner;
public class ejercicio4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("REQUISITO PARA EL EQUIPO");

        int edad;
        double altura;

        while (true) {
            System.out.print("Ingrese tu Edad: ");
            edad = input.nextInt();
            System.out.print("Ingrese tu Estatura en metros (ej: 1,75): ");
            altura = input.nextDouble();

            if (edad < 0 || altura <= 0) {
                System.out.println("La edad y estatura no pueden ser menores o iguales a 0.\n");
                continue;
            }
            if (edad < 18 || altura < 1.60) {
                System.out.println("No cumples la edad o la estatura mínima para el Equipo.\n");
            } else {
                System.out.println("Cumples la edad y estatura para el Equipo.");
                break;
            }

        }
    }
}