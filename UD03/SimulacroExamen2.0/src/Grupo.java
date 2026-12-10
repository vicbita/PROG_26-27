public class Grupo {
    private String nombre;
    private Actividad actividad;
    private Entrenador entrenador;
    private Socio[] socios;
    private int contadorSocios;

    public Grupo(String nombre, Actividad actividad, Entrenador entrenador) {
        this.nombre = nombre;
        this.actividad = actividad;
        this.entrenador = entrenador;
        this.socios = new Socio[15];
        this.contadorSocios = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public Actividad getActividad() {
        return actividad;
    }

    public Entrenador getEntrenador() {
        return entrenador;
    }

    public Socio[] getSocios() {
        return socios;
    }

    public boolean registrarSocio(Socio socio) {
        boolean resultado = false;

        boolean socioDuplicado = false;
        if (socio != null) {
            for (int i = 0; i < socios.length; i++) { //buscador de duplicados
                if (socios[i] != null) {
                    if (socios[i].getNumSocio().equals(socio.getNumSocio())) {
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



//        boolean resultado = false;
//        if (socio != null) {
//            if (socio.estaActivoSocio() == true) {
//                for (int i = 0; i < socios.length; i++) {
//                    if (socios[i] == null) { //posicion vacia
//                        socios[i] = socio;
//                        contadorSocios++;
//                        resultado = true;
//                        break;
//                    }
//                }
//            }
//        }
//        return resultado;
    }


        public int buscarSocio ( Socio socio){


            int index = -1;
            if(socio != null) {
                for (int i = 0; i < this.socios.length; i++) {
                    if (socios[i] != null){
                        if (this.socios[i].getNumSocio().equalsIgnoreCase(socio.getNumSocio())) {
                            index = i;
                            break;
                        }
                    }
                }
            }
            return index;
        }


    public boolean eliminarSocioGrupo(Socio socio) {
        boolean resultado = false;

        if (socio != null) {
            int index = -1;
            for (int i = 0; i < socios.length; i++) {
                if (socios[i] != null) {
                    if (socios[i] == socio) {
                        index = i;
                        break;
                    }
                }
            }
            if (index != -1) {
                for (int i = index; i < socios.length - 1; i++) {
                    // [i+1] Porque quiero copiar el elemento que está a la derecha en la posición actual, desplazándolo una posición hacia la izquierda.
                    socios[i] = socios[i + 1];

                }
                socios[socios.length - 1] = null;
                resultado = true;
            }
        }

        return resultado;
    }

    public String mostrarSocioGrupo() {
        String mostrarSocioGrupo = "";

        for (int i = 0; i < socios.length; i++) {
            if (socios[i] != null) {
                mostrarSocioGrupo += socios[i].toString();

            }
        }

        return mostrarSocioGrupo;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Actividad: ").append(this.actividad).append("\n");
        sb.append("Entrenador:").append(this.entrenador).append("\n");
        sb.append("Socios inscritos: ").append(mostrarSocioGrupo()).append("\n");
        return sb.toString();
    }


}

