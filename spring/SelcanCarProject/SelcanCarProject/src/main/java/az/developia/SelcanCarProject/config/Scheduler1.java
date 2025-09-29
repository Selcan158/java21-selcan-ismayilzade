package az.developia.SelcanCarProject.config;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class Scheduler1 {

    @Scheduled(cron = "0 0 12 * * *")
    public void sendReport() {
        System.out.println("Car project daily report sending...");
    }
}
