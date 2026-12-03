import java.time.LocalDate;

public class Perro extends Mascotas{
    private String raza;
    private boolean pulgas;

    public Perro(String nombre, String estado, LocalDate fechaNacimiento,
                 String raza) {
        super(nombre, estado, fechaNacimiento);

        this.raza = raza;
        this.pulgas = false;
    }

    public String getRaza() {
        return raza;
    }

    public boolean isPulgas() {
        return pulgas;
    }

    public void setPulgas(boolean pulgas) {
        this.pulgas = pulgas;
    }

    @Override
    public String halbar() {
        return "gav gav";
    }

    //Generate>Override methods.
    @Override
    public String muestra() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.muestra());
        sb.append("Raza:" ).append(this.raza).append("\n");
        sb.append("Pulgas:" ).append(this.pulgas).append("\n");


        return super.muestra();
    }
}
