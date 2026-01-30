package com.kodnest.hql;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Mentor {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	int mid;
@Column
	String mname;
@Column
	int mage;
@Column
	String mgender;
@Column
	String msubject;
@Column
	int mexperience;
	
	public Mentor() {
		
	}

	public Mentor(int mid, String mname, int mage, String mgender, String msubject, int mexperience) {
		super();
		this.mid = mid;
		this.mname = mname;
		this.mage = mage;
		this.mgender = mgender;
		this.msubject = msubject;
		this.mexperience = mexperience;
	}

	public Mentor(String mname, int mage, String mgender, String msubject, int mexperience) {
		super();
		this.mname = mname;
		this.mage = mage;
		this.mgender = mgender;
		this.msubject = msubject;
		this.mexperience = mexperience;
	}

	public int getMid() {
		return mid;
	}

	public void setMid(int mid) {
		this.mid = mid;
	}

	public String getMname() {
		return mname;
	}

	public void setMname(String mname) {
		this.mname = mname;
	}

	public int getMage() {
		return mage;
	}

	public void setMage(int mage) {
		this.mage = mage;
	}

	public String getMgender() {
		return mgender;
	}

	public void setMgender(String mgender) {
		this.mgender = mgender;
	}

	public String getMsubject() {
		return msubject;
	}

	public void setMsubject(String msubject) {
		this.msubject = msubject;
	}

	public int getMexperience() {
		return mexperience;
	}

	public void setMexperience(int mexperience) {
		this.mexperience = mexperience;
	}

	@Override
	public String toString() {
		return "Mentor [mid=" + mid + ", mname=" + mname + ", mage=" + mage + ", mgender=" + mgender + ", msubject="
				+ msubject + ", mexperience=" + mexperience + "]";
	}
	
	
}
