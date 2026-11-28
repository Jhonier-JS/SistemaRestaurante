package restaurante.modelo;

public abstract class Registro {
    private final int id;
    private String nombre;
    private String descripcion;
    private double valor;
    private String adicional;

    protected Registro(int id, String nombre, String descripcion, double valor, String adicional) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.valor = valor;
        this.adicional = adicional;
    }

    public int getId() { 
        return id;
    }
    
    public String getNombre() { 
        return nombre; 
    }
    
    public String getDescripcion() { 
        return descripcion; 
    }
    
    public double getValor() { 
        return valor; 
    }
    
    public String getAdicional() { 
        return adicional; 
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setDescripcion(String descripcion) { 
        this.descripcion = descripcion;
    }
    
    public void setValor(double valor) { 
        this.valor = valor;
    }
    public void setAdicional(String adicional) {
        this.adicional = adicional;
    }
    public abstract String getTipo();
}
