package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.StudentDAO;
import model.Student;

/**
 * Servlet implementation class AddStudentController
 */
@WebServlet("/AddStudent")
public class AddStudentController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		//form processing controller
		String studentId = request.getParameter("id");
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String course = request.getParameter("course");
		String percentage = request.getParameter("percentage");
		//type conversion
		int id = Integer.parseInt(studentId);
		double percent = Double.parseDouble(percentage);
		//perform validation
		
		//redirection
		Student st = new Student();
		st.setStudentId(id);
		st.setName(name);
		st.setCourse(course);
		st.setEmail(email);
		st.setPercentage(percent);
		StudentDAO sd = new StudentDAO();
		sd.addStudent(st);
		RequestDispatcher rd = request.getRequestDispatcher("Success.jsp");
		rd.forward(request, response);
	}

}
