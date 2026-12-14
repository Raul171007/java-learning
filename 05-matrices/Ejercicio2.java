package Relacion4;

import java.util.Scanner;

import static Relacion4.BibliotecaArraysBidimensionales.*;
import static Relacion3.BibliotecaFuncionesArrays.*;

public class Ejercicio2 {

    public static int nEsimo(int [][] array, int posicion){
        int resultado = -1;
        int aumento = 0;

        for (int fila = 0; fila < array.length; fila++) {
            for (int columna = 0; columna < array[fila].length; columna++) {
                if (posicion == aumento){
                    resultado = array [fila][columna];
                }
                aumento++;
            }
        }

        return resultado;
   }

    static void main() {
        Scanner s = new Scanner(System.in);

        int[][] array = generaArrayBiInt(4,6,10,99);

        muestraArrayBi(array);

        System.out.println();
        System.out.println("¿Qué posición quieres buscar?");
        int posicion = s.nextInt();

        System.out.println(nEsimo(array,posicion));
    }
}
