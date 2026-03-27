package com.cultiv;


import java.sql.Date;

import javax.persistence.*;

@Entity
@Table(name = "C8_ENQUIRY")
public class EnquiryEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    int id;
	
	private String fProduct;
	
	private String ftype;
	
	
	
    private String fname;
	
	private String fnumber;
	
	

	private String femail;
	
	private String fstate;
	
	private String fcity;
	
	private String fmessage;
	
	private String fprice;
	
	
	public String getFemail() {
		return femail;
	}

	public void setFemail(String femail) {
		this.femail = femail;
	}
	
	public String getFprice() {
		return fprice;
	}

	public void setFprice(String fprice) {
		this.fprice = fprice;
	}

	private Date dateout;



	public Date getDateout() {
		return dateout;
	}

	public void setDateout(Date dateout) {
		this.dateout = dateout;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFProduct() {
		return fProduct;
	}

	public void setFProduct(String fProduct) {
		this.fProduct = fProduct;
	}

	public String getFtype() {
		return ftype;
	}

	public void setFtype(String ftype) {
		this.ftype = ftype;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getFnumber() {
		return fnumber;
	}

	public void setFnumber(String fnumber) {
		this.fnumber = fnumber;
	}

	public String getFstate() {
		return fstate;
	}

	public void setFstate(String fstate) {
		this.fstate = fstate;
	}

	public String getFcity() {
		return fcity;
	}

	public void setFcity(String fcity) {
		this.fcity = fcity;
	}

	public String getFmessage() {
		return fmessage;
	}

	public void setFmessage(String fmessage) {
		this.fmessage = fmessage;
	}

	
    

	

	

	
	
}
