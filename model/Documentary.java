package ec.edu.ups.model;

public class Documentary extends Content {
    private final String topic;

    public Documentary(String id, String title, int year, String genre, String topic) {
        super(id, title, year, genre);
        if (topic == null || topic.isBlank()) throw new IllegalArgumentException("El tema es obligatorio");
        this.topic = topic;
    }

    public String getTopic() { return topic; }
    @Override public String getType() { return "DOCUMENTAL"; }
}
