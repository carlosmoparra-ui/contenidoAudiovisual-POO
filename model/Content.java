package ec.edu.ups.model;

public abstract class Content {
    private final String id;
    private final String title;
    private final int year;
    private final String genre;

    protected Content(String id, String title, int year, String genre) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("El ID es obligatorio");
        if (title == null || title.isBlank()) throw new IllegalArgumentException("El título es obligatorio");
        if (year < 1888) throw new IllegalArgumentException("El año no es válido");
        this.id = id;
        this.title = title;
        this.year = year;
        this.genre = genre == null ? "Sin género" : genre;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public int getYear() { return year; }
    public String getGenre() { return genre; }

    public abstract String getType();

    @Override
    public String toString() {
        return getType() + " | " + title + " (" + year + ") | " + genre + " | ID: " + id;
    }
}
