package com.inventory.inventory_system.scheduler.job;


import com.inventory.inventory_system.request.TriggerInfo;
import com.inventory.inventory_system.serviceImpl.MainScheduler;
import com.inventory.inventory_system.utils.CommonUtils;
import jakarta.annotation.PostConstruct;

import org.quartz.SchedulerException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FirstJobRun {
  @Autowired
    private final MainScheduler mainScheduler;
    @Autowired
    private CommonUtils commonUtils;

    public FirstJobRun(MainScheduler mainScheduler) {
        this.mainScheduler = mainScheduler;
    }

    //@PostConstruct
    public void init() throws SchedulerException {
        TriggerInfo info = commonUtils.getTriggerInfoJob(5, false, 1000L, 1000L, "info");
        mainScheduler.scheduleJob(FirstJob.class,info);
    }
}
