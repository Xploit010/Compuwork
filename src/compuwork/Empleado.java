
package compuwork;

public class Empleado {

    private int id;
    private String nombre;
    private String tipo; // Permanente o Temporal
    private int desempeño; // métrica simple (0-100)

    public Empleado(int id, String nombre, String tipo, int desempeño) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.desempeño = desempeño;
    }
    
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public int getDesempeño() { return desempeño; }
    
    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setDesempeño(int desempeño) { this.desempeño = desempeño; }
    
    public void mostrarInfo() 
    {
        System.out.println("Empleado ID: " + id + " | Nombre: " + nombre +
                           " | Tipo: " + tipo + " | Desempeño: " + desempeño);
    }
}


