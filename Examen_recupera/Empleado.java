public class Empleado{
    private String nombre;
    private int edad;
    private double salario;
    private String puesto;

    static int totalEmpleados;
    public Empleado(){}

    public Empleado(String nombre, int edad, double salario, String puesto){
        this.nombre=nombre;
        this.edad=edad;
        this.salario=salario;
        this.puesto=puesto;
    }
    //Métodos
    public void mostrarInfo(){
        System.out.println("--------------------");
        System.out.println("Nombre: "+nombre);
        System.out.println("Edad: "+edad);
        System.out.println("Salario: "+salario);
        System.out.println("Puesto: "+puesto);
    }
    public void trabajar(){
        System.out.println("----------------------------");
        System.out.println("El empleado "+nombre+" esta trabajando");
    }
    public void aumentarSalario(){
        salario=(salario+250.00);
    }

    //Setter
    public void setNombre(String nombre){
        this.nombre=nombre;
    }   
    public void setEdad(int edad){
        this.edad=edad;
    }   
    public void setSalario(double salario){
        this.salario=salario;
    }  
    public void setPuesto(String puesto){
        this.puesto=puesto;
    }  

    //Getters
    public String getNombre(){
        return this.nombre;
    }
    public int getEdad(){
        return this.edad;
    }
    public double getSalario(){
        return this.salario;
    }
    public String getPuesto(){
        return this.puesto;
    }
}