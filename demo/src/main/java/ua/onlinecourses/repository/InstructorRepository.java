package ua.onlinecourses.repository;

import ua.onlinecourses.model.Instructor;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


public class InstructorRepository extends GenericRepository<Instructor> {
    private static final Logger logger = Logger.getLogger(InstructorRepository.class.getName());

    public InstructorRepository() {
        super(Instructor::getFullName, "Instructor");
    }

    public List<Instructor> sortByExpertise() {
        List<Instructor> allInstructors = getAll();
        allInstructors.sort(Instructor.BY_EXPERTISE);
        logger.log(Level.INFO, "Sorted Instructor by expertise level (descending)");
        return allInstructors;
    }


    public List<Instructor> sortByLastName() {
        List<Instructor> allInstructors = getAll();
        allInstructors.sort(Instructor.BY_LAST_NAME);
        logger.log(Level.INFO, "Sorted Instructor by lastName and firstName");
        return allInstructors;
    }

    public List<Instructor> sortByFirstName() {
        List<Instructor> allInstructors = getAll();
        allInstructors.sort(Instructor.BY_FIRST_NAME);
        logger.log(Level.INFO, "Sorted Instructor by firstName and lastName");
        return allInstructors;
    }


    public List<Instructor> sortByLastNameLength() {
        List<Instructor> allInstructors = getAll();
        allInstructors.sort((i1, i2) -> {
            int lengthCompare = Integer.compare(i1.lastName().length(), i2.lastName().length());
            if (lengthCompare != 0) {
                return lengthCompare;
            }
            return i1.lastName().compareTo(i2.lastName());
        });
        logger.log(Level.INFO, "Sorted Instructor by lastName length using lambda");
        return allInstructors;
    }


    public List<Instructor> sortByExpertiseAndName() {
        List<Instructor> allInstructors = getAll();
        allInstructors.sort(
                Comparator.comparingInt(Instructor::expertise).reversed()
                        .thenComparing(Instructor::lastName)
                        .thenComparing(Instructor::firstName)
        );
        logger.log(Level.INFO, "Sorted Instructor by expertise (desc) and name");
        return allInstructors;
    }
}