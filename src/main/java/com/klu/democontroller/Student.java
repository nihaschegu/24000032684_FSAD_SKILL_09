package com.klu.democontroller;

public class Student {
	private String name;
	private String fname;
	private String add;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getFname() {
		return fname;
	}
	public void setFname(String fname) {
		this.fname = fname;
	}
	public String getAdd() {
		return add;
	}
	public void setAdd(String add) {
		this.add = add;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", fname=" + fname + ", add=" + add + "]";
	}
	   
     }
   
