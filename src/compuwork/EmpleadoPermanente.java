package compuwork;

public class EmpleadoPermanente extends Empleado 
{
    private final double salario;

    public EmpleadoPermanente(int id, String nombre, int desempeño, double salario) 
    {
        super(id, nombre, "Permanente", desempeño); // llamada al constructor de la clase padre, 
        // hereda atributos de empleado
        this.salario = salario;
    }
    public double getSalario() 
    {
        return salario; 
    }
    @Override //redefinimos lo que hay en la clase padre
    public void mostrarInfo() {
    super.mostrarInfo(); // imprime lo del padre
    System.out.println(" - Salario: $" + salario); // añade lo propio de la clase hija
    }
}
