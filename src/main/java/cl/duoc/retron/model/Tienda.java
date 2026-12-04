package cl.duoc.retron.model;

public class Tienda {
    protected String rut, nombre, telefono;
    protected int capacidadTotal;

    public Tienda() {
    }

    public Tienda(String rut, String nombre, String telefono, int capacidadTotal) {
        setRut(rut);
        setNombre(nombre);
        setTelefono(telefono);
        setCapacidadTotal(capacidadTotal);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.isBlank()) {
            throw new IllegalArgumentException("El campo rut no puede quedar vacío.");
        }
        if (rut.length() != 10) {
            throw new IllegalArgumentException("El rut debe tener el formato XXXXXXXX-X, 10 caracteres.");
        }
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El campo nombre no puede quedar vacío.");
        }
        if(nombre.length() > 100){
            throw new IllegalArgumentException("El nombre de tienda no debe superar los 100 caracteres.");
        }
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if(telefono == null || telefono.isBlank()){
            throw new IllegalArgumentException("El campo teléfono no puede quedar vacío.");
        }
        if (telefono.length() != 9) {
            throw new IllegalArgumentException("EL número de teléfono no debe exceder los 9 caracteres.");
        }
        this.telefono = telefono;
    }

    public int getCapacidadTotal() {
        return capacidadTotal;
    }

    public void setCapacidadTotal(int capacidadTotal) {
        if (capacidadTotal < 1) {
            throw new IllegalArgumentException("La capacidad no puede ser menor a 1.");
        }
        this.capacidadTotal = capacidadTotal;
    }

    @Override
    public String toString() {
        return "Tienda{" +
                "rut='" + rut + '\'' +
                ", nombre='" + nombre + '\'' +
                ", telefono='" + telefono + '\'' +
                ", capacidadTotal=" + capacidadTotal +
                '}';
    }
}
