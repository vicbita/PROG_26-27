import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Tecnico extends Persona{

    private int id;
    private String especialdidad;
    private LocalDate fechaAlta;
    private double sueldo;
    private boolean ocupado;

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Tecnico(String DNI, String nombre, String direccion, String telefono,
                   int id, String especialdidad, LocalDate fechaAlta, double sueldo, boolean ocupado) {
        super(DNI, nombre, direccion, telefono);

        this.id= id;
        this.especialdidad = especialdidad;
        this.fechaAlta= LocalDate.now();
        this.sueldo = sueldo;
        this.ocupado= false;
    }

    public int getId() {
        return id;
    }

    public String getEspecialdidad() {
        return especialdidad;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public double getSueldo() {
        return sueldo;
    }

    public boolean isOcupado() {
        return ocupado;
    }

    public void setOcupado(boolean ocupado) {
        this.ocupado = ocupado;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("ID Tecnico:").append(this.id).append("\n");
        sb.append("Fecha Alta:").append(this.fechaAlta.format(dtf)).append("\n");
        sb.append("Sueldo:").append(this.sueldo).append("\n");
        sb.append("Esta ocupado? ").append(this.ocupado).append("\n");
        return sb.toString();
    }

}


