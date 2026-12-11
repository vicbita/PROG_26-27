package model;

import java.time.LocalDate;

public class Escuadron {

    private String nombre;
    private String codigo;
    private LocalDate fechaCreacion;
    private Comandante comandante;
    private int maximoPilotos;
    private Piloto pilotos[];

    private static int contadorCodigoEscuadron = 0;

    public Escuadron(String nombre,  Comandante comandante, int maximoPilios) {
        this.nombre = nombre;
        this.codigo =this.codigo = String.format("ESC-%05d", ++contadorCodigoEscuadron);;
        this.comandante = comandante;
        this.maximoPilotos = maximoPilios;
        this.fechaCreacion = LocalDate.now();
        this.pilotos = new Piloto[10];
    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public Comandante getComandante() {
        return comandante;
    }

    public int getMaximoPilotos() {
        return maximoPilotos;
    }

    public Piloto[] getPilotos() {
        return pilotos;
    }


    public boolean asignarPiloto (Piloto piloto){
        boolean resultado = false;
        boolean pilotoDuplicado = false;

        if (piloto != null) {
            for (int i = 0; i < pilotos.length; i++) { //buscador de duplicados
                if (pilotos[i] != null) {
                    if (pilotos[i].getIdPiloto().equals(piloto.getIdPiloto())) {
                        pilotoDuplicado = true;
                        break;
                    }
                }
            }
        }

        if (piloto != null && !pilotoDuplicado) {
            for (int j = 0; j < pilotos.length; j++) {
                if (pilotos[j] == null) {

                    pilotos[j] = piloto;
                    resultado = true;
                    break;
                }
            }
        }

        return resultado;
    }

    public  boolean eliminarPilotoEscuadron (Piloto piloto){

        boolean resultado = false;

        if (piloto != null) {
            int index = -1;
            for (int i = 0; i < pilotos.length; i++) {
                if (pilotos[i] != null) {
                    if (pilotos[i] == piloto) {
                        index = i;
                        break;
                    }
                }
            }
            if (index != -1) {
                for (int i = index; i < pilotos.length - 1; i++) {
                    // [i+1] Porque quiero copiar el elemento que está a la derecha en la posición actual, desplazándolo una posición hacia la izquierda.
                    pilotos[i] = pilotos[i + 1];

                }
                pilotos[pilotos.length - 1] = null;
                resultado = true;
            }
        }

        return resultado;
    }


    public String mostarInfoPilotos(){
        StringBuilder sb = new StringBuilder();

        if (pilotos.length > 0) {
            for (int i = 0; i < this.pilotos.length; i++) {
                sb.append(this.pilotos[i].toString()).append("\n");
            }
        } else {
            sb.append("No hay pilotos registrados.");
        }

        return sb.toString();

    }


    public double calcularEficienciaMedia(Piloto piloto){
        double eficienciaMedia = 0;

        if (pilotos.length > 1){
            for (int i = 0; i < pilotos.length ; i++) {

                eficienciaMedia += ((pilotos[i].calcularEficiencia()) /2);
            }
        }
        return eficienciaMedia;
    }


}
