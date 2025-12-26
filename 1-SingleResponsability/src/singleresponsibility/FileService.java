package singleresponsibility;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileService {
    public void saveToFile(String fileName, String content) {
        try {
            Files.write(
                Path.of(fileName),
                content.getBytes(StandardCharsets.UTF_16)
            );
            System.out.println("Archivo guardado exitosamente en: " + fileName);
        } catch (IOException e) {
            System.err.println("Error guardando el archivo: " + e.getMessage());
        }
    }
}
