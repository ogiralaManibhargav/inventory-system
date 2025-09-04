package com.inventory.inventory_system.utils;


import com.inventory.inventory_system.request.TriggerInfo;
import org.quartz.*;
import org.springframework.scheduling.Trigger;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service

public class CommonUtils {

   public JobDetail getJobDetail(Class<? extends Job> className, TriggerInfo trigger)
    {
        JobDataMap jobDataMap = new JobDataMap();
        jobDataMap.put(className.getName(),"Hello");
          return JobBuilder.newJob(className)
                  .withIdentity(className.getName(),"grp1")
                  .storeDurably(true)
                  .requestRecovery(true)
                  .setJobData(jobDataMap)
                  .build();
    }
    public JobDetail getJobDetail(Class<? extends Job> className)
    {
        JobDataMap jobDataMap = new JobDataMap();
        jobDataMap.put(className.getName(),"corn");
        return JobBuilder.newJob(className)
                .withIdentity(className.getName(),"grp2")
                .setJobData(jobDataMap)
                .build();
    }
    public org.quartz.Trigger getTriggerByCorn(Class className, String expression)
    {
        return TriggerBuilder.newTrigger().
                withIdentity(className.getSimpleName())
                .withSchedule(CronScheduleBuilder.cronSchedule(expression))
                .build();
    }


    public org.quartz.Trigger getTriggerinfoJob(Class className, TriggerInfo trigger)
    {
        SimpleScheduleBuilder simpleScheduleBuilder =SimpleScheduleBuilder.simpleSchedule()
                .withIntervalInMilliseconds(trigger.getTimeInterval());

        if(trigger.isRunforEver())
        {
            simpleScheduleBuilder.repeatForever();
        }
        else {
          //  simpleScheduleBuilder.repeatForever(5);
            simpleScheduleBuilder.withRepeatCount(5);
        }

          return  TriggerBuilder.newTrigger()
                  .startAt(new Date(System.currentTimeMillis()+trigger.getInitalOffset()))
                  .withSchedule(simpleScheduleBuilder)
                  .build();
    }

    public TriggerInfo getTriggerInfoJob(int triggerCount,boolean runForever
    ,Long repeatValue,Long initialOfset,String info)
    {
        TriggerInfo triggerInfo = new TriggerInfo();
        triggerInfo.setRunforEver(runForever);
        triggerInfo.setTriggerCount(triggerCount);
        triggerInfo.setInitalOffset(initialOfset);
        triggerInfo.setTimeInterval(repeatValue);
        triggerInfo.setInfo(info);
        return triggerInfo;

    }
}
