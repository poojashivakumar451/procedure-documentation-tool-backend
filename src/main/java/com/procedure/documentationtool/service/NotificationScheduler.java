package com.procedure.documentationtool.service;

import com.procedure.documentationtool.entity.Procedure;
import com.procedure.documentationtool.repository.ProcedureRepository;
import com.procedure.documentationtool.repository.UserRepository;
import jakarta.mail.MessagingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationScheduler {

    private static final Logger log = LoggerFactory.getLogger(NotificationScheduler.class);

    private final EmailService emailService;
    private final ProcedureRepository procedureRepository;
    private final UserRepository userRepository;

    public NotificationScheduler(EmailService emailService, 
                                 ProcedureRepository procedureRepository, 
                                 UserRepository userRepository) {
        this.emailService = emailService;
        this.procedureRepository = procedureRepository;
        this.userRepository = userRepository;
    }

    // Runs every day at 9:00 AM
    @Scheduled(cron = "0 0 9 * * *")
    public void sendDailyReminders() {
        log.info("Starting daily reminder task...");
        userRepository.findAll().forEach(user -> {
            try {
                emailService.sendReminderEmail(user.getEmail(), user.getUsername());
                log.info("Sent reminder to: {}", user.getEmail());
            } catch (MessagingException e) {
                log.error("Failed to send email to {}: {}", user.getEmail(), e.getMessage());
            }
        });
    }

    // Runs every hour to check for upcoming deadlines (e.g., in the next 24 hours)
    @Scheduled(fixedRate = 3600000)
    public void checkDeadlines() {
        log.info("Checking for upcoming deadlines...");
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime tomorrow = now.plusDays(1);
        
        List<Procedure> upcomingProcedures = procedureRepository.findAll().stream()
                .filter(p -> p.getDeadline() != null && p.getDeadline().isBefore(tomorrow) && p.getDeadline().isAfter(now))
                .collect(Collectors.toList());

        if (!upcomingProcedures.isEmpty()) {
            log.warn("Found {} procedures approaching deadline!", upcomingProcedures.size());
            
            // Notify all admins about upcoming deadlines
            userRepository.findAll().stream()
                .filter(u -> "ADMIN".equals(u.getRole()))
                .forEach(admin -> {
                    upcomingProcedures.forEach(p -> {
                        try {
                            emailService.sendDeadlineAlert(admin.getEmail(), p.getTitle(), p.getDeadline().toString());
                        } catch (MessagingException e) {
                            log.error("Failed to send deadline alert to {}: {}", admin.getEmail(), e.getMessage());
                        }
                    });
                });
        }
    }
}
