
package compuwork;


public class EmpleadoTemporal extends Empleado {
    private int mesesContrato;

    public EmpleadoTemporal(int id, String nombre, int desempeño, int mesesContrato) 
    {
        super(id, nombre, "Temporal", desempeño);
        this.mesesContrato = mesesContrato;
    }
    public int getMesesContrato() 
    { return mesesContrato; 
    }
    
    @Override
    public void mostrarInfo() 
    {
    super.mostrarInfo();
    System.out.println(" - Contrato: " + mesesContrato + " meses");
    }
}
