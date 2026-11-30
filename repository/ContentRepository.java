package ec.edu.ups.repository;

import ec.edu.ups.model.Content;
import java.io.IOException;
import java.util.List;

public interface ContentRepository {
    List<Content> findAll() throws IOException;
    void saveAll(List<Content> contents) throws IOException;
}
