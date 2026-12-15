// Separated interface into its own file
public interface Enrollable {
    boolean addCourse(String code, int units);
    boolean removeCourse(String code);
}

