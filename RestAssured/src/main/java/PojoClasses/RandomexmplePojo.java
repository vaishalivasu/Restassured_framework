package PojoClasses;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

 class RunnerClass {
	private String projectName;
	private String pStatus;
	private List<String> members;
	private List<Projectmanager> Projectmanager;
	
	public RunnerClass(String projectName, String pStatus, List<String> members, List<Projectmanager> a) {
		super();
		this.projectName = projectName;
		this.pStatus = pStatus;
		this.members = members;
		this.Projectmanager = a;
	}
	
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public String getpStatus() {
		return pStatus;
	}
	public void setpStatus(String pStatus) {
		this.pStatus = pStatus;
	}
	public List<String> getMembers() {
		return members;
	}
	public void setMembers(List<String> members) {
		this.members = members;
	}
	public List<Projectmanager> getPm() {
		return Projectmanager;
	}
	public void setPm(List<Projectmanager> pm) {
		this.Projectmanager = pm;
	}	
}

 class Projectmanager{
	 private String name;
	 private String id;
	public Projectmanager(String name, String id) {
		super();
		this.name = name;
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	
	 @Override
	    public String toString() {
	       return "{\n\t\"name\" : \"" + name + "\",\n\t\"id\" : \"" + id + "\"\n}";
		// return "{name='" + name + "', id='" + id + "'}";
	    }
	 
 }
 
 public class RandomexmplePojo{
	 public static void main(String[] args) {
		 List<String> al = new ArrayList<String>();
		 al.add("abc");
		 al.add("xyz");
		
		 Projectmanager p = new Projectmanager("abc", "TP12") ;
		 Projectmanager p1 = new Projectmanager("xyz", "TP23");
		 
		 List<Projectmanager> a = new ArrayList<Projectmanager>();
		 a.add(p);
		 a.add(p1);
		
		 System.out.println(Arrays.toString(a.toArray()));
		 
		 RunnerClass r = new RunnerClass("P1", "Created", al, a);
		 
	}
	
	 
	 
 }