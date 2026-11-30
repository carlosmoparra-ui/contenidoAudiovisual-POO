package ec.edu.ups.model;

public class Researcher {
    private final String id;
    private final String name;
    private final String researchArea;

    public Researcher(String id, String name, String researchArea) {
        if (id == null || id.isBlank() || name == null || name.isBlank())
            throw new IllegalArgumentException("El ID y el nombre son obligatorios");
        this.id = id;
        this.name = name;
        this.researchArea = researchArea == null ? "General" : researchArea;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getResearchArea() { return researchArea; }
}
