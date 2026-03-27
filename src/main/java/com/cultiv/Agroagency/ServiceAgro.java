package com.cultiv.Agroagency;

import java.util.List;

public interface ServiceAgro
{
    //Service for Registration
	void registeragro(AgroEntity a1);
	
	//Service for Login
	AgroEntity CheckLoginagro(String email, String password);
	
	//Service for Add New Product
	void addnewProduct(Product p1);
	
//	//Service for Showing all Product at agro Dashboard
	List<Product> showallProduct();
//
	List<AgroEntity> showAgroFarmer();
	
	//Service for Showing all Product at Farmer Page
	List<Product> showallProductfarmer();
	
	//Service for Showing all Product at Farmer Page with Search
	List<Product> showallpage();
	
	//Service for Search
	List<Product> serch(String name, String type);
	
	//Service for Pending  Agroagency
	 List<AgroEntity> getPendingAgro();
	 
	//Service for Listed  Agroagency
	 List<AgroEntity> getApproveAgro();
	 
	 AgroEntity checkemailagro (String email);
	//Service for Approve Agroagency
	List<AgroEntity> findbyname(String name);

    public void approveAgro(int id);
	
	//Service for Reject Agro Agency
	public void delete(int id);
	
	//Service for Delete Product
	public void deleteProduct(int id);
	
	//Service for Search Prodocu name
	List<Product> findbynameProduct(String name);

    List<Product> findbyId(int id);
	
	//Service for Show all Product 
//	List<Product> showallProductadmin();
//
//	//Update Product
//	List<Product> updateProduct(String name);
	
	public long countProduct();
	
	public long countagroagency();
	

	
	
	
  
	
	
	
	
	
	
	
	
	
	
	
}
