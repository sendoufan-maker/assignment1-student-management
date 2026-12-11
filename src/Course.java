import java.util.Locale;

public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int arraySize) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor cannot be empty");
        }
        if (arraySize <= 0) {
            throw new IllegalArgumentException("Array size must be greater than zero");
        }

        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[arraySize];
    }

    public void addStudent(Student student, int index) {
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException(
                    "Student index must be between 0 and " + (students.length - 1));
        }
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        students[index] = student;
    }

    public double courseAverageGPA() {
        double total = 0.0;
        int studentCount = 0;

        for (Student student : students) {
            if (student != null) {
                total += student.getGpa();
                studentCount++;
            }
        }

        return studentCount == 0 ? 0.0 : total / studentCount;
    }

    public Student highestCreditStudent() {
        Student highest = null;

        for (Student student : students) {
            if (student != null
                    && (highest == null || student.getCredits() > highest.getCredits())) {
                highest = student;
            }
        }

        return highest;
    }

    @Override
    public String toString() {
        int studentCount = 0;
        for (Student student : students) {
            if (student != null) {
                studentCount++;
            }
        }

        return "Course{courseName='" + courseName + "', instructor='" + instructor
                + "', students=" + studentCount + ", averageGPA="
                + String.format(Locale.US, "%.2f", courseAverageGPA()) + '}';
    }
}
