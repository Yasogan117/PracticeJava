package StudentReportApplication.Service;

public interface StudentService {
	
	void getAllStudent();
	
	void getAllStudent(String year);
	
	void getAllStudent(String year,int std);
	
	void addnNewStudent();
	
	void editStudent();
	
	void deleteStudent(int rollno);

}
