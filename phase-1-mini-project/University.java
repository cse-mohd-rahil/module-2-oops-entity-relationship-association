public class University{
	private int id;
	private String name;
	private String mailId;
	
	private College college;
	
	public University(){
	}
	
	public University(int id, String name, String mailId){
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
	public College getCollege(){
		return college;
	}
	public void setDepartment(College college){
		this.college=college;
	}
	public void displayUniversityInfo(){
		System.out.println("University Info");
		System.out.println("---------------");
		System.out.println("Id: "+getId());
		System.out.println("Name: "+getName());
		System.out.println("Mail Id: "+getMailId());
		System.out.println();
	}
	public void createCollege(College college){
		if(this.getCollege()==null && college!=null){
			this.setDepartment(college);
			System.out.println("A new College created!");
		}
		else{
			System.out.println("College not created!");
		}
	}
	public void readCollege(){
		if(this.getCollege()!=null){
			this.getCollege().displayCollegeInfo();
			System.out.println("College Details Displayed!");
		}
		else{
			System.out.println("College Details not displayed!");
		}
	}
	public void updateCollege(int id,String name,String mailId){
		if(id>0 && name!=null && mailId!=null){
			if(this.getCollege().getId()==id){
				this.getCollege().setName(name);
				this.getCollege().setMailId(mailId);
				System.out.println("College details updated!");
			}
			else{
				System.out.println("College details not updated!");
			}
		}
		else{
			System.out.println("Invalid data!");
		}
	}
	public void deleteCollege(int id){
		if(id>0){
			if(this.getCollege().getId()==id){
				this.setDepartment(null);
				System.out.println("College data deleted!");
			}
			else{
				System.out.println("College data not deleted!");
			}
		}
		else{
			System.out.println("Invalid data!");
		}
	}
	
}