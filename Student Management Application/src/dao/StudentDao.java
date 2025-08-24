package dao;

import db.DBConnection;
import jdk.jfr.Percentage;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import static db.DBConnection.con;

public class StudentDao implements StudentDaointerf {

    @Override
    public boolean insertStudent(Student s) {
        boolean flag = false;
        try {
            Connection con = DBConnection.createConnection();
            String query = "INSERT INTO student_details(sname, clgname, city, percentage) VALUES (?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, s.getName());
            pst.setString(2, s.getClgName());
            pst.setString(3, s.getCity());
            pst.setDouble(4, s.getPercentage()); // assuming percentage is

            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {
                flag = true;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return flag;
    }

    @Override
    public boolean delete(int roll) {
        boolean flag=false;
        try{
            Connection con=DBConnection.createConnection();
            String query="delete from student_details where rollnum="+roll;
            PreparedStatement pst=con.prepareStatement(query);
            pst.executeUpdate();
            flag=true;


        }
        catch(Exception e){
            e.printStackTrace();

        }
        return flag;
    }

    @Override
    public  boolean update(int roll, String update, int ch, Student s ) {
        int choice=ch;
        boolean flag=false;
        try {
            if (choice == 1) {
                Connection con = DBConnection.createConnection();
                String query = "update student_details set sname=? where rollnum=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, update);
                ps.setInt(2, roll);


                ps.executeUpdate();
                flag = true;

            }
            PreparedStatement p = null;
            if (choice == 2) {
                Connection con = DBConnection.createConnection();
                String query = "UPDATE student_details SET clgname = ? WHERE rollnum = ?";
                p = con.prepareStatement(query);
                p.setString(1, s.getClgName());
                p.setInt(2, roll);
            }
            if (choice == 3) {
                Connection con = DBConnection.createConnection();
                String query = "UPDATE student_details SET city = ? WHERE rollnum = ?";
                p = con.prepareStatement(query);
                p.setString(1, s.getCity());
                p.setInt(2, roll);
            }
            if (choice == 4) {
                Connection con = DBConnection.createConnection();
                String query = "UPDATE student_details SET percentage = ? WHERE rollnum = ?";
                p = con.prepareStatement(query);
                p.setDouble(1, s.getPercentage());
                p.setInt(2, roll);
            }


            p.executeUpdate();
            flag = true;
        }
        catch (Exception ex){
            ex.printStackTrace();
        }
        return flag;
    }

    @Override
    public void showAllStudent() {
        try{
            Connection con=DBConnection.createConnection();
            String query="select * from student_details";
            Statement stmt=con.createStatement();
            ResultSet rs=stmt.executeQuery(query);
            while(rs.next()){
                System.out.println("Rollnumber: "+rs.getInt(1)+"\nName: "+rs.getString(2)
                +"\nclg name:"+rs.getString(3)+"\ncity: "+rs.getString(4)
                +"\npercentage: "+rs.getDouble(5));
                System.out.println("------------------");
            }

        }
        catch (Exception ex){
            ex.printStackTrace();
        }

    }

    @Override
    public boolean showStudentById(int roll) {
        try{
            Connection con=DBConnection.createConnection();
            String query="select * from student_details where rollnum="+roll;
            Statement stmt=con.createStatement();
            ResultSet rs=stmt.executeQuery(query);
            while(rs.next()){
                System.out.println("Rollnumber: "+rs.getInt(1)+"\nName: "+rs.getString(2)
                        +"\nclg name:"+rs.getString(3)+"\ncity: "+rs.getString(4)
                        +"\npercentage: "+rs.getDouble(5));
                //System.out.println("------------------");
            }

        }
        catch (Exception ex){
            ex.printStackTrace();
        }
        return false;
    }
}
