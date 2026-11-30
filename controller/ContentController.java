package ec.edu.ups.controller;

import ec.edu.ups.model.*;
import ec.edu.ups.service.ContentService;
import ec.edu.ups.view.ConsoleView;
import java.io.IOException;

public class ContentController {
    private final ContentService service;
    private final ConsoleView view;

    public ContentController(ContentService service, ConsoleView view) {
        this.service = service;
        this.view = view;
    }

    public void start() {
        boolean running = true;
        while (running) {
            view.showMenu();
            int option = view.readInt("");
            try {
                switch (option) {
                    case 1 -> addMovie();
                    case 2 -> addSeries();
                    case 3 -> addDocumentary();
                    case 4 -> view.showContents(service.listContents());
                    case 0 -> running = false;
                    default -> view.showMessage("Opción no válida");
                }
            } catch (IOException | IllegalArgumentException ex) {
                view.showMessage("No se pudo completar la operación: " + ex.getMessage());
            }
        }
        view.showMessage("Programa finalizado");
    }

    private void addMovie() throws IOException {
        String id = view.read("ID: ");
        String title = view.read("Título: ");
        int year = view.readInt("Año: ");
        String genre = view.read("Género: ");
        int duration = view.readInt("Duración en minutos: ");
        service.addContent(new Movie(id, title, year, genre, duration));
        view.showMessage("Película guardada correctamente");
    }

    private void addSeries() throws IOException {
        String id = view.read("ID: ");
        String title = view.read("Título: ");
        int year = view.readInt("Año: ");
        String genre = view.read("Género: ");
        int seasons = view.readInt("Cantidad de temporadas: ");
        service.addContent(new TvSeries(id, title, year, genre, seasons));
        view.showMessage("Serie guardada correctamente");
    }

    private void addDocumentary() throws IOException {
        String id = view.read("ID: ");
        String title = view.read("Título: ");
        int year = view.readInt("Año: ");
        String genre = view.read("Género: ");
        String topic = view.read("Tema: ");
        service.addContent(new Documentary(id, title, year, genre, topic));
        view.showMessage("Documental guardado correctamente");
    }
}
