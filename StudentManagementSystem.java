import java.util.*;

/**
 * TASK 9: Collections Framework – Student Management System
 */
public class StudentManagementSystem {

    // Student Model
    static class Student {
        int id;
        String name;
        double marks;

        Student(int id, String name, double marks) {
            this.id = id;
            this.name = name;
            this.marks = marks;
        }

        // Used for removing duplicates
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Student)) return false;
            Student s = (Student) obj;
            return id == s.id;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
    }

    public static void main(String[] args) {

        // 1️⃣ Store students in ArrayList
        List<Student> studentList = new ArrayList<>();

        studentList.add(new Student(101, "Arjun", 85));
        studentList.add(new Student(102, "Meera", 92));
        studentList.add(new Student(103, "Rahul", 78));
        studentList.add(new Student(101, "Arjun", 85)); // duplicate

        // 2️⃣ Remove duplicates using Set
        Set<Student> uniqueStudents = new HashSet<>(studentList);

        // Convert back to list
        studentList = new ArrayList<>(uniqueStudents);

        // 3️⃣ Fast lookup using HashMap
        Map<Integer, Student> studentMap = new HashMap<>();
        for (Student s : studentList) {
            studentMap.put(s.id, s);
        }

        // 4️⃣ Sorting using Comparator (by marks descending)
        studentList.sort((s1, s2) -> Double.compare(s2.marks, s1.marks));

        // 5️⃣ Enhanced for loop + formatted report
        System.out.println("\n===== STUDENT REPORT =====");
        System.out.printf("%-10s %-15s %-10s%n", "ID", "NAME", "MARKS");
        System.out.println("----------------------------------");

        for (Student s : studentList) {
            System.out.printf("%-10d %-15s %-10.2f%n", s.id, s.name, s.marks);
        }

        // 6️⃣ Filtered output (Marks > 80)
        System.out.println("\n===== STUDENTS WITH MARKS > 80 =====");
        for (Student s : studentList) {
            if (s.marks > 80) {
                System.out.println(s.name + " (" + s.marks + ")");
            }
        }

        // 7️⃣ Demonstrate HashMap lookup
        System.out.println("\n===== FAST LOOKUP =====");
        Student found = studentMap.get(102);
        if (found != null) {
            System.out.println("Found: " + found.name + " - " + found.marks);
        }
    }
}
