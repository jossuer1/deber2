//Ejercicio 1: Notas del estudiante
//Pide el nombre del estudiante.
//Solicita tres notas (double).
//Calcula el promedio.
//Muestra si aprueba (>=7) o reprueba.

import java.util.Scanner;
public class ejercicio1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.printf("Nombre del Estudiante: ");
        String nombre = input.nextLine();

        double[] notas = new double[3];
        double suma = 0;

        for (int i = 0; i < 3 ; i++) {
            System.out.printf("Ingresa Nota "+(i+1)+": ");
            notas[i]=input.nextDouble();
            suma += notas[i];
        }

        double promedio = suma /3;

        if (promedio>=7) {
            System.out.printf("El Estudiante "+nombre+" Aprueba con la nota: "+promedio);
        }else{
            System.out.printf("El Estudiante "+nombre+" Reprueba con la nota: "+promedio);
        }
    }
}
