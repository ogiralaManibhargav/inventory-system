package com.inventory.inventory_system.controller;

import com.inventory.inventory_system.request.ReportRequest;
import com.inventory.inventory_system.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/report")
public class ReportController {
    @Autowired
    private ReportService reportService;

    @PostMapping("/generate-report")
    public ResponseEntity<String> csvReportGenerationforOrders(@RequestBody ReportRequest reportRequest)
    {
               return  ResponseEntity.ok(reportService.generate(reportRequest));
    }


}
