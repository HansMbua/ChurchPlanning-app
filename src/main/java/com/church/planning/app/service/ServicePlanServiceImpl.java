package com.church.planning.app.service;

import com.church.planning.app.dto.ChurchServiceDto;
import com.church.planning.app.dto.ChurchServicePlanDto;
import com.church.planning.app.entity.ChurchMember;
import com.church.planning.app.entity.ChurchService;
import com.church.planning.app.entity.ServiceStatus;
import com.church.planning.app.model.ServicePlan;
import com.church.planning.app.repository.ChurchMemberRepository;
import com.church.planning.app.repository.ServicePlanRepository;
import jakarta.persistence.EntityNotFoundException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ServicePlanServiceImpl implements ServicePlanService{
    Logger logger = LogManager.getLogger(ServicePlanServiceImpl.class);

    private final ServicePlanRepository servicePlanRepository;
    private final ChurchMemberRepository churchMemberRepository;

    public ServicePlanServiceImpl(ServicePlanRepository servicePlanRepository, ChurchMemberRepository churchMemberRepository) {
        this.servicePlanRepository = servicePlanRepository;
        this.churchMemberRepository = churchMemberRepository;
    }

    @Override
    public void planChurchService(ChurchServicePlanDto churchServicePlanDto) {

        //todo: auth member
     ChurchService churchService = computePlanChurchService(churchServicePlanDto);
     if (churchService == null){
         throw new IllegalArgumentException("ChurchService is null");
     }
        this.servicePlanRepository.save(churchService);
       logger.info("Church-service saved successfully");
    }

    @Override
    public ServicePlan update(Long id, ChurchServicePlanDto churchServicePlanDto) {
        return null;
    }

    @Override
    public void publish(Long id) {

    }

    @Override
    public List<ChurchServiceDto> getPlannedServices() {
        return servicePlanRepository.findAll()
                .stream()
                .map(this::churchServiceToDto)
                .toList();
    }

    private ChurchServiceDto churchServiceToDto(ChurchService churchService){
        return new ChurchServiceDto(
                churchService.getId(),
                churchService.getDate(),
                churchService.getChurchSermon(),
                churchService.getAssignedMember().getMember_id(),
                churchService.getServiceStatus(),
                churchService.getAssignedMember().getFirstName()+ " "+churchService.getAssignedMember().getLastName()
        );

    }

    private ChurchService computePlanChurchService(ChurchServicePlanDto churchServicePlanDto){

        Optional<ChurchMember> churchMember = churchMemberRepository.findById(churchServicePlanDto.memberId());

            return churchMember.map(member -> ChurchService.builder()
                    .churchSermon(churchServicePlanDto.preachingTopic())
                    .assignedMember(member)
                    .serviceStatus(ServiceStatus.PLANNED)
                    .date(LocalDate.now())
                    .build())
                    .orElseThrow(() -> new EntityNotFoundException("Church member not found with id: " + churchServicePlanDto.memberId()));
    }
}
