public abstract class local {
    // Atributos
    protected String ID;
    protected float area;
    protected boolean climatizacion;

    // Constructor
    public local(String ID, float area, boolean climatizacion) {
        this.ID = ID;
        this.area = area;
        this.climatizacion = climatizacion;
    }

    // Métodos abstractos
    public abstract int calcularCapacidad();

    // Getters y Setters necesarios
    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public float getArea() {
        return area;
    }

    public void setArea(float area) {
        this.area = area;
    }

    public boolean getClimatizacion() {
        return climatizacion;
    }

    public void setClimatizacion(boolean climatizacion) {
        this.climatizacion = climatizacion;
    }

    @Override
    public String toString() {
        return "local{ID='" + ID + "', area=" + area + "m², climatizacion=" + climatizacion + "}";
    }
}