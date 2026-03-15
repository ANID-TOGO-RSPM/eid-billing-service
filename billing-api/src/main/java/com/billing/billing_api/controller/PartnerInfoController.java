package com.billing.billing_api.controller;

import com.billing.billing_api.dto.PartnerInfoRequest;
import com.billing.billing_api.dto.PartnerInfoResponse;
import com.billing.billing_api.service.PartnerInfoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partners")
public class PartnerInfoController {

    private final PartnerInfoService partnerInfoService;

    public PartnerInfoController(PartnerInfoService partnerInfoService) {
        this.partnerInfoService = partnerInfoService;
    }

    @PutMapping("/{partnerId}/info")
    public PartnerInfoResponse upsertInfo(@PathVariable Long partnerId,
                                          @Valid @RequestBody PartnerInfoRequest request) {
        return partnerInfoService.upsertInfo(partnerId, request);
    }

    @GetMapping("/{partnerId}/info")
    public PartnerInfoResponse getInfo(@PathVariable Long partnerId) {
        return partnerInfoService.getInfo(partnerId);
    }

    @GetMapping("/info")
    public List<PartnerInfoResponse> listAllInfos() {
        return partnerInfoService.listAllInfos();
    }
}
