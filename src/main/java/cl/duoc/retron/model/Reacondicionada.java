package cl.duoc.retron.model;

public class Reacondicionada extends Consola implements Garantizable {
    protected int mesesGarantia;
    protected int piezasReemplazadas;

    public Reacondicionada() {
    }

    public Reacondicionada(String codigo, String modelo, String region, String descripcion, String estado, int costo, Tienda tienda, String tipo, int mesesGarantia, int piezasReemplazadas) {
        super(codigo, modelo, region, descripcion, estado, costo, tienda, tipo);
        setMesesGarantia(mesesGarantia);
        setPiezasReemplazadas(piezasReemplazadas);
    }

    public int getMesesGarantia() {
        return mesesGarantia;
    }

    public void setMesesGarantia(int mesesGarantia) {
        if (mesesGarantia < 2 || mesesGarantia > 12) {
            throw new IllegalArgumentException("Los meses de garantía deben estar entre 2 a 12 meses.");
        }
        this.mesesGarantia = mesesGarantia;
    }

    public int getPiezasReemplazadas() {
        return piezasReemplazadas;
    }

    public void setPiezasReemplazadas(int piezasReemplazadas) {
        if (piezasReemplazadas < 1 || piezasReemplazadas > 10) {
            throw new IllegalArgumentException("Las piezas reemplazadas debe ser entre 1 a 10.");
        }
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
        return getMesesGarantia();
    }

    @Override
    public int calcularPrecioVenta() {
        return (int) (getCosto() * 1.35) + (getMesesGarantia()*4000);
    }
}
