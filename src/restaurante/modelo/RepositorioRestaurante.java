package restaurante.modelo;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RepositorioRestaurante {
    private final Map<String, List<Registro>> datos = new LinkedHashMap<>();
    private int siguienteId = 1;

    public RepositorioRestaurante() {
        datos.put("Clientes", new ArrayList<>());
        datos.put("Empleados", new ArrayList<>());
        datos.put("Platos", new ArrayList<>());
        datos.put("Pedidos", new ArrayList<>());
    }

    public int nuevoId() { return siguienteId++; }

    public List<Registro> listar(String tipo) {
        return new ArrayList<>(datos.getOrDefault(tipo, new ArrayList<>()));
    }

    public void agregar(String tipo, Registro registro) {
        datos.computeIfAbsent(tipo, k -> new ArrayList<>()).add(registro);
    }

    public Registro buscar(String tipo, int id) {
        for (Registro r : datos.getOrDefault(tipo, new ArrayList<>())) {
            if (r.getId() == id) return r;
        }
        return null;
    }

    public boolean eliminar(String tipo, int id) {
        return datos.getOrDefault(tipo, new ArrayList<>()).removeIf(r -> r.getId() == id);
    }
}
