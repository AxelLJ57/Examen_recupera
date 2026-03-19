public class Diseniador extends Empleado{
    protected String herramienta;
    protected int creatividad;

    public Diseniador(){}
    public Diseniador(String nombre, int edad, double salario, String puesto, String herramienta, int creatividad){
        super(nombre, edad, salario, puesto);
        this.herramienta=herramienta;
        this.creatividad=creatividad;
    }

    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
    }

    public void diseniar(){
        System.out.println("El empleado "+getNombre()+" esta diseñando usando la herramienta "+herramienta);
    }

    public void mejorarCreatividad(){
        creatividad=(creatividad+1);
        System.out.println("Creatividad actualizada: "+creatividad);
    }

    public void mostrarCreatividad(){
        System.out.println("Creatividad: "+creatividad);
    }

}