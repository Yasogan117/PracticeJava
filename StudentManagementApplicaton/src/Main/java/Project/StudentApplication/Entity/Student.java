package Main.java.Project.StudentApplication.Entity;

	import jakarta.persistence.*;
	import lombok.AllArgsConstructor;
	import lombok.Data;
	import lombok.NoArgsConstructor;

	@Entity
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	@Table(name="students")
	public class Student {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long Id;

	    @Column(nullable = false)
	    private String name;

	    @Column(nullable = false , unique = true)
	    private String email;

	    private int age;


	}


}
