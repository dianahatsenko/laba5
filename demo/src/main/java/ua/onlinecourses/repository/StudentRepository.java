package ua.onlinecourses.repository;

import ua.onlinecourses.model.Student;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


public class StudentRepository extends GenericRepository<Student> {
    private static final Logger logger = Logger.getLogger(StudentRepository.class.getName());

    public StudentRepository() {
        super(Student::email, "Student");
    }

    public List<Student> sortByName() {
        List<Student> allStudents = getAll();
        allStudents.sort(Student.BY_NAME);
        logger.log(Level.INFO, "Sorted Student by lastName, firstName, and email (ascending)");
        return allStudents;
    }

    public List<Student> sortByNameDesc() {
        List<Student> allStudents = getAll();
        allStudents.sort(Student.BY_NAME_DESC);
        logger.log(Level.INFO, "Sorted Student by lastName (desc), firstName, and email");
        return allStudents;
    }

    public List<Student> sortByEnrollmentDate() {
        List<Student> allStudents = getAll();
        allStudents.sort(Student.BY_ENROLLMENT_DATE);
        logger.log(Level.INFO, "Sorted Student by enrollment date");
        return allStudents;
    }

    public List<Student> sortByEnrollmentDateDesc() {
        List<Student> allStudents = getAll();
        allStudents.sort(Student.BY_ENROLLMENT_DATE.reversed());
        logger.log(Level.INFO, "Sorted Student by enrollment date (descending)");
        return allStudents;
    }

    public List<Student> sortByEmailLength() {
        List<Student> allStudents = getAll();
        allStudents.sort((s1, s2) -> Integer.compare(s1.email().length(), s2.email().length()));
        logger.log(Level.INFO, "Sorted Student by email length using lambda");
        return allStudents;
    }


    public List<Student> sortByFirstName() {
        List<Student> allStudents = getAll();
        allStudents.sort(Comparator.comparing(Student::firstName));
        logger.log(Level.INFO, "Sorted Student by firstName using method reference");
        return allStudents;
    }
}