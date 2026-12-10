package cl.duoc.retron.model;

public class ReplicaModerna extends Consola implements Garantizable {
    protected int cantidadJuegos;
    protected String salidaVideo;

    public ReplicaModerna() {
    }

    public ReplicaModerna(String codigo, String modelo, String region, String descripcion, String estado, int costo, Tienda tienda, String tipo, int cantidadJuegos, String salidaVideo) {
        super(codigo, modelo, region, descripcion, estado, costo, tienda, tipo);
        setCantidadJuegos(cantidadJuegos);
        setSalidaVideo(salidaVideo);
    }

    public int getCantidadJuegos() {
        return cantidadJuegos;
    }

    public void setCantidadJuegos(int cantidadJuegos) {
        if (cantidadJuegos < 1) {
            throw new IllegalArgumentException("La cantidad de juegos debe ser mayor o igual a 1.");
        }
        this.cantidadJuegos = cantidadJuegos;
    }

    public String getSalidaVideo() {
        return salidaVideo;
    }

    public void setSalidaVideo(String salidaVideo) {
        if (salidaVideo == null || salidaVideo.isBlank()) {
            throw new IllegalArgumentException("El campo salida de video no puede estar vacío.");
        }
        this.salidaVideo = salidaVideo;
    }

    @Override
    public String toString() {
        return super.toString() + "ReplicaModerna{" +
                "cantidadJuegos=" + cantidadJuegos +
                ", salidaVideo='" + salidaVideo + '\'' +
                '}';
    }

    @Override
    public int mesesGarantia() {
        return 6;
    }

    @Override
    public int calcularPrecioVenta() {
        int precio = (int)(getCosto()*1.25);
        if (getSalidaVideo().equals("HDMI")) {
            precio += 8000;
        }
        return precio;
    }
}
