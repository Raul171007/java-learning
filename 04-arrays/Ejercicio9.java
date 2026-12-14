package Relacion3;

import static Relacion3.BibliotecaFuncionesArrays.*;

public class Ejercicio9 {
    public static int[] mezcla (int[] array1, int[] array2){
        int[] arrayFinal = new int[array1.length + array2.length];

        for (int i = 0, j = 0; i < arrayFinal.length; i+=2, j++) {
            arrayFinal[i] = array1[j];
            arrayFinal[i+1] = array2[j];
        }

        return arrayFinal;
    }
    static void main() {
        int[] array1 = generaArrayInt(5,0,9);
        int[] array2 = generaArrayInt(5,0,9);

        System.out.println("Array 1");
        muestraArray(array1);
        System.out.println("Array 2");
        muestraArray(array2);
        System.out.println("Array Mezclado");
        muestraArray(mezcla(array1,array2));

    }
}
