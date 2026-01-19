

package it.spaceschool.util;

import it.spaceschool.dao.DAOFactory;
import it.spaceschool.model.Student;
import it.spaceschool.service.StudentService;

public class CodeSanityCheck {

    public static void main(String[] args) {

        // switch mode here to test
        DAOFactory.MODE = DAOFactory.Mode.MEMORY;
        // DAOFactory.MODE = DAOFactory.Mode.FILE_BINARY;
        // DAOFactory.MODE = DAOFactory.Mode.MYSQL;

        StudentService service =
                new StudentService(DAOFactory.createStudentDAO());

        Student s = new Student(
                "sanity1",
                "Sanity User",
                "sanity@mail.com",
                "1234"
        );
        s.setBirthDate("2000-01-01");

        service.register(s);

        Student logged =
                service.login("sanity@mail.com", "1234");

        service.enrollCourse(logged, "C-101");

        System.out.println("✅ SANITY CHECK PASSED");
    }
}