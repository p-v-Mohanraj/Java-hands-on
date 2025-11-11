class Student {
    String name;
    int age;
    double marks;

    Student(String n, int a, double m) {
        name = n; age = a; marks = m;
    }

    void display() {
        System.out.println(name + " (" + age + ") - Marks: " + marks);
    }
}

public class StudentClassDemo {
    public static void main(String[] args) {
        Student s1 = new Student("Alice", 20, 89.5);
        Student s2 = new Student("Bob", 22, 75.2);
        s1.display();
        s2.display();
    }
}
