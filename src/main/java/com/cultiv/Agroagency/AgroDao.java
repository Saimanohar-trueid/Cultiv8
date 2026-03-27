package com.cultiv.Agroagency;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AgroDao implements ServiceAgro {
	
	@Autowired
	RepositoryAgro ra;
	
	@Autowired
    RepoProduct rp;

	//Service for Register
	@Override
	public void registeragro(AgroEntity a1) {
		
		ra.save(a1);
		
	}

	
	//service for Login Details
	@Override
	public AgroEntity CheckLoginagro(String email, String password) {
		
		
		
		return ra.findByEmailAndPassword(email, password);
	}

	//service for add Product
	@Override
	public void addnewProduct(Product p1) {
		
		ra.save(p1);
		
	}


	//service for Shwo Product list
	@Override
	public List<Product> showallProduct() {
		
		return rp.findAll();
	}

	//service for Show Product list
	@Override
	public List<Product> showallProductfarmer() {
		
		return rp.findAll();
	}


	//Service for Show All Product
	@Override
	public List<Product> showallpage() {
		
		return rp.findAll();
	}


	//Service for Serach
	@Override
	public List<Product> serch(String name, String type) {
		
		return rp.findByPnameOrPtypeLike(name, type);
	}

     //Service for Cheking pending Request
	 @Override
	 public List<AgroEntity> getPendingAgro()
	 {
	        return ra.findByStatus("pending");
	 }
	  
	  //Service for Cheking Approve Request
	 @Override
	 public List<AgroEntity> getApproveAgro() {
			
			return ra.findByStatus("Approve");
		}
      
	 
    //Search Agro
	@Override
	public List<AgroEntity> findbyname(String name) {
		
		return ra.findByNameLike(name);
	}

    @Override
    public void approveAgro(int id) {

    }

    //Remove
	@Override
	public void delete(int id) {
		
	      ra.deleteById(id);
	}

    //Search Product
	@Override
	public List<Product> findbynameProduct(String name) {
		
		return rp.findByPnameLike(name);
	}

    @Override
    public List<Product> findbyId(int id) {
        return List.of();
    }

	//Remove Product
	@Override
	public void deleteProduct(int id) {
		
		rp.deleteById(id);
		
	}


	//Show Agro To Farmers
	@Override
	public List<AgroEntity> showAgroFarmer() {
		// TODO Auto-generated method stub
		return ra.findAll();
	}

    //Avoid Dublicate Entry
	@Override
	public AgroEntity checkemailagro(String email) {
		
		return ra.findByEmail(email);
	}


	@Override
	public long countProduct() {
		
		return rp.count();
	}


	@Override
	public long countagroagency() {
		
		return ra.countByStatus("Approve");
	}


	


	


	






	


	

	


	

	
}
