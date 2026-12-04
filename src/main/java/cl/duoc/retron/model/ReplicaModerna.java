package cl.duoc.retron.model;

public class ReplicaModerna extends Consola implements Garantizable {
    protected int cantidadJuegos;
    protected String salidaVideo;

    public ReplicaModerna() {
    }

    public ReplicaModerna(String codigo, String modelo, String region, int costo, Tienda tienda, int cantidadJuegos, String salidaVideo) {
        super(codigo, modelo, region, costo, tienda);
        this.cantidadJuegos = cantidadJuegos;
        this.salidaVideo = salidaVideo;
    }

    public int getCantidadJuegos() {
        return cantidadJuegos;
    }

    public void setCantidadJuegos(int cantidadJuegos) {
        this.cantidadJuegos = cantidadJuegos;
    }

    public String getSalidaVideo() {
        return salidaVideo;
    }

    public void setSalidaVideo(String salidaVideo) {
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
        return 0;
    }
}
