package com.cultiv;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

//Farmer Repository For Hibernate
public interface FarmRepository extends JpaRepository<FarmerEntity, Long>
{
	
	//Login Farmer
	FarmerEntity findByEmailAndPassword(String email, String password);
	
	//Avoid Dublicate Email
	FarmerEntity findByEmail(String email);
	
	
	//Show Profile
	List<FarmerEntity> findByEmailLike(String email);
	
	
	

	//save Farmer Trainin
	void save(TrainingFarmer t1);
	
	//save Student Training
	void save(TrainingStudent t1);

	//save Enqiry 
	void save(EnquiryEntity t3);

	//save Contact 
	void save(ContactEntity t4);
	
	
	
	
	

}
