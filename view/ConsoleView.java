package ec.edu.ups.view;

import ec.edu.ups.model.Content;
import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private final Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        System.out.println("\n=== SISTEMA DE CONTENIDO AUDIOVISUAL ===");
        System.out.println("1. Registrar película");
        System.out.println("2. Registrar serie");
        System.out.println("3. Registrar documental");
        System.out.println("4. Mostrar contenidos");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    public String read(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    public int readInt(String message) {
        while (true) {
            try { return Integer.parseInt(read(message)); }
            catch (NumberFormatException ex) { System.out.println("Ingrese un número válido"); }
        }
    }

    public void showContents(List<Content> contents) {
        if (contents.isEmpty()) System.out.println("Todavía no hay contenidos registrados");
        else contents.forEach(System.out::println);
    }

    public void showMessage(String message) { System.out.println(message); }
}
