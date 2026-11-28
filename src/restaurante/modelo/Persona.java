package restaurante.modelo;

public abstract class Persona extends Registro {
    private String documento;
    private String telefono;

    protected Persona(int id, String nombre, String documento, String telefono, String adicional) {
        super(id, nombre, telefono, 0.0, adicional);
        this.documento = documento;
        this.telefono = telefono;
    }

    public String getDocumento() { 
        return documento;
    }
    
    public String getTelefono() {
        return telefono; 
    }
    
    public void setDocumento(String documento) { 
        this.documento = documento; 
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
        setDescripcion(telefono);
    }
}
