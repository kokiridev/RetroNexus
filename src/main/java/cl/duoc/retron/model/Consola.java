package cl.duoc.retron.model;

public abstract class Consola {
    protected String codigo, modelo, region;
    protected int costo;

    public Consola() {
    }

    public Consola(String codigo, String modelo, String region, int costo) {
        this.codigo = codigo;
        this.modelo = modelo;
        this.region = region;
        this.costo = costo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getCosto() {
        return costo;
    }

    public void setCosto(int costo) {
        this.costo = costo;
    }

    @Override
    public String toString() {
        return "Consola{" +
                "codigo='" + codigo + '\'' +
                ", modelo='" + modelo + '\'' +
                ", region='" + region + '\'' +
                ", costo=" + costo +
                '}';
    }
}
