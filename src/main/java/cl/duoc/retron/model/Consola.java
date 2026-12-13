package cl.duoc.retron.model;

public abstract class Consola {
    protected String codigo, modelo, region, descripcion, estado, tipo;
    protected Tienda tienda;
    protected int costo;

    public Consola() {
    }

    public Consola(String codigo, String modelo, String region, String descripcion, String estado, int costo, Tienda tienda, String tipo) {
        setCodigo(codigo);
        setModelo(modelo);
        setRegion(region);
        setDescripcion(descripcion);
        setEstado(estado);
        setCosto(costo);
        setTienda(tienda);
        setTipo(tipo);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El campo código no puede quedar vacío.");
        }
        if(codigo.length() != 8) {
            throw new IllegalArgumentException("El código no puede ser menor ni mayor a 4 dígitos.");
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion != null && descripcion.length() > 3000) {
            throw new IllegalArgumentException("La descripción no puede superar los 3000 caracteres.");
        }
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException("El campo estado no puede quedar vacío.");
        }
        if(estado.length() > 30) {
            throw new IllegalArgumentException("El estado no puede superar los 30 caracteres.");
        }
        this.estado = estado;
    }

    public int getCosto() {
        return costo;
    }

    public void setCosto(int costo) {
        if (costo < 10000 || costo > 1200000) {
            throw new IllegalArgumentException("El costo no puede ser inferior a $10.000 o superior a $1.200.000");
        }
        this.costo = costo;
    }

    public Tienda getTienda() {
        return tienda;
    }

    public void setTienda(Tienda tienda) {
        if(tienda == null){
            throw new IllegalArgumentException("El campo tienda no puede quedar vacío, ¡debes asociar una tienda!");
        }
        this.tienda = tienda;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        if (tipo == null || tipo.isBlank()){
            throw new IllegalArgumentException("El campo tipo no puede quedar vacío.");
        }
        if(tipo.length() > 20) {
            throw new IllegalArgumentException("El tipo no puede superar los 20 caracteres.");
        }
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Consola{" +
                "codigo='" + codigo + '\'' +
                ", modelo='" + modelo + '\'' +
                ", region='" + region + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", estado='" + estado + '\'' +
                ", tipo='" + tipo + '\'' +
                ", tienda=" + tienda +
                ", costo=" + costo +
                '}';
    }

    public abstract int calcularPrecioVenta();
}
