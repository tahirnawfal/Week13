package com.va.week6.servlet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.va.week6.dao.*;
import com.va.week6.model.*;

@WebServlet("/AppointmentServlet")
public class AppointmentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Appointment appt = new Appointment();
        
        appt.setPname(Md5Hashing.getMd5(request.getParameter("pname")));
        appt.setSelectDate(Md5Hashing.getMd5(request.getParameter("select_date")));
        appt.setPhoneNumber(Md5Hashing.getMd5(request.getParameter("phone_number")));
        appt.setDepartment(Md5Hashing.getMd5(request.getParameter("department")));
        appt.setEmail(Md5Hashing.getMd5(request.getParameter("email")));
        appt.setGender(Md5Hashing.getMd5(request.getParameter("gender")));
        appt.setSymptoms(Md5Hashing.getMd5(request.getParameter("symptoms")));
        appt.setAppointmentTime(Md5Hashing.getMd5(request.getParameter("appointment_time")));

        try {
            new AppointmentDao().registerAppointment(appt);
            response.sendRedirect("Confirmation.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("Error.jsp");
        }
    }
}