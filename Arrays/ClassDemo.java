class Student {
    int rollno;
    String name;
    int marks;
}

public class ClassDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.rollno = 1;
        s1.name = "Aman Shah";
        s1.marks = 98;

        Student s2 = new Student();
        s2.rollno = 2;
        s2.name = "Abhay";
        s2.marks = 82;

        Student s3 = new Student();
        s3.rollno = 3;
        s3.name = "Rohit";
        s3.marks = 42;

        Student students[] = new Student[3];

        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i].rollno);
            System.out.println(students[i].name);
            System.out.println(students[i].marks);
            System.out.println();
        }
    }
}