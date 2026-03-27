package com.cultiv.Admin;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;



public interface RepoBlog extends JpaRepository<Blog, Integer>
{
	
	//Show all Blog To Farmer
	List<Blog> findByTitleLike(String title);
	  

}
