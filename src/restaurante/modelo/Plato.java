package restaurante.modelo;

public class Plato extends Registro {
    public Plato(int id, String nombre, String descripcion, double precio, String categoria) {
        super(id, nombre, descripcion, precio, categoria);
    }

    @Override public String getTipo() { return "Platos"; }
}
