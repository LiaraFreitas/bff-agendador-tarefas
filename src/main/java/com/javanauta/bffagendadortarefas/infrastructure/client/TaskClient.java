package com.javanauta.bffagendadortarefas.infrastructure.client;

import com.javanauta.bffagendadortarefas.business.dto.in.TaskDTORequest;
import com.javanauta.bffagendadortarefas.business.dto.out.TaskDTOResponse;
import com.javanauta.bffagendadortarefas.business.enums.NotificationStatusEnum;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "agendador-tarefas", url = "${agendador-tarefas.url}")
public interface TaskClient {


    @PostMapping
    TaskDTOResponse saveTasks(@RequestBody TaskDTORequest dto,
                              @RequestHeader("Authorization") String token);


    @GetMapping("/eventos")
    List<TaskDTOResponse> findTaskListByPeriod(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @RequestHeader ("Authorization") String token);

    @GetMapping
    List<TaskDTOResponse> findTasksByEmail(@RequestHeader("Authorization") String token);

    @DeleteMapping
    void deleteTaskById(@RequestParam("id") String id,
                        @RequestHeader("Authorization") String token);

    @PatchMapping
    TaskDTOResponse changeNotificationStatus(@RequestParam("status") NotificationStatusEnum status,
                                             @RequestParam("id") String id,
                                             @RequestHeader("Authorization") String token);

    @PutMapping
    TaskDTOResponse updateTask(@RequestBody TaskDTORequest dto,
                               @RequestParam("id") String id,
                               @RequestHeader("Authorization") String token);

}
