package ec.edu.ups.model;

public class Movie extends Content {
    private final int durationMinutes;

    public Movie(String id, String title, int year, String genre, int durationMinutes) {
        super(id, title, year, genre);
        if (durationMinutes <= 0) throw new IllegalArgumentException("La duración debe ser mayor que cero");
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() { return durationMinutes; }
    @Override public String getType() { return "PELICULA"; }
}
