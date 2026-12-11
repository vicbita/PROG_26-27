package model;

import java.time.LocalDate;

public class Piloto extends Humanoide {

    private TipoNave tipo;
    private Rango rango;
    private String idPiloto;
    private static int contadorid = 0;

    private String indicativo;
    private LocalDate fechaAlta;
    private int horasVuelo;
    private double punteria;
    private double maniobra;


    public Piloto(String nombre, LocalDate fechaNacimiento, String DEI, String planetaOrigen,
            TipoNave tipo, Rango rango, String indicativo, int horasVuelo, double punteria, double maniobra) {
        super(nombre, fechaNacimiento,DEI, planetaOrigen);
        this.tipo = tipo;
        this.rango = rango;
        this.idPiloto =String.format("P-%04d", ++contadorid);
        this.indicativo = indicativo;
        this.horasVuelo = horasVuelo;
        this.punteria = punteria;
        this.maniobra = maniobra;
        this.fechaAlta= LocalDate.now();

    }

    public TipoNave getTipo() {
        return tipo;
    }

    public Rango getRango() {
        return rango;
    }

    public String getIdPiloto() {
        return idPiloto;
    }

    public int getContadorid() {
        return contadorid;
    }

    public String getIndicativo() {
        return indicativo;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public int getHorasVuelo() {
        return horasVuelo;
    }

    public double getPunteria() {
        return punteria;
    }

    public double getManiobra() {
        return maniobra;
    }

    public void setRango(Rango rango) {
        this.rango = rango;
    }


    @Override
    public double calcularEficiencia() {
        double eficiencia = 0;

        if (punteria >0 && maniobra >0){
            eficiencia = (punteria + maniobra)/2 + (Math.min(horasVuelo/100 , 10))  ;
        }

        return eficiencia;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Tipo Nave:" ).append(this.tipo).append("\n");
        sb.append("Rango:" ).append(this.rango).append("\n");
        sb.append("ID Piloto :" ).append(this.idPiloto).append("\n");
        sb.append("Fecha Alta:" ).append(this.fechaAlta).append("\n");
        sb.append("Horas Vuelo :" ).append(this.horasVuelo).append("\n");
        sb.append("Punteria:" ).append(this.punteria).append("\n");
        sb.append("Maniobra:" ).append(this.maniobra).append("\n");

        return sb.toString();
    }
}
