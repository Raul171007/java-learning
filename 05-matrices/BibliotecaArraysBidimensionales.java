package Relacion4;

import java.util.Arrays;

public class BibliotecaArraysBidimensionales {

    public static int[][] generaArrayBiInt (int n, int m, int min, int max){
        int[][] array = new int[n][m];

        for (int fila = 0; fila < array.length; fila++) {
            for (int columna = 0; columna < array[fila].length; columna++) {
                array[fila][columna] = (int) (Math.random() * (max - (min - 1)) + min);
            }
        }

        return array;
    }

    public static int[] filaDeArrayBiInt(int[][] array, int fila){
        int[] arrayFila = new int[array.length];

        for (int i = 0; i < arrayFila.length; i++) {
            arrayFila[i] = array[fila][i];
        }
        return arrayFila;
    }

    public static int[] columnaDeArrayBiInt(int[][] array, int columna){
        int[] arrayColumna = new int[array[0].length];

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                arrayColumna[i] = array[i][columna];
            }
        }
        return arrayColumna;
    }

    public static int[] coordenadasEnArrayBiInt(int[][] array, int numero){
        int[] arrayCoordenadas = {-1,-1};

        for (int fila = 0; fila < array.length; fila++) {
            for (int columna = 0; columna < array[fila].length; columna++) {
                if (array[fila][columna] == numero){
                    arrayCoordenadas[0] = fila;
                    arrayCoordenadas[1] = columna;
                    break;
                }
            }
        }

        return arrayCoordenadas;
    }

    public static boolean esPuntoDeSilla(int[][] array, int fila, int columna){
        for (int i = 0; i < array[fila].length; i++) {
            if(array[fila][i] < array[fila][columna]){
                return false;
            }
        }
        for (int j = 0; j < array.length; j++) {
            if(array[j][columna] > array[fila][columna]){
                return false;
            }
        }
        return true;
    }

    public static int[] diagonal(int[][] array, int fila, int columna, String direccion){
        int[] arrayFinal = new int[array.length];
        Arrays.fill(arrayFinal, -1);
        int posicion = 0;

        if (direccion.equalsIgnoreCase("nose")){
            for (int i = 0; i < array.length; i++) {
                arrayFinal[i]=array[fila][columna];
                fila++;
                columna++;
                if (fila >= array.length || columna>=array.length){
                    break;
                }
            }
        }
        if (direccion.equalsIgnoreCase("neso")){
            for (int i = 0; i < array.length; i++) {
                arrayFinal[i]=array[fila][columna];
                fila--;
                columna--;
                if (fila < 0|| columna < 0){
                    break;
                }
            }
        }
        return arrayFinal;
    }
}
