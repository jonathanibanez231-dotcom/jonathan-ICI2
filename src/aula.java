public class aula extends local {
    // Atributos
    private int cantidadVentanas;
    private int cantidadMaximaMediosBasicos;
    private boolean pizarraTizas;

    // Constructor
    public aula(String ID, float area, boolean climatizacion, 
                int cantidadVentanas, int cantidadMaximaMediosBasicos, boolean pizarraTizas) {
        super(ID, area, climatizacion);
        this.cantidadVentanas = cantidadVentanas;
        this.cantidadMaximaMediosBasicos = cantidadMaximaMediosBasicos;
        this.pizarraTizas = pizarraTizas;
    }

    // Implementación del método abstracto
    @Override
    public int calcularCapacidad() {
        // Un estudiante por cada 2 m² de extensión
        return (int) (getArea() / 2);
    }

    // Getters y Setters
    public int getCantidadVentanas() {
        return cantidadVentanas;
    }

    public void setCantidadVentanas(int cantidadVentanas) {
        this.cantidadVentanas = cantidadVentanas;
    }

    public int getCantidadMaximaMediosBasicos() {
        return cantidadMaximaMediosBasicos;
    }

    public void setCantidadMaximaMediosBasicos(int cantidadMaximaMediosBasicos) {
        this.cantidadMaximaMediosBasicos = cantidadMaximaMediosBasicos;
    }

    public boolean getPizarraTizas() {
        return pizarraTizas;
    }

    public void setPizarraTizas(boolean pizarraTizas) {
        this.pizarraTizas = pizarraTizas;
    }

    @Override
    public String toString() {
        return "aula{ID='" + getID() + "', area=" + getArea() + "m², climatizacion=" + getClimatizacion() +
               ", ventanas=" + cantidadVentanas + ", maxMediosBasicos=" + cantidadMaximaMediosBasicos +
               ", pizarraTizas=" + pizarraTizas + ", capacidad=" + calcularCapacidad() + "}";
    }
}
