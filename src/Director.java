import java.util.Objects;

public class Director {
    private String dni;
    private String nomYApellido;
    private int cantPeliculas;

    public Director() {
    }

    public Director(String dni, String nomYApellido, int cantPeliculas) {
        this.dni = dni;
        this.nomYApellido = nomYApellido;
        this.cantPeliculas = cantPeliculas;
    }

    public int sumarPeliculas (int cantSumar)
    {
        cantPeliculas += cantSumar;

        return cantPeliculas;
    }

    public int restarPeliculas (int cantRestar)
    {
        cantPeliculas -= cantRestar;

        return cantPeliculas;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNomYApellido() {
        return nomYApellido;
    }

    public void setNomYApellido(String nomYApellido) {
        this.nomYApellido = nomYApellido;
    }

    public int getCantPeliculas() {
        return cantPeliculas;
    }

    public void setCantPeliculas(int cantPeliculas) {
        this.cantPeliculas = cantPeliculas;
    }

    @Override
    public String toString() {
        return "Director{" +
                "dni='" + dni + '\'' +
                ", nomYApellido='" + nomYApellido + '\'' +
                ", cantPeliculas=" + cantPeliculas +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Director director = (Director) o;
        return Objects.equals(dni, director.dni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dni, nomYApellido, cantPeliculas);
    }
}
