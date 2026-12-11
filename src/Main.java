public class Main {
    public static void main(String[] args) {
        Student[] students = createStudents();

        System.out.println("Student Details");
        for (Student student : students) {
            System.out.println(student);
        }

        Student topStudent = getTopStudent(students);
        System.out.println("\nHighest GPA student: " + topStudent);
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits earned: " + totalCredits(students));

        Course course = new Course("Object-Oriented Programming", "Dr. Jane Smith", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\nCourse Details");
        System.out.println(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent());
    }

    private static Student[] createStudents() {
        Student[] students = new Student[5];

        students[0] = createStudent("Aisha Khan", "S1001", "Computer Science", 3.8, 92);
        students[1] = createStudent("Daniel Lee", "S1002", "Software Engineering", 3.4, 78);
        students[2] = createStudent("Maria Santos", "S1003", "Information Systems", 3.9, 105);
        students[3] = createStudent("Omar Hassan", "S1004", "Cybersecurity", 3.6, 88);
        students[4] = createStudent("Priya Patel", "S1005", "Data Science", 3.2, 64);

        return students;
    }

    private static Student createStudent(
            String name, String id, String major, double gpa, int credits) {
        Student student = new Student(name, id, major);
        student.updateGPA(gpa);
        student.addCredits(credits);
        return student;
    }

    public static Student getTopStudent(Student[] arr) {
        validateArray(arr);

        Student topStudent = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != null && arr[i].getGpa() > topStudent.getGpa()) {
                topStudent = arr[i];
            }
        }
        return topStudent;
    }

    public static int countHonors(Student[] arr) {
        validateArray(arr);

        int count = 0;
        for (Student student : arr) {
            if (student != null && student.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        validateArray(arr);

        int total = 0;
        for (Student student : arr) {
            if (student != null) {
                total += student.getCredits();
            }
        }
        return total;
    }

    private static void validateArray(Student[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Student array cannot be null or empty");
        }
        if (arr[0] == null) {
            throw new IllegalArgumentException("The first student cannot be null");
        }
    }
}
