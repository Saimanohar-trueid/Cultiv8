package com.cultiv.Admin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminDao implements ServiceAdmin {
	
	
	
	
	
	//Blog
	@Autowired
	RepoBlog rb;
	
	//Subadmin
	@Autowired
    RepoSubAdmin rs;
	
	

	                                        //Blog Start
    //Blog Save
	@Override
	public void addBlog(Blog b1) {
		
		rb.save(b1);
		
	}

	//Blog Show Farmer Page
	@Override
	public List<Blog> showallBlog() {
		
		return rb.findAll();	
		
	}

	//Show Full Blog on Farmer
	@Override
	public List<Blog> findBlogByTittle(String title) {
		
		return rb.findByTitleLike(title);
	}

	//Remove Blog
	@Override
	public void deleteBlog(int id) {
		
		rb.deleteById(id);
		
	}
                                          //Blog END
	
	
	                                   //Subadmin Start
	//Add Subadmin
	@Override
	public void savaSubAdmin(SubAdminEntity s1) {
		
		rs.save(s1);
	}

	//Login Check subadmin
	@Override
	public SubAdminEntity checksubadmin(String name, String password) {
		
		return rs.findByNameAndPassword(name, password);
	}

	//Show subadmin to Admin Page
	@Override
	public List<SubAdminEntity> showAllSubAdmin() {
		
		return rs.findAll();
	}

	//Remove Subadmin Access
	@Override
	public void deleteSubadmin(int id) {
		
		rs.deleteById(id);
		
	}

	

	
	

	

	
	

}
