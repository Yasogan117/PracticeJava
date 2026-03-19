package StudentApplication;
import jakarta.persistence.*;
@Entity
@Table(name = "students")
public class Entity {
	
	
	

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;
	    private int age;
	    private String gender;
	    private int stdClass;
	    private char section;

	    public Student() {}

	    public Student(String name, int age, String gender, int stdClass, char section) {
	        this.name = name;
	        this.age = age;
	        this.gender = gender;
	        this.stdClass = stdClass;
	        this.section = section;
	    }

	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public int getAge() { return age; }
	    public void setAge(int age) { this.age = age; }

	    public String getGender() { return gender; }
	    public void setGender(String gender) { this.gender = gender; }

	    public int getStdClass() { return stdClass; }
	    public void setStdClass(int stdClass) { this.stdClass = stdClass; }

	    public char getSection() { return section; }
	    public void setSection(char section) { this.section = section; }
	}
}
