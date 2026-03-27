package com.cultiv;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FarmDao implements FarmService {
	
	//Farmer Entity
	@Autowired
    FarmRepository fd;
	
	//Farmer Training Entity
	@Autowired
    RepoFarmerTrainingEntity rp;
	
	//Student Training Entity
	@Autowired
    RepoStudentTrainingEntity rs;
	
	
	//Enqiry Entity
	@Autowired
	RepoEnqiryEntity re;
	
	
	//Contact Entity
	@Autowired
	RepositoryContactEnity rc;
	
	//Soil Analysis Repo
	@Autowired
    RepoSoilAnalysis rsa;

	
	
	
	//Service For Farmer Data Registration
	@Override
	public void Register(FarmerEntity f1) {
		
		fd.save(f1);
		
	}
	
	
	//Service for Cheking Email Alredy present or not
	@Override
	public FarmerEntity checkemail(String email) {
		
		return fd.findByEmail(email);
	}
	

	//Service for Cheking login Credentials
	@Override
	public FarmerEntity logindetails(String email, String password) {
		FarmerEntity farmer = fd.findByEmail(email);
		if (farmer != null) {
			// Check if password matches (BCrypt encoded)
			org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder encoder =
				new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();
			if (encoder.matches(password, farmer.getPassword())) {
				return farmer;
			}
		}
		return null;
	}

	//Service for Submit Farmer Training
	@Override
	public void submittraining(TrainingFarmer t1) {
		
		fd.save(t1);
		
	}

	//Service for Submit Student Training
	@Override
	public void submitstudentrs(TrainingStudent t2) {
		
		fd.save(t2);
		
	}

	//Service for Showing Farmer Details
	@Override
	public List<TrainingFarmer> Displayfarmerreq() {
		
		return rp.findAll();
	}

	//Service for Showing Student Details
	@Override
	public List<TrainingStudent> Displaystudentreq() {
		
		return rs.findAll();
	}

	//Service for Submit Farmer Enqiry
	@Override
	public void submitenquiry(EnquiryEntity t3) {
		
		fd.save(t3);
		
	}
	
	
	
	
	
	
	


	//Service for Showing Farmer Enqiry
	@Override
	public List<EnquiryEntity> DisplayEnqiry() {
	
		return re.findAll();
	}
	
	
	
	
	


	
	
	//Service for Save Contact Us
	@Override
	public void contactus(ContactEntity t4) {
		
		fd.save(t4);
		
	}


	//Show all Contact Enqiry
	@Override
	public List<ContactEntity> displayContactAdmin() {
		
		return rc.findAll();
	}


	//Generate Report By Date
	@Override
	public List<EnquiryEntity> reportget(Date startdate, Date enddate) {
		
		return re.findByDateoutBetween(startdate, enddate);
	}

    //Profile Page Display
	@Override
	public List<FarmerEntity> findfarmerbyemail(String email) {
		
		return fd.findByEmailLike(email);
	}

    //Show All Farmers
	@Override
	public List<FarmerEntity> showallfarmer() {
		
		return fd.findAll();
	}

    //Show all Student Request by Date
	@Override
	public List<TrainingStudent> reportgetstudent(Date startdate, Date enddate) {
		
		return rs.findBySdateBetween(startdate, enddate);
	}

	  //Show all Farmers Request by Date
	@Override
	public List<TrainingFarmer> reportgetfarmer(Date startdate, Date enddate) {
	
		return rp.findByFdateBetween(startdate, enddate);
	}

 
	//Save Soil Analysis Report 
	@Override
	public void soilsave(SoilAnalysisEnitty s1) {
		
		rsa.save(s1);
	}

  
	//Show all Report 
	@Override
	public List<SoilAnalysisEnitty> showallreport() {
		
		return rsa.findAll();
	}


	//Find By Date
	@Override
	public List<SoilAnalysisEnitty> soilreportget(Date startdate, Date enddate) {
		
		return rsa.findBySdateBetween(startdate, enddate);
	}


	@Override
	public List<EnquiryEntity> findenqiryfarmer(String email) {
		
		return re.findByFemailLike(email);
	}


	@Override
	public List<SoilAnalysisEnitty> findsoilfarmer(String email) {
		
		return rsa.findBySemailLike(email);
	}


	@Override
	public List<TrainingFarmer> findfarmertraining(String email) {
		
		return rp.findByFemailLike(email);
	}


	@Override
	public void withdrawrequest(int id) {
		
		rsa.deleteById(id);
		
	}


	@Override
	public SoilAnalysisEnitty checksoildublicate(String email) {
		
		return rsa.findBySemail(email);
	}


	@Override
    public long countApprovedFarmer() {
        return fd.count();
    }


	


	


	


	


	

	


	

	


	

	

	

}
