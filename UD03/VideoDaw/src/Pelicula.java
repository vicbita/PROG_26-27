import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class Pelicula {

    private  int id;
    private String titulo;
    private  Genero genero;
    private LocalDate fechaRegistro;
    private LocalDate fechaBaja;
    private LocalDateTime fechaAlquiler;
    private boolean isAlquilada;

    //Los contadores deben estar en static!!! Se almacena en toda la clase y no en un objeto solo!!!!!

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    private final DateTimeFormatter dtf2 = DateTimeFormatter.ofPattern("dd/MM/yyyy");


    public Pelicula( int id, String titulo, Genero genero, LocalDate fechaRegistro) {
        this.isAlquilada = false;
        this.id = id; //UUID
        this.titulo = titulo;
        this.genero = genero;
        this.fechaRegistro = fechaRegistro;
    }

    public Pelicula( int id, String titulo, Genero genero, LocalDate fechaRegistro, LocalDate fechaBaja, LocalDateTime fechaAlquiler) {
        this.isAlquilada = false;
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.fechaRegistro = fechaRegistro;
        this.fechaBaja = fechaBaja;
        this.fechaAlquiler = fechaAlquiler;
    }

    public int getId() {
        return this.id;
    }

    public LocalDateTime getFechaAlquiler() {
        return this.fechaAlquiler;
    }

    public boolean isAlquilada() {
        return this.isAlquilada;
    }

    public LocalDate getFechaBaja() {
        return this.fechaBaja;
    }

    public Genero getGenero() {
        return this.genero;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setAlquilada(boolean alquilada) {
        isAlquilada = alquilada;
    }

    public void setFechaAlquiler(LocalDateTime fechaAlquiler) {
        this.fechaAlquiler = fechaAlquiler;
    }

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }



    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(this.id).append("\n");
        sb.append("Titulo: ").append(this.titulo).append("\n");
        sb.append("Genero: ").append(this.genero).append("\n");
        sb.append("Fecha de Registro: ").append(this.fechaRegistro.format(dtf2)).append("\n");
        sb.append("Fecha de Baja: ").append(this.fechaBaja == null ? "null" : this.fechaBaja.format(dtf2)).append("\n");//Mejor hacer asi para no comer null pointer
        sb.append("Fecha de Alquiler: ").append(this.fechaAlquiler == null ? "null" : this.fechaAlquiler.format(dtf)).append("\n");//Mejor hacer asi para no comer null pointer
        sb.append("Esta alquilada?: ").append(this.isAlquilada).append("\n");

        return sb.toString();

    }
}
