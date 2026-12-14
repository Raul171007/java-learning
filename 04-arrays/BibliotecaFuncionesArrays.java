package Relacion3;

public class BibliotecaFuncionesArrays {

    public static int[] generaArrayInt (int tamanio, int minimo, int maximo){
        int[] array = new int[tamanio];

        for(int i = 0; i<array.length; i++){
            array[i] = (int) (Math.random() * (maximo - (minimo - 1)) + minimo);
        }

        return array;
    }

    public static int minimoArrayInt (int[] array){
        int minimo = array[0];

        for(int i = 0; i<array.length; i++){
            if (array[i] < minimo){
                minimo = array[i];
            }
        }
        return minimo;
    }

    public static int maximoArrayInt (int[] array){
        int maximo = array[0];

        for(int i = 0; i<array.length; i++){
            if (array[i] > maximo){
                maximo = array[i];
            }
        }
        return maximo;
    }

    public static float mediaArrayInt (int[] array){
        int total = 0;

        for(int i = 0; i<array.length; i++){
            total+=array[i];
        }

        return (float) total/array.length;
    }

    public static boolean estaEnArrayInt (int numero, int[] array){
        boolean esta = false;

        for(int i = 0; i<array.length; i++){
            if (array[i] == numero){
                esta = true;
            }
        }
        return esta;
    }

    public static int posicionEnArrayInt (int numero, int[] array){
        int posicion = -1;

        for(int i = 0; i<array.length; i++){
            if (array[i] == numero){
                posicion = i;
            }
        }

        return posicion;
    }

    public static int[] volteaArrayInt (int[] array){
        int[] arrayVolteado = new int[array.length];
        int posicion = 0;
        for(int i = array.length-1; i>=0; i--){
            arrayVolteado[posicion] = array[i];
            posicion++;
        }
        return arrayVolteado;
    }

    public static int[] rotaDerechaArrayInt (int rotacion, int[] array){
        int posicion;
        int[] arrayRotado = new int[array.length];
        for(int i = 0; i<arrayRotado.length; i++){
            posicion = (i + rotacion) % array.length;
            arrayRotado[posicion] = array[i];
        }

        return arrayRotado;
    }

    public static int[] rotaIzquierdaArrayInt (int rotacion, int[] array){
        int posicion;
        int[] arrayRotado = new int[array.length];
        for (int i = 0; i<array.length; i++){
            posicion = (i + rotacion) % array.length;
            arrayRotado[i] = array[posicion];
        }
        return arrayRotado;
    }

    public static boolean esPrimo (int numero) {
        int i = 2;

        while (numero%i!=0) {
            i++;
        }

        if (i == numero) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean esCapicua (int numero) {
        String numeroCadena = String.valueOf(numero);

        String cadenaReves = "";

        for (int i = numeroCadena.length() - 1; i>=0; i--) {
            cadenaReves += Character.getNumericValue(numeroCadena.charAt(i));
        }

        if (cadenaReves.equalsIgnoreCase(numeroCadena)) {
            return true;
        } else {
            return false;
        }
    }

    public static void muestraArray (int[] array){
        for (int i = 0; i < array.length; i++) {
            if (array[i] != -1){
                System.out.println(array[i]);
            }

        }
    }

    public static void muestraArrayBi (int[][] array){
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static String convierteArrayEnString(int[] array){
        String cadena = "";
        for (int i = 0; i < array.length; i++) {
            switch (array[i]){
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
            }
        }
        return cadena;
    }

    public static int[] burbujaDescendente (int[] array){
        int auxiliar = 0;
        int condicion = -1;

        do {
            for (int e = 0; e < array.length - 1; e++)  {
                while (array[e] < array[e + 1]){
                    auxiliar = array[e + 1];
                    array[e + 1] = array[e];
                    array[e] = auxiliar;
                }
            }
            condicion++;
        } while (array[0] < array[1] || array[condicion] < array[condicion + 1]);

        return array;
    }

    public static int[] burbujaAscendente (int[] array){
        int auxiliar = 0;
        int condicion = -1;

        do {
            for (int e = 0; e < array.length - 1; e++)  {
                while (array[e] > array[e + 1]){
                    auxiliar = array[e + 1];
                    array[e + 1] = array[e];
                    array[e] = auxiliar;
                }
            }
            condicion++;
        } while (array[condicion] > array[condicion + 1]);

        return array;
    }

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

}
