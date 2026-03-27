package com.cultiv.Agroagency;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepoProduct extends JpaRepository<Product, Integer>
{
 
	//Search by Name and Type
	List<Product> findByPnameOrPtypeLike(String name, String type);
	
	//Search
	List<Product> findByPnameLike(String name);
	
	
	
}
