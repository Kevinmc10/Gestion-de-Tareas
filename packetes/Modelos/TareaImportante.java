package packetes.Modelos;
import java.time.LocalDate;

public class TareaImportante extends Tareas {
    public TareaImportante(int id, String nombre, String descripcion, LocalDate fecha, boolean estado) {
        super(id, nombre, descripcion, fecha, estado);
    }

   @Override
public String getTipo() {
    return "IMPORTANTE";
}

public int getsuma() {
    return 10 + 20;
    
}

}