package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DigitalServiceStandardRepository extends JpaRepository<DigitalServiceStandard, Long> {
}
