import java.util.Objects;

public class Actor {
    private String nomArtistico;
    private String nomYApellido;
    private boolean alojamientoPago;

    public Actor() {
    }

    public Actor(String nomArtistico, String nomYApellido, boolean alojamientoPago) {
        this.nomArtistico = nomArtistico;
        this.nomYApellido = nomYApellido;
        this.alojamientoPago = alojamientoPago;
    }

    public String getNomArtistico() {
        return nomArtistico;
    }

    public void setNomArtistico(String nomArtistico) {
        this.nomArtistico = nomArtistico;
    }

    public String getNomYApellido() {
        return nomYApellido;
    }

    public void setNomYApellido(String nomYApellido) {
        this.nomYApellido = nomYApellido;
    }

    public boolean isAlojamientoPago() {
        return alojamientoPago;
    }

    public void setAlojamientoPago(boolean alojamientoPago) {
        this.alojamientoPago = alojamientoPago;
    }

    @Override
    public String toString() {
        return "Actor{" +
                "nomArtistico='" + nomArtistico + '\'' +
                ", nomYApellido='" + nomYApellido + '\'' +
                ", alojamientoPago=" + alojamientoPago +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Actor actor = (Actor) o;
        return alojamientoPago == actor.alojamientoPago && Objects.equals(nomArtistico, actor.nomArtistico) && Objects.equals(nomYApellido, actor.nomYApellido);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomArtistico, nomYApellido, alojamientoPago);
    }
}
