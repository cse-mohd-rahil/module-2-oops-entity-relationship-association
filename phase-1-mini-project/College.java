public class College{
	private int id;
	private String name;
	private String mailId;
	
	private Department department;
	
	public College(){
	}
	
	public College(int id, String name, String mailId){
		this.id=id;
		this.name=name;
		this.mailId=mailId;
	}
	public int getId(){
		return id;
	}
	public void setId(int id){
		this.id=id;
	}
	public String getName(){
		return name;
	}
	public void setName(String name){
		this.name=name;
	}
	public String getMailId(){
		return mailId;
	}
	public void setMailId(String mailId){
		this.mailId=mailId;
	}
	public Department getDepartment(){
		return department;
	}
	public void setDepartment(Department department){
		this.department=department;
	}
	public void displayCollegeInfo(){
		System.out.println("College Info");
		System.out.println("---------------");
		System.out.println("Id: "+getId());
		System.out.println("Name: "+getName());
		System.out.println("Mail Id: "+getMailId());
		System.out.println();
	}
	public void createDepartment(Department department){
		if(this.getDepartment()==null && department!=null){
			this.setDepartment(department);
			System.out.println("A new Department created!");
		}
		else{
			System.out.println("Department not created!");
		}
	}
	public void readDepartment(){
		if(this.getDepartment()!=null){
			this.getDepartment().displayDepartmentInfo();
			System.out.println("Department Details Displayed!");
		}
		else{
			System.out.println("Department Details not displayed!");
		}
	}
	public void updateDepartment(int id,String name,String mailId){
		if(id>0 && name!=null && mailId!=null){
			if(this.getDepartment().getId()==id){
				this.getDepartment().setName(name);
				this.getDepartment().setMailId(mailId);
				System.out.println("Department details updated!");
			}
			else{
				System.out.println("Department details not updated!");
			}
		}
		else{
			System.out.println("Invalid data!");
		}
	}
	public void deleteDepartment(int id){
		if(id>0){
			if(this.getDepartment().getId()==id){
				this.setDepartment(null);
				System.out.println("Department data deleted!");
			}
			else{
				System.out.println("Department data not deleted!");
			}
		}
		else{
			System.out.println("Invalid data!");
		}
	}
	
}