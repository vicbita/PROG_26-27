import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Socio extends Persona{
    private String numSocio;
    private LocalDate fechaAlta;
    private LocalDate fechaBaja;
    private static int contadorNumSocio = 0;

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Socio(String dni, String nombre, String apellido, String telefono,
                 LocalDate fechaAlta) {
        super(dni, nombre, apellido, telefono);
        this.numSocio = String.format("S-%04d", ++contadorNumSocio);
        this.fechaAlta = LocalDate.now();
    }

    public String getNumSocio() {
        return numSocio;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public boolean darBajaSocio(){
        boolean resultado= false;

        if (this.fechaBaja==null){
            fechaBaja = LocalDate.now();
            resultado = true;
        }
        return resultado;
    }

    public boolean estaActivoSocio(){
        boolean resultado= false;
        if (this.fechaBaja==null){
            resultado = true;
        }
        return resultado;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Numero Socio:").append(this.numSocio).append("\n");
        sb.append("Fecha Alta:").append(this.fechaAlta.format(dtf)).append("\n");
        sb.append("Fecha de Baja: ").append(this.fechaBaja == null ? "Socio activo" : this.fechaBaja.format(dtf)).append("\n");
        return sb.toString();
    }


}
