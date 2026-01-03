class JavaApplication{
	public static void execution(){
		
		Project project=new Project(1,"E-Commerce","Java-based Web Application");
		
		Student student=new Student(1,"Raj","raj@gmail.com", 9876543210l);

		Department department=new Department(1,"CSE","cse@lpu.in");
		
		College college=new College(12,"LPU","lpu@gmail.com");
		
		University university=new University(321,"Punjab University","pu@gmail.com");
		
		
		//Student will create a new project
		student.createProject(project);
		
		//Student will read the existing project
		student.readProject();
		
		//Student will update existing project
		student.updateProject(1,"Railway Reservation System","JavaScript-based Web Application");
		
		//Student will delete the existing project
		student.deleteProject(1);
		
		department.createStudent(student);
		department.readStudent();
		department.updateStudent(1,"Swayam","swayam@gmail.com",9876543211l);
		department.deleteStudent(1);
		
		college.createDepartment(department);
		college.readDepartment();
		college.updateDepartment(1,"ECE","ece@lpu.in");
		college.deleteDepartment(1);
		
		university.createCollege(college);
		university.readCollege();
		university.updateCollege(1,"National University", "nu@gmail.com");
		university.deleteCollege(1);
		
		
		university.displayUniversityInfo();

	}
}