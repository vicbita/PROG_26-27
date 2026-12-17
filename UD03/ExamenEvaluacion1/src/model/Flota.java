package model;

import java.time.LocalDate;

public class Flota {
    private String nombre;
    private String codigo;
    private LocalDate fechaCreacion;
    private Comandante rangoAlmirtante;
    private int maxEscuadrones;
    private Escuadron escuadrones [];
    private Piloto pilotos [];

    private static int contadorCodigoFlota = 0;

    public Flota(String nombre, Comandante rangoAlmirtante, int maxEscuadrones) {
        this.nombre = nombre;
       // this.codigo = String.format("AL-%03d-X", ++contadorCodigoFlota);
        this.codigo = "AL"+String.format("%3d", ++contadorCodigoFlota)+ "X";
        this.rangoAlmirtante = rangoAlmirtante;
        this.maxEscuadrones = maxEscuadrones;
        this.fechaCreacion = LocalDate.now();
        this.escuadrones = new Escuadron[10];
        this.pilotos = new Piloto[10];

    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public Comandante getRangoAlmirtante() {
        return rangoAlmirtante;
    }

    public int getMaxEscuadrones() {
        return maxEscuadrones;
    }

    public boolean registrarEscuadron(Escuadron escuadron){

            boolean resultado = false;
            boolean escuadronDuplicado = false;
            if (escuadron != null) {
                for (int i = 0; i < escuadrones.length; i++) { //buscador de duplicados
                    if (escuadrones[i] != null) {
                        if (escuadrones[i].getCodigo().equals(escuadron.getCodigo())) {
                            escuadronDuplicado = true;
                            break;
                        }
                    }
                }
            }

            if (escuadron != null && !escuadronDuplicado) {

                for (int j = 0; j < escuadrones.length; j++) {
                    if (escuadrones[j] == null) {

                        escuadrones[j] = escuadron;
                        resultado = true;
                        break;
                    }
                }
            }
            return resultado;
    }

    public int buscarEscuadron (Escuadron escuadron){

        int index = -1;
        if(escuadron != null) {
            for (int i = 0; i < this.escuadrones.length; i++) {
                if (escuadrones[i] != null){
                    if (this.escuadrones[i].getCodigo().equalsIgnoreCase(escuadron.getCodigo())) {
                        index = i;
                        break;
                    }
                }
            }
        }
        return index;
    }

    public Escuadron buscarEscuadronCambiandoIndexPorObjeto (String nombre){
        for (int i = 0; i < escuadrones.length; i++) {
            if (escuadrones[i] != null && nombre != null) {
                if (escuadrones[i].getNombre().equalsIgnoreCase(nombre)) {
                    return escuadrones[i];
                }
            }
        }
        return null;
    }

    public int calcularPersonal(){

        //Almirante +1
        //Reserva + 10

        int contador = 1; //Por el Almirante
        for (int i = 0; i < pilotos.length; i++) {
            if (pilotos[i] != null) {
                contador++;
            }
        }
        return contador;

    }

    public double estadisticaEscuadron(Escuadron escuadron, Piloto piloto){
        double media = 0;

        if (escuadron!= null){
            for (int i = 0; i < escuadrones.length ; i++) {
                media += escuadron.calcularEficienciaMedia(piloto) / escuadrones.length;
            }
        }
        return media;
    }

    public boolean promocionarPiloto(Piloto piloto){
       boolean resultado = false;

        if (buscarPilotoCambiandoIndexPorObjeto(piloto.getIdPiloto()) != null ){
            if (piloto.getHorasVuelo() > 500){

                if (piloto.getRango() == Rango.CADETE){
                    piloto.setRango(Rango.ALFEREZ);
                    resultado = true;
                }
                if (piloto.getRango() == Rango.ALFEREZ){
                    piloto.setRango(Rango.TENIENTE);
                    resultado= true;
                }

                if (piloto.getRango() == Rango.TENIENTE){
                    piloto.setRango(Rango.CAPITAN);
                    resultado = true;
                }



                //    piloto.getRango().ordinal() + 1; revisar como se sube de rango(se pasa de 0 a 1 en enum por ejemplo)
            }

        }

       return resultado;

    }

    public int buscarPiloto (Piloto piloto){

        int index = -1;
        if(piloto != null) {
            for (int i = 0; i < this.pilotos.length; i++) {
                if (pilotos[i] != null){
                    if (this.pilotos[i].getIdPiloto().equalsIgnoreCase(piloto.getIdPiloto())) {
                        index = i;
                        break;
                    }
                }
            }
        }
        return index;
    }

    public Piloto buscarPilotoCambiandoIndexPorObjeto (String idPiloto){
        for (int i = 0; i < pilotos.length; i++) {
            if (pilotos[i] != null && idPiloto != null) {
                if (pilotos[i].getIdPiloto().equalsIgnoreCase(idPiloto)) {
                    return pilotos[i];
                }
            }
        }
        return null;
    }

    public boolean registrarPiloto(Piloto piloto){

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

    public boolean anadirPilotoEscuadron(Piloto piloto, Escuadron escuadron) {
        boolean resultado = false;

        if (piloto != null && escuadron != null) {
            if (buscarPiloto(piloto) != -1 && buscarEscuadron(escuadron) != -1) { //-1 pq es lo que devuelven metodos.
                registrarPiloto(piloto);
                resultado = true;
            }
        }
        return resultado;
    }

    public boolean moverAReserva (Piloto piloto){ //revisarñ
        boolean resultado = false;

        return resultado;

    }


    //Buscar escuadron por codigo

    public Escuadron buscarEscuadronPorCodigo(String codigo){
        Escuadron e = null;
        if (codigo!= null && !codigo.isEmpty()){
            if (escuadrones.length > 0){
                for (int i = 0; i <escuadrones.length ; i++) {
                    if (this.escuadrones[i].getCodigo().equalsIgnoreCase(codigo)){
                        e = this.escuadrones[i];
                        return e;
                    }

                }

            }

        }

        return  e;
    }


}
