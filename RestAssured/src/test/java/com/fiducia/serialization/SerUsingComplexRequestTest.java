package com.fiducia.serialization;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

 class Pro {
	private String projectName;
	private String status;
	private int teamsize;
	private List<String> teamMember;
	private ProjectManager pobj;
	
	public Pro() {	}
	public Pro(String projectName, String status, int teamsize, List<String> teamMember, ProjectManager pobj) {
		super();
		this.projectName = projectName;
		this.status = status;
		this.teamsize = teamsize;
		this.teamMember = teamMember;
		this.pobj = pobj;
	}
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public int getTeamsize() {
		return teamsize;
	}
	public void setTeamsize(int teamsize) {
		this.teamsize = teamsize;
	}
	public List<String> getTeamMember() {
		return teamMember;
	}
	public void setTeamMember(List<String> teamMember) {
		this.teamMember = teamMember;
	}
	public ProjectManager getPobj() {
		return pobj;
	}
	public void setPobj(ProjectManager pobj) {
		this.pobj = pobj;
	}
}
 
  class ProjectManager {
	 private String name;
	 private String empId;
	 
	public ProjectManager() {}
	public ProjectManager(String name, String empId) {
		super();
		this.name = name;
		this.empId = empId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	} 
 }
  
  public class SerUsingComplexRequestTest {
	  public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
				List<String> l= new ArrayList<String>();
				l.add("John");
				l.add("David");
				
		ProjectManager pm= new ProjectManager("Jacks", "ty01");
				
	Pro p = new Pro("Jasmine", "created", 10, l, pm);
	ObjectMapper om= new ObjectMapper();
	om.writeValue(new File("./src/test/resources/complexrequest.json"), p);
	System.out.println("end");
	}
  }

