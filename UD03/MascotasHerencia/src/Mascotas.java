import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Mascotas {

    protected String nombre;
    protected int edad;
    protected String estado;
    protected LocalDate fechaNacimiento;

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd--MM--yyyy");

    //nos auyda para despues, nunca se va a instanciar
    public Mascotas(String nombre,  String estado, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.edad = LocalDateTime.now().getYear() - fechaNacimiento.getYear(); //Comprobador de su edad
        this.estado = estado;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String muestra(){
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Edad: ").append(this.edad).append("\n");
        sb.append("Estado: ").append(this.estado).append("\n");
        sb.append("Fecha Nacimiento: ").append(this.fechaNacimiento.format(dtf)).append("\n");

        return sb.toString();
    }

    //Obligatorio para los hijos.
    public abstract String halbar ();


    //para todos tambien
    public String cumpleannos(){
        String cumpleannos = "La mascota " + this.nombre + "celebra su cumpleaños" +this.fechaNacimiento.format(dtf);
        this.estado = "Feliz";
        return cumpleannos;
    }


    //metodo para toods
    public String morir(){
        String morir = "La mascota " +this.nombre + "Ha fallecido hoy " + LocalDate.now();
        this.estado = "Fallecido";
        return morir;
    }


}
