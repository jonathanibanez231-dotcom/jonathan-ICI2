# Explicación del Ejercicio - Sistema de Gestión de Locales

## a) Diagrama de Clases UML

```
┌─────────────────────────────────────┐
│           DocenteFacultad           │
├─────────────────────────────────────┤
│ - locales: List<local>              │
├─────────────────────────────────────┤
│ + DocenteFacultad()                 │
│ + mostrarDescripcionLocales(): void │
│ + calcularCapacidadTotal(): int     │
│ + adicionarLocal(local): void       │
│ + cambiarMaximosMediosBasicosAulas(): void
│ + getLocales(): List<local>         │
│ + getCantidadLocales(): int         │
└─────────────────────────────────────┘
                    │
                    │ 1..*
                    ▼
┌─────────────────────────────────────┐
│             <<abstract>>            │
│               local                 │
├─────────────────────────────────────┤
│ # ID: String                        │
│ # area: float                       │
│ # climatizacion: boolean            │
├─────────────────────────────────────┤
│ + local(ID, area, climatizacion)    │
│ + calcularCapacidad(): int <<abstract>>│
│ + getID(): String                   │
│ + setID(String): void               │
│ + getArea(): float                  │
│ + setArea(float): void              │
│ + getClimatizacion(): boolean       │
│ + setClimatizacion(boolean): void   │
└─────────────────────────────────────┘
                    ▲
          ┌─────────┴─────────┐
          │                   │
          ▼                   ▼
┌─────────────────────┐ ┌─────────────────────┐
│       aula          │ │       salon         │
├─────────────────────┤ ├─────────────────────┤
│ - cantidadVentanas  │ │ - cantidadTelevisores│
│ - cantidadMaxima    │ │ - piso: int         │
│   MediosBasicos     │ │ - mesas: List<mesa> │
│ - pizarraTizas      │ ├─────────────────────┤
├─────────────────────┤ │ + salon(numero,     │
│ + aula(ID, area,    │ │   area, clima, TV,  │
│   clima, ventanas,  │ │   piso)             │
│   maxMedios, pizarra)│ ├─────────────────────┤
├─────────────────────┤ │ + calcularCapacidad()│
│ + calcularCapacidad()│ │ + agregarMesa(mesa) │
│ + getters/setters   │ │ + getMesas(): List  │
└─────────────────────┘ │ + getters/setters   │
                        └─────────────────────┘
                                  │
                                  │ 1..* (Composición)
                                  ▼
                        ┌─────────────────────┐
                        │       mesa          │
                        ├─────────────────────┤
                        │ - material: String  │
                        │ - color: String     │
                        │ - cantidadPatas: int│
                        │ - ID: String        │
                        │ - extension: float  │
                        │ - salon: salon      │
                        ├─────────────────────┤
                        │ + mesa(material,    │
                        │   color, patas, ID, │
                        │   extension, salon) │
                        │ + getters           │
                        │   (sin setSalon)    │
                        └─────────────────────┘
```

### Detalles del Diagrama

**Clase Abstracta:** `local` - Define la estructura común y el método abstracto `calcularCapacidad()`.

**Métodos Abstractos:** `calcularCapacidad()` en `local` - Cada subclase implementa su propio cálculo.

**Relaciones:**
- **Herencia:** `aula` y `salon` heredan de `local`
- **Composición:** `salon` ──◆── `mesa` (multiplicidad 1..* en mesa, 1 en salon)
- **Asociación:** `DocenteFacultad` ──► `local` (multiplicidad 0..*)

**Multiplicidades:**
- Un `DocenteFacultad` tiene 0..* `local`
- Un `salon` tiene 0..* `mesa`
- Una `mesa` pertenece a exactamente 1 `salon`

---

## b) Implementación de local, aula y salon

### Clase local (Abstracta)
```java
public abstract class local {
    protected String ID;
    protected float area;
    protected boolean climatizacion;
    
    public local(String ID, float area, boolean climatizacion) { ... }
    
    public abstract int calcularCapacidad(); // Método abstracto
    
    // Getters y setters necesarios
}
```

### Clase aula
```java
public class aula extends local {
    private int cantidadVentanas;
    private int cantidadMaximaMediosBasicos;
    private boolean pizarraTizas;
    
    public aula(String ID, float area, boolean climatizacion,
                int cantidadVentanas, int cantidadMaximaMediosBasicos, boolean pizarraTizas) {
        super(ID, area, climatizacion); // Llamada a super
        this.cantidadVentanas = cantidadVentanas;
        this.cantidadMaximaMediosBasicos = cantidadMaximaMediosBasicos;
        this.pizarraTizas = pizarraTizas;
    }
    
    @Override
    public int calcularCapacidad() {
        return (int) (getArea() / 2); // 1 estudiante por 2 m²
    }
}
```

### Clase salon
```java
public class salon extends local {
    private int cantidadTelevisores;
    private int piso;
    private List<mesa> mesas;
    
    public salon(int numeroSalon, float area, boolean climatizacion,
                 int cantidadTelevisores, int piso) {
        super("S-" + numeroSalon, area, climatizacion); // ID con formato S-XXX
        this.cantidadTelevisores = cantidadTelevisores;
        this.piso = piso;
        this.mesas = new ArrayList<>();
    }
    
    @Override
    public int calcularCapacidad() {
        int capacidad = (int) (getArea() / 1.5); // 1 estudiante por 1.5 m²
        if (getClimatizacion()) capacidad += 10;  // +10 si tiene climatización
        return capacidad;
    }
}
```

---

## c) Clase Controladora DocenteFacultad

```java
public class DocenteFacultad {
    private List<local> locales; // Única colección polimórfica
    
    public DocenteFacultad() {
        this.locales = new ArrayList<>();
    }
    
    // Métodos para los requisitos informacionales...
}
```

---

## d) Requisito 2: Calcular Capacidad Total

```java
public int calcularCapacidadTotal() {
    int total = 0;
    for (local local : locales) {
        total += local.calcularCapacidad(); // POLIMORFISMO
    }
    return total;
}
```

**Clave:** Se recorre una **única colección de tipo `local`** y se invoca `calcularCapacidad()` **sin preguntar por el tipo concreto** (no se usa `instanceof` ni casting). El polimorfismo resuelve dinámicamente qué implementación llamar.

---

## e) Requisito 4: Cambiar Medios Básicos de Aulas

```java
public void cambiarMaximosMediosBasicosAulas() {
    int contador = 0;
    for (local local : locales) {
        if (local instanceof aula) {        // 1. Identificar con instanceof
            aula aula = (aula) local;       // 2. Casting necesario
            aula.setCantidadMaximaMediosBasicos(25);
            contador++;
        }
    }
    System.out.println("Se actualizaron " + contador + " aulas.");
}
```

**Por qué se necesita instanceof y casting:**
- La colección es de tipo `local` (clase padre)
- El método `setCantidadMaximaMediosBasicos()` solo existe en `aula`
- `instanceof` verifica el tipo en tiempo de ejecución
- El casting `(aula)` permite acceder a métodos específicos de `aula`

---

## Preguntas de Comprensión

### 1. ¿Qué tipo de relación hay entre Salón y Mesa? Justifique por qué no se puede trasladar una mesa a otro salón.

**Respuesta:** Es una relación de **COMPOSICIÓN** (composición fuerte).

**Justificación:**
- **Ciclo de vida compartido:** La mesa no existe independientemente del salón. Si se elimina el salón, sus mesas también se eliminan (cascada).
- **Propiedad exclusiva:** Una mesa pertenece a **un solo salón** durante toda su existencia.
- **En el código:** La clase `mesa` tiene una referencia a `salon` pero **no tiene setter para cambiarla**. El constructor asigna el salón una sola vez y lo agrega automáticamente a la lista del salón.
- **Multiplicidad:** 1 salon ──◆── 0..* mesa (el rombo relleno en UML indica composición)

### 2. ¿Qué ventaja tiene declarar la colección como local y no como dos colecciones separadas (aula y salon)?

**Respuesta:** **Polimorfismo y principio Open/Closed.**

**Ventajas:**
1. **Código unificado:** Un solo bucle recorre todos los locales (`for (local l : locales)`)
2. **Extensibilidad:** Si se agrega `laboratorio`, `biblioteca`, etc., **no hay que modificar** `DocenteFacultad` ni crear nuevas colecciones
3. **Mantenibilidad:** Menos código duplicado, una sola lógica de gestión
4. **Requisito d) se cumple naturalmente:** `calcularCapacidadTotal()` usa polimorfismo sin `instanceof`
5. **Cohesión:** La facultad gestiona "locales" genéricamente, no conoce detalles de cada tipo

### 3. ¿Qué ocurriría si se añadiera una nueva subclase laboratorio? ¿Habría que modificar el método del inciso d)? Argumente.

**Respuesta:** **NO habría que modificar el método del inciso d) (`calcularCapacidadTotal`).**

**Argumentación:**
- `calcularCapacidadTotal()` recorre `List<local>` e invoca `local.calcularCapacidad()`
- `laboratorio` heredaría de `local` e implementaría su propio `calcularCapacidad()`
- **Polimorfismo:** La llamada `local.calcularCapacidad()` se resuelve dinámicamente al tipo real (`laboratorio`)
- **Principio Open/Closed:** El código está **abierto a extensión** (nuevas subclases) pero **cerrado a modificación** (no toca código existente)

**En cambio, el inciso e) SÍ requeriría modificación** si `laboratorio` también tuviera "medios básicos máximos", porque ese método usa `instanceof aula` explícitamente. Pero el enunciado solo pregunta por el inciso d).

---

## Archivos del Proyecto

| Archivo | Descripción |
|---------|-------------|
| `local.java` | Clase abstracta base con método abstracto `calcularCapacidad()` |
| `aula.java` | Subclase para aulas, implementa capacidad = área/2 |
| `salon.java` | Subclase para salones, implementa capacidad = área/1.5 + 10 si clima |
| `mesa.java` | Clase para mesas, composición con salon (sin setter de salón) |
| `DocenteFacultad.java` | Controladora con colección única `List<local>` y 4 requisitos + main() |

---

## Ejecución de Prueba

```bash
cd src
javac *.java
java DocenteFacultad
```

**Salida esperada:**
- 3 aulas y 2 salones creados
- Capacidades calculadas correctamente por polimorfismo
- Capacidad total sumada sin preguntar tipos
- Medios básicos de aulas cambiados a 25 usando instanceof + casting