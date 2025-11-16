package ua.onlinecourses.repository;

import ua.onlinecourses.model.Assignment;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AssignmentRepository extends GenericRepository<Assignment> {
    private static final Logger logger = Logger.getLogger(AssignmentRepository.class.getName());

    public AssignmentRepository() {
        super(Assignment::getIdentity , "Assignment");
    }

    public List<Assignment> sortByDueDate() {
        List<Assignment> allAssignments = getAll();
        allAssignments.sort(Assignment.BY_DUE_DATE);
        logger.log(Level.INFO, "Sorted Assignment by due date");
        return allAssignments;
    }

    public List<Assignment> sortByDueDateDesc() {
        List<Assignment> allAssignments = getAll();
        allAssignments.sort(Assignment.BY_DUE_DATE.reversed());
        logger.log(Level.INFO, "Sorted Assignment by due date (descending)");
        return allAssignments;
    }

    public List<Assignment> sortByMaxPoints() {
        List<Assignment> allAssignments = getAll();
        allAssignments.sort(Assignment.BY_MAX_POINTS);
        logger.log(Level.INFO, "Sorted Assignment by max points (descending)");
        return allAssignments;
    }

    public List<Assignment> sortByMark() {
        List<Assignment> allAssignments = getAll();
        allAssignments.sort(Assignment.BY_MARK);
        logger.log(Level.INFO, "Sorted Assignment by mark");
        return allAssignments;
    }

    public List<Assignment> sortByModuleAndDate() {
        List<Assignment> allAssignments = getAll();
        allAssignments.sort(Assignment.BY_MODULE_AND_DATE);
        logger.log(Level.INFO, "Sorted Assignment by module and due date");
        return allAssignments;
    }

    public List<Assignment> sortByModuleTitle() {
        List<Assignment> allAssignments = getAll();
        allAssignments.sort((a1, a2) -> a1.module().title().compareTo(a2.module().title()));
        logger.log(Level.INFO, "Sorted Assignment by module title using lambda");
        return allAssignments;
    }

    public List<Assignment> sortByMarkPointsDate() {
        List<Assignment> allAssignments = getAll();
        allAssignments.sort(
                Comparator.comparing(Assignment::mark)
                        .thenComparingInt(Assignment::maxPoints).reversed()
                        .thenComparing(Assignment::dueDate)
        );
        logger.log(Level.INFO, "Sorted Assignment by mark, max points (desc), and due date");
        return allAssignments;
    }


    public List<Assignment> sortNaturally() {
        List<Assignment> allAssignments = getAll();
        allAssignments.sort(null);
        logger.log(Level.INFO, "Sorted Assignment using natural order (Comparable)");
        return allAssignments;
    }
}