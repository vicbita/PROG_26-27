package model;

import java.time.LocalDate;

public class Comandante extends Piloto{

    private String codComandante;
    private double estrategia;
    private double liderazgo;

    private static int contadorCodCom = 0;

    public Comandante(String nombre, LocalDate fechaNacimiento, String DEI, String planetaOrigen, String numId, TipoNave tipo, Rango rango, String indicativo,
                      int horasVuelo, double punteria, double maniobra,
                      double estrategia, double liderazgo) {
        super(nombre, fechaNacimiento, DEI, planetaOrigen,  tipo, rango, indicativo, horasVuelo, punteria, maniobra);

        this.estrategia= estrategia;
        this.liderazgo = liderazgo;
        this.codComandante =String.format("CMD-%04d", ++contadorCodCom);
    }

    public String getCodComandante() {
        return codComandante;
    }

    public double getEstrategia() {
        return estrategia;
    }

    public double getLiderazgo() {
        return liderazgo;
    }





    @Override
    public double calcularEficiencia() {
        double eficiencia = 0;
        if (liderazgo>0 && estrategia >0){
            eficiencia = (super.calcularEficiencia() + (estrategia + liderazgo)/2);
        }
        return eficiencia;

    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Codigo Comandante:" ).append(this.codComandante).append("\n");
        sb.append("Estrategia:" ).append(this.estrategia).append("\n");
        sb.append("Liderazgo :" ).append(this.liderazgo).append("\n");

        return sb.toString();
    }



}
