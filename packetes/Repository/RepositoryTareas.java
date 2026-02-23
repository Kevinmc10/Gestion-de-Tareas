package packetes.Repository;
import java.util.ArrayList;

import packetes.Modelos.Tareas;
public class RepositoryTareas {

    private ArrayList<Tareas> lista = new ArrayList<>();
    private int autoId = 1; // Variable para generar IDs únicos

    public int generarId() {
    return autoId++; // Incrementa y retorna el ID actual
}
    public void guardarTarea(Tareas tarea) {
        lista.add(tarea);
    }

    public void eliminarTarea(int id){
        lista.removeIf(tarea -> tarea.getId() == id);
    }

    public ArrayList<Tareas> getLista() {
        return lista;
    }

    public Tareas buscarTarea(int id) {
        for (Tareas tarea : lista) {
            if (tarea.getId() == id) {
                return tarea;
            }
        }
        return null; // Retorna null si no se encuentra la tarea
    }


}
