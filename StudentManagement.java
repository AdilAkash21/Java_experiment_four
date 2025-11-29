import java.util.*;

public class StudentManagement {
    // Inner Student class
    static class Student {
        private String name;
        private int age;
        private double gpa;

        public Student(String name, int age, double gpa) {
            this.name = name;
            this.age = age;
            this.gpa = gpa;
        }

        public String getName() { return name; }
        public int getAge() { return age; }
        public double getGpa() { return gpa; }

        public void setName(String name) { this.name = name; }
        public void setAge(int age) { this.age = age; }
        public void setGpa(double gpa) { this.gpa = gpa; }

        @Override
        public String toString() {
            return "Student{name='" + name + "', age=" + age + ", gpa=" + gpa + "}";
        }
    }

    // Main program
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for student " + (i + 1));

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Age: ");
            int age = sc.nextInt();

            double gpa = 0.0;
            boolean valid = false;
            while (!valid) {
                try {
                    System.out.print("GPA: ");
                    gpa = sc.nextDouble();
                    if (gpa < 0.0 || gpa > 4.0) {
                        throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
                    }
                    valid = true;
                } catch (Exception e) {
                    System.out.println("Invalid GPA. Please enter a number between 0.0 and 4.0.");
                    sc.nextLine();
                }
            }
            sc.nextLine();

            students[i] = new Student(name, age, gpa);
        }

        System.out.println("\n--- Student List ---");
        for (Student s : students) System.out.println(s);

        double sum = 0;
        for (Student s : students) sum += s.getGpa();
        System.out.println("\nAverage GPA: " + (sum / n));

        Student topStudent = students[0];
        for (Student s : students) {
            if (s.getGpa() > topStudent.getGpa()) topStudent = s;
        }
        System.out.println("Student with highest GPA: " + topStudent);

        Arrays.sort(students, Comparator.comparingDouble(Student::getGpa));
        System.out.println("\nStudents sorted by GPA (ascending):");
        for (Student s : students) System.out.println(s);

        Arrays.sort(students, Comparator.comparingDouble(Student::getGpa).reversed());
        System.out.println("\nStudents sorted by GPA (descending):");
        for (Student s : students) System.out.println(s);
    }
}