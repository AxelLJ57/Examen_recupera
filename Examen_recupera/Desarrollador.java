public class Desarrollador extends Empleado {
    protected String lenguaje;
    protected int horasTrabajo;

    public Desarrollador(){}
    public Desarrollador(String nombre, int edad, double salario, String puesto, String lenguaje, int horasTrabajo){
        super(nombre, edad, salario, puesto);
        this.lenguaje=lenguaje;
        this.horasTrabajo=horasTrabajo;
    }

    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
    }
    
    public void programar(){
        System.out.println("El empleado "+getNombre()+" esta programando con el lenguaje "+lenguaje);
    }
   
    public void mostrarHoras(){
        System.out.println("Horas de trabajo: "+horasTrabajo);
    }
    
    public void trabajarMas(){
        horasTrabajo=(horasTrabajo+2);
        System.out.println("Trabajo horas extra: "+horasTrabajo);
    }
}
