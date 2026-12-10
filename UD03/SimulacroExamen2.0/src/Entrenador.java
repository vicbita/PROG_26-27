public class Entrenador extends Persona {

    private String numEmpleado;
    private Actividad especialidad;
    private static int contadorNumEmpleado = 0;


    public Entrenador(String dni, String nombre, String apellido, String telefono
                      , Actividad especialidad) {
        super(dni, nombre, apellido, telefono);

        this.numEmpleado = String.format("E-%04d", ++contadorNumEmpleado);
        this.especialidad = especialidad;

    }

    public String getNumEmpleado() {
        return numEmpleado;
    }

    public Actividad getEspecialidad() {
        return especialidad;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Numero Empleado: ").append(this.numEmpleado).append("\n");
        sb.append("Especialidad: ").append(this.especialidad).append("\n");
        return sb.toString();
    }

}
