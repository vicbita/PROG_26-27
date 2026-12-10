public class Persona {
    private String dni;
    private String nombre;
    private String apellido;
    private String telefono;

    public Persona(String dni, String nombre, String apellido, String telefono) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
    }

    public String getDni() {
        return this.dni;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getApellido() {
        return this.apellido;
    }

    public String getTelefono() {
        return this.telefono;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DNI:").append(this.dni).append("\n");
        sb.append("Nombre:").append(this.nombre).append("\n");
        sb.append("Apellido:").append(this.apellido).append("\n");
        sb.append("Telefono:").append(this.telefono).append("\n");
        return sb.toString();
    }

}
