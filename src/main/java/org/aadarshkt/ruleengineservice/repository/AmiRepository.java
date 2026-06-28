package org.aadarshkt.ruleengineservice.repository;

import org.aadarshkt.ruleengineservice.model.Ami;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AmiRepository extends JpaRepository<Ami, String> {
}
