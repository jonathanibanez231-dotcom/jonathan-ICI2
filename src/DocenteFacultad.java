import java.util.ArrayList;
import java.util.List;

public class DocenteFacultad {
    // Atributos
    private List<local> locales;

    // Constructor
    public DocenteFacultad() {
        this.locales = new ArrayList<>();
    }

    // Requisito 1: mostrar descripción de los locales con su capacidad
    public void mostrarDescripcionLocales() {
        System.out.println("--- Locales de la facultad");
        if (locales.isEmpty()) {
            System.out.println("No hay locales registrados.");
            return;
        }
        for (local local : locales) {
            System.out.println(local.toString());
        }
    }

    // Requisito 2: calcular capacidad total de la facultad
    public int calcularCapacidadTotal() {
        int total = 0;
        for (local local : locales) {
            total += local.calcularCapacidad(); // Polimorfismo: no se pregunta el tipo concreto
        }
        return total;
    }

    // Requisito 3: adicionar un local
    public void adicionarLocal(local local) {
        if (local != null) {
            locales.add(local);
            System.out.println("Local agregado: " + local.getID());
        }
    }

    // Requisito 4: cambiar a 25 la cantidad máxima de medios básicos de las aulas
    public void cambiarMaximosMediosBasicosAulas() {
        int contador = 0;
        for (local local : locales) {
            if (local instanceof aula) { // Identificar si es un aula
                aula aula = (aula) local; // Casting necesario
                aula.setCantidadMaximaMediosBasicos(25);
                contador++;
            }
        }
        System.out.println("Se actualizaron " + contador + " aulas. Nueva cantidad máxima de medios básicos: 25");
    }

    // Métodos auxiliares
    public List<local> getLocales() {
        return new ArrayList<>(locales);
    }

    public int getCantidadLocales() {
        return locales.size();
    }

    public static void main(String[] args) {
        DocenteFacultad facultad = new DocenteFacultad();

        aula aula1 = new aula("A-101", 60.0f, true, 4, 20, true);
        aula aula2 = new aula("A-102", 45.0f, false, 3, 15, false);
        aula aula3 = new aula("A-201", 80.0f, true, 5, 30, true);

        
        salon salon1 = new salon(401, 120.0f, true, 3, 1);
        salon salon2 = new salon(402, 90.0f, false, 2, 2);

        
        mesa mesa1 = new mesa("Madera", "Marrón", 4, "M-001", 120.0f, salon1);
        mesa mesa2 = new mesa("Metal", "Negro", 4, "M-002", 100.0f, salon1);
        mesa mesa3 = new mesa("Plástico", "Blanco", 4, "M-003", 80.0f, salon2);

        
        facultad.adicionarLocal(aula1);
        facultad.adicionarLocal(aula2);
        facultad.adicionarLocal(aula3);
        facultad.adicionarLocal(salon1);
        facultad.adicionarLocal(salon2);

        System.out.println("\n");

        // Requisito 1: descripción de los locales con su capacidad
        facultad.mostrarDescripcionLocales();

        System.out.println("\n");

        // Requisito 2: calcular capacidad total
        int capacidadTotal = facultad.calcularCapacidadTotal();
        System.out.println("--- Capacidad total de la facultad");
        System.out.println("Capacidad total: " + capacidadTotal + " personas");

        System.out.println("\n");

        // Requisito 4: cambiar a 25 los medios básicos máximos de las aulas
        facultad.cambiarMaximosMediosBasicosAulas();
    }
}