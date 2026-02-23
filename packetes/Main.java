package packetes;
import packetes.Repository.RepositoryTareas;
import packetes.servicios.ServicioTarea;


public class Main {
    public static void main(String[] args) {
        RepositoryTareas repository =new RepositoryTareas();
        ServicioTarea metodos = new ServicioTarea(repository);
        Menu menu = new Menu(metodos);
        menu.iniciar();
    }
}