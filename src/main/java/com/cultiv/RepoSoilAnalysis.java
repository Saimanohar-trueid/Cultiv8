package com.cultiv;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RepoSoilAnalysis extends JpaRepository<SoilAnalysisEnitty, Integer>
{
	//Soil Report gate by date
	List<SoilAnalysisEnitty> findBySdateBetween(java.util.Date startdate, java.util.Date enddate);
	
	List<SoilAnalysisEnitty> findBySemailLike(String email);
	
	SoilAnalysisEnitty findBySemail(String email);
	
	
}
