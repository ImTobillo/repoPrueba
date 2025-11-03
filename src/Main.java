import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        System.out.println("holaaaaaa");
        System.out.println("todo bien");

        Festival festival = new Festival("FestiFest", "Mar del Plata", 2025);

        Pelicula p1 = new Pelicula(2, 2025, "amores imaginarios", 2);
        Pelicula p2 = new Pelicula(3, 2024, "dolor invertido", 1);
        Pelicula p3 = new Pelicula(1, 2025, "el rio", 8);

        Actor a1 = new Actor("julito", "Julio Diaz", true);
        Actor a2 = new Actor("marita", "Maria Valdez", true);
        Actor a3 = new Actor("belly", "Belen Fernandez", false);

        Director d1 = new Director("23323233", "Marcos Alvares", 1);
        Director d2 = new Director("26545332", "Daniela Diaz", 5);
        Director d3 = new Director("30223112", "Maria Belen", 2);

        festival.agregarActor(a1);
        festival.agregarActor(a2);
        festival.agregarActor(a3);

        festival.agregarDirector(d1);
        festival.agregarDirector(d2);
        festival.agregarDirector(d3);

        System.out.println("AGREGADO DE PELICULAS");

        try
        {
            festival.agregarPelicula(p1);
            festival.agregarPelicula(p2);
            festival.agregarPelicula(p3);
        }
        catch (InvalidDateException e)
        {
            e.printStackTrace();
        }

        /*System.out.println("ACTORES");
        System.out.println(festival.mostrarActores());
        System.out.println("DIRECTORES");
        System.out.println(festival.mostrarDirectores());*/
        System.out.println("PELICULAS");
        System.out.println(festival.mostrarPeliculas());

        /*System.out.println("PELICULA CON ID 2");
        System.out.println(festival.buscarPelicula(2));
        System.out.println("PELICULA 'EL MAR'");
        System.out.println(festival.buscarPelicula("el mar"));*/

        System.out.println("ELIMINAR PELICULA ID 2");
        System.out.println(festival.eliminarPelicula(2));
        System.out.println("ELIMINAR PELICULA 'EL RIO'");
        System.out.println(festival.eliminarPelicula("el rio"));

        System.out.println("LISTADO PELICULAS");
        System.out.println(festival.mostrarPeliculas());

        festival.eliminarActor(a1);
        festival.eliminarDirector(d1);

        System.out.println("ACTORES:");
        System.out.println(festival.mostrarActores());
        System.out.println("DIRECTORES:");
        System.out.println(festival.mostrarDirectores());

        GestorJSONPeliculas gestor = new GestorJSONPeliculas("pelicula.json");
        gestor.serializar(p3);

        Pelicula pelicula = gestor.deserealizar();

        System.out.println("PELICULA DESDE EL JSON:");
        System.out.println(pelicula);
    }
}
