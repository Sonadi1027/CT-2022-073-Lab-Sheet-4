package q5;

public class Q5 {
    private String lecturerName;
    private String courseTeaching;

    public String getLecturerName() {
        return lecturerName;
    }

    public String getCourseTeaching() {
        return courseTeaching;
    }

    public void setLecturerName(String lecturerName) {
        this.lecturerName = lecturerName;
    }

    public void setCourseTeaching(String courseTeaching) {
        this.courseTeaching = courseTeaching;
    }
}

class Course {

    private String courseName;
    private String courseCode;

    private Lecturer lecturer;

    public String getCourseName() {
        return courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer;
    }
}

class Student {

    private String studentName;
    private String degreeName;
    private String courseFollowing;

    public String getStudentName() {
        return studentName;
    }

    public String getDegreeName() {
        return degreeName;
    }

    public String getCourseFollowing() {
        return courseFollowing;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setDegreeName(String degreeName) {
        this.degreeName = degreeName;
    }

    public void setCourseFollowing(String courseFollowing) {
        this.courseFollowing = courseFollowing;
    }
}

public class Q5 {

    public static void main(String[] args) {

        Lecturer lec = new Lecturer();
        lec.setLecturerName("Dr. Silva");
        lec.setCourseTeaching("Java Programming");

        Course course = new Course();
        course.setCourseName("OOP");
        course.setCourseCode("ICT101");
        course.setLecturer(lec);

        Student stu = new Student();
        stu.setStudentName("Nimal");
        stu.setDegreeName("BICT");
        stu.setCourseFollowing("OOP");

        System.out.println("Course Name: "
                + course.getCourseName());

        System.out.println("Course Code: "
                + course.getCourseCode());

        System.out.println("Lecturer Name: "
                + course.getLecturer().getLecturerName());

        System.out.println("Course Teaching: "
                + course.getLecturer().getCourseTeaching());

        System.out.println("Student Name: "
                + stu.getStudentName());

        System.out.println("Degree Name: "
                + stu.getDegreeName());

        System.out.println("Course Following: "
                + stu.getCourseFollowing());
    }
}
}
