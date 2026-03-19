package StudentApplication;
import jakarta.persistence.*;


@Entity
@Table(name = "report_cards")
public class ReportCard {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private int m1;
	    private int m2;
	    private int m3;
	    private int total;
	    private double average;
	    private String grade;

	    @OneToOne
	    @JoinColumn(name = "student_id")
	    private Student student;

	    public ReportCard() {}

	    public void calculateResult() {
	        this.total = m1 + m2 + m3;
	        this.average = total / 3.0;

	        if (average >= 90) grade = "A";
	        else if (average >= 75) grade = "B";
	        else if (average >= 50) grade = "C";
	        else grade = "Fail";
	    }

	    public Long getId() { return id; }

	    public int getM1() { return m1; }
	    public void setM1(int m1) { this.m1 = m1; }

	    public int getM2() { return m2; }
	    public void setM2(int m2) { this.m2 = m2; }

	    public int getM3() { return m3; }
	    public void setM3(int m3) { this.m3 = m3; }

	    public int getTotal() { return total; }

	    public double getAverage() { return average; }

	    public String getGrade() { return grade; }

	    public Student getStudent() { return student; }
	    public void setStudent(Student student) { this.student = student; }
	}
}
