package com.church.planning.app.service;

import com.church.planning.app.dto.ChurchServiceDto;
import com.church.planning.app.dto.ChurchServicePlanDto;
import com.church.planning.app.entity.ChurchService;
import com.church.planning.app.model.ServicePlan;

import java.util.List;

public interface ServicePlanService {
    void planChurchService(ChurchServicePlanDto churchServicePlanDto);
    ServicePlan update(Long id, ChurchServicePlanDto churchServicePlanDto);
    void publish(Long id);
    List<ChurchServiceDto> getPlannedServices();
}
