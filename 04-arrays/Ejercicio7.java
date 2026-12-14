package Relacion3;

import static Relacion3.BibliotecaFuncionesArrays.*;

public class Ejercicio7 {
    public static int[] concatena(int[] a, int[] b){
        int[] arrayConcatenado = new int[a.length + b.length];
        for (int i = 0; i < a.length; i++) {
            arrayConcatenado[i] = a[i];
        }
        for (int i = 0; i < b.length; i++) {
            arrayConcatenado[i + a.length] = b[i];
        }
        return arrayConcatenado;
    }
    static void main() {
        int[] a = generaArrayInt(5,0,9);
        int[] b = generaArrayInt(5,0,9);

        System.out.println("A");
        muestraArray(a);
        System.out.println();
        System.out.println("B");
        muestraArray(b);
        System.out.println();
        System.out.println("Concatenado");
        muestraArray(concatena(a,b));
    }
}
