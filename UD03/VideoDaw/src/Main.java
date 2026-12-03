import java.time.LocalDate;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args) {
        final String cifPattern = "[0-9]{8}[A-Z]{1}";
        final String dniPattern = "[0-9]{8}[A-Z]{1}";
        final String idPattern  = "[0-9]{4}";

        int contadorSocios = 1;
        VideoDaw videoclub = null;// Creando variable para poder usar el objeto


        Scanner scan = new Scanner(System.in);
        IO.println("======Bienvenido a nuestra app de VIDEODAW======");
        IO.println("Primero registra un videoclub");



        String opcion = "s";
        do {
            IO.println("1) Crear y Registrar videoclub.");
            IO.println("2) Registrar Pelicula");
            IO.println("3) Crear Cliente");
            IO.println("4) Alquilar Pelicula");
            IO.println("5) Dar de Baja Cliente");
            IO.println("6) Dar de Baja Pelicula");
            IO.println("7) Ver toda la informacion");
            IO.println("s) Salir");
            opcion = scan.nextLine();
            switch (opcion) {
                case "1":
                    if (videoclub == null) {

                        IO.print("Introduce el CIF: (EJ: 12345678F)");
                        String cif = scan.nextLine();
                        if (cif.matches(cifPattern)) {
                            IO.println("CIF correcto.");
                        } else {
                            IO.println("CIF incorrecto, vuelve a intentarlo");
                        }


                        IO.print("Introduce la dirección: (EJ: Avenida de la Concordia)");
                        String direccion = scan.nextLine();

                        videoclub = new VideoDaw(cif, direccion, LocalDate.now()); //Creacion del objeto en videodaw

                    }

                    else {
                        IO.println("Ya existe un videoclub registrado.");
                    }


                    break;

                case "2":
                    if (videoclub != null) {
                        IO.println("Dime ID de la pelicula (EJ:0001)");
                        int id = scan.nextInt();
                        scan.nextLine();

                        IO.println("Dime que titulo tiene (EJ: Scream)");
                        String titulo = scan.nextLine();

                        IO.println("Dime que genero es (EJ Accion, Aventura, Comedia, Drama, Terror, Fantasia");
                        Genero genero = Genero.valueOf(scan.nextLine().toUpperCase());// convierte ese texto en un valor de enum Genero

                        Pelicula pelicula = new Pelicula(id, titulo, genero, LocalDate.now());
                        videoclub.registrarPelicula(pelicula);


                    }else {
                        IO.println("Primero hay que rigastrar un videoclub jo!");
                    }

                    break;

                case "3":

                    if (videoclub != null) {
                        int numSocio = contadorSocios;
                        contadorSocios++;

                        IO.println("Introduce el DNI: (EJ: 12345678F)");
                        String dni = scan.nextLine();
                        if (dni.matches(dniPattern)) {
                            IO.println("DNI correcto.");
                        } else {
                            IO.println("DNI incorrecto, vuelve a intentarlo");
                        }

                        IO.println("Introduce el nombre: (EJ: PEPE)");
                        String nombre = scan.nextLine();

                        IO.println("Introduce direccion: (EJ: Avenida de la Concorida)");
                        String direccion= scan.nextLine();

                        IO.println("Introduce Fecha de nacimiento: (EJ: yyyy-MM-dd)");
                        LocalDate fechaNacimiento = LocalDate.parse(scan.nextLine());// Localdate.parse guarda la fecha como localdate y no como String
                        if (fechaNacimiento.isBefore(LocalDate.now().minusYears(18))) { //Comprobacion de que es mayor que 18 años
                            Cliente cliente = new Cliente(numSocio, dni, nombre, direccion, fechaNacimiento);
                            videoclub.registrarCliente(cliente);

                        } else {
                            IO.println("Eres menor, fuera.");
                        }

                    } else {
                        IO.println("Primero hay que registrar un videoclub.");
                    }
                    break;



                case "4":

                    if (videoclub != null) {
                        IO.println("Introduce el ID de la película que quieres alquilar:");
                        int idPelicula = scan.nextInt();
                        scan.nextLine();

                        Pelicula pelicula = null;

                        for (int i = 0; i <videoclub.getPeliculasRegistradas().length ; i++) {

                            if (videoclub.getPeliculasRegistradas()[i]!= null){

                                if (videoclub.getPeliculasRegistradas()[i].getId() == idPelicula) { //comprobacion de id
                                    pelicula = videoclub.getPeliculasRegistradas()[i]; //guardar la referencia al objeto
                                    break;
                                }

                            }
                            
                        }

                        IO.println("Introduce el DNI de cliente");
                        String dni = scan.nextLine();
                        Cliente cliente = null;

                        for (int i = 0; i <videoclub.getClientesRegistrados().length ; i++) {

                            if (videoclub.getClientesRegistrados()[i]!= null){

                                if (videoclub.getClientesRegistrados()[i].getDni().equals(dni)) { //comprobacion de dni
                                 cliente = videoclub.getClientesRegistrados()[i]; //guardar la referencia al objeto
                                    break;
                                }

                            }

                        }

                        if (pelicula != null && cliente != null) {
                            if (videoclub.alquilarPelicula(pelicula, cliente)) {
                                IO.println("Película alquilada correctamente.");
                            } else {
                                IO.println("No se ha podido alquilar. Comprueba que la película no esté alquilada y que el cliente tenga espacio.");
                            }
                        }




                    } else {
                        IO.println("Primero hay que registrar un videoclub.");
                    }


                    break;

                case "5":
                    Cliente cliente = null;

                    if (videoclub != null) {
                        IO.println("Dame el DNI al cliente que quires dar de baja");
                        String dni = scan.nextLine();
                        if (dni.matches(dniPattern)) {

                            for (int i = 0; i <videoclub.getClientesRegistrados().length ; i++) {


                                if (videoclub.getClientesRegistrados()[i]!= null){

                                    if (videoclub.getClientesRegistrados()[i].getDni().equals(dni)) { //comprobacion de dni
                                        cliente = videoclub.getClientesRegistrados()[i]; //guardar la referencia al objeto

                                        videoclub.darDeBajaCliente(cliente);
                                        break;
                                    }

                                }

                            }

                        } else {
                            IO.println("DNI incorrecto, vuelve a intentarlo");
                        }
                    } else {
                        IO.println("Primero hay que registrar un videoclub.");
                    }
                    break;

                case "6":
                    if (videoclub != null) {
                        IO.println("Dame el id de pelicula que quieres dar de baja");
                        int id = scan.nextInt();
                        scan.nextLine();

                        Pelicula pelicula = null;

                        for (int i = 0; i <videoclub.getPeliculasRegistradas().length ; i++) {

                            if (videoclub.getPeliculasRegistradas()[i]!= null){

                                if (videoclub.getPeliculasRegistradas()[i].getId() == id) { //comprobacion de id
                                    pelicula = videoclub.getPeliculasRegistradas()[i];
                                    break;

                                }
                            }
                        }
                        if (videoclub.darDeBajaPelicula(pelicula) == true) {
                            IO.println("Película dada de baja correctamente.");
                        } else {
                            IO.println("No se ha podido dar de baja la película.");
                        }
                    }

                    else {
                        IO.println("Registra Video club ya!");
                    }

                    break;


                case "7":
                    if (videoclub != null) {
                        IO.println("===== TODAS LAS PELÍCULAS =====");
                        IO.println(videoclub.mostrarPeliculasRegistradas());

                        IO.println("===== TODOS LOS CLIENTES =====");
                        IO.println(videoclub.mostrarClientesRegistrados());
                    } else {
                        IO.println("Primero hay que registrar un videoclub.");
                    }
                    break;

                default:
                    IO.println("Eres tonto, elige la opcion correcta!");



            }

        }
        while (!opcion.equals("s")) ;
    }

}


