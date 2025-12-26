package singleresponsibility;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        StudentRepository studentRepository = new StudentRepository();
        List<Student> students = studentRepository.getAll();

        StudentCsvSerializer serializer = new StudentCsvSerializer();
        String csvContent = serializer.serialize(students);

        FileService fileService = new FileService();
        fileService.saveToFile("Students3.csv", csvContent);
        
        System.out.println("Proceso Completado");
    }
}
