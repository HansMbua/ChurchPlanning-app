package com.church.planning.app.controller;

import com.church.planning.app.dto.ChurchServiceDto;
import com.church.planning.app.dto.ChurchServicePlanDto;
import com.church.planning.app.service.ServicePlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ServicePlanController {
    @Autowired
    private ServicePlanService servicePlanService;

    @GetMapping("/service-plans")
    public List<ChurchServiceDto> getChurchService(){
     return servicePlanService.getPlannedServices();
    }

    @PostMapping("/plan-service")
    public void planService(@RequestBody ChurchServicePlanDto churchServicePlanDto){

        servicePlanService.planChurchService(churchServicePlanDto);
    }

}
