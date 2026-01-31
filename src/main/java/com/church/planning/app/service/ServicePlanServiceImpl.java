package com.church.planning.app.service;

import com.church.planning.app.dto.ChurchServicePlanDto;
import com.church.planning.app.entity.ChurchService;
import com.church.planning.app.model.ServicePlan;
import com.church.planning.app.repository.ServicePlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ServicePlanServiceImpl implements ServicePlanService{


    private final ServicePlanRepository servicePlanRepository;

    @Autowired
    public ServicePlanServiceImpl(ServicePlanRepository servicePlanRepository) {
        this.servicePlanRepository = servicePlanRepository;
    }

    @Override
    public ServicePlan create(ChurchServicePlanDto churchServicePlanDto) {
        return null;
    }

    @Override
    public ServicePlan update(Long id, ChurchServicePlanDto churchServicePlanDto) {
        return null;
    }

    @Override
    public void publish(Long id) {

    }

    @Override
    public ChurchService getPlannedService(Long id) {
        return null;
    }
}
