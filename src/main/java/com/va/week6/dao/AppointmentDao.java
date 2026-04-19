package com.va.week6.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import com.va.week6.model.Appointment;

public class AppointmentDao {
    public int registerAppointment(Appointment appt) throws ClassNotFoundException {
        String sql = "INSERT INTO Appointment (pname, select_date, phone_number, department, email, gender, symptoms, appointment_time) VALUES (?, ?, ?, ?, ?, ?, ?, ?);";
        int result = 0;
        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/w4_sqlinject", "root", "root");
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, appt.getPname());
            ps.setString(2, appt.getSelectDate());
            ps.setString(3, appt.getPhoneNumber());
            ps.setString(4, appt.getDepartment());
            ps.setString(5, appt.getEmail());
            ps.setString(6, appt.getGender());
            ps.setString(7, appt.getSymptoms());
            ps.setString(8, appt.getAppointmentTime());

            result = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
}