package ua.onlinecourses;

import ua.onlinecourses.model.*;
import ua.onlinecourses.repository.*;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        StudentRepository studentRepo = new StudentRepository();

        Student stud1 = new Student("Олександр", "Кушнір", "alex.kyshnir@chnu.edu.ua", LocalDate.of(2023, 9, 1));
        Student stud2 = new Student("Марія", "Мороз", "maria.moroz@chnu.edu.ua", LocalDate.of(2023, 9, 5));
        Student stud3 = new Student("Іван", "Данилюк", "ivan.danulyk@chnu.edu.ua", LocalDate.of(2023, 9, 3));
        Student stud4 = new Student("Анна", "Іванова", "anna.ivanova@chnu.edu.ua", LocalDate.of(2023, 9, 2));
        Student stud5 = new Student("Дмитро", "Яремія", "dmytro.yeremia@chnu.edu.ua", LocalDate.of(2023, 9, 10));

        studentRepo.add(stud1);
        studentRepo.add(stud2);
        studentRepo.add(stud3);
        studentRepo.add(stud4);
        studentRepo.add(stud5);

        System.out.println("Студенти:");
        for (Student s : studentRepo.getAll()) {
            System.out.println(s.firstName() + " " + s.lastName() + " - " + s.email());
        }

        System.out.println("\nСортування за прізвищем:");
        List<Student> sorted = studentRepo.sortByName();
        for (Student s : sorted) {
            System.out.println(s.lastName() + " " + s.firstName());
        }

        System.out.println("\nСортування за датою:");
        List<Student> byDate = studentRepo.sortByEnrollmentDate();
        for (Student s : byDate) {
            System.out.println(s.firstName() + " " + s.lastName() + " - " + s.enrollmentDate());
        }

        System.out.println("\n\n");

        CourseRepository courseRepo = new CourseRepository();

        Course c1 = new Course("Програмування Java", "Основи Java", 5, LocalDate.of(2025, 1, 15));
        Course c2 = new Course("Структури даних", "Алгоритми", 5, LocalDate.of(2025, 2, 1));
        Course c3 = new Course("Веб-розробка", "HTML та CSS", 4, LocalDate.of(2025, 1, 20));
        Course c4 = new Course("Бази даних", "SQL основи", 5, LocalDate.of(2025, 3, 1));

        courseRepo.add(c1);
        courseRepo.add(c2);
        courseRepo.add(c3);
        courseRepo.add(c4);

        System.out.println("Курси:");
        for (Course c : courseRepo.getAll()) {
            System.out.println(c.title() + " - " + c.credits() + " кредитів");
        }

        System.out.println("\nЗа кредитами:");
        List<Course> byCredits = courseRepo.sortByCredits();
        for (Course c : byCredits) {
            System.out.println(c.title() + " - " + c.credits());
        }

        System.out.println("\nЗа датою початку:");
        List<Course> byStartDate = courseRepo.sortByStartDate();
        for (Course c : byStartDate) {
            System.out.println(c.title() + " - " + c.startDate());
        }

        System.out.println("\n\n");

        InstructorRepository instrRepo = new InstructorRepository();

        Instructor i1 = new Instructor("Олександр", "Марченко", 23);
        Instructor i2 = new Instructor("Марія", "Заєць", 30);
        Instructor i3 = new Instructor("Іван", "Коваль", 15);

        instrRepo.add(i1);
        instrRepo.add(i2);
        instrRepo.add(i3);

        System.out.println("Інструктори:");
        for (Instructor i : instrRepo.getAll()) {
            System.out.println(i.firstName() + " " + i.lastName() + " - рівень " + i.expertise());
        }

        System.out.println("\nЗа експертизою:");
        List<Instructor> byExp = instrRepo.sortByExpertise();
        for (Instructor i : byExp) {
            System.out.println(i.lastName() + " - " + i.expertise());
        }

        System.out.println("\n\n");

        // модулі
        ModuleRepository modRepo = new ModuleRepository();

        myModule m1 = new myModule("Вступ до Java", "Основні концепції ООП");
        myModule m2 = new myModule("Колекції", "List, Set, Map");
        myModule m3 = new myModule("Потоки вводу-виводу", "IO Streams");

        modRepo.add(m1);
        modRepo.add(m2);
        modRepo.add(m3);

        System.out.println("Модулі:");
        for (myModule m : modRepo.getAll()) {
            System.out.println(m.title());
        }

        System.out.println("\nЗа назвою:");
        List<myModule> byTitle = modRepo.sortByTitle();
        for (myModule m : byTitle) {
            System.out.println(m.title());
        }

        System.out.println("\n\n");

        // завдання
        AssignmentRepository assignRepo = new AssignmentRepository();

        Assignment a1 = new Assignment(m1, LocalDate.of(2025, 5, 10), 100, Mark.EXCELLENT);
        Assignment a2 = new Assignment(m2, LocalDate.of(2025, 5, 15), 80, Mark.GOOD);
        Assignment a3 = new Assignment(m3, LocalDate.of(2025, 5, 5), 90, Mark.PASSED);

        assignRepo.add(a1);
        assignRepo.add(a2);
        assignRepo.add(a3);

        System.out.println("Завдання:");
        for (Assignment a : assignRepo.getAll()) {
            System.out.println(a.module().title() + " - дедлайн: " + a.dueDate() + ", бали: " + a.maxPoints());
        }

        System.out.println("\nЗа дедлайном:");
        List<Assignment> byDue = assignRepo.sortByDueDate();
        for (Assignment a : byDue) {
            System.out.println(a.dueDate() + " - " + a.module().title());
        }

        System.out.println("\nЗа балами:");
        List<Assignment> byPoints = assignRepo.sortByMaxPoints();
        for (Assignment a : byPoints) {
            System.out.println(a.maxPoints() + " балів - " + a.module().title());
        }
    }
}