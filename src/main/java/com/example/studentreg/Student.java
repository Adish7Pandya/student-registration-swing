
package com.example.studentreg;

public class Student {
    private int id;
    private String name;
    private int age;
    private String email;
    private String gender;
    private String course;
    private String phone;
    private String address;

    public Student(String name, int age, String email, String gender, String course, String phone, String address) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.gender = gender;
        this.course = course;
        this.phone = phone;
        this.address = address;
    }

    // getters
    public String getName(){ return name; }
    public int getAge(){ return age; }
    public String getEmail(){ return email; }
    public String getGender(){ return gender; }
    public String getCourse(){ return course; }
    public String getPhone(){ return phone; }
    public String getAddress(){ return address; }
}
