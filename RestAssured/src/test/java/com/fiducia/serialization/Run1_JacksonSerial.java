package com.fiducia.serialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

@JsonPropertyOrder(value= {"status","projectName","teamSize","createdBy"})
@JsonIgnoreProperties(value= {"teamSize"},allowSetters = true)
@JsonInclude(JsonInclude.Include.NON_NULL)// to remove null values


class Project {  //POJO class(Plain old java object)
	@JsonProperty(value="project Name")
	private String projectName;
	private String createdBy;
	private String status;
	private int teamSize;
	
	public Project() {}
	public Project(String projectName, String createdBy, String status, int teamSize) {
		super();
		this.projectName = projectName;
		this.createdBy = createdBy;
		this.status = status;
		this.teamSize = teamSize;
	}
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public int getTeamSize() {
		return teamSize;
	}
	public void setTeamSize(int teamSize) {
		this.teamSize = teamSize;
	}
	
}


public class Run1_JacksonSerial {

	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		Project p =new Project("Jasmine", "Suravi", "Created", 20);
		
		ObjectMapper om= new ObjectMapper();
		om.writeValue(new File("./src/test/resources/project.json"), p);
		System.out.println("serialization");
	}
}
