import java.time.LocalDate;

public class Gimnasio {
   private Socio socios [];
   private Entrenador entrenadores [];
   private Grupo grupos [];

    public Gimnasio() { //Vacio porque no necesito recibir arrays desde fuera porque los creas dentro del constructor.
        this.socios = new Socio[50];
        this.entrenadores = new Entrenador[10];
        this.grupos = new Grupo[10];
    }

    public boolean registrarSocio(Socio socio) {
        boolean resultado = false;

        boolean socioDuplicado = false;
        if (socio != null) {
            for (int i = 0; i < socios.length; i++) { //buscador de duplicados
                if (socios[i] != null) {
                    if (socios[i].getDni().equals(socio.getDni())) {
                        socioDuplicado = true;
                        break;
                    }
                }
            }
        }

        if (socio != null && !socioDuplicado) {
            if (socio.estaActivoSocio() == true) {

                for (int j = 0; j < socios.length; j++) {
                    if (socios[j] == null) {

                        socios[j] = socio;
                        resultado = true;
                        break;
                    }
                }
            }

        }

        return resultado;
    }

    public int buscarSocio ( Socio socio){


        int index = -1;
        if(socio != null) {
            for (int i = 0; i < this.socios.length; i++) {
                if (socios[i] != null){
                    if (this.socios[i].getDni().equalsIgnoreCase(socio.getDni())) {
                        index = i;
                        break;
                    }
                }
            }
        }
        return index;
    }

    public boolean darBajaSocio(Socio socio) {
        boolean estado = false;
        if (socio != null) {
            int index = this.buscarSocio(socio);
            if(index != -1) {
                    this.socios[index].setFechaBaja(LocalDate.now());
                    estado = true;
            }
        }
        return estado;
    }

    public boolean registrarEntrenador(Entrenador entrenador){
        boolean resultado = false;
        boolean entrenadorDuplicado = false;

        if (entrenador != null) {
            for (int i = 0; i < entrenadores.length; i++) { //buscador de duplicados
                if (entrenadores[i] != null) {
                    if (entrenadores[i].getDni().equals(entrenador.getDni())) {
                        entrenadorDuplicado = true;
                        break;
                    }
                }
            }
        }

        if (entrenador != null && !entrenadorDuplicado) {
                for (int j = 0; j < entrenadores.length; j++) {
                    if (entrenadores[j] == null) {

                        entrenadores[j] = entrenador;
                        resultado = true;
                        break;
                    }
                }
        }

        return resultado;

    }



    public int buscarEntrenador (Entrenador entrenador){


        int index = -1;
        if(entrenador != null) {
            for (int i = 0; i < this.entrenadores.length; i++) {
                if (entrenadores[i] != null){
                    if (this.entrenadores[i].getDni().equalsIgnoreCase(entrenador.getDni())) {
                        index = i;
                        break;
                    }
                }
            }
        }
        return index;
    }

    public int buscarEntrenadorDni (String dni){

        int index = -1;
        if(entrenadores != null) {
            for (int i = 0; i < this.entrenadores.length; i++) {
                if (entrenadores[i] != null && dni != null) {
                    if (this.entrenadores[i].getDni().equalsIgnoreCase(dni)) {
                        index = i;
                        break;
                    }
                }
            }
        }
        return index;
    }
    public Entrenador buscarEntrenadorCambiandoDniPorObjeto (String dni){
            for (int i = 0; i < entrenadores.length; i++) {
                if (entrenadores[i] != null && dni != null) {
                    if (entrenadores[i].getDni().equalsIgnoreCase(dni)) {
                        return entrenadores[i];
                    }
                }
            }
            return null;
        }

    public Socio buscarSocioCambiandoDniPorObjeto (String dni){
        for (int i = 0; i < socios.length; i++) {
            if (socios[i] != null && dni != null) {
                if (socios[i].getDni().equalsIgnoreCase(dni)) {
                    return socios[i];
                }
            }
        }
        return null;
    }

    public Grupo buscarGrupoCambiandoNombrePorObjeto (String nombre){
        for (int i = 0; i < grupos.length; i++) {
            if (grupos[i] != null && nombre != null) {
                if (grupos[i].getNombre().equalsIgnoreCase(nombre)) {
                    return grupos[i];
                }
            }
        }

        return null;
    }




    public boolean crearGrupo(Grupo grupo){
        boolean resultado = false;
        boolean grupoDuplicado = false;
        if (grupo != null) {
            for (int i = 0; i < grupos.length; i++) { //buscador de duplicados
                if (grupos[i] != null) {
                    if (grupos[i].getNombre().equals(grupo.getNombre())) {
                        grupoDuplicado = true;
                        break;
                    }
                }
            }
        }

        if (grupo != null && !grupoDuplicado) {

                for (int j = 0; j < grupos.length; j++) {
                    if (grupos[j] == null) {

                        grupos[j] = grupo;
                        resultado = true;
                        break;
                    }
                }
        }
        return resultado;
    }


    public int buscarGrupo (Grupo grupo){

        int index = -1;
        if(grupo != null) {
            for (int i = 0; i < this.grupos.length; i++) {
                if (grupos[i] != null){
                    if (this.grupos[i].getNombre().equalsIgnoreCase(grupo.getNombre())) {
                        index = i;
                        break;
                    }
                }
            }
        }
        return index;
    }

    public String mostrarSociosGimnasio() {
        String mostrarSocioGimnasio = "";

        for (int i = 0; i < socios.length; i++) {
            if (socios[i] != null) {
                mostrarSocioGimnasio += socios[i].toString();
            }
        }
        return mostrarSocioGimnasio;
    }

    public String mostrarEntrenadoresGimnasio() {
        String mostrarEntrenadoresGimnasio = "";

        for (int i = 0; i < entrenadores.length; i++) {
            if (entrenadores[i] != null) {
                mostrarEntrenadoresGimnasio += entrenadores[i].toString();
            }
        }
        return mostrarEntrenadoresGimnasio;

    }


    public String mostrarGruposGimnasio() {
        String mostrarGruposGimnasio = "";

        for (int i = 0; i < grupos.length; i++) {
            if (grupos[i] != null) {
                mostrarGruposGimnasio += grupos[i].toString();
            }
        }
        return mostrarGruposGimnasio;
    }

    public boolean anadirSocioGrupo(Socio socio, Grupo grupo) {
        boolean resultado = false;

        if (socio != null && grupo != null) {
            if (buscarSocio(socio) != -1 && buscarGrupo(grupo) != -1) { //-1 pq es lo que devuelven metodos.
                grupo.registrarSocio(socio);
                resultado = true;
            }
        }
        return resultado;
    }



}
