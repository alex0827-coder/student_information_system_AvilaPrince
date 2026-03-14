/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentinfo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public List<Student> getAllStudents() {
        List<Student> studentList = new ArrayList<>();
        String sql = "SELECT ID, F_name, L_name, Age, Email FROM student_information"; 

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Student s = new Student(
                    rs.getString("F_name"),
                    rs.getString("L_name"),
                    rs.getString("Age"),
                    rs.getString("Email")
                );
                s.setId(rs.getInt("ID"));
                studentList.add(s);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return studentList;
    }

    public void addStudent(Student s) {
        String sql = "INSERT INTO student_information (F_name, L_name, Age, Email) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, s.getfName());
            pstmt.setString(2, s.getlName());
            pstmt.setString(3, s.getAge());
            pstmt.setString(4, s.getEmail());
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void updateStudent(Student s) {
        String sql = "UPDATE student_information SET F_name=?, L_name=?, Age=?, Email=? WHERE ID=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, s.getfName());
            pstmt.setString(2, s.getlName());
            pstmt.setString(3, s.getAge());
            pstmt.setString(4, s.getEmail());
            pstmt.setInt(5, s.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

   public void deleteStudent(int id) {
    String sql = "DELETE FROM student_information WHERE ID = ?"; 
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setInt(1, id);
        pstmt.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
   }
}