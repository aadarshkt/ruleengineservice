package org.aadarshkt.ruleengineservice.repository;

import org.aadarshkt.ruleengineservice.model.RoleLimit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleLimitRepository extends JpaRepository<RoleLimit, Long> {
}
