package com.phonix;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
//@Table(name="hrhierarchy")
@DiscriminatorValue(value="H")
public class HumanResource extends Employee {
	@Column(name="incentive")
	
	float incentive;
	
	public HumanResource()
	{
		
	}
	public HumanResource(int v1,String v2,float v3,float v4)
	{
		super(v1,v2,v3);
		incentive=v4;
		
	}
	public float getIncentive() {
		return incentive;
	}
	public void setIncentive(float incentive) {
		this.incentive = incentive;
	}

}
