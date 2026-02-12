package com.church.planning.app.dto;

import com.church.planning.app.entity.ServiceStatus;

import java.time.LocalDate;

public record ChurchServiceDto(
        Long id,
        LocalDate date,
        String churchSermon,
        Long assignedMemberId,
        ServiceStatus serviceStatus,
        String preachersName
) {

}
