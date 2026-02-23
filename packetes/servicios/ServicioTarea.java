package packetes.servicios;

import java.time.LocalDate;
import java.util.ArrayList;

import packetes.Modelos.Tareas;
import packetes.Repository.RepositoryTareas;
public class ServicioTarea {

    private RepositoryTareas repository;

    public ServicioTarea(RepositoryTareas repository) {
        this.repository = repository;
    }

    
    
    public ArrayList<Tareas> getLista() {
        return repository.getLista();
    }

    public int autoId() {
        return repository.generarId();
    }


    public void agregarTarea(Tareas tarea) {
        repository.guardarTarea(tarea);
    }

    public void eliminarTarea(int encontrar) {
        Tareas tarea = repository.buscarTarea(encontrar);
        if (tarea != null) {
            repository.eliminarTarea(encontrar);
            System.out.println("Tarea eliminada: " + tarea.getNombre());
        } else {
            System.out.println("No se encontró la tarea con ID: " + encontrar);
        }}
        
    

    public Tareas buscarTarea(int id ){
        Tareas tarea = repository.buscarTarea(id);
        if (tarea != null) {
            System.out.println("Tarea encontrada: " + tarea.toString());
            return tarea;
        } else {
            System.out.println("No se encontró la tarea con ID: " + id);
            return null;
        }}

    public boolean actualizarTarea(int idTarea, String nuevoNombre, String nuevaDescripcion, LocalDate nuevaFecha, boolean nuevoEstado) {
        Tareas tarea = repository.buscarTarea(idTarea);
        if (tarea == null) {
            System.out.println("No se encontró la tarea con ID: " + idTarea);
            return false;
        } else {
            tarea.setNombre(nuevoNombre);
            tarea.setDescripcion(nuevaDescripcion);
            tarea.setFecha(nuevaFecha);
            tarea.setEstado(nuevoEstado);
        }
        System.out.println("Tarea actualizada correctamente");
        return true;
    }

}

