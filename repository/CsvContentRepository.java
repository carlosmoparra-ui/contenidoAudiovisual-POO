package ec.edu.ups.repository;

import ec.edu.ups.model.*;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class CsvContentRepository implements ContentRepository {
    private final Path file;

    public CsvContentRepository(Path file) { this.file = file; }

    @Override
    public List<Content> findAll() throws IOException {
        List<Content> contents = new ArrayList<>();
        if (!Files.exists(file)) return contents;

        List<String> lines = Files.readAllLines(file);
        for (int i = 1; i < lines.size(); i++) {
            String[] p = lines.get(i).split(",", -1);
            if (p.length < 7) continue;
            String id = p[0], type = p[1], title = p[2], genre = p[4];
            int year = Integer.parseInt(p[3]);
            switch (type) {
                case "PELICULA" -> contents.add(new Movie(id, title, year, genre, Integer.parseInt(p[5])));
                case "SERIE" -> contents.add(new TvSeries(id, title, year, genre, Integer.parseInt(p[5])));
                case "DOCUMENTAL" -> contents.add(new Documentary(id, title, year, genre, p[6]));
                default -> { }
            }
        }
        return contents;
    }

    @Override
    public void saveAll(List<Content> contents) throws IOException {
        Path parent = file.getParent();
        if (parent != null) Files.createDirectories(parent);
        List<String> lines = new ArrayList<>();
        lines.add("id,tipo,titulo,anio,genero,dato1,dato2");
        for (Content content : contents) {
            String dato1 = "";
            String dato2 = "";
            if (content instanceof Movie movie) dato1 = String.valueOf(movie.getDurationMinutes());
            if (content instanceof TvSeries series) dato1 = String.valueOf(series.getSeasonsCount());
            if (content instanceof Documentary documentary) dato2 = documentary.getTopic();
            lines.add(String.join(",", clean(content.getId()), clean(content.getType()),
                    clean(content.getTitle()), String.valueOf(content.getYear()),
                    clean(content.getGenre()), clean(dato1), clean(dato2)));
        }
        Files.write(file, lines);
    }

    private String clean(String value) {
        return value.replace(",", " ").replace("\n", " ");
    }
}
