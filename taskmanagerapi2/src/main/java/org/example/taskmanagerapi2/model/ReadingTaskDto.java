package org.example.taskmanagerapi2.model;

import java.time.LocalDate;

public record ReadingTaskDto(String context,Status status, LocalDate completedate,LocalDate duedate) {

}
