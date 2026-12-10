import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Gimnasio gimnasio = new Gimnasio();
        Socio socio = null;
        Grupo grupo = null;
        Entrenador entrenador = null;

        Scanner scan = new Scanner(System.in);
        IO.println("======Bienvenido a nuestro Gimnasio======");
        IO.println("Primero registra un videoclub");

        int opcion;
        do {
            IO.println("1. Registrar socio");
            IO.println("2. Registrar entrenador");
            IO.println("3. Crear grupo");
            IO.println("4. Añadir socio a un grupo");
            IO.println("5. Dar de baja socio");
            IO.println("6. Mostrar socios");
            IO.println("7. Mostrar entrenadores");
            IO.println("8. Mostrar grupos");
            IO.println("9. Salir");
            IO.println("Elige una opción: ");

            opcion = scan.nextInt();
            scan.nextLine();

            switch (opcion) {

                case 1:
                    IO.println("Introduce el nombre del socio: ");
                    String nombreSocio = scan.nextLine();
                    IO.println("Introduce apellido del socio: ");
                    String apellidoSocio = scan.nextLine();
                    IO.println("Introduce DNI del socio: ");
                    String dniSocio = scan.nextLine();
                    IO.println("Introduce telefono del socio: ");
                    String telefonoSocio = scan.nextLine();
                    socio = new Socio(dniSocio,nombreSocio,apellidoSocio,telefonoSocio, LocalDate.now());
                    gimnasio.registrarSocio(socio);
                    break;

                case 2:
                    IO.println("Introduce DNI del entrenador: ");
                    String dniEntrenador = scan.nextLine();
                    IO.println("Introduce el nombre del entrenador: ");
                    String nombreEntrenador = scan.nextLine();
                    IO.println("Introduce el apellido del entrenador: ");
                    String apellidoEntrenador = scan.nextLine();
                    IO.println("Introduce telefono del entrenador: ");
                    String telefonoEntrenador = scan.nextLine();
                    IO.println("Introduce su especialidad: ");
                    String especialidad = scan.nextLine();
                    IO.println("Introduce su actividad: EJ(YOGA, PILATES, SPINNING, GAP)");
                    Actividad actividad = Actividad.valueOf(scan.nextLine().toUpperCase());// convierte ese texto en un valor de enum Genero
                    entrenador = new Entrenador(dniEntrenador,nombreEntrenador,apellidoEntrenador,telefonoEntrenador, actividad);

                    gimnasio.buscarEntrenador(entrenador);
                    if (gimnasio.buscarEntrenador(entrenador) == -1){
                        gimnasio.registrarEntrenador(entrenador);
                    }
                    break;


                case 3:
                    IO.println("Inroduce el nombre del grupo: ");
                    String nombreGrupo = scan.nextLine();
                    IO.println("Introduce actividad del grupo: EJ(YOGA, PILATES, SPINNING, GAP) ");
                    Actividad actividadGrupo = Actividad.valueOf(scan.nextLine().toUpperCase());
                    IO.println("Introduce el DNI del entredador del grupo: ");
                    String dniEntredador = scan.nextLine();

                    if (gimnasio.buscarEntrenadorDni(dniEntredador) != -1){
                        entrenador = gimnasio.buscarEntrenadorCambiandoDniPorObjeto(dniEntredador);
                        grupo = new Grupo(nombreGrupo,actividadGrupo,entrenador);
                        gimnasio.crearGrupo(grupo);
                    }

                    // Crear grupo
                    break;

                case 4:
                    IO.println("Introduce el DNI del socio: ");
                    String dniSocioGrupo = scan.nextLine();
                    IO.println("Introduce el nombre del grupo: ");
                    String nombreGrupoGrupo = scan.nextLine();
                    if (gimnasio.buscarSocioCambiandoDniPorObjeto(dniSocioGrupo) != null){
                        socio = gimnasio.buscarSocioCambiandoDniPorObjeto(dniSocioGrupo);
                    }
                    if (gimnasio.buscarGrupoCambiandoNombrePorObjeto(nombreGrupoGrupo) != null){
                        grupo= gimnasio.buscarGrupoCambiandoNombrePorObjeto(nombreGrupoGrupo);
                    }
                    gimnasio.anadirSocioGrupo(socio, grupo);
                    // Añadir socio a un grupo
                    break;

                case 5:
                    IO.println("Introduce DNI del socio");
                    String dniSocioSocio = scan.nextLine();
                    if (gimnasio.buscarSocioCambiandoDniPorObjeto(dniSocioSocio)!= null){
                        socio = gimnasio.buscarSocioCambiandoDniPorObjeto(dniSocioSocio);
                        gimnasio.darBajaSocio(socio);
                    }


                    // Dar de baja socio
                    break;

                case 6:
                    IO.println(gimnasio.mostrarSociosGimnasio());
                    // Mostrar socios
                    break;

                case 7:
                    IO.println(gimnasio.mostrarEntrenadoresGimnasio());
                    // Mostrar entrenadores
                    break;

                case 8:
                    IO.println(gimnasio.mostrarGruposGimnasio());
                    // Mostrar grupos
                    break;

                case 9:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 9);

    }
}


