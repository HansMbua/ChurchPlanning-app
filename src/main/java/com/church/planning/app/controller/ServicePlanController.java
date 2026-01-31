package com.church.planning.app.controller;

import com.church.planning.app.entity.ChurchService;
import com.church.planning.app.service.ServicePlanServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ServicePlanController {
    @Autowired
    private ServicePlanServiceImpl servicePlanService;

    @GetMapping("/Service-plans/{id}")
    public ChurchService getChurchService(@RequestParam long id){
     return servicePlanService.getPlannedService(id);
    }

}
