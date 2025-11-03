import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class Almacenamiento <T>{
    private LinkedHashSet<T> lista;

    public Almacenamiento() {
        lista = new LinkedHashSet<>();
    }

    public void agregar(T t)
    {
        lista.add(t);
    }

    public void eliminar (T t)
    {
        lista.remove(t);
    }

    public String mostrar()
    {
        return lista.toString();
    }
}
