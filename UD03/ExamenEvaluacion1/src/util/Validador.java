package util;

import model.Rango;

import java.util.Scanner;

public abstract class Validador {

    public static boolean comprobarPatron(String patron, String texto){
        boolean isOk = false;
        isOk = texto.matches(patron);
        return isOk;
    }

    public static double leerDoublePantalla(String mensaje){
        Scanner sc = new Scanner(System.in);
        IO.println(mensaje);
        return sc.nextDouble();
    }

    public static String leerTextoPantalla(String mensaje){
        Scanner sc = new Scanner(System.in);
        IO.println(mensaje);
        return sc.nextLine();
    }


    public static String comprobarDEIRepetidamente(String patron, String mensaje){
        boolean isOk = false;
        String DEI = "";

        do{
            DEI = Validador.leerTextoPantalla(mensaje);
            isOk = Validador.comprobarPatron(patron, DEI);
            if(!isOk){
                IO.println("El formato es incorrecto, vuelva a intentarlo");
            }
        }while(!isOk);

        return DEI;
    }

    public static boolean comprobarIndicativo(String patron, String indicativo){
        boolean isOk = false;
        isOk = indicativo.matches(patron);
        return isOk;
    }





}
