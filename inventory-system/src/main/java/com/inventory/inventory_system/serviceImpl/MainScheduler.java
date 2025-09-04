package com.inventory.inventory_system.serviceImpl;

import com.inventory.inventory_system.request.TriggerInfo;
import com.inventory.inventory_system.scheduler.job.FirstJob;
import com.inventory.inventory_system.utils.CommonUtils;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.quartz.Job;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class MainScheduler {

    @Autowired
    private  Scheduler scheduler;
    @Autowired
    private CommonUtils commonUtils;

    @PostConstruct
    public void startScheduler() throws SchedulerException {
        scheduler.start();
       // scheduleJob(FirstJob.class, "0 39 16 * * ?");
        scheduleJob(FirstJob.class, "0 17 17 * * ?");
    }


    public void startScheduler(String cornExpression) throws SchedulerException {
        scheduler.start();
        // scheduleJob(FirstJob.class, "0 39 16 * * ?");
        scheduleJob(FirstJob.class, cornExpression);
    }

    public void scheduleJob(Class<? extends Job> className, TriggerInfo trigger) throws SchedulerException {
        JobDetail jobDetail = commonUtils.getJobDetail(className, trigger);

        scheduler.scheduleJob(jobDetail, commonUtils.getTriggerinfoJob(className,trigger));
    }

    public void scheduleJob(Class<? extends Job> className, String  cornExp) throws SchedulerException {
        JobDetail jobDetail = commonUtils.getJobDetail(className);


        scheduler.scheduleJob(jobDetail, commonUtils.getTriggerByCorn(className,cornExp));
    }



    @PreDestroy
    public void shutdownScheduler() throws SchedulerException {
        scheduler.shutdown();
    }
}
