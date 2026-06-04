package GenericResponsitory;

public class Course {
    private String coursename;

    public Course(String coursename) {
        this.coursename = coursename;
    }

    @Override
    public String toString() {
        return "Course{" +
                "coursename='" + coursename + '\'' +
                '}';
    }
}
