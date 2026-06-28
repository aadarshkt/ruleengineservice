package org.aadarshkt.ruleengineservice.repository;

import org.aadarshkt.ruleengineservice.model.RoleWorkbench;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleWorkbenchRepository extends JpaRepository<RoleWorkbench, Long> {
}
