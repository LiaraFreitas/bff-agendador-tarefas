package com.javanauta.bffagendadortarefas.business;
import com.javanauta.bffagendadortarefas.business.dto.in.TaskDTORequest;
import com.javanauta.bffagendadortarefas.business.dto.out.TaskDTOResponse;
import com.javanauta.bffagendadortarefas.infrastructure.client.TaskClient;
import com.javanauta.bffagendadortarefas.business.enums.NotificationStatusEnum;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class TaskService {

    private final TaskClient taskClient;

    public TaskDTOResponse saveTask(String token, TaskDTORequest dto) {
      return taskClient.saveTasks(dto, token);
    }


    public List<TaskDTOResponse> findScheduledTasksByPeriod(LocalDateTime startDate,
                                                            LocalDateTime endDate,
                                                            String token) {
     return taskClient.findTaskListByPeriod(startDate, endDate, token);
    }

    public List<TaskDTOResponse> findTasksByEmail(String token) {
        return taskClient.findTasksByEmail(token);
    }

    public void deleteTaskById(String id, String token) {
         taskClient.deleteTaskById(id, token);
    }

    public TaskDTOResponse changeStatus(NotificationStatusEnum status, String id, String token) {
        return taskClient.changeNotificationStatus(status, id, token);
    }

    public TaskDTOResponse updateTask(TaskDTORequest dto, String id, String token) {
     return taskClient.updateTask(dto, id, token);
    }


}
