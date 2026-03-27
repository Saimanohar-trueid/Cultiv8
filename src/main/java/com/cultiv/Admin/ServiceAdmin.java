package com.cultiv.Admin;

import java.util.List;

public interface ServiceAdmin {

	
	 //Method Save Blog 
	 public void addBlog(Blog b1);
	 
	 //Method Show Blog 
	 List<Blog> showallBlog();
	 
	 //Method Show With Content Blog 
	 List<Blog> findBlogByTittle(String title);
	
	 //Method to Delete Blog
	 public void deleteBlog(int id);
	 
	 //Method Save Subadmin
	 public void savaSubAdmin(SubAdminEntity s1);
	 
	 //Login Subadmin
	 SubAdminEntity checksubadmin (String name, String password);
	
	 //Show All Subadmin
	 List<SubAdminEntity> showAllSubAdmin();
	
	 //Remove Acces of Subadmin
	 public void deleteSubadmin(int id);
	 
	 
	
	 
	
}
