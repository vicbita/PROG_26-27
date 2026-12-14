package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public abstract class Humanoide implements Calificable{
    protected String nombre;
    protected LocalDate fechaNacimiento;
    protected String DEI;
    protected String planetaOrigen;
    protected String numId;

    protected int edad;
    protected  static int contadorId = 0;

    public Humanoide(String nombre, LocalDate fechaNacimiento, String DEI, String planetaOrigen) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.DEI = DEI;
        this.planetaOrigen = planetaOrigen;
        this.numId = String.format("H-%04d", ++contadorId);
    }

    //hacerle int!. Porque es calcular edad...
    public String calcularEdad(){
        this.edad = LocalDateTime.now().getYear() - fechaNacimiento.getYear();
        StringBuilder sb = new StringBuilder();

        sb.append("Edad del humanoide: ").append(this.edad).append("\n");
        return sb.toString();

    }

    public abstract double calcularEficiencia();

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Fecha nacimiento: ").append(this.fechaNacimiento).append("\n");
        sb.append("Edad del humanoide: ").append(this.edad).append("\n");
        sb.append("DEI: ").append(this.DEI).append("\n");
        sb.append("Planeta de origen: ").append(this.planetaOrigen).append("\n");
        sb.append("ID: ").append(this.numId).append("\n");
        return sb.toString();
    }
}
