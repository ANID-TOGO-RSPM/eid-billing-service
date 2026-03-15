package com.billing.billing_api.controller;

import com.billing.billing_api.dto.PartnerRequest;
import com.billing.billing_api.dto.PartnerResponse;
import com.billing.billing_api.service.PartnerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partners")
public class PartnerController {

    private final PartnerService partnerService;

    public PartnerController(PartnerService partnerService) {
        this.partnerService = partnerService;
    }

    @PostMapping
    public PartnerResponse createPartner(@RequestBody PartnerRequest request) {
        return partnerService.createPartner(request);
    }

    @GetMapping
    public List<PartnerResponse> getAllPartners() {
        return partnerService.getAllPartners();
    }
}
