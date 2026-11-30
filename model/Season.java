package ec.edu.ups.model;

public class Season {
    private final String id;
    private final String seriesId;
    private final int number;
    private final int episodes;

    public Season(String id, String seriesId, int number, int episodes) {
        if (id == null || id.isBlank() || seriesId == null || seriesId.isBlank())
            throw new IllegalArgumentException("Los identificadores son obligatorios");
        if (number <= 0 || episodes <= 0)
            throw new IllegalArgumentException("La temporada y los episodios deben ser mayores que cero");
        this.id = id;
        this.seriesId = seriesId;
        this.number = number;
        this.episodes = episodes;
    }
    public String getId() { return id; }
    public String getSeriesId() { return seriesId; }
    public int getNumber() { return number; }
    public int getEpisodes() { return episodes; }
}
