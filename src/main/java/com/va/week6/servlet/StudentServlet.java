package com.va.week6.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.va.week6.dao.Md5Hashing;
import com.va.week6.dao.StudentDao;
import com.va.week6.model.Student;

/**
 * Servlet implementation class StudentServlet
 */
@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	private StudentDao stDao;

	public void init() {
		stDao = new StudentDao();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		Md5Hashing m1 = new Md5Hashing(); // creates an object of the hashing class!. 

		String firstName = request.getParameter("firstName");
		String lastName = request.getParameter("lastName");
		String grade = request.getParameter("grade");
		

		Student st = new Student();
	// creates a student object .. 	
		
		/*
		 * For proof of concept sake.. I would hash the grade attribute.
		 */
		
		System.out.println(grade);  // you can remove this.. adding for testing purpose
		
		String hashgrade= m1.getMd5(grade);
		System.out.println(hashgrade);// you can remove this.. adding for testing purpose
 		
		st.setFirstname(firstName);
		st.setLastname(lastName);
		st.setGrade(hashgrade);
	// this would make data in transit as encrypted!. 	

		try {
			
			stDao.registerStudent(st);  // this is for crud operation!. 
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		response.sendRedirect("StudentInfo.jsp");
	}

}
