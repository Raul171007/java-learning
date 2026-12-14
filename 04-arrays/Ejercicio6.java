package Relacion3;

import static Relacion3.BibliotecaFuncionesArrays.*;

public class Ejercicio6 {
    public static String convierteArrayEnString(int[] array){
        String cadena = "";
        String cadena2 = "";
        for (int i = 0; i < array.length; i++) {
            /*switch (array[i]){
                case 0 -> cadena+='0';
                case 1 -> cadena+='1';
                case 2 -> cadena+='2';
                case 3 -> cadena+='3';
                case 4 -> cadena+='4';
                case 5 -> cadena+='5';
                case 6 -> cadena+='6';
                case 7 -> cadena+='7';
                case 8 -> cadena+='8';
                default -> cadena+='9';
            }*/
            cadena2+=array[i];
        }
        return cadena2;
    }
    static void main() {
        int[]array = generaArrayInt(5,0,10);
        String cadenaDeArray = convierteArrayEnString(array);
        System.out.println(cadenaDeArray);
    }
}
