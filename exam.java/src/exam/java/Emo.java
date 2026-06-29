package exam.java;
import java.util.TreeSet;
class Student implements Comparable<Student> {
    int rollNo;
    String name;
    int mark;

    public Student(int rollNo, String name, int mark) {
        this.rollNo = rollNo;
        this.name = name;
        this.mark = mark;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.rollNo, other.rollNo);
    }

    @Override
    public String toString() {
        return "Roll No: " + rollNo + ", Name: " + name + ", Mark: " + mark;
    }
}

public class Emo{
    public static void main(String[] args) {
        TreeSet<Student> students = new TreeSet<>();
        students.add(new Student(103, "Ravi", 78));
        students.add(new Student(101, "Arul", 85));
        students.add(new Student(105, "Deepak", 92));
        students.add(new Student(102, "Priya", 90));
        students.add(new Student(104, "Anjali", 80));
        for (Student s : students) {
            System.out.println(s);
        }
    }
}