package com.project4.BootRestAPI.model;

import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Component
@Entity
@Table(name = "Employee_table")
public class Employee {
	@Id
	@Column(name = "emp_id")
	private Long EId;
	@Column(name = "emp_name")
	private String EName;
	@Column(name = "emp_email")
	private String EEmail;
	@Column(name = "emp_phnoneno")
	private Long EPhoneNo;
	@Column(name = "emp_salary")
	private Double ESalary;
	public Employee() {
		super();
	}
	public Employee(Long eId, String eName, String eEmail, Long ePhoneNo, Double eSalary) {
		super();
		this.EId = EId;
		this.EName = EName;
		this.EEmail = EEmail;
		this.EPhoneNo = EPhoneNo;
		this.ESalary = ESalary;
	}
	public Long getEId() {
		return EId;
	}
	public void setEId(Long eId) {
		this.EId = EId;
	}
	public String getEName() {
		return EName;
	}
	public void setEName(String eName) {
		this.EName = EName;
	}
	public String getEEmail() {
		return EEmail;
	}
	public void setEEmail(String eEmail) {
		this.EEmail = EEmail;
	}
	public Long getEPhoneNo() {
		return EPhoneNo;
	}
	public void setEPhoneNo(Long ePhoneNo) {
		this.EPhoneNo = EPhoneNo;
	}
	public Double getESalary() {
		return ESalary;
	}
	public void setESalary(Double eSalary) {
		this.ESalary = ESalary;
	}
	@Override
	public String toString() {
		return "Employee [EId=" + EId + ", EName=" + EName + ", EEmail=" + EEmail + ", EPhoneNo=" + EPhoneNo
				+ ", ESalary=" + ESalary + "]";
	}
	
	
	
	
	
}