package com.cultiv.Agroagency;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryAgro extends JpaRepository<AgroEntity, Integer>
{
	
	//Custom method For Cheking Login
	 AgroEntity findByEmailAndPassword(String email, String password);
	 
	 //Avoid Dublicate Email
	 AgroEntity findByEmail(String email);
 
	 //Save prodcut Details 
	 void save(Product p1);
	
	 //Check by Status Pending or Approved 
	 List<AgroEntity> findByStatus(String status);
	
	 //Serach
	 List<AgroEntity> findByNameLike(String name);
	 
	 int countByStatus(String status);
	
	
	
	

}
