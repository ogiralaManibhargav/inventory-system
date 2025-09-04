package com.inventory.inventory_system.service;

import com.inventory.inventory_system.request.ReportRequest;


public interface ReportService {
    String generate(ReportRequest reportRequest);
}
