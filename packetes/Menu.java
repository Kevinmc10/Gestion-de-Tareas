package packetes;
import java.util.Scanner;


import packetes.Modelos.Tareas;
import packetes.servicios.ServicioTarea;
import packetes.Modelos.TareaImportante;
import packetes.Modelos.TareaNormal;
import java.time.LocalDate;



public class Menu {
    private ServicioTarea metodos;
    private Scanner scanner;

    public Menu(ServicioTarea metodos) {
        this.metodos = metodos;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int menu;
        
        do {
            System.out.println("bienvenido al gestor de tareas : ");
        System.out.println("1- crear tarea ");
        System.out.println("2- ver tareas ");
        System.out.println("3- actualizar tareas ");
        System.out.println("4- buscar tareas");
        System.out.println("5- eliminar tareas");
        System.out.println("6- salir aplicativo");

        System.out.println("porfavor dime que quieres hacer : ");
        menu = scanner.nextInt();
        scanner.nextLine();

        switch (menu) {
            case 1:
                System.out.println("escribe el nombre: ");
              String nombre = scanner.nextLine();

              System.out.println("escribe la descripcion : ");
              String descripcion = scanner.nextLine();

             System.out.println("escribe la fecha : ");
              String fecha = scanner.nextLine();
              LocalDate fechaParseada = LocalDate.parse(fecha);

             System.out.println("esta terminada ? " );
              Boolean terminado = scanner.nextBoolean();
              scanner.nextLine();

              System.out.println("que tipo de tarea es ? " );
              System.out.println("1- importante ");
                System.out.println("2- normal ");
                int tipo = scanner.nextInt();

                if (tipo == 1) {
                     Tareas t1 = new TareaImportante(metodos.autoId(), nombre, descripcion, fechaParseada, terminado );
                     metodos.agregarTarea(t1);
                    System.out.println("se agrego la siguiente tarea : " + t1);
                } else if (tipo == 2) {
                    Tareas t2 = new TareaNormal(metodos.autoId(), nombre, descripcion, fechaParseada, terminado );
                    metodos.agregarTarea(t2);
                    System.out.println("se agrego la siguiente tarea : " + t2);
                }
                    break;
            case 2:
                for (Tareas tarea : metodos.getLista()) {
                    System.out.println(tarea);
                }
                break;
            case 3:
                    System.out.println("escribe el id de la tarea que quieres actualizar : ");
                int idTarea = scanner.nextInt();
                scanner.nextLine();
                 System.out.println("escribe el nuevo nombre: ");
              String nuevoNombre = scanner.nextLine();

              System.out.println("escribe la nueva  descripcion : ");
              String nuevaDescripcion = scanner.nextLine();

             System.out.println("escribe la nueva fecha : ");
              String nuevaFecha = scanner.nextLine();
              LocalDate fechaNueva = LocalDate.parse(nuevaFecha);
             System.out.println("esta terminada  " );
              Boolean nuevoTerminado = scanner.nextBoolean();

               metodos.actualizarTarea(idTarea,nuevoNombre, nuevaDescripcion, fechaNueva, nuevoTerminado);
               System.out.println("se actualizo la siguiente tarea : " + idTarea);
                break;
            case 4:
                    System.out.println("escribe el id de la tarea que quieres buscar : ");
                    int buscartarea = scanner.nextInt();
                    scanner.nextLine();
                    metodos.buscarTarea(buscartarea);
                    break;
            case 5:
                System.out.println("escribe el id de la tarea que quieres eliminar : ");
                     int encontrar = scanner.nextInt();
                     scanner.nextLine();
                    metodos.eliminarTarea(encontrar);
                    break;
                
            
            default:
                System.out.println("hasta luego espero lo hayas disfrutado ");
                break;
        } 
    }while (menu != 6); 
}}
