import java.util.ArrayList;
import java.util.List;

public class salon extends local {
    // Atributos
    private int cantidadTelevisores;
    private int piso;
    private List<mesa> mesas;

    // Constructor
    public salon(int numeroSalon, float area, boolean climatizacion, int cantidadTelevisores, int piso) {
        super("S-" + numeroSalon, area, climatizacion);
        this.cantidadTelevisores = cantidadTelevisores;
        this.piso = piso;
        this.mesas = new ArrayList<>();
    }

    // Implementación del método abstracto
    @Override
    public int calcularCapacidad() {
        // Un estudiante por cada 1.5 m², más 10 si tiene climatización
        int capacidad = (int) (getArea() / 1.5);
        if (getClimatizacion()) {
            capacidad += 10;
        }
        return capacidad;
    }

    // Métodos para gestionar mesas (composición)
    public void agregarMesa(mesa mesa) {
        mesas.add(mesa);
    }

    public void eliminarMesa(mesa mesa) {
        mesas.remove(mesa);
    }

    public List<mesa> getMesas() {
        return new ArrayList<>(mesas); // Retorna copia para encapsulamiento
    }

    // Getters y Setters
    public int getCantidadTelevisores() {
        return cantidadTelevisores;
    }

    public void setCantidadTelevisores(int cantidadTelevisores) {
        this.cantidadTelevisores = cantidadTelevisores;
    }

    public int getPiso() {
        return piso;
    }

    public void setPiso(int piso) {
        this.piso = piso;
    }

    @Override
    public String toString() {
        return "salon{ID='" + getID() + "', area=" + getArea() + "m², climatizacion=" + getClimatizacion() +
               ", televisores=" + cantidadTelevisores + ", piso=" + piso +
               ", mesas=" + mesas.size() + ", capacidad=" + calcularCapacidad() + "}";
    }
}