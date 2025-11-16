package ua.onlinecourses.repository;

import ua.onlinecourses.model.Course;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CourseRepository extends GenericRepository<Course> {
    private static final Logger logger = Logger.getLogger(CourseRepository.class.getName());

    public CourseRepository() {
        super(Course::getFullName, "Course");
    }

    public List<Course> sortByTitle() {
        List<Course> allCourses = getAll();
        allCourses.sort(Course.BY_TITLE);
        logger.log(Level.INFO, "Sorted Course by title");
        return allCourses;
    }


    public List<Course> sortByCredits() {
        List<Course> allCourses = getAll();
        allCourses.sort(Course.BY_CREDITS);
        logger.log(Level.INFO, "Sorted Course by credits");
        return allCourses;
    }

    public List<Course> sortByCreditsDesc() {
        List<Course> allCourses = getAll();
        allCourses.sort(Course.BY_CREDITS.reversed());
        logger.log(Level.INFO, "Sorted Course by credits (descending)");
        return allCourses;
    }

    public List<Course> sortByStartDate() {
        List<Course> allCourses = getAll();
        allCourses.sort(Course.BY_START_DATE);
        logger.log(Level.INFO, "Sorted Course by start date");
        return allCourses;
    }

    public List<Course> sortByDescription() {
        List<Course> allCourses = getAll();
        allCourses.sort((c1, c2) -> c1.description().compareTo(c2.description()));
        logger.log(Level.INFO, "Sorted Course by description using lambda");
        return allCourses;
    }

    public List<Course> sortByCreditsAndDate() {
        List<Course> allCourses = getAll();
        allCourses.sort(
                Comparator.comparingInt(Course::credits).reversed()
                        .thenComparing(Course::startDate)
        );
        logger.log(Level.INFO, "Sorted Course by credits and start date");
        return allCourses;
    }
}