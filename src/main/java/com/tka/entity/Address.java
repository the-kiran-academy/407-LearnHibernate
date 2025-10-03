package com.tka.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Address {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int aid;
	private String location;
	private String taluka;
	private String district;

	public Address() {
		// TODO Auto-generated constructor stub
	}

	public Address(String location, String taluka, String district) {
		super();

		this.location = location;
		this.taluka = taluka;
		this.district = district;
	}

	public Address(int aid, String location, String taluka, String district) {
		super();
		this.aid = aid;
		this.location = location;
		this.taluka = taluka;
		this.district = district;
	}

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getTaluka() {
		return taluka;
	}

	public void setTaluka(String taluka) {
		this.taluka = taluka;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}
	
	

}
