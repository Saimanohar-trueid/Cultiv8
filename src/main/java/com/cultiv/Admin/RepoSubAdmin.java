package com.cultiv.Admin;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RepoSubAdmin extends JpaRepository<SubAdminEntity, Integer>
{

	//Login Subadmin
	 SubAdminEntity findByNameAndPassword(String name, String password);
	 
	 
}
