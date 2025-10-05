//Ejercicio 3: Tabla de multiplicar
//Lee un número del 1 al 10.
//Imprime su tabla de multiplicar usando for.
import java.util.Scanner;
public class ejercicio3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.printf("Ingresar un numero (1-10): ");
        int num = input.nextInt();
        for (int i = 1; i <= 10; i++) {
            int resultado = i*num;
            System.out.printf(i+" * "+num+" = "+resultado+"\n");
        }
    }
}