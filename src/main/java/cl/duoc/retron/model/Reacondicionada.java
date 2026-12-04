package cl.duoc.retron.model;

public class Reacondicionada extends Consola implements Garantizable {
    protected int mesesGarantia;
    protected int piezasReemplazadas;

    public Reacondicionada() {
    }

    public Reacondicionada(String codigo, String modelo, String region, int costo, Tienda tienda, int mesesGarantia, int piezasReemplazadas) {
        super(codigo, modelo, region, costo, tienda);
        this.mesesGarantia = mesesGarantia;
        this.piezasReemplazadas = piezasReemplazadas;
    }

    public int getMesesGarantia() {
        return mesesGarantia;
    }

    public void setMesesGarantia(int mesesGarantia) {
        this.mesesGarantia = mesesGarantia;
    }

    public int getPiezasReemplazadas() {
        return piezasReemplazadas;
    }

    public void setPiezasReemplazadas(int piezasReemplazadas) {
        this.piezasReemplazadas = piezasReemplazadas;
    }

    @Override
    public String toString() {
        return super.toString() + "Reacondicionada{" +
                "mesesGarantia=" + mesesGarantia +
                ", piezasReemplazadas=" + piezasReemplazadas +
                '}';
    }

    @Override
    public int mesesGarantia() {
        return 0;
    }
}
