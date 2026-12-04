package com.javanauta.bffagendadortarefas.business;
import com.javanauta.bffagendadortarefas.business.dto.in.LoginRequestDTO;
import com.javanauta.bffagendadortarefas.business.dto.out.TaskDTOResponse;
import com.javanauta.bffagendadortarefas.business.enums.NotificationStatusEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CronService {


    private final TaskService taskService;
    private final EmailService emailService;
    private final UserService userService;

    @Value("${usuario.email}")
    private String email;

    @Value("${usuario.senha}")
    private String password;

    @Scheduled(cron = "${cron.horario}")
    public void findTasksForNextHour() {
        String token = login(convertToRequestDTO());
        log.info("Iniciada a busca de tarefas");
        LocalDateTime currentHour = LocalDateTime.now();
        LocalDateTime futureHour = LocalDateTime.now().plusHours(1);

        List<TaskDTOResponse> taskList = taskService.findScheduledTasksByPeriod(currentHour, futureHour, token);
        log.info("Tarefas encontradas" + taskList);
        taskList.forEach(task -> {
            emailService.sendEmail(task);
            log.info("Email enviado para o usuário" + task.getUserEmail());
            taskService.changeStatus(NotificationStatusEnum.NOTIFICADO, task.getId(),
                    token);
        });
        log.info("Finalizada a busca e notificação de tarefas");
    }


        public String login(LoginRequestDTO dto) {
            return userService.loginUser(dto);

        }

        public LoginRequestDTO convertToRequestDTO(){
            return LoginRequestDTO.builder()
                    .email(email)
                    .password(password)
                    .build();
        }
}
