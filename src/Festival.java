import com.sun.source.tree.Tree;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class Festival {
    private String nombre;
    private String ciudad;
    private int anioCelebracion;
    private TreeMap<Integer, Pelicula> peliculasParticipantes;
    private Almacenamiento<Actor> actores;
    private Almacenamiento<Director> directores;

    public Festival() {
        peliculasParticipantes = new TreeMap<>();
        actores = new Almacenamiento<Actor>();
        directores = new Almacenamiento<Director>();
    }

    public Festival(String nombre, String ciudad, int anioCelebracion) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.anioCelebracion = anioCelebracion;
        peliculasParticipantes = new TreeMap<>();
        actores = new Almacenamiento<Actor>();
        directores = new Almacenamiento<Director>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getAnioCelebracion() {
        return anioCelebracion;
    }

    public void setAnioCelebracion(int anioCelebracion) {
        this.anioCelebracion = anioCelebracion;
    }

    public void agregarPelicula(Pelicula pelicula) throws InvalidDateException
    {
        if (pelicula.getMesEstreno() < 1 || pelicula.getMesEstreno() > 12) {
            throw new InvalidDateException("El mes es invalido");
        }
        else if (pelicula.getAnioEstreno() != anioCelebracion && pelicula.getAnioEstreno() != anioCelebracion - 1)
        {
            throw new InvalidDateException(pelicula.getTitulo() + " no puede entrar al festival por el año");
        }
        else
        {
            peliculasParticipantes.put(pelicula.getId(), pelicula);
        }
    }

    public String mostrarPeliculas()
    {
        return peliculasParticipantes.toString();
    }

    public Pelicula buscarPelicula(int id)
    {
        return peliculasParticipantes.get(id);
    }

    public Pelicula buscarPelicula(String nombre)
    {
        /*Iterator it = peliculasParticipantes.entrySet().iterator();

        while(it.hasNext())
        {
            Map.Entry<Integer, Pelicula> me = (Map.Entry) it.next();

            if (me.getValue().getTitulo().equals(nombre)) // compara el nombre con el de la pelicula
            {
                return me.getValue(); // retorna la pelicula
            }
        }

        return null; // retorna null si no la encontró*/

        Pelicula p = null;

        for (Pelicula pe: peliculasParticipantes.values())
        {
            if (pe.getTitulo().equals(nombre))
            {
                p = pe;
            }
        }

        return p;
    }

    public Pelicula eliminarPelicula(int id)
    {
        return peliculasParticipantes.remove(id);
    }

    public Pelicula eliminarPelicula(String nombre)
    {
        /*Iterator it = peliculasParticipantes.entrySet().iterator();

        while(it.hasNext())
        {
            Map.Entry<Integer, Pelicula> me = (Map.Entry) it.next();

            if (me.getValue().getTitulo().equals(nombre)) // compara el nombre con el de la pelicula
            {
                return peliculasParticipantes.remove(me.getKey()); // borra y retorna la pelicula si la borró
            }
        }

        return null; // retorna null si no la encontró*/

        Pelicula p = null;

        int idBorrar = -1;

        for (Pelicula pe: peliculasParticipantes.values())
        {
            if (pe.getTitulo().equals(nombre))
            {
                idBorrar = pe.getId();
                p = pe;
            }
        }

        if (idBorrar != -1)
        {
            peliculasParticipantes.remove(idBorrar);
        }

        return p;
    }

    public void agregarActor(Actor a)
    {
        actores.agregar(a);
    }

    public void eliminarActor (Actor a)
    {
        actores.eliminar(a);
    }

    public String mostrarActores()
    {
        return actores.mostrar();
    }

    public void agregarDirector(Director d)
    {
        directores.agregar(d);
    }

    public void eliminarDirector (Director d)
    {
        directores.eliminar(d);
    }

    public String mostrarDirectores()
    {
        return directores.mostrar();
    }

    @Override
    public String toString() {
        return "Festival{" +
                "nombre='" + nombre + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", anioCelebracion=" + anioCelebracion +
                ", peliculasParticipantes=" + peliculasParticipantes +
                ", actores=" + actores +
                ", directores=" + directores +
                '}';
    }
}
