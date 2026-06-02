package com.phonix;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
//@Table(name="saleshierarchy")
@DiscriminatorValue(value="S")
public class SalesPerson extends Employee {
	
	@Column(name="commission")
	
	float commission;
	public SalesPerson()
	{
		
	}
	public SalesPerson(int v1,String v2,float v3,float v4)
	{
		super(v1,v2,v3);
		commission=v4;
	}
	public float getCommission() {
		return commission;
	}
	public void setCommission(float commission) {
		this.commission = commission;
	}

}
