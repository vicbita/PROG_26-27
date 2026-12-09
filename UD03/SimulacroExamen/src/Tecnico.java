import java.time.LocalDate;

public class Tecnico extends Persona{

    private int id;
    private String especialdidad;
    private LocalDate fechaAlta;
    private double sueldo;
    private boolean ocupado;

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

}
