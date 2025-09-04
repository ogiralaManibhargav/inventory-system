package com.inventory.inventory_system.utils;

import java.time.LocalDateTime;

public class Utils {
    public static String buildCronExpression(String scheduleType, LocalDateTime dateTime) {
        switch (scheduleType.toUpperCase()) {
            case "ONCE":
                // For one-time jobs we usually don’t use cron, but we can generate one
                return String.format("%d %d %d %d %d ? %d",
                        dateTime.getSecond(),
                        dateTime.getMinute(),
                        dateTime.getHour(),
                        dateTime.getDayOfMonth(),
                        dateTime.getMonthValue(),
                        dateTime.getYear());

            case "DAILY":
                return String.format("%d %d %d * * ?",
                        dateTime.getSecond(),
                        dateTime.getMinute(),
                        dateTime.getHour());

            case "WEEKLY":
                // Quartz uses 1=Sunday, 2=Monday…7=Saturday
                return String.format("%d %d %d ? * %d",
                        dateTime.getSecond(),
                        dateTime.getMinute(),
                        dateTime.getHour(),
                        dateTime.getDayOfWeek().getValue() % 7 + 1);

            case "MONTHLY":
                return String.format("%d %d %d %d * ?",
                        dateTime.getSecond(),
                        dateTime.getMinute(),
                        dateTime.getHour(),
                        dateTime.getDayOfMonth());

            default:
                throw new IllegalArgumentException("Unsupported scheduleType: " + scheduleType);
        }
    }
}
