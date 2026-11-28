package restaurante.modelo;

public class Pedido extends Registro {
    public Pedido(int id, String nombre, String descripcion, double valor, String estado) {
        super(id, nombre, descripcion, valor, estado);
    }

    @Override public String getTipo() { return "Pedidos"; }
}
