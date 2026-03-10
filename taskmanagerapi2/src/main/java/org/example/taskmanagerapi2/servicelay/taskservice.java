package org.example.taskmanagerapi2.servicelay;

import lombok.RequiredArgsConstructor;
import org.example.taskmanagerapi2.javarepo;
import org.example.taskmanagerapi2.model.ReadingTaskDto;
import org.example.taskmanagerapi2.model.createtaskDTO;
import org.example.taskmanagerapi2.model.task;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class taskservice {
    private final javarepo jrepo;

    public void createtask(createtaskDTO cdto) {
        task t = new task();
        t.setContext(cdto.context());
        t.setDuedate(cdto.duedate());
        jrepo.save(t);
    }

    public List<task> getalltasks() {
        return jrepo.findAll();
    }
}
