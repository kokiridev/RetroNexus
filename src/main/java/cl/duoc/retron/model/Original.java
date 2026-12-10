package cl.duoc.retron.model;

import java.sql.Date;
import java.time.LocalDate;

public class Original extends Consola{
    protected String estadoConservacion;
    protected LocalDate fechaLanzamiento;

    public Original() {
    }

    public Original(String codigo, String modelo, String region, String descripcion, String estado, int costo, Tienda tienda, String tipo, String estadoConservacion, LocalDate fechaLanzamiento) {
        super(codigo, modelo, region, descripcion, estado, costo, tienda, tipo);
        setEstadoConservacion(estadoConservacion);
        setFechaLanzamiento(fechaLanzamiento);
    }

    public String getEstadoConservacion() {
        return estadoConservacion;
    }

    public void setEstadoConservacion(String estadoConservacion) {
        if (estadoConservacion == null || estadoConservacion.isBlank()) {
            throw new IllegalArgumentException("El campo de conservación no puede quedar vacío.");
        }
        this.estadoConservacion = estadoConservacion;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        if (fechaLanzamiento == null) {
            throw new IllegalArgumentException("El campo de fecha de lanzamiento no puede quedar vacío.");
        }
        this.fechaLanzamiento = fechaLanzamiento;
    }

    @Override
    public String toString() {
        return super.toString() + "Original{" +
                "estadoConservacion='" + estadoConservacion + '\'' +
                ", fechaLanzamiento=" + fechaLanzamiento +
                '}';
    }

    @Override
    public int calcularPrecioVenta() {
        int precio = (int)(getCosto() * 1.60);
        if(getEstadoConservacion().equals("EXCELENTE")) {
            precio += 25000;
        } else if (getEstadoConservacion().equals("REGULAR")) {
            precio -= 15000;
        }

        if (precio < 1) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        return precio;
    }
}
