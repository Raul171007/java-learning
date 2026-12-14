package Relacion3;

import static Relacion3.BibliotecaFuncionesArrays.*;

public class Ejercicio1 {
    static void main(String[] args) {

        //1
        System.out.println("--1--");
        int[] array = generaArrayInt(10,10,18);

        for (int i = 0; i< array.length; i++){
            System.out.println(array[i]);
        }

        //2
        System.out.println("--2--");
        System.out.println(minimoArrayInt(array));

        //3
        System.out.println("--3--");
        System.out.println(maximoArrayInt(array));

        //4
        System.out.println("--4--");
        System.out.println(mediaArrayInt(array));

        //5
        System.out.println("--5--");
        System.out.println(estaEnArrayInt(18,array));

        //6
        System.out.println("--6--");
        System.out.println(posicionEnArrayInt(12,array));

        //7
        System.out.println("--7--");
        int[] arrayVolteado = volteaArrayInt(array);
        for (int i = 0; i<arrayVolteado.length; i++){
            System.out.println(arrayVolteado[i]);
        }

        //8
        System.out.println("--8--");
        int[] arrayRotadoDer = rotaDerechaArrayInt(2,array);
        for(int i = 0; i<arrayRotadoDer.length; i++){
            System.out.println(arrayRotadoDer[i]);
        }

        //9
        System.out.println("--9--");
        int[] arrayRotadoIzq = rotaIzquierdaArrayInt(2, array);
        for (int i = 0; i<arrayRotadoIzq.length; i++){
            System.out.println(arrayRotadoIzq[i]);
        }
    }
}
