package restaurante.modelo;

public class Cliente extends Persona {
    public Cliente(int id, String nombre, String documento, String telefono, String correo) {
        super(id, nombre, documento, telefono, correo);
    }

    @Override public String getTipo() { return "Clientes"; }
}
