import java.time.LocalDate;

public class Loro extends  Aves{

    private String origen;
    private boolean habla;


    public Loro(String nombre, String estado, LocalDate fechaNacimiento, String pico, boolean vuela,
                String origen, boolean habla) {
        super(nombre, estado, fechaNacimiento, pico, vuela);

        this.origen = origen;
        this.habla = habla;
    }

    public String getOrigen() {
        return origen;
    }

    public boolean isHabla() {
        return habla;
    }

    public void setHabla(boolean habla) {
        this.habla = habla;
    }

    @Override
    public String volar() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vuela: ").append(this.vuela);

        return sb.toString();
    }

    @Override
    public String halbar() {
        StringBuilder sb = new StringBuilder();
        sb.append("Habla: ").append(this.habla);

        return sb.toString();
    }

    @Override
    public String muestra() {

        StringBuilder sb = new StringBuilder();
        sb.append(super.muestra());
        sb.append("Origen:" ).append(this.origen).append("\n");
        return super.muestra();
    }

}
