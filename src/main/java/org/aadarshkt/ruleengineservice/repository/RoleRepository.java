package org.aadarshkt.ruleengineservice.repository;

import org.aadarshkt.ruleengineservice.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
}
