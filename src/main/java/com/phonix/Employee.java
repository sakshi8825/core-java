package com.phonix;


import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

@Entity
@Table(name="emp")
@Inheritance(strategy=InheritanceType.SINGLE_TABLE)

@DiscriminatorColumn(name="emptype")
@DiscriminatorValue(value="E")
public abstract class Employee {
	@Id
	@Column(name="empid")
	int empId;
	@Column(name="empname")
	String empName;
	@Column(name="salary")
	float basicSal;
	
	public Employee()
	{
		
	}
	public Employee(int v1,String v2,float v3)
	{
		empId=v1;
		empName=v2;
		basicSal=v3;
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public float getBasicSal() {
		return basicSal;
	}
	public void setBasicSal(float basicSal) {
		this.basicSal = basicSal;
	}
	
	

}
