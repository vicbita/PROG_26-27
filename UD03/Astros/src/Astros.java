public abstract class Astros {
    private double radioEcuatorial;
    private double rotacion;
    private double masa;
    private double temperaturaMedia;
    private double gravedad;


    //Constructor solo se define
    public Astros(double radioEcuatorial, double rotacion, double masa, double temperaturaMedia, double gravedad) {
        this.radioEcuatorial = radioEcuatorial;
        this.rotacion = rotacion;
        this.masa = masa;
        this.temperaturaMedia = temperaturaMedia;
        this.gravedad = gravedad;
    }

    public double getRadioEcuatorial() {
        return this.radioEcuatorial;
    }

    public double getRotacion() {
        return this.rotacion;
    }

    public double getMasa() {
        return this.masa;
    }

    public double getTemperaturaMedia() {
        return this.temperaturaMedia;
    }

    public double getGravedad() {
        return this.gravedad;
    }


    //Defino el metodo que van a usar los hijos si o si
    public abstract String muestra();

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(", RadioEcuatorial= ").append(radioEcuatorial);
        sb.append(", rotacion=").append(rotacion);
        sb.append(", masa=").append(masa);
        sb.append(", temperaturaMedia=").append(temperaturaMedia);
        sb.append(", gravedad=").append(gravedad);
        return sb.toString();
    }
}
