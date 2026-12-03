import java.time.LocalDate;

public class Gato extends Mascotas{
    private String color;
    private boolean peloLargo;

    public Gato(String nombre, String estado, LocalDate fechaNacimiento,
                String color, boolean peloLargo) {
        super(nombre, estado, fechaNacimiento);

        this.color=color;
        this.peloLargo = peloLargo;
    }

    public String getColor() {
        return color;
    }

    public boolean isPeloLargo() {
        return peloLargo;
    }


    @Override
    public String muestra() {

        StringBuilder sb = new StringBuilder();
        sb.append(super.muestra());
        sb.append("Color:" ).append(this.color).append("\n");
        sb.append("Pelo largo:" ).append(this.peloLargo).append("\n");

        return super.muestra();
    }

    @Override
    public String halbar() {
        return "miau miau";
    }
}
