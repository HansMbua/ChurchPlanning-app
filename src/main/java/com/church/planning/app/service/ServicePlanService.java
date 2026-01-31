package com.church.planning.app.service;

import com.church.planning.app.dto.ChurchServicePlanDto;
import com.church.planning.app.entity.ChurchService;
import com.church.planning.app.model.ServicePlan;

public interface ServicePlanService {
    ServicePlan create(ChurchServicePlanDto churchServicePlanDto);
    ServicePlan update(Long id, ChurchServicePlanDto churchServicePlanDto);
    void publish(Long id);
    ChurchService getPlannedService(Long id);
}
