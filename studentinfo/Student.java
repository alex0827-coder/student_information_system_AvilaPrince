/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentinfo;

public class Student {
    private int id;
    private String fName, lName, age, email; // Removed birthday

    public Student(String fName, String lName, String age, String email) {
        this.fName = fName;
        this.lName = lName;
        this.age = age;
        this.email = email;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getfName() { return fName; }
    public String getlName() { return lName; }
    public String getAge() { return age; }
    public String getEmail() { return email; }
}
