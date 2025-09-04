package com.inventory.inventory_system.request;




public class TriggerInfo {

    private int triggerCount;

    private boolean runforEver;

    private Long timeInterval;

    private Long initalOffset;

    private String info;

    public TriggerInfo(int triggerCount, boolean runforEver, Long timeInterval, Long initalOffset, String info) {
        this.triggerCount = triggerCount;
        this.runforEver = runforEver;
        this.timeInterval = timeInterval;
        this.initalOffset = initalOffset;
        this.info = info;
    }

    public TriggerInfo() {
    }

    public int getTriggerCount() {
        return triggerCount;
    }

    public void setTriggerCount(int triggerCount) {
        this.triggerCount = triggerCount;
    }

    public boolean isRunforEver() {
        return runforEver;
    }

    public void setRunforEver(boolean runforEver) {
        this.runforEver = runforEver;
    }

    public Long getTimeInterval() {
        return timeInterval;
    }

    public void setTimeInterval(Long timeInterval) {
        this.timeInterval = timeInterval;
    }

    public Long getInitalOffset() {
        return initalOffset;
    }

    public void setInitalOffset(Long initalOffset) {
        this.initalOffset = initalOffset;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }
}
