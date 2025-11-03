import org.json.JSONObject;

import java.security.PublicKey;

public class Pelicula {
    private int id;
    private String titulo;
    private int anioEstreno;
    private int mesEstreno;

    public Pelicula() {
    }

    public Pelicula(int id, int anioEstreno, String titulo, int mesEstreno) {
        this.id = id;
        this.anioEstreno = anioEstreno;
        this.titulo = titulo;
        this.mesEstreno = mesEstreno;
    }

    public Pelicula (JSONObject jsonObject)
    {
        id = jsonObject.getInt("id");
        titulo = jsonObject.getString("titulo");
        anioEstreno = jsonObject.getInt("anioEstreno");
        mesEstreno = jsonObject.getInt("mesEstreno");
    }

    public JSONObject toJSON ()
    {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("id", id);
        jsonObject.put("titulo", titulo);
        jsonObject.put("anioEstreno", anioEstreno);
        jsonObject.put("mesEstreno", mesEstreno);

        return jsonObject;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnioEstreno() {
        return anioEstreno;
    }

    public void setAnioEstreno(int anioEstreno) {
        this.anioEstreno = anioEstreno;
    }

    public int getMesEstreno() {
        return mesEstreno;
    }

    public void setMesEstreno(int mesEstreno) {
        this.mesEstreno = mesEstreno;
    }

    @Override
    public String toString() {
        return "Pelicula{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", anioEstreno=" + anioEstreno +
                ", mesEstreno=" + mesEstreno +
                '}';
    }
}
