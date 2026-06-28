package org.aadarshkt.ruleengineservice.repository;

import org.aadarshkt.ruleengineservice.model.WorkbenchAmi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkbenchAmiRepository extends JpaRepository<WorkbenchAmi, Long> {
}
