package collegeProject;

import java.io.*;
import java.util.*;

public class StudentManagementSystems {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();
    static final String FILE = "student.txt";

    static class Student {
        int id, attendance;
        String name, branch, year, phone;
        double cgpa;
        Student(int id, String name, String branch, String year,
                double cgpa, String phone, int attendance) {
            this.id = id;
            this.name = name;
            this.branch = branch;
            this.year = year;
            this.cgpa = cgpa;
            this.phone = phone;
            this.attendance = attendance;
        }
    }

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("  Welcome !  RRIMT COLLEGE, BKT LUCKNOW");
        System.out.println("      STUDENT MANAGEMENT SYSTEM");
        System.out.println( "=========================================");
        loadFromFile();
        System.out.print("Enter Password: ");
        if (!sc.nextLine().equals("7355")) {
            System.out.println("Invalid Password");
            return;
        }
        int ch;
        do {
            System.out.println("\n========== STUDENT MENU ==========");
            System.out.println("1.Add Student");
            System.out.println("2.View All Students");
            System.out.println("3.Check Result");
            System.out.println("4.Search Student By ID");
            System.out.println("5.Remove Student");
            System.out.println("6.Update Student Details");
            System.out.println("7.Exit");
            System.out.print("Choice: ");
            ch = sc.nextInt();
            sc.nextLine();
            switch (ch) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> checkResult();
                case 4 -> searchStudent();
                case 5 -> removeStudent();
                case 6 -> updateStudent();
                case 7 -> System.out.println("Thank you!");
                default -> System.out.println("Invalid Choice");
            }
        } while (ch != 7);
    }

    static void addStudent() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Student s : students)
            if (s.id == id) {
                System.out.println("ID already exists.");
                return;
            }

        System.out.print("Name: ");
        String name = sc.nextLine();

                                                   //for  Branch options
        System.out.println("Select Branch:");
        System.out.println("1. CSE");
        System.out.println("2. IT");
        System.out.println("3. CSD");
        System.out.println("4. Civil");
        System.out.print("Choice: ");
        int bran = sc.nextInt();
        sc.nextLine();
        String branch = switch (bran) {
            case 1 -> "CSE";
            case 2 -> "IT";
            case 3 -> "CSD";
            case 4 -> "Civil";
            default -> "invailid choise";
        };

        System.out.println("Select Year:");
        System.out.println("1. First Year");
        System.out.println("2. Second Year");
        System.out.println("3. Third Year");
        System.out.println("4. Fourth Year");
        System.out.print("Choice: ");
        int yr = sc.nextInt();
        sc.nextLine();
        String year = switch (yr) {
            case 1 -> "First Year";
            case 2 -> "Second Year";
            case 3 -> "Third Year";
            case 4 -> "Fourth Year";
            default -> "N/A";
        };

        System.out.print("CGPA: ");
        double cgpa = sc.nextDouble();
        sc.nextLine();

        System.out.print("Phone no. : ");
        String phone = sc.nextLine();

        System.out.print("Attendance: ");
        int att = sc.nextInt();
        sc.nextLine();

        students.add(new Student(id, name, branch, year, cgpa, phone, att));
        saveToFile();
        System.out.println("Student Saved Successfully !.");
    }

    static Student find(int id) {
        for (Student s : students)
            if (s.id == id) return s;
        return null;
    }

    static void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) print(s);
    }

    static void removeStudent() {
        System.out.print("Enter ID to remove: ");
        int id = sc.nextInt();
        sc.nextLine();
        Student s = find(id);
        if (s == null) {
            System.out.println("Not found");
            return;
        }
        students.remove(s);
        saveToFile();
        System.out.println("Student removed successfully.");
    }

    static void updateStudent() {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        Student s = find(id);
        if (s == null) {
            System.out.println("Not found");
            return;
        }

        System.out.print("New Name (leave blank to keep): ");
        String name = sc.nextLine();
        if (!name.isEmpty()) s.name = name;

        System.out.print("New CGPA (or -1 to keep): ");
        double cgpa = sc.nextDouble();
        sc.nextLine();
        if (cgpa >= 0) s.cgpa = cgpa;

        System.out.print("New Phone (leave blank to keep): ");
        String phone = sc.nextLine();
        if (!phone.isEmpty()) s.phone = phone;

        System.out.print("New Attendance (or -1 to keep): ");
        int att = sc.nextInt();
        sc.nextLine();
        if (att >= 0) s.attendance = att;

        saveToFile();
        System.out.println("Student details updated.");
    }

    static void checkResult() {
        System.out.print("ID: ");
        Student s = find(sc.nextInt());
        sc.nextLine();
        if (s == null) {
            System.out.println("Not found");
            return;
        }
        System.out.println("CGPA: " + s.cgpa);
    }

    static void searchStudent() {
        System.out.print("Enter ID: ");
        Student s = find(sc.nextInt());
        sc.nextLine();
        if (s == null) System.out.println("Not found");
        else print(s);
    }

    static void print(Student s) {
        System.out.println("----------------------------------------");
        System.out.println("Student ID : " + s.id);
        System.out.println("Name       : " + s.name);
        System.out.println("Course     : B.Tech");
        System.out.println("Branch     : " + (s.branch.isEmpty() ? "N/A" : s.branch));
        System.out.println("Year       : " + (s.year.isEmpty() ? "N/A" : s.year));
        System.out.println("CGPA       : " + s.cgpa);
        System.out.println("Phone      : " + s.phone);
        System.out.println("Attendance : " + s.attendance + "%");
        System.out.println("----------------------------------------");
    }

    static void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (Student s : students)
                pw.println(s.id + "," + s.name + "," + s.branch + "," +
                           s.year + "," + s.cgpa + "," + s.phone + "," +
                           s.attendance);
        } catch (IOException e) {
            System.out.println("Save Error");
        }
    }

    static void loadFromFile() {
        File f = new File(FILE);
        if (!f.exists()) return;
        try (Scanner fs = new Scanner(f)) {
            while (fs.hasNextLine()) {
                String[] a = fs.nextLine().split(",");
                students.add(new Student(
                    Integer.parseInt(a[0]), a[1], a[2], a[3],
                    Double.parseDouble(a[4]), a[5], Integer.parseInt(a[6])));
            }
        } catch (Exception e) {
            System.out.println("Load Error");
        }
    }
}
