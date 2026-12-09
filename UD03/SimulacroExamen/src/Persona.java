public class Persona {
    private String DNI;
    private String nombre;
    private String direccion;
    private String telefono;


    public Persona(String DNI, String nombre, String direccion, String telefono) {
        this.DNI = DNI;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public String getDNI() {
        return DNI;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DNI:").append(this.DNI).append("\n");
        sb.append("Nombre:").append(this.nombre).append("\n");
        sb.append("Direccion:").append(this.direccion).append("\n");
        sb.append("Telefono:").append(this.telefono).append("\n");
        return sb.toString();
    }
}

