package com.inventory.inventory_system.scheduler.job;

import com.inventory.inventory_system.entity.OrderStatus;
import com.inventory.inventory_system.request.ReportRequest;
import com.inventory.inventory_system.request.SchedulerRequest;
import com.inventory.inventory_system.request.type;
import com.inventory.inventory_system.service.ReportService;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class FirstJob implements Job {
    @Autowired
    private ReportService reportService;

    private ReportRequest reportRequest;
    @Override
    public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        ReportRequest reportRequest =getReportRequest();


        Authentication systemAuth = new UsernamePasswordAuthenticationToken(
                "system",
                null,
                List.of(new SimpleGrantedAuthority("ROLE_SYSTEM"))
        );
        SecurityContextHolder.getContext().setAuthentication(systemAuth);

        try {

            reportService.generate(reportRequest);
            System.out.println("Quartz Scheduler executed successfully");
        } finally {
            // Clear after execution
            SecurityContextHolder.clearContext();
        }
        System.out.println("Quartz Scheduler");


    }
    private static ReportRequest getReportRequest() {
        ReportRequest reportRequest = new ReportRequest();
        reportRequest.setStartYear(2025);
        reportRequest.setStartMonth(9);
        reportRequest.setDay(3);

        reportRequest.setEndYear(2025);
        reportRequest.setEndMonth(9);
        reportRequest.setEndDay(3);

        // Do not set orderNumber → fetch all orders in the date range
        // reportRequest.setOrderNumber(...);

        reportRequest.setType(type.PDF);
        reportRequest.setUserId(1L);
        reportRequest.setStatus(OrderStatus.COMPLETED);

        return reportRequest;
    }


}
