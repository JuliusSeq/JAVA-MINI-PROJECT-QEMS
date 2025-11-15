package models;

/**
 * Performance/Grade Model
 */
public class Performance {
    private int performanceId;
    private int studentId;
    private String studentName;
    private int courseId;
    private String courseName;
    private double internalMarks;
    private double externalMarks;
    private double totalMarks;
    private String grade;
    private String semester;
    private String remarks;
    
    // Constructors
    public Performance() {}
    
    public Performance(int performanceId, String studentName, String courseName, double totalMarks, String grade) {
        this.performanceId = performanceId;
        this.studentName = studentName;
        this.courseName = courseName;
        this.totalMarks = totalMarks;
        this.grade = grade;
    }
    
    // Getters and Setters
    public int getPerformanceId() {
        return performanceId;
    }
    
    public void setPerformanceId(int performanceId) {
        this.performanceId = performanceId;
    }
    
    public int getStudentId() {
        return studentId;
    }
    
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }
    
    public String getStudentName() {
        return studentName;
    }
    
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    
    public int getCourseId() {
        return courseId;
    }
    
    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }
    
    public String getCourseName() {
        return courseName;
    }
    
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    
    public double getInternalMarks() {
        return internalMarks;
    }
    
    public void setInternalMarks(double internalMarks) {
        this.internalMarks = internalMarks;
    }
    
    public double getExternalMarks() {
        return externalMarks;
    }
    
    public void setExternalMarks(double externalMarks) {
        this.externalMarks = externalMarks;
    }
    
    public double getTotalMarks() {
        return totalMarks;
    }
    
    public void setTotalMarks(double totalMarks) {
        this.totalMarks = totalMarks;
    }
    
    public String getGrade() {
        return grade;
    }
    
    public void setGrade(String grade) {
        this.grade = grade;
    }
    
    public String getSemester() {
        return semester;
    }
    
    public void setSemester(String semester) {
        this.semester = semester;
    }
    
    public String getRemarks() {
        return remarks;
    }
    
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
