import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cliente extends Persona {

    private String numSocio;
    private LocalDate fechaAlta;
    private LocalDate fechaBaja;
    private Equipo equiposRegistrados[];


    private int contadorNumSocio = 0;
    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Cliente(String DNI, String nombre, String direccion, String telefono,
                   String numSocio) {
        super(DNI, nombre, direccion, telefono);

        this.numSocio = String.format("S-%4d", ++contadorNumSocio);
        this.fechaAlta = LocalDate.now();
        this.equiposRegistrados = new Equipo[10];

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

    public Equipo[] getEquiposRegistrados() {
        return equiposRegistrados;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Numero Socio:").append(this.numSocio).append("\n");
        sb.append("Fecha Alta:").append(this.fechaAlta.format(dtf)).append("\n");
        sb.append("Numero de Equipos:").append(this.equiposRegistrados.length).append("\n");
        sb.append("Fecha de Baja: ").append(this.fechaBaja == null ? "null" : this.fechaBaja.format(dtf)).append("\n");
        return sb.toString();
    }

    public void registrarEquipo(Equipo equipo) {

        boolean registrado = false;
        if (equipo != null) {

            for (int i = 0; i < equiposRegistrados.length; i++) {
                if (equiposRegistrados[i] == null) {
                    equiposRegistrados[i] = equipo;
                    registrado = true;
                    break;
                }
            }
            if (registrado == false) {
                this.aumentarEquipos();
                for (int i = 0; i < equiposRegistrados.length; i++) {
                    if (equiposRegistrados[i] == null) {
                        equiposRegistrados[i] = equipo;
                        registrado = true;
                        break;
                    }
                }
            }
        }
    }

    private void aumentarEquipos() {
        Equipo[] equiposAux = new Equipo[this.equiposRegistrados.length * 2];
        for (int i = 0; i < this.equiposRegistrados.length; i++) {
            equiposAux[i] = this.equiposRegistrados[i];
        }
        this.equiposRegistrados = equiposAux;
    }
    

}
