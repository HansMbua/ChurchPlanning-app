package com.church.planning.app.repository;

import com.church.planning.app.entity.ChurchService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ServicePlanRepository extends JpaRepository<ChurchService,Long> {

}
