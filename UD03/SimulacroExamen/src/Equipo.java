import java.time.LocalDate;

public class Equipo {
    private String id;
    private String marca;
    private String modelo;
    private String tipo;
    private LocalDate fechaRegistro;
    private LocalDate fechaBaja;
    private Reparacion reparacion []= new Reparacion[10];

    public Equipo(String id, String marca, String modelo, String tipo, LocalDate fechaRegistro, Reparacion[] reparacion) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
        this.fechaRegistro = fechaRegistro;
        this.reparacion = reparacion;
    }

    public String getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getTipo() {
        return tipo;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public Reparacion[] getReparacion() {
        return reparacion;
    }
}
