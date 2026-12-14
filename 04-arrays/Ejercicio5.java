package Relacion3;

import static Relacion3.BibliotecaFuncionesArrays.*;

public class Ejercicio5 {
    public static boolean contiene7 (String numero){
        for (int i = 0; i < numero.length(); i++) {
            if(numero.charAt(i) == '7'){
                return true;
            }
        }
        return false;
    }

    public static int cuenta7 (int[] array){
        int contador = 0;
        for (int i = 0; i < array.length; i++) {
            if(contiene7(String.valueOf(array[i]))){
                contador++;
            }
        }
        return contador;
    }
    public static int[] filtrarCon7(int[] array) {
        int contador = cuenta7(array);
        if (contador == 0){
            contador++;
        }

        int[] arrayFinal = new int[contador];
        arrayFinal[0] = -1;
        int posicion = 0;

        for (int i = 0; i < array.length; i++) {
            if(contiene7(String.valueOf(array[i]))){
                arrayFinal[posicion] = array[i];
                posicion++;
            }
        }
        return arrayFinal;
    }
    static void main() {
        int[] array = generaArrayInt(10,0,1000);

        int[] arrayFiltrado = filtrarCon7(array);

        muestraArray(arrayFiltrado);

    }
}
