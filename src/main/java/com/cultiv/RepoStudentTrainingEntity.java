package com.cultiv;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepoStudentTrainingEntity extends JpaRepository<TrainingStudent, Integer>
{
	//Student Training Report by date
	List<TrainingStudent> findBySdateBetween(java.util.Date startdate, java.util.Date enddate);
}
