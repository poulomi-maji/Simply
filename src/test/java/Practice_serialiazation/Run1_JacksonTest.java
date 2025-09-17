package Practice_serialiazation;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

class Project{
	
	private String projectName;
	private String createdBy;
	private int teamSize;
	private String status;
	private Project() {}
	public Project(String projectName, String createdBy, int teamSize, String status) {
		super();
		this.projectName = projectName;
		this.createdBy = createdBy;
		this.teamSize = teamSize;
		this.status = status;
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
	public int getTeamSize() {
		return teamSize;
	}
	public void setTeamSize(int teamSize) {
		this.teamSize = teamSize;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	                                     //POJO class[Plain old java Object]
}

public class Run1_JacksonTest {
	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		Project pObj = new Project("Orange", "Poulomi", 10, "Created");
		ObjectMapper ObjM = new ObjectMapper();
		ObjM.writeValue(new File("./project.json"), pObj);
		System.out.println("=====End=====");
		
		
	}

}
