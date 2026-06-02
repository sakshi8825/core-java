package com.phonix;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
//@Table(name="adminhierarchy")
@DiscriminatorValue(value="A")
public class Admin extends Employee {
	
	@Column(name="allowance")

	float allowance;
	public Admin() {
		
	}
	public Admin(int v1,String v2,float v3,float v4)
	{
		super(v1,v2,v3);
		allowance=v4;
	}
	public float getAllowance() {
		return allowance;
	}
	public void setAllowance(float allowance) {
		this.allowance = allowance;
	}
	

}
