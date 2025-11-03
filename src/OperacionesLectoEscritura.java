import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.*;

public class OperacionesLectoEscritura {
    public OperacionesLectoEscritura()
    {
    }

    public static JSONTokener leer(String nombreArchivo)
    {
        JSONTokener jsonTokener = null;

        try
        {
            jsonTokener = new JSONTokener(new FileReader(nombreArchivo));
        }
        catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        catch (JSONException e)
        {
            e.printStackTrace();
        }

        return jsonTokener;
    }

    public static void grabar (String nombreArchivo, JSONObject jsonObject)
    {
        try
        {
            FileWriter fileWriter = new FileWriter(nombreArchivo);
            fileWriter.write(jsonObject.toString(4));
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
