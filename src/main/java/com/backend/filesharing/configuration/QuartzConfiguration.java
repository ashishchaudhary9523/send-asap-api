package com.backend.filesharing.configuration;

import com.backend.filesharing.scheduler.DeleteExpiredFiles;
import org.quartz.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QuartzConfiguration {
    @Bean
    public JobDetail deleteJobDetail() {
        return JobBuilder.newJob(DeleteExpiredFiles.class)
                .withIdentity("deleteExpiredFilesJob")
                .storeDurably()
                .build();
    }

    @Bean
    public Trigger deleteTrigger() {
        return TriggerBuilder.newTrigger()
                .forJob(deleteJobDetail())
                .withIdentity("deleteExpiredFilesTrigger")
                .withSchedule(
                        CronScheduleBuilder.cronSchedule("0 0/30 * * * ?")
                )
                .build();
    }
}
