package org.example;
import java.util.Arrays;
import java.util.Scanner;

import static java.util.Arrays.*;


public class Ejercicios {
    public static void ejercicio1(){
        System.out.println("//Pedir dos números y decir si son iguales o no.");
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca dos valores:");
        System.out.println("Introduzca a :");
        int a = sc.nextInt();
        System.out.println("Introduzca b :");
        int b = sc.nextInt();
        System.out.println("Los valores introducidos son :"+ a + " y " + b );
        if(a > b)
            System.out.println(a+ "es mayor que: " + b);
        else if(b > a)
            System.out.println(b+ "es mayor que: " + a);
        else if (a == b)
            System.out.println("Los valores introducidos : "+ a + "y" + b+ "son iguales");
        else
            System.out.println("Los valores introducidos : "+ a + "y" + b+ "son diferetnes");
        System.out.println("--------------------------------------------");
        sc.close(); // esto es para

    };
    public static void ejercicio2(){
        System.out.println("Pedir dos números y decir cual es el mayor.\n");
        Scanner sc = new Scanner(System.in);
        System.out.println("Introducxir dos numeros:");
        System.out.println("Introduzca a :");
        int a = sc.nextInt();
        System.out.println("Introduzca b :");
        int b = sc. nextInt();
        System.out.println("Los valores introducidods son: " + a + " y " +b);
        if(a>b)
            System.out.println(a+ "es mayor que" + b);
        else if (b>a)
            System.out.println(b + "es mayor que " + a);
        else
            System.out.println("Son iguales");
    }
    public static void ejercicio3(){
        System.out.println("Pedir dos números y decir si uno es múltiplo del otro.");
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduza un numero");
        int a  = sc.nextInt();
        System.out.println("Introduza otro numero");
        int b = sc.nextInt();

        if(a % b == 0 )
            System.out.println("Son multiplos");
        else
            System.out.println("No son multiplos");

    }

    public static void ejercicio4(){
        System.out.println("Pedir un número e indicar si es positivo o negativo.");
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca un numero:");
        int numero = sc.nextInt();
        if (numero > 0 )
            System.out.println("El numero es positivo");
        else if (numero < 0 )
            System.out.println("El numero es negativo");
        else
            System.out.println("El numero es cero");
    };

    public static void ejercicio5(){
        System.out.println("Pedir dos números y mostrarlos ordenados de mayor a menor.\n");
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduza un numero");
        int a  = sc.nextInt();
        System.out.println("Introduza otro numero");
        int b = sc.nextInt();
        if(a>b)
            System.out.println(a + "," + b);
        else
            System.out.println(b + "," + a);
    };

    public static void ejercicio6(){
        System.out.println("Pedir tres números y mostrarlos ordenados de mayor a menor.\n");
        Scanner sc = new Scanner(System.in);
        System.out.println("Primer numero");
        int a  = sc.nextInt();
        System.out.println("Segundo numero");
        int b = sc.nextInt();
        System.out.println("Tercer numero");
        int c = sc.nextInt();

//        if(a > b && b > c )
//            System.out.println(a +", "+b+","+c);
//        else if (a > c && c > b)
//            System.out.println(a +", "+c+", "+b);
//        else if (b > a && a > c)
//            System.out.println(b +", "+a+", "+c);
//        else if (b > c &&  c > a )
//            System.out.println(b +", "+c+", "+a);
//        else if (c > a && a > b)
//            System.out.println(c +", "+a+", "+b);
//        else if(c > b && b > a)
//            System.out.println(c +", "+b+", "+a);
        //-------------con array------
        int[]  numbers= {a,b,c};
        Arrays.sort(numbers);
        System.out.println("De mayor a menor:"+
                numbers[2] + ", " +
                numbers[1] + ", " +
                numbers[0]);

    };

    public static void ejercicio7(){
        System.out.println("Pedir un número entre 0 y 9.999 y decir cuantas cifras tiene.\n");
        Scanner  sc = new Scanner(System.in);
        System.out.println("Ponga un numero");
        int n = sc.nextInt();
        if(n<10)
            System.out.println("El numero tiene 1 cifra");
        else if (n<100)
            System.out.println("El numero tiene 2 cifras");
        else if (n<1000)
            System.out.println("El numero tiene 3 cifras");
        else if (n<10000)
            System.out.println("El numero tiene 4 cifras");
        else if (n<100000)
            System.out.println("El numero tiene 5 cifras");
        else if (n<1000000)
            System.out.println("El numero tiene 6 cifras");
        else
            System.out.println("El numero tiene mas de 6 cifras");
    }
    public static void ejercicio8(){
        System.out.println("Pedir un número entre 0 y 9.999 y mostrarlo con las cifras al revés.\n");
        int u,d,c,um,dm;
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un nro");
        int n = sc.nextInt();
        System.out.println (n);


        //unidad
        u = n %10 ;
        n = n/10;
        //dece
        d = n %10 ;
        n = n/10;
        //cent
        c = n %10 ;
        n = n/10;
        //un de milla
        um = n %10 ;
        n = n/10;
        //de de mill
        dm = n %10 ;
        n = n/10;

        System.out.println (u + " " + d + " " + c + " " + um + " " + dm);


    };

    public static void ejercicio9(){

        Scanner sc = new Scanner(System.in);
        System.out.println("Escriba una palabra:");
        String palabra  = sc.next();
        int nro = 1000000000;
        for(int i = 0; i<= nro ; i++){
            System.out.println(palabra);
        }

    }
    public static void ejercicio9_1(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Escriba una palabra:");
        String palabra  = sc.nextLine();
        int nro = 10000000;
        for(int i = 0; i<= nro ; i++){
            System.out.println(i + " " + palabra);
        }

    }

    public static void main(String[] args) {
//       ejercicio1();
//       ejercicio2();
//       ejercicio3();
//       ejercicio4();
//        ejercicio5();
//        ejercicio6();
//        ejercicio7();
//        ejercicio8();
        ejercicio9_1();

    }

}

