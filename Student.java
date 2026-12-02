public class Student {
    private String firstName;
    private String lastName;
    private int gradYear;
    private Course course1;
    private Course course2;
    private Course course3;
    private Course course4;
    private Course course5;

    public Student(String firstName, String lastName, int gradYear, Course course1, Course course2, Course course3, Course course4, Course course5){
        this.firstName = firstName;
        this.lastName = lastName;
        this.gradYear = gradYear;

        this.course1 = course1;
        this.course2 = course2;
        this.course3 = course3;
        this.course4 = course4;
        this.course5 = course5;
    }

       public boolean isEnrolledIn(Course course) {
        if (course1 == course) {
            return true;
        }
        if (course2 == course) {
            return true;
        }
        if (course3 == course) {
            return true;
        }
        if (course4 == course) {
            return true;
        }
        if (course5 == course) {
            return true;
        }

        return false;
    }

      public static boolean takesSubject(Student student, String subject) {
        if (student.course1.getCourseType().equals(subject)) {
            return true;
        }
        if (student.course2.getCourseType().equals(subject)) {
            return true;
        }
        if (student.course3.getCourseType().equals(subject)) {
            return true;
        }
        if (student.course4.getCourseType().equals(subject)) {
            return true;
        }
        if (student.course5.getCourseType().equals(subject)) {
            return true;
        }

        return false;
    }
    
    public String toString(){
        return firstName + " " + lastName + " (Class of " + gradYear + ")\n" + course1 + "\n" + course2 + "\n" + course3 + "\n" + course4 + "\n" + course5 + "\n";
    }
}
