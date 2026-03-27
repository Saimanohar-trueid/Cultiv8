package com.cultiv;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface RepoEnqiryEntity extends JpaRepository<EnquiryEntity, Integer>
{


 
	//Enqiry Report
	List<EnquiryEntity> findByDateoutBetween(java.util.Date startdate, java.util.Date enddate);
	
	List<EnquiryEntity> findByFemailLike(String email);
}
