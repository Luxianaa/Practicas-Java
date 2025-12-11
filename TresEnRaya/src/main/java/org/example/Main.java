package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String [] tablero = {"_","_","_","_","_","_","_","_","_"};
        int tirada =0;
        boolean ganador= false;
        do{
            String ficha = tirada%2==0? "X" : "O"; //si la tiorada es para "0" entonces juega X si es impar juega "O"
            showTablero(tablero);
            juegaPlayer(ficha, tablero);
            ganador = evaluateWin(tablero);
            if(ganador) System.out.println("Gano el jugador: " + ficha);
            tirada++;
        }
        while(!ganador);
        showTablero(tablero);
    }

    static void showTablero(String [] tablero){
        System.out.println(tablero[0] + " | " + tablero[1] + " | " + tablero[2]);
        System.out.println(tablero[3] + " | " + tablero[4] + " | " + tablero[5]);
        System.out.println(tablero[6] + " | " + tablero[7] + " | " + tablero[8]);

    }
    static void juegaPlayer(String ficha, String [] tablero){
        Scanner sc = new Scanner(System.in);
        System.out.println("Donde se quiere mover jugador " + ficha );
        int posicion = sc.nextInt();
        tablero [posicion] = ficha;

    }
    static boolean evaluateWin(String [] tablero ){
        if(tablero[0].equals(tablero[1]) && (tablero[0].equals(tablero[2]) && !tablero[0].equals("_"))){
            return true;
        } else if (tablero[3].equals(tablero[4]) && (tablero[3].equals(tablero[5]) && !tablero[3].equals("_"))) {
            return  true;
        }else if (tablero[6].equals(tablero[7]) && (tablero[6].equals(tablero[8]) && !tablero[6].equals("_"))) {
            return  true;
        }else if (tablero[0].equals(tablero[3]) && (tablero[0].equals(tablero[6]) && !tablero[0].equals("_"))) {
            return true;
        }else if (tablero[1].equals(tablero[4]) && (tablero[1].equals(tablero[7]) && !tablero[1].equals("_"))) {
            return true;
        }else if (tablero[2].equals(tablero[5]) && (tablero[2].equals(tablero[8]) && !tablero[2].equals("_"))) {
            return true;
        }
        else if (tablero[0].equals(tablero[4]) && (tablero[0].equals(tablero[8]) && !tablero[0].equals("_"))) {
            return true;
        }
        else if (tablero[6].equals(tablero[4]) && (tablero[6].equals(tablero[2]) && !tablero[6].equals("_"))) {
            return true;
        }
        return false;
    }

}
