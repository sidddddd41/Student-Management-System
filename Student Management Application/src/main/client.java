package main;

import dao.StudentDao;
import dao.StudentDaointerf;
import model.Student;

import java.util.Scanner;

public class client {
    public static <clgName> void main(String[] args){

        StudentDaointerf dao=new StudentDao();

        Scanner sc=new Scanner(System.in);
        System.out.println("welcome to student management application:-");
        while(true){
            System.out.println("\n1. Add Student" +
                    "\n2.show all students" +
                    "\n3.get student base rollno number" +
                    "\n4.delete student" +
                    "\n5.update the student" +
                    "\n6.exit");
            System.out.println("enter the choice : ");
            int ch=sc.nextInt();
            switch (ch){
                case 1:
                    System.out.println("add student");
                    sc.nextLine();
                    System.out.println("enter Student name");
                    String sname=sc.nextLine();
                    System.out.println("enter Student clg name");
                    String clgName=sc.nextLine();
                    System.out.println("enter city");
                    String city=sc.nextLine();
                    System.out.println("enter percentage");
                    double percentage=sc.nextDouble();
                    Student st = new Student(sname, clgName, city, percentage);
                    boolean ans=dao.insertStudent(st);
                    if(ans){
                        System.out.println("record inserted successfully!!!!");

                    }
                    else{
                        System.out.println("something went wrong, please try again>>>");
                    }

                    break;
                case 2:
                    System.out.println("show all student details");
                    dao.showAllStudent();

                    break;
                case 3:
                    System.out.println("get student base on rollno number");
                    System.out.println("enter rollnumber");
                    int roll=sc.nextInt();
                    dao.showStudentById(roll);
                    boolean f=dao.showStudentById(roll);
                    if(!f){
                        System.out.println("Student with this id is not available in system:---");
                    }
                    break;
                case 4:
                    System.out.println("delete student");
                    System.out.println("enter rollnumber to delete:");
                    int rollnum=sc.nextInt();
                    dao.delete(rollnum);
                    boolean ff=dao.delete(rollnum);
                    if(ff)
                        System.out.println("record deleted successfully...");
                    else
                        System.out.println("something went wrong----");

                    break;
                case 5:
                    System.out.println("update the student");
                    System.out.println("\n1.update name\n2.update college name\n3.update city name\n4.update percentage");
                    System.out.println("enter your choice:");
                    int choice=sc.nextInt();
                    sc.nextLine();
                    if(choice==1){
                        System.out.println("enter roll number:");
                        int rnum=sc.nextInt();
                        sc.nextLine();
                        System.out.println("enter new name");
                        String aname=sc.nextLine();
                        Student std=new Student();
                        std.setName(aname);
                        boolean flag=dao.update(rnum,aname,choice,std);
                        if (flag) {
                            System.out.println("name updated successfully");
                        }
                    }
                    if (choice == 2) {
                        System.out.println("Enter roll number:");
                        int rnum = sc.nextInt();
                        sc.nextLine(); // consume newline

                        System.out.println("Enter new college name:");
                        String clgname = sc.nextLine();

                        Student clg = new Student();
                        clg.setClgName(clgname); // correct setter call

                        boolean flag = dao.update(rnum, clgname, choice, clg);

                        if (flag) {
                            System.out.println("College name updated successfully.");
                        } else {
                            System.out.println("Update failed.");
                        }
                    }
                    if (choice == 3) {
                        System.out.println("Enter roll number:");
                        int rnum = sc.nextInt();
                        sc.nextLine(); // consume newline

                        System.out.println("Enter new city name:");
                        String City = sc.nextLine();

                        Student c = new Student();
                        c.setCity(City); // correct setter call

                        boolean flag = dao.update(rnum, City, choice, c);

                        if (flag) {
                            System.out.println("College name updated successfully.");
                        } else {
                            System.out.println("Update failed.");
                        }
                    }if (choice == 4) {
                    System.out.println("Enter roll number:");
                    int rnum = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.println("Enter new percentage:");
                    Double per = sc.nextDouble();

                    Student p = new Student();
                    p.setPercentage(per); // correct setter call

                    boolean flag = dao.update(rnum, String.valueOf(per), choice, p);

                    if (flag) {
                        System.out.println("College name updated successfully.");
                    } else {
                        System.out.println("Update failed.");
                    }
                }

                    break;
                case 6:
                    System.out.println("thank you for using student management application");
                    break;
                default:
                    System.out.println("invalid choice");

            }
        }

    }
}
