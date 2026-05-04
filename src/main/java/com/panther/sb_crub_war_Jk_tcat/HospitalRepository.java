package com.panther.sb_crub_war_Jk_tcat;

import org.springframework.data.jpa.repository.JpaRepository;

public interface HospitalRepository extends JpaRepository<Hospital, Long>{

	Hospital findByName(String name);

}
