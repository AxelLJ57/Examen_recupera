public class Main {
    public static void main (String[] args){
        PedirDatos pd= new PedirDatos();
        int menu;
        
        do{

            System.err.println("------------------------------------------------------------------------------");
            menu=pd.pedirEntero("Ingrese una opcion: 1-crear desarrollador, 2-crear diseñador, 3-mostrar total de empleados, 4-salir", 1, 4);

            switch (menu){
                
                case 1:
                    System.out.println("-----------------------");
                    System.out.println("Crear desarrollador");
                    String nombreDesarrollador = pd.pedirCadna("Ingrese el nombre del desarrollador");
                    int edadDesarrollador = pd.pedirEntero("Ingrese la edad");
                    double salarioDesarrollador = pd.pedirDecimal("Ingrese el salario");
                    String puestoDesarrollador = pd.pedirCadna("Ingrese el puesto");
                    String lenguajDesarrollador = pd.pedirCadna("Ingrese el lenguaje que utiliza");
                    int horasDesarrollador = pd.pedirEntero("Ingrese las horas de trabajo");
                    Desarrollador desarrollador1 = new Desarrollador(nombreDesarrollador, edadDesarrollador, salarioDesarrollador, puestoDesarrollador, lenguajDesarrollador, horasDesarrollador);
                    desarrollador1.mostrarInfo();
                    desarrollador1.programar();
                    desarrollador1.mostrarHoras();
                    desarrollador1.trabajarMas();
                    Empleado.totalEmpleados++;
                    break;
                
                case 2:
                    System.out.println("---------------------------");
                    System.out.println("Crear diseñador");
                    String nombreDisenaidor = pd.pedirCadna("Ingrese el nombre del diseñador");
                    int edadDisenaidor = pd.pedirEntero("Ingrese la edad"); 
                    double salarioDisenaidor = pd.pedirDecimal("Ingrese el salario");
                    String puestoDisenaidor = pd.pedirCadna("Ingrese el puesto");
                    String herramientaDisenaidor = pd.pedirCadna("Ingrese la herramienta que usa");
                    int creattividadDisenaidor = pd.pedirEntero("Ingrese el nivel de creatividad (1-2-3-4-5)");
                    Diseniador diseniador1 = new Diseniador(nombreDisenaidor, edadDisenaidor, salarioDisenaidor, puestoDisenaidor, herramientaDisenaidor, creattividadDisenaidor);
                    diseniador1.mostrarInfo();
                    diseniador1.diseniar();
                    diseniador1.mostrarCreatividad();
                    diseniador1.mejorarCreatividad();
                    Empleado.totalEmpleados++;
                break;

                case 3:
                     System.out.println("---------------------------");
                    System.out.println("Total de empleados: "+Empleado.totalEmpleados);
                    break;

                default:
                break;

            }

        }while(menu!=4);
        System.out.println("Saliendo......");

    }
}
