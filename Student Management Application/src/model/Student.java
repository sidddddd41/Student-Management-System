package model;

public class Student {
    private int rollnum;
    private String sname;
    private String clgName;
    private String city;
    private double percentage;

    public Student(){

    }

    public Student(String sname, String clgName, String city, double percentage) {
        this.sname = sname;
        this.clgName = clgName;
        this.city = city;
        this.percentage = percentage;
    }

    public Student(int rollnum, String sname, String clgName, String city, double percentage) {
        this.rollnum = rollnum;
        this.sname = sname;
        this.clgName = clgName;
        this.city = city;
        this.percentage = percentage;
    }

    public int getRollnum() {
        return rollnum;
    }

    public void setRollnum(int rollnum) {
        this.rollnum = rollnum;
    }

    public String getName() {
        return sname;
    }

    public void setName(String sname) {
        this.sname = sname;
    }

    public String getClgName() {
        return clgName;
    }

    public void setClgName(String clgName) {
        this.clgName = clgName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollnum=" + rollnum +
                ", sname='" + sname + '\'' +
                ", clgName='" + clgName + '\'' +
                ", city='" + city + '\'' +
                ", percentage=" + percentage +
                '}';
    }
}


