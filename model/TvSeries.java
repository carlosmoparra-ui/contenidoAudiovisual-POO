package ec.edu.ups.model;

public class TvSeries extends Content {
    private final int seasonsCount;

    public TvSeries(String id, String title, int year, String genre, int seasonsCount) {
        super(id, title, year, genre);
        if (seasonsCount <= 0) throw new IllegalArgumentException("Debe existir al menos una temporada");
        this.seasonsCount = seasonsCount;
    }

    public int getSeasonsCount() { return seasonsCount; }
    @Override public String getType() { return "SERIE"; }
}
