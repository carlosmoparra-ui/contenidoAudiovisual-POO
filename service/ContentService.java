package ec.edu.ups.service;

import ec.edu.ups.model.Content;
import ec.edu.ups.repository.ContentRepository;
import java.io.IOException;
import java.util.List;

public class ContentService {
    private final ContentRepository repository;

    public ContentService(ContentRepository repository) { this.repository = repository; }

    public List<Content> listContents() throws IOException { return repository.findAll(); }

    public void addContent(Content content) throws IOException {
        List<Content> contents = repository.findAll();
        boolean exists = contents.stream().anyMatch(item -> item.getId().equalsIgnoreCase(content.getId()));
        if (exists) throw new IllegalArgumentException("Ya existe un contenido con ese ID");
        contents.add(content);
        repository.saveAll(contents);
    }
}
