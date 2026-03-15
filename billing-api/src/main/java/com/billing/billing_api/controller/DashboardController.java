package com.billing.billing_api.controller;

import com.billing.billing_api.dto.DashboardResponse;
import com.billing.billing_api.service.DashboardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping
    public DashboardResponse getDashboard(){
        return dashboardService.getDashboard();
    }
}
