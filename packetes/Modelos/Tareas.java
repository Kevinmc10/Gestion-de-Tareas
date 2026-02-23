package packetes.Modelos;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Tareas {
       private int id ;
       private String nombre;
       private   String descripcion;
        private LocalDate fecha;
       private Boolean estado;

       public Tareas(int id, String nombre, String descripcion, LocalDate fecha , boolean estado){
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.estado = estado;
       }

       public int getId() {
        return id;
       }
       public String getNombre() {
           return nombre;
       }
       public String getDescripcion() {
           return descripcion;
       }
       public Boolean getEstado() {
           return estado;
       }
       public int getFecha(){
        return fecha.getDayOfMonth();
       }

       public void setid(int id) {
        this.id = id;
       }

       public void setNombre(String nombre) {
           this.nombre = nombre;
       }
       public void setDescripcion(String descripcion) {
           this.descripcion = descripcion;
       }
       public void setFecha(LocalDate fecha) {
           this.fecha = fecha;
       }
       public void setEstado(Boolean estado) {
           this.estado = estado;
       }


       public abstract String getTipo();

       public long gettiempoRestante(LocalDate fecha){
         return ChronoUnit.DAYS.between(LocalDate.now(), fecha);
       };

       public abstract int getsuma();
       
       
       @Override
         public String toString() {
              return "Tareas{" + 
                     "id=" + id + 
                     "nombre='" + nombre + '\'' +
                     ", descripcion='" + descripcion + '\'' +
                     ", fecha=" + fecha +
                     ", estado=" + estado +
                     ", tipo=" + getTipo() + 
                     ", tiempoRestante=" + gettiempoRestante(fecha) + " dias para terminar " + "la suma es : " + getsuma() +
                     '}';

 }}