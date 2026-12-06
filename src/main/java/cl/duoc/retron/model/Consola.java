package cl.duoc.retron.model;

public abstract class Consola {
    protected String codigo, modelo, region;
    protected Tienda tienda;
    protected int costo;

    public Consola() {
    }

    public Consola(String codigo, String modelo, String region, int costo, Tienda tienda) {
        setCodigo(codigo);
        setModelo(modelo);
        setRegion(region);
        setCosto(costo);
        setTienda(tienda);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El campo código no puede quedar vacío.");
        }
        if(codigo.length() > 8) {
            throw new IllegalArgumentException("El código no puede ser mayor a 8 dígitos.");
        }
        this.codigo = codigo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("El campo modelo no puede quedar vacío.");
        }
        if(modelo.length() > 80) {
            throw new IllegalArgumentException("El modelo no puede superar los 80 caracteres.");
        }
        this.modelo = modelo;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        //6
        if (region == null || region.isBlank()) {
            throw new IllegalArgumentException("El campo region no puede quedar vacío.");
        }
        if (region.length() > 6) {
            throw new IllegalArgumentException("La región no puede superar los 6 caracteres.");
        }
        this.region = region;
    }

    public int getCosto() {
        return costo;
    }

    public void setCosto(int costo) {
        if (costo < 1) {
            throw new IllegalArgumentException("El costo no puede ser menor a 1.");
        }
        this.costo = costo;
    }

    public Tienda getTienda() {
        return tienda;
    }

    public void setTienda(Tienda tienda) {
        if(tienda == null){
            throw new IllegalArgumentException("El campo tienda no puede quedar vacío, ¡debes agregar una tienda!");
        }
        this.tienda = tienda;
    }

    @Override
    public String toString() {
        return "Consola{" +
                "codigo='" + codigo + '\'' +
                ", modelo='" + modelo + '\'' +
                ", region='" + region + '\'' +
                ", tienda=" + tienda +
                ", costo=" + costo +
                '}';
    }

    public abstract int calcularPrecioVenta();
}
