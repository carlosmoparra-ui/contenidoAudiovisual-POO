package ec.edu.ups.model;

public class Actor {
    private final String id;
    private final String name;
    private final String nationality;

    public Actor(String id, String name, String nationality) {
        if (id == null || id.isBlank() || name == null || name.isBlank())
            throw new IllegalArgumentException("El ID y el nombre del actor son obligatorios");
        this.id = id;
        this.name = name;
        this.nationality = nationality == null ? "No especificada" : nationality;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getNationality() { return nationality; }
    @Override public String toString() { return name + " (" + nationality + ")"; }
}
