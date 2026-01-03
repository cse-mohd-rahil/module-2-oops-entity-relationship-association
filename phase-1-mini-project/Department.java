public class Department{
	private int id;
	private String name;
	private String mailId;
	
	//Department HAS-A student
	private Student student;
	
	public Department(){
	}
	
	public Department(int id, String name, String mailId){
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
	public Student getStudent(){
		return student;
	}
	public void setStudent(Student student){
		this.student=student;
	}
	public void displayDepartmentInfo(){
		System.out.println("Department Info");
		System.out.println("---------------");
		System.out.println("Id: "+getId());
		System.out.println("Name: "+getName());
		System.out.println("Mail Id: "+getMailId());
		System.out.println();
	}
	public void createStudent(Student student){
		if(this.getStudent()==null && student!=null){
			this.setStudent(student);
			System.out.println("A new student created!");
		}
		else{
			System.out.println("Student not created!");
		}
	}
	public void readStudent(){
		if(this.getStudent()!=null){
			this.getStudent().displayStudentInfo();
			System.out.println("Student Details Displayed!");
		}
		else{
			System.out.println("Student Details not displayed!");
		}
	}
	public void updateStudent(int id,String name,String mailId,long contactNumber){
		if(id>0 && name!=null && mailId!=null){
			if(this.getStudent().getId()==id){
				this.getStudent().setName(name);
				this.getStudent().setMailId(mailId);
				this.getStudent().setContactNumber(contactNumber);
				System.out.println("Student details updated!");
			}
			else{
				System.out.println("Student details not updated!");
			}
		}
		else{
			System.out.println("Invalid data!");
		}
	}
	public void deleteStudent(int id){
		if(id>0){
			if(this.getStudent().getId()==id){
				this.setStudent(null);
				System.out.println("Student data deleted!");
			}
			else{
				System.out.println("Student data not deleted!");
			}
		}
		else{
			System.out.println("Invalid data!");
		}
	}
	
}