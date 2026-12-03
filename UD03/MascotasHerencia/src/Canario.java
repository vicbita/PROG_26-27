import java.time.LocalDate;

public class Canario extends Aves{
    private String color;
    private boolean canta;
    private boolean habla;

    public Canario(String nombre, String estado, LocalDate fechaNacimiento, String pico, boolean vuela,
                   String color, boolean canta, boolean habla) {
        super(nombre, estado, fechaNacimiento, pico, vuela);

        this.color= color;
        this.canta = canta;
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
        return "piu piu";
    }

    @Override
    public String muestra() {

        StringBuilder sb = new StringBuilder();
        sb.append(super.muestra());
        sb.append("Color:" ).append(this.color).append("\n");
        sb.append("Canta:" ).append(this.canta).append("\n");
        return super.muestra();
    }
}
