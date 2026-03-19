package Main.java.Project.StudentApplication;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor

public class Student {

        private Long Id;
        private String name;
        private String email;
        private int age;


}



}
