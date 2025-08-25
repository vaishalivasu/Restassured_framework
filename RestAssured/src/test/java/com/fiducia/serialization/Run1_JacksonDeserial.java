package com.fiducia.serialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Run1_JacksonDeserial {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		ObjectMapper om = new ObjectMapper();
		Project proj = om.readValue(new File("./src/test/resources/project.json"), Project.class);
		
		
		System.out.println(proj.getCreatedBy());
		System.out.println(proj.getProjectName());
		System.out.println(proj.getStatus());
		System.out.println(proj.getTeamSize());
	}

}
