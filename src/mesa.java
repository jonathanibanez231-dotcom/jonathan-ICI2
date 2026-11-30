public class mesa {
    // Atributos
    private String material;
    private String color;
    private int cantidadPatas;
    private String ID;
    private float extension; // en cm
    private salon salon; // Referencia al salón al que pertenece (composición)

    // Constructor
    public mesa(String material, String color, int cantidadPatas, String ID, float extension, salon salon) {
        this.material = material;
        this.color = color;
        this.cantidadPatas = cantidadPatas;
        this.ID = ID;
        this.extension = extension;
        this.salon = salon;
        
        // Agregar la mesa al salón automáticamente
        if (salon != null) {
            salon.agregarMesa(this);
        }
    }

    // Getters
    public String getMaterial() {
        return material;
    }

    public String getColor() {
        return color;
    }

    public int getCantidadPatas() {
        return cantidadPatas;
    }

    public String getID() {
        return ID;
    }

    public float getExtension() {
        return extension;
    }

    public salon getSalon() {
        return salon;
    }

    // No hay setter para salon - una mesa no puede trasladarse a otro salón
    // Si se elimina el salón, sus mesas también se eliminan (composición)

    @Override
    public String toString() {
        return "mesa{ID='" + ID + "', material='" + material + "', color='" + color + 
               "', patas=" + cantidadPatas + ", extension=" + extension + "cm, salon=" + 
               (salon != null ? salon.getID() : "ninguno") + "}";
    }
}
