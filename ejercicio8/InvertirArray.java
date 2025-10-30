package ejercicio8;

import java.util.Scanner;

public class InvertirArray {
    public static String[] invertirArray(String[] arreglo) {
        String[] invertido = new String[arreglo.length];
        for (int i = 0; i < arreglo.length; i++) {
            invertido[i] = arreglo[arreglo.length - 1 - i];
        }
        return invertido;
    }

    public static void main(String[] args) {
        Scanner keyboard= new Scanner(System.in);
        int cantidad;
         

        System.out.print("Ingrese la cantidad de elementos del array: ");
        cantidad = Integer.parseInt(keyboard.nextLine());

        String[] array = new String[cantidad];
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese el elemento " + (i + 1) + ": ");
            array[i] = keyboard.nextLine();
        }

        System.out.print("\nArray original: [");
        for (int i = 0; i < cantidad; i++) {
            System.out.print(array[i]);
            if (i < cantidad - 1)
                System.out.print(", ");
        }
        System.out.println("]");

        String[] invertido = invertirArray(array);

        System.out.print("Array invertido: [");
        for (int i = 0; i < cantidad; i++) {
            System.out.print(invertido[i]);
            if (i < cantidad - 1)
                System.out.print(", ");
        }
        System.out.println("]");

        keyboard.close();
    }
    
    
}
