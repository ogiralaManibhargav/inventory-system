package com.inventory.inventory_system.request;


public class SchedulerRequest {


    private String scheduleType;     // "ONCE" or "CRON"

    // If scheduleType = ONCE
    private String dateTime;         // e.g. 2025-09-05T16:00:00

    // If scheduleType = CRON
    private String cronExpression;   // e.g. 0 30 10 * * ?

    // Link this scheduler to a report
    private ReportRequest reportRequest;

    public String getScheduleType() {
        return scheduleType;
    }

    public void setScheduleType(String scheduleType) {
        this.scheduleType = scheduleType;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public String getCronExpression() {
        return cronExpression;
    }

    public void setCronExpression(String cronExpression) {
        this.cronExpression = cronExpression;
    }

    public ReportRequest getReportRequest() {
        return reportRequest;
    }

    public void setReportRequest(ReportRequest reportRequest) {
        this.reportRequest = reportRequest;
    }
}
