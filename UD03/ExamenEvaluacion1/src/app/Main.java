package app;

import model.*;
import util.Validador;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        final String deiPattern = "[0-9]{8}[A-Z]{1}";

        Comandante comandante = null;
        Flota flota = null;
        Piloto piloto =null;
        Escuadron escuadron = null;


        Scanner scan = new Scanner(System.in);
        IO.println("======Bienvenido a STAR-DAW======");
        IO.println("Primero registra una flota");

        int opcion;
        do {
            IO.println("1. Crear Flota");
            IO.println("2. Crear Escuadron");
            IO.println("3. Crear piloto");
            IO.println("4. Asignar piloto a un escuadron");
            IO.println("5. Mostar numero total de personal");
            IO.println("6. Mostrar informacion de un esquadron");
            IO.println("7. Mostrar escuadrones");
            IO.println("8. Mostrar toda informacion");
            IO.println("9. Mostrar estadisticas de la flota");
            IO.println("10. Promocionar a un piloto");
            IO.println("11. Salir");
            IO.println("Elige una opción: ");

            opcion = scan.nextInt();
            scan.nextLine();

            switch (opcion) {

                case 1:
                    if (flota == null) {
                        IO.println("Introduce el nombre de la flota:");
                        String nombre = scan.nextLine();
                        IO.println("Introduce el Nombre del almirante:");
                        String nombreAlmirante = scan.nextLine();
                        IO.println("Introduce su Fecha Nacimiento: (EJ: yyyy-MM-dd) (si no usas este formato casca)");
                        LocalDate fechaNacimiento = LocalDate.parse(scan.nextLine());
                        IO.println("Introduce su DEI");
                        String DEI = scan.nextLine();
                        Validador.comprobarDEIRepetidamente(deiPattern, DEI);
                        IO.println("Introduce su planta de origen");
                        String planetaOrigen = scan.nextLine();
                        IO.println("Introduce el tipo de nave. EJ:(CAZA, BOMBARDERO, EXPLORADOR, TRANSPORTE, INTERCEPTOR)");
                        TipoNave tipoNave = TipoNave.valueOf(scan.nextLine().toUpperCase());
                        IO.println("Introduce su rango: ¡DEBE SER ALMIRANTE! sino casca");
                        Rango rango = Rango.valueOf(scan.nextLine().toUpperCase());
//                        if (rango1 != Rango.ALMIRANTE){
//                            do {
//                                    System.out.println("Formato incorrecto. Vuelve a intentarlo.");
//                                    Rango rango = Rango.valueOf(scan.nextLine().toUpperCase());
//                            }
//                            while (rango1 != Rango.ALMIRANTE);
//                        }
                        IO.println("Introduce su indicativo: ");
                        String indicativo = scan.nextLine();
                        IO.println("Cuantas horas ha volado?");
                        int horasVuelo = scan.nextInt();
                        IO.println("Introduce su punteria:");
                        double punteria = scan.nextDouble();
                        if (punteria > 100.00){
                            IO.println("La punteria debe ser entre 0 y 100 o el chaval es muy bueno");
                        }
                        else{
                            IO.println(" Punteria apuntada");
                        }
                        IO.println("Introduce su maniobra:");
                        double maniobra = scan.nextDouble();
                        if (maniobra > 100.00){
                            IO.println("La maniobra debe ser entre 0 y 100 o el chaval es muy bueno");
                        }
                        else{
                            IO.println(" Maniobra apuntada");
                        }
                        IO.println("Introduce su estrategia:");
                        double estrategia = scan.nextDouble();
                        if (estrategia > 100.00){
                            IO.println("La estrategia debe ser entre 0 y 100 o el chaval es muy bueno");
                        }
                        else{
                            IO.println(" Estrategia apuntada");
                        }
                        IO.println("Introduce su liderazgo:");
                        double liderazgo = scan.nextDouble();
                        if (liderazgo > 100.00){
                            IO.println("El liderazgo debe ser entre 0 y 100 o el chaval es muy bueno");
                        }
                        else{
                            IO.println(" Liderazgo apuntada");
                        }

                        Comandante comandante1 = new Comandante(nombreAlmirante,fechaNacimiento,DEI,planetaOrigen,null,tipoNave,rango,indicativo,horasVuelo,punteria,maniobra,estrategia,liderazgo);

                        IO.println("Introduce el numero maximo  escuadrones de la nave:");
                        int numMaxEscuadrones = scan.nextInt();
                        scan.nextLine();
                        flota = new Flota(nombre,comandante1,numMaxEscuadrones);

                    }


                    break;

                case 2:
                    if (flota != null){
                    IO.println("Indroduce el nombre de escuadron: ");
                    String nombre = scan.nextLine();
                    IO.println("Introduce numero maximo de pilotos: ");
                    int nMaxPilotos = scan.nextInt();
                    Comandante comandante1 = comandante;
                    Escuadron escuadron1 = new Escuadron(nombre, comandante,nMaxPilotos);

                    flota.registrarEscuadron(escuadron);

                    //crear escuadron
                        }
                    else{
                        IO.println("Primero hay que registrar una flota");  
                    }
                    break;


                case 3:
                    if (flota != null) {
                        IO.println("Introduce el Nombre del piloto:");
                        String nombre = scan.nextLine();
                        IO.println("Introduce su Fecha Nacimiento: (EJ: yyyy-MM-dd) (si no usas este formato casca)");
                        LocalDate fechaNacimiento = LocalDate.parse(scan.nextLine());
                        IO.println("Introduce su DEI");
                        String DEI = scan.nextLine();
                        Validador.comprobarDEIRepetidamente(deiPattern, DEI);
                        IO.println("Introduce su planta de origen");
                        String planetaOrigen = scan.nextLine();
                        IO.println("Introduce el tipo de nave. EJ:(CAZA, BOMBARDERO, EXPLORADOR, TRANSPORTE, INTERCEPTOR)");
                        TipoNave tipoNave = TipoNave.valueOf(scan.nextLine().toUpperCase());
                        IO.println("Introduce su rango: EJ(CADETE, ALFEREZ, TENIENTE, CAPITAN, ALMIRANTE)");
                        Rango rango = Rango.valueOf(scan.nextLine().toUpperCase());
                        IO.println("Introduce su indicativo:");
                        String indicativo = scan.nextLine();
                        IO.println("Introduce horas de vuelo: ");
                        int horasVuelo = scan.nextInt();
                        IO.println("Introduce la punteria");
                        double punteria = scan.nextDouble();
                        if (punteria > 100){
                            do {
                                IO.println("La punteria no puede ser mayor que 100, intetnalo otra vez!");
                                scan.nextDouble();
                            }while (punteria< 100);
                        }
                        IO.println("Introduce la maniobra");
                        double maniobra = scan.nextDouble();
                        if (maniobra > 100){
                            do {
                                IO.println("La maniobra no puede ser mayor que 100, intetnalo otra vez!");
                                scan.nextDouble();
                            }while (maniobra < 100);
                        }

                        Piloto piloto1 =new Piloto(nombre,fechaNacimiento,DEI,planetaOrigen,tipoNave,rango,indicativo,horasVuelo,punteria,maniobra);

                        flota.registrarPiloto(piloto);

                    }
                    else {
                        IO.println("Primero hay que registrar una flota");
                    }
                    //crear piloto
                    break;

                case 4:
                    if (flota != null){
                        IO.println("Introduce el ID del piloto: ");
                        String idPiloto = scan.nextLine();
                        IO.println("Introduce el nombre del escuadron: ");
                        String nombreEscuadron = scan.nextLine();
                        if (flota.buscarPilotoCambiandoIndexPorObjeto(idPiloto) != null){
                            piloto = flota.buscarPilotoCambiandoIndexPorObjeto(idPiloto);
                        }
                        if (flota.buscarEscuadronCambiandoIndexPorObjeto(nombreEscuadron) != null){
                            escuadron= flota.buscarEscuadronCambiandoIndexPorObjeto(nombreEscuadron);
                        }


                        flota.anadirPilotoEscuadron(piloto,escuadron);

                    }
                    else {
                        IO.println("Primero hay que registrar la flota");
                    }


                    //asignar piloto a un escuadron
                    break;

                case 5:

                    break;

                case 6:

                    break;

                case 7:


                    break;

                case 8:


                    break;

                case 9:


                    break;

                case 10:

                    break;

                case 11:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 11);

    }

}
