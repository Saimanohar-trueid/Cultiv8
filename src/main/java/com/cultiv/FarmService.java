package com.cultiv;

import java.util.*;

public interface FarmService {
	
	//Service for Farmer Registration
	void Register(FarmerEntity f1);
	
	//Service for Record Farmer Training Responce
	void submittraining(TrainingFarmer t1);
		
	//Service for Record Student Response
	void submitstudentrs(TrainingStudent t2);
	
	//Service for Rocord Farmer Enquiry
	void submitenquiry(EnquiryEntity t3);
	
	//Service for Record Contact us
	void contactus(ContactEntity t4);
	
	//Service for Save Soil Analysis Report
	void soilsave(SoilAnalysisEnitty s1);
	
	//Servie for Cheking login Details
	FarmerEntity logindetails(String email, String password);
	
	//Service for Cheking Email alredy Present or not
	FarmerEntity checkemail(String email);
	
	
	//Service For Showing Farmer Training Request
  	List<TrainingFarmer> Displayfarmerreq();
  	
  //Service For Showing Student Training Request
  	List<TrainingStudent> Displaystudentreq();
  	
  	//Show all Request
  	List<SoilAnalysisEnitty> showallreport();
  	
    //Service For Showing Enqiry Request
    List<EnquiryEntity> DisplayEnqiry();
    
    //Show all Contact To Admin
    List<ContactEntity> displayContactAdmin();
    
    //Show report datewise
    List<EnquiryEntity> reportget(Date startdate, Date enddate);
    
    //Show report datewise
    List<TrainingStudent> reportgetstudent(Date startdate, Date enddate);
    
    //Show report datewise
    List<TrainingFarmer> reportgetfarmer(Date startdate, Date enddate);
    
    //Show report datewise
    List<SoilAnalysisEnitty> soilreportget(Date startdate, Date enddate);
    
    //Show Profile
    List<FarmerEntity> findfarmerbyemail(String email);
    
    //Show Enqiry to Farmer
    List<EnquiryEntity> findenqiryfarmer(String email);
    
    //Show Soil Analysis Report to Farmer
    List<SoilAnalysisEnitty> findsoilfarmer(String email);
    
    //Show Farmer Training to Farmer
    List<TrainingFarmer> findfarmertraining(String email);
    
    //Soil analysis check
    SoilAnalysisEnitty checksoildublicate(String email);
    
    //for Withdraw Soil analysis Request
    public void withdrawrequest(int id);
    
    //Show Farmers
    List<FarmerEntity> showallfarmer();
    
    
    public long countApprovedFarmer();
   
  	
   
	
}
