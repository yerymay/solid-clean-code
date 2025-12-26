package singleresponsibility;

import java.util.List;
import java.util.stream.Collectors;

public class StudentCsvSerializer {
    public String serialize(List<Student> students) {
        StringBuilder sb = new StringBuilder();
        sb.append("Id;Fullname;Grades\n");

        for (Student student : students) {
            sb.append(student.getId())
              .append(";")
              .append(student.getFullname())
              .append(";")
              .append(formatGrades(student.getGrades()))
              .append("\n");
        }
        return sb.toString();
    }

    private String formatGrades(List<Double> grades) {
        return grades.stream()
                .map(String::valueOf)
                .collect(Collectors.joining("|"));
    }
}