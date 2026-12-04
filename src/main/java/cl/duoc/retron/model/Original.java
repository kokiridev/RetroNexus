package cl.duoc.retron.model;

import java.time.LocalDate;

public class Original extends Consola{
    protected String estadoConservacion;
    protected LocalDate anioLanzamiento;

    public Original() {
    }

    public Original(String codigo, String modelo, String region, int costo, Tienda tienda, String estadoConservacion, LocalDate anioLanzamiento) {
        super(codigo, modelo, region, costo, tienda);
        this.estadoConservacion = estadoConservacion;
        this.anioLanzamiento = anioLanzamiento;
    }

    public String getEstadoConservacion() {
        return estadoConservacion;
    }

    public void setEstadoConservacion(String estadoConservacion) {
        this.estadoConservacion = estadoConservacion;
    }

    public LocalDate getAnioLanzamiento() {
        return anioLanzamiento;
    }

    public void setAnioLanzamiento(LocalDate anioLanzamiento) {
        this.anioLanzamiento = anioLanzamiento;
    }

    @Override
    public String toString() {
        return super.toString() + "Original{" +
                "estadoConservacion='" + estadoConservacion + '\'' +
                ", anioLanzamiento=" + anioLanzamiento +
                '}';
    }
}
