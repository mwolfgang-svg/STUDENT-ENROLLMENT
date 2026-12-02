public class Course {
    private String courseType;
    private String className; 
    private String teach;
    private int classNum;
    
    public Course(String courseName, String course, String teacher, int classroomNum){
        this.className = courseName;
        this.courseType = course;
        this.teach = teacher;
        this.classNum = classroomNum;
    }

    public String getCourse(){
        return className;
    }

    public String getTeacherName(){
        return teach;
    }

    public String getCourseType(){
        return courseType;
    }
    
    public int getclassNum(){
        return classNum;
    }

    public String toString(){
        return className + " | " + courseType + " | " + teach + " | " + classNum;
    }
}
