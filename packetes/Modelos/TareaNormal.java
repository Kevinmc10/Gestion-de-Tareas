package packetes.Modelos;
import java.time.LocalDate;

public class TareaNormal extends Tareas {
    public TareaNormal(int id, String nombre, String descripcion, LocalDate fecha, boolean estado) {
        super(id, nombre, descripcion, fecha, estado);
    }

   @Override
public String getTipo() {
    return "NORMAL";
}

public int getsuma() {
    return 5 + 30;

}
    
}