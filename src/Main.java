import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<Student>();

        students.add(new Student(104, "Jose", "San Jose"));
        students.add(new Student(108, "Daniel", "San Mateo"));
        students.add(new Student(109, "Adrian", "Redwood City"));
        students.add(new Student(106, "Thomas", "Oakland"));
        students.add(new Student(102, "Adam", "San Francisco"));
        students.add(new Student(107, "Johnny", "Palo Alto"));
        students.add(new Student(110, "Ayumu", "Fremont"));
        students.add(new Student(105, "Niomi", "Berkeley"));
        students.add(new Student(101, "Xitlalik", "Mountain View"));
        students.add(new Student(103, "Foloi", "Santa Clara"));

        System.out.println("====================================");
        System.out.println("         ORIGINAL LIST");
        System.out.println("====================================");
        printStudents(students);

        SelectionSort.sort(students, new NameComparator());

        System.out.println("\n====================================");
        System.out.println("        SORTED BY NAME");
        System.out.println("====================================");
        printStudents(students);

        SelectionSort.sort(students, new RollnoComparator());

        System.out.println("\n====================================");
        System.out.println("     SORTED BY ROLL NUMBER");
        System.out.println("====================================");
        printStudents(students);
    }

    public static void printStudents(ArrayList<Student> students) {

        for (Student s : students) {

            System.out.println(
                    "Roll No: " + s.rollno +
                            " | Name: " + s.name +
                            " | Address: " + s.address
            );
        }
    }
}