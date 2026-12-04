package com.javanauta.bffagendadortarefas.controller;



import com.javanauta.bffagendadortarefas.business.TaskService;
import com.javanauta.bffagendadortarefas.business.dto.in.TaskDTORequest;
import com.javanauta.bffagendadortarefas.business.dto.out.TaskDTOResponse;
import com.javanauta.bffagendadortarefas.business.enums.NotificationStatusEnum;
import com.javanauta.bffagendadortarefas.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
@Tag(name = "Tarefas", description = "Cadastra tarefas de usuários")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    @Operation(summary = "Salvar tarefas de usuários", description = "Cria um nova tarefa")
    @ApiResponse(responseCode = "200", description = "Tarefa salva com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<TaskDTOResponse> saveTasks(@RequestBody TaskDTORequest dto,
                                                            @RequestHeader (value = "Authorization", required = false) String token) {
        return ResponseEntity.ok(taskService.saveTask(token,dto));
    }


    @GetMapping("/events")
    @Operation(summary = "Busca tarefas por período", description = "Busca tarefas cadastradas por período")
    @ApiResponse(responseCode = "200", description = "Tarefa encontradas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<List<TaskDTOResponse>> findTaskListByPeriod(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @RequestHeader (name  = "Authorization", required = false) String token
            ){

        return ResponseEntity.ok(taskService.findScheduledTasksByPeriod(startDate, endDate, token));

    }

    @GetMapping
    @Operation(summary = "Busca lista de tarefas por email de usuário",
            description = "Busca tarefas cadastradas por usuário")
    @ApiResponse(responseCode = "200", description = "Tarefa encontradas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "403", description = "Email não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<List<TaskDTOResponse>> findTasksByEmail(@RequestHeader(name = "Authorization", required = false) String token) {
        List<TaskDTOResponse> tasks = taskService.findTasksByEmail(token);
                return ResponseEntity.ok(tasks);
    }

    @DeleteMapping
    @Operation(summary = "Deleta tarefas por ID", description = "Deleta tarefas cadastradas por ID")
    @ApiResponse(responseCode = "200", description = "Tarefa deletadas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "403", description = "Tarefa id não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<Void> deleteTaskById(@RequestParam("id") String id,
                                                  @RequestHeader (name  = "Authorization", required =false) String token) {
        taskService.deleteTaskById(id, token);
        return ResponseEntity.ok().build();
    }

    @PatchMapping
    @Operation(summary = "Altera status de tarefas", description = "Altera status das tarefas cadastradas")
    @ApiResponse(responseCode = "200", description = "Status da tarefa alterado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "403", description = "Tarefa id não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<TaskDTOResponse> changeNotificationStatus(@RequestParam("status") NotificationStatusEnum status,
                                                                      @RequestParam("id")  String id,
                                                                      @RequestHeader (name  = "Authorization", required =false) String token) {
        return ResponseEntity.ok(taskService.changeStatus(status, id, token));

    }

    @PutMapping
    @Operation(summary = "Altera dados de tarefas", description = "Altera dados das tarefas cadastradas")
    @ApiResponse(responseCode = "200", description = "Tarefa alteradas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "403", description = "Tarefa id não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<TaskDTOResponse> updateTask(@RequestBody TaskDTORequest dto,
                                                            @RequestParam("id") String id,
                                                            @RequestHeader (name  = "Authorization", required =false) String token) {
        return ResponseEntity.ok(taskService.updateTask(dto, id, token));
    }

}
