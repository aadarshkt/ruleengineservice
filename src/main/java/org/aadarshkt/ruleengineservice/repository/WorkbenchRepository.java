package org.aadarshkt.ruleengineservice.repository;

import org.aadarshkt.ruleengineservice.model.Workbench;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkbenchRepository extends JpaRepository<Workbench, Long> {
}
