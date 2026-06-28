package org.aadarshkt.ruleengineservice.repository;

import org.aadarshkt.ruleengineservice.model.AdministrativeLimit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdministrativeLimitRepository extends JpaRepository<AdministrativeLimit, Long> {
}
