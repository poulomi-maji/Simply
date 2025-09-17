package Practice_serialiazation;


import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

 class Project1 {

		  
		   String projectName;	   
		   String projectstatus;
		   int teamSize;
		   List<String> teamMember;
		   ProjectManager projectManager;
		   
		    public Project1(String projectName, String projectstatus, int teamSize, List<String> teamMember,
				ProjectManager projectManager) {
			super();
			this.projectName = projectName;
			this.projectstatus = projectstatus;
			this.teamSize = teamSize;
			this.teamMember = teamMember;
			this.projectManager = projectManager;
		}
		
		    public Project1(String string, String string2, int i, String string3) {
				// TODO Auto-generated constructor stub
			}

			public void setProjectName(String projectName) {
		        this.projectName = projectName;
		    }
		    public String getProjectName() {
		        return projectName;
		    }
		    
		    public void setProjectstatus(String projectstatus) {
		        this.projectstatus = projectstatus;
		    }
		    public String getProjectstatus() {
		        return projectstatus;
		    }
		    
		    public void setTeamSize(int teamSize) {
		        this.teamSize = teamSize;
		    }
		    public int getTeamSize() {
		        return teamSize;
		    }
		    
		    public void setTeamMember(List<String> teamMember) {
		        this.teamMember = teamMember;
		    }
		    public List<String> getTeamMember() {
		        return teamMember;
		    }
		    
		    public void setProje4ctManager(ProjectManager proje4ctManager) {
		        this.projectManager = proje4ctManager;
		    }
		    public ProjectManager getProje4ctManager() {
		        return projectManager;
		    }
		    
		}


	 			class ProjectManager {

				 String name;
				 String empID;

			public ProjectManager(String name, String empID) {
					super();
					this.name = name;
					this.empID = empID;
				}
			public void setName(String name) {
				this.name = name;
			}
			public String getName() {
				return name;
			}
		
			public void setEmpID(String empID) {
				this.empID = empID;
			}
			public String getEmpID() {
				return empID;
			}
		
			 	}
	 

public class Run3_POJO_Class {

	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		
		List<String> lst = new ArrayList<String>();
		lst.add("Jhon");
		lst.add("devid");
		lst.add("Stev");
		
		ProjectManager pM = new ProjectManager("sagar","tp01");
		
		Project1 projectObj = new Project1("Deepak", "created", 10, lst,pM);
		
		//System.out.println(projectObj.projectName);
		ObjectMapper objM = new ObjectMapper();
		objM.writeValue(new File("./Project1.json"),projectObj);
		
		
 
	}

}
