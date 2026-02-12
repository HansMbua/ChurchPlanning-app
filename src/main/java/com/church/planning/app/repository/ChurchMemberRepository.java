package com.church.planning.app.repository;

import com.church.planning.app.entity.ChurchMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ChurchMemberRepository extends JpaRepository<ChurchMember,Long> {
    Optional<ChurchMember> findByLastName(String lastName);
}
