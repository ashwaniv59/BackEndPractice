package practice_ser_deser;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;




@JsonPropertyOrder(
		value= {
				"projectName",
				"createdBy",
				"status",
				"teamSize"
				
		}
		)
@JsonIgnoreProperties(
		value= {
				"teamSize"
		}
		)
class Project{//POJO Class (Plain old java Object]

	@JsonProperty(value="created By")
	private String createdBy;
	private String teamSize;
	private String staus;	
	private String projectName;
	
	public Project(String projectName, String createdBy, String teamSize, String staus) {
	super();
	this.projectName = projectName;
	this.createdBy = createdBy;
	this.teamSize = teamSize;
	this.staus = staus;
}
	public Project() {
		
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getTeamSize() {
		return teamSize;
	}

	public void setTeamSize(String teamSize) {
		this.teamSize = teamSize;
	}

	public String getStaus() {
		return staus;
	}

	public void setStaus(String staus) {
		this.staus = staus;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	
}

public class Run3JacsonSerTest {
	
	public static void main(String[] args) throws Throwable, DatabindException, IOException {
		Project pObj=new Project("Orange","Any","0","Created");
		ObjectMapper oMap=new ObjectMapper();
		oMap.writeValue(new File("./project.json"), pObj);
		System.out.println("END");
	}
}
                                                                                                                    