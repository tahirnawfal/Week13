package com.va.week6.model;

public class Appointment {
    private String pname, selectDate, phoneNumber, department, email, gender, symptoms, appointmentTime;

    public String getPname() { return pname; }
    public void setPname(String pname) { this.pname = pname; }

    public String getSelectDate() { return selectDate; }
    public void setSelectDate(String selectDate) { this.selectDate = selectDate; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getSymptoms() { return symptoms; }
    public void setSymptoms(String symptoms) { this.symptoms = symptoms; }

    public String getAppointmentTime() { return appointmentTime; }
    public void setAppointmentTime(String appointmentTime) { this.appointmentTime = appointmentTime; }
}