package StudentReportApplication.Service;

public interface ReportCardService {
	void getAllReportCard();
	
	void getAllReportCard(int rollno);
	
	void getAllReportCard(String name,int rollno);
	
	void addNewReportCard();
	
	void editReportCard();
	
	void deleteReportCard();

}
