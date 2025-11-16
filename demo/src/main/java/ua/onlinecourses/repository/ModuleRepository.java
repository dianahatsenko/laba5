package ua.onlinecourses.repository;

import ua.onlinecourses.model.myModule;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ModuleRepository extends GenericRepository<myModule> {
    private static final Logger logger = Logger.getLogger(ModuleRepository.class.getName());

    public ModuleRepository() {
        super(myModule::getFullName, "Module");
    }

    public List<myModule> sortByTitle() {
        List<myModule> allModules = getAll();
        allModules.sort(myModule.BY_TITLE);
        logger.log(Level.INFO, "Sorted Module by title");
        return allModules;
    }

    public List<myModule> sortByContent() {
        List<myModule> allModules = getAll();
        allModules.sort(myModule.BY_CONTENT);
        logger.log(Level.INFO, "Sorted Module by content");
        return allModules;
    }

    public List<myModule> sortByContentLength() {
        List<myModule> allModules = getAll();
        allModules.sort(myModule.BY_CONTENT_LENGTH);
        logger.log(Level.INFO, "Sorted Module by content length");
        return allModules;
    }

    public List<myModule> sortByTitleLength() {
        List<myModule> allModules = getAll();
        allModules.sort((m1, m2) -> {
            int lengthCompare = Integer.compare(m1.title().length(), m2.title().length());
            return lengthCompare != 0 ? lengthCompare : m1.title().compareTo(m2.title());
        });
        logger.log(Level.INFO, "Sorted Module by title length using lambda");
        return allModules;
    }


    public List<myModule> sortByTotalLength() {
        List<myModule> allModules = getAll();
        allModules.sort(
                Comparator.comparingInt((myModule m) -> m.title().length() + m.content().length())
                        .thenComparing(myModule::title)
        );
        logger.log(Level.INFO, "Sorted Module by total length (title + content)");
        return allModules;
    }

    public List<myModule> sortNaturally() {
        List<myModule> allModules = getAll();
        allModules.sort(null);
        logger.log(Level.INFO, "Sorted Module using natural order (Comparable)");
        return allModules;
    }
}