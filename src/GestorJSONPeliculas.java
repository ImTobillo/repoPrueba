import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

public class GestorJSONPeliculas {
    private String nomArch;

    public GestorJSONPeliculas(String nomArch)
    {
        this.nomArch = nomArch;
    }

    public void serializar(Pelicula p)
    {
        try
        {
            JSONObject jsonObject = p.toJSON();

            OperacionesLectoEscritura.grabar(nomArch, jsonObject);
        }
        catch (JSONException e)
        {
            e.printStackTrace();
        }
    }

    public Pelicula deserealizar()
    {
        Pelicula p = null;

        try
        {
            JSONTokener tokener = OperacionesLectoEscritura.leer(nomArch);

            JSONObject jsonObject = new JSONObject(tokener);

            p = new Pelicula(jsonObject);
        }
        catch (JSONException e)
        {
            e.printStackTrace();
        }

        return p;
    }
}
