
package com.example.studentreg;

import java.sql.*;

public class DBHelper {
    private static final String DB_URL = "jdbc:sqlite:data/students.db";

    public static void initDB() {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            if (conn != null) {
                String sql = "CREATE TABLE IF NOT EXISTS students (\n"
                        + " id INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                        + " name TEXT NOT NULL,\n"
                        + " age INTEGER,\n"
                        + " email TEXT,\n"
                        + " gender TEXT,\n"
                        + " course TEXT,\n"
                        + " phone TEXT,\n"
                        + " address TEXT\n"
                        + ");";
                Statement stmt = conn.createStatement();
                stmt.execute(sql);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static boolean insertStudent(Student s) {
        String sql = "INSERT INTO students(name, age, email, gender, course, phone, address) VALUES(?,?,?,?,?,?,?)";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, s.getName());
            pstmt.setInt(2, s.getAge());
            pstmt.setString(3, s.getEmail());
            pstmt.setString(4, s.getGender());
            pstmt.setString(5, s.getCourse());
            pstmt.setString(6, s.getPhone());
            pstmt.setString(7, s.getAddress());
            int affected = pstmt.executeUpdate();
            return affected == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
