package com.inventory.inventory_system.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.inventory.inventory_system.request.SchedulerRequest;
import com.inventory.inventory_system.scheduler.job.FirstJob;
import com.inventory.inventory_system.utils.Utils;
import org.quartz.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
public class SchedulerController {
    @Autowired
    private Scheduler scheduler;
    @Autowired
    ObjectMapper objectMapper;

    @PostMapping("/schedule-report")
    public ResponseEntity<String> scheduleReport(@RequestBody SchedulerRequest schedulerRequest) throws Exception {
        LocalDateTime dateTime = LocalDateTime.parse(schedulerRequest.getDateTime()); // e.g. "2025-09-05T16:00:00"

        String cronExp = Utils.buildCronExpression(
                schedulerRequest.getScheduleType(),
                dateTime
        );

        JobDetail jobDetail = JobBuilder.newJob(FirstJob.class)
                .withIdentity("reportJob-" + UUID.randomUUID(), "reports")
                .usingJobData("reportRequest", objectMapper.writeValueAsString(schedulerRequest.getReportRequest()))
                .build();

        Trigger trigger = TriggerBuilder.newTrigger()
                .withSchedule(CronScheduleBuilder.cronSchedule(cronExp))
                .build();

        scheduler.scheduleJob(jobDetail, trigger);
        return ResponseEntity.ok("Report scheduled successfully!");
    }

}
