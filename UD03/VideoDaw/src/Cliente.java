import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cliente {
    private String dni;
    private String nombre;
    private int numSocio;
    private String direccion;
    private LocalDate fechaNacimiento;
    private LocalDate fechaBaja;
    private Pelicula peliculasAlquildas [];

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Cliente(int numSocio, String dni, String nombre, String direccion, LocalDate fechaNacimiento) {
        this.numSocio = numSocio;
        this.dni = dni;
        this.nombre = nombre;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;

        peliculasAlquildas  = new Pelicula[100];
    }


    public Cliente(String dni, String nombre, int numSocio, String direccion, LocalDate fechaNacimiento, LocalDate fechaBaja, Pelicula[] peliculasAlquildas) {
        this.dni = dni;
        this.nombre = nombre;
        this.numSocio = numSocio;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaBaja = fechaBaja;
        this.peliculasAlquildas = peliculasAlquildas;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumSocio() {
        return numSocio;
    }

    public String getDireccion() {
        return direccion;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public Pelicula [] getPeliculasAlquildas() {
        return peliculasAlquildas;
    }

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }


    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();

        sb.append("DNI: ").append(this.dni).append("\n");
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Numero de Socio: ").append(this.numSocio).append("\n");
        sb.append("Direccion: ").append(this.direccion).append("\n");
        sb.append("Fecha Nacimiento: ").append(this.fechaNacimiento.format(dtf)).append("\n");
        sb.append("Fecha de Baja: ").append(this.fechaBaja == null ? "null" : this.fechaBaja.format(dtf)).append("\n");//Mejor hacer asi para no comer null pointer
        return sb.toString();
    }


    public String mostrarPeliculasAlquiladas(){ //revisar
        String mostrarPeliculasAlquiladas = "";

        for (int i = 0; i < peliculasAlquildas.length; i++) {
            if (peliculasAlquildas[i] != null) {
                mostrarPeliculasAlquiladas += peliculasAlquildas[i].toString();

                //sb.append(this.peliculasAlquiladas[i],toString());
            }
        }

        return mostrarPeliculasAlquiladas;

    }



    //DEBO TENER AQUI UN METODO PARA ALQUILAR PELICULA





}
