package Relacion4;

import java.util.Scanner;

import static Relacion4.BibliotecaArraysBidimensionales.*;
import static Relacion3.BibliotecaFuncionesArrays.*;

public class Ejercicio1 {
    static void main() {
        Scanner s = new Scanner(System.in);

        //1
        System.out.println("--1--");
        int[][] array = generaArrayBiInt(4,4,0,9);

        muestraArrayBi(array);

        //2
        System.out.println("--2--");
        muestraArray(filaDeArrayBiInt(array,2));

        //3
        System.out.println("--3--");
        muestraArray(columnaDeArrayBiInt(array,2));

        //4
        System.out.println("--4--");
        muestraArray(coordenadasEnArrayBiInt(array,8));

        //5
        /*System.out.println("--5--");
        System.out.println("¿Qúe fila ocupa tu número?");
        int fila = s.nextInt();
        System.out.println("¿Qué columna ocupa tu número?");
        int columna = s.nextInt();

        System.out.println(esPuntoDeSilla(array, fila, columna));*/

        //6
        System.out.println("--6--");
        System.out.println("¿Qúe fila ocupa tu número?");
        int fila = s.nextInt();
        System.out.println("¿Qué columna ocupa tu número?");
        int columna = s.nextInt();
        System.out.println("¿En qué dirección quieres tomar la diagonal? (nose o neso)");
        String direccion = s.next();

        while(!direccion.equalsIgnoreCase("nose") && !direccion.equalsIgnoreCase("neso")){
            System.out.println("¿En qué dirección quieres tomar la diagonal? (nose o neso)");
            direccion = s.next();
        }

        muestraArray(diagonal(array,fila,columna,direccion));
    }
}
