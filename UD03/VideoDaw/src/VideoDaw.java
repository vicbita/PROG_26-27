import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class VideoDaw {

    private  String CIF;
    private String direccion;
    private LocalDate fechaAlta;
    private Pelicula peliculasRegistradas [] ;
    private Cliente clientesRegistrados [] ;

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public VideoDaw(String CIF, String direccion, LocalDate fechaAlta) {
        this.CIF = CIF;
        this.direccion = direccion;
        this.fechaAlta = fechaAlta;

        peliculasRegistradas = new Pelicula[100];
        clientesRegistrados  = new Cliente[100];

    }

    public String getCIF() {
        return CIF;
    }

    public String getDireccion() {
        return direccion;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public Pelicula [] getPeliculasRegistradas() {
        return peliculasRegistradas;
    }

    public Cliente [] getClientesRegistrados() {
        return clientesRegistrados;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CIF: ").append(this.CIF).append("\n");
        sb.append("Direccion: ").append(this.direccion).append("\n");
        sb.append("Fecha Alta: ").append(this.fechaAlta.format(dtf)).append("\n");
        return sb.toString();
    }

    public String mostrarPeliculasRegistradas (){
        String mostrarPeliculasRegistradas = "";


            for (int i = 0; i < peliculasRegistradas.length; i++) {
                if (peliculasRegistradas[i]!= null) { //SIEMPRE PARA NO TENER NULL POINTER
                    mostrarPeliculasRegistradas += peliculasRegistradas[i].toString();
                }
            }

        return mostrarPeliculasRegistradas;
    }

    public String mostrarClientesRegistrados(){

        String mostrarClientesRegistrados = "";

            for (int i = 0; i <clientesRegistrados.length ; i++) {
                if (clientesRegistrados[i] != null) {
                    mostrarClientesRegistrados += clientesRegistrados[i].toString();

                }
            }

        return mostrarClientesRegistrados;
    }

    public boolean alquilarPelicula(Pelicula pelicula , Cliente cliente){
        boolean resultado = false;
        if (pelicula.isAlquilada() == false){

            for (int i = 0; i < cliente.getPeliculasAlquildas().length; i++) {

                if (cliente.getPeliculasAlquildas()[i] == null) {

                    cliente.getPeliculasAlquildas()[i] = pelicula;

                    pelicula.setAlquilada(true);
                    resultado = true;
                    pelicula.setFechaAlquiler(LocalDateTime.now());

                    break;
                }

            }

        }
        return resultado;
    }


    public boolean devolverPelicula (Pelicula pelicula, Cliente cliente){
        boolean resultado = false;

       // if (Duration.between(pelicula.getFechaAlquiler(), LocalDateTime.now()).toHours() >=48 ){}
        if (pelicula != null){

            if (pelicula.isAlquilada() == true) {
                /*Aqui declaro la variable index = -1, y va ser la posicion donde se va a encontrar el objeto,de momento -1, luego
                * cuando ya se donde se encuentra, el -1 se cambia por la posicion del array
                * es decir el idex = [i] */
                int index = -1;
                for (int i = 0; i < cliente.getPeliculasAlquildas().length; i++) {
                    if (cliente.getPeliculasAlquildas()[i] != null) {
                        if (cliente.getPeliculasAlquildas()[i] == pelicula) {
                            index = i;
                            break;
                        }
                    }
                }
                /*Aqui ya digo si se ha encontrado lo que tiene que hacer es
                * un for empezando del index ( la posicion de lo que vamos a eliminar va hasta final dell array*/
                if (index != -1) {
                    for (int i = index; i < cliente.getPeliculasAlquildas().length - 1; i++) {
                        cliente.getPeliculasAlquildas()[i] = cliente.getPeliculasAlquildas()[i + 1];
                    }

                    cliente.getPeliculasAlquildas()[cliente.getPeliculasAlquildas().length - 1] = null;

                    pelicula.setAlquilada(false);
                    resultado = true;
                }
        }
}
        return  resultado;
    }

    public boolean darDeBajaCliente (Cliente cliente){
        boolean resultado = false;
        if (cliente!=null){
            int index = -1;
            for (int i = 0; i < clientesRegistrados.length; i++) {
                if (clientesRegistrados[i] != null) {
                    if (clientesRegistrados[i] == cliente) {
                        index = i;
                        break;
                    }
                }
            }
            if (index != -1) {
                for (int i = index; i < clientesRegistrados.length - 1; i++) {
                   // [i+1] Porque quiero copiar el elemento que está a la derecha en la posición actual, desplazándolo una posición hacia la izquierda.
                  clientesRegistrados[i] = clientesRegistrados[i + 1];

                }
                clientesRegistrados[clientesRegistrados.length-1] = null;
                resultado = true;
                cliente.setFechaBaja(LocalDate.now()); //Registra la fecha de baja.
            }

        }

        return  resultado;
    }

    public boolean registrarCliente(Cliente cliente){
        boolean resultado = false;

        boolean dniDuplicado = false;
        if (cliente!=null) {
            for (int i = 0; i < clientesRegistrados.length; i++) {
                if (clientesRegistrados[i] != null) {
                    if (clientesRegistrados[i].getDni().equals(cliente.getDni())) {
                        dniDuplicado = true;
                        break;
                    }
                }
            }
        }

                if (cliente != null && !dniDuplicado){
                    for (int j = 0; j <clientesRegistrados.length ; j++) {
                        if (clientesRegistrados[j] == null){

                            clientesRegistrados[j] = cliente;
                            resultado = true;
                            break;
                        }


                    }

                }

        return resultado;
    }


    public boolean registrarPelicula(Pelicula pelicula){
        boolean resultado = false;
        boolean idPeliDuplicado = false;
        if (pelicula != null){

            for (int i = 0; i <peliculasRegistradas.length ; i++) {
                if (peliculasRegistradas[i] != null) {
                    if (peliculasRegistradas[i].getId() == pelicula.getId()) {
                        idPeliDuplicado = true;
                        break;
                    }
                }
            }
        }
            if (pelicula != null && !idPeliDuplicado) {
                for (int j = 0; j < peliculasRegistradas.length; j++) {

                    if (peliculasRegistradas[j] == null) {

                        peliculasRegistradas[j] = pelicula;
                        resultado = true;
                        break;
                    }
                }
            }

        return resultado;
    }


    public boolean darDeBajaPelicula (Pelicula pelicula ){
        boolean resultado = false;

        if (pelicula!=null){
            int index = -1;
            for (int i = 0; i < peliculasRegistradas.length; i++) {
                if (peliculasRegistradas[i] != null) {
                    if (peliculasRegistradas[i] == pelicula) {
                        index = i;
                        break;
                    }
                }
            }
            if (index != -1) {
                for (int i = index; i < peliculasRegistradas.length - 1; i++) {
                    // [i+1] Porque quiero copiar el elemento que está a la derecha en la posición actual, desplazándolo una posición hacia la izquierda.
                    peliculasRegistradas[i] = peliculasRegistradas[i + 1];

                }
                peliculasRegistradas[peliculasRegistradas.length-1] = null;
                resultado = true;
                pelicula.setFechaBaja(LocalDate.now()); //Registra la fecha de baja.
            }
        }

        return resultado;
    }


//
//     private void aumentarPeliculas(){
//
//        Pelicula [] pelisAux = new Pelicula[this.peliculasRegistradas.length * 2];
//         for (int i = 0; i < peliculasRegistradas.length ; i++) {
//             pelisAux [i] = this.peliculasRegistradas[i];
//         }
//         this.peliculasRegistradas = pelisAux;
//     }
}
