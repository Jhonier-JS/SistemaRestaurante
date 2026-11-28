package restaurante.modelo;

public class Empleado extends Persona {
    public Empleado(int id, String nombre, String documento, String telefono, String cargo) {
        super(id, nombre, documento, telefono, cargo);
    }

    @Override public String getTipo() { return "Empleados"; }
}
