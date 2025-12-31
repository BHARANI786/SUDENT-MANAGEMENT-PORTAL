package view;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.StudentDAO;
import model.Student;

/**
 * Servlet implementation class ShowServlet
 */
@WebServlet("/ShowServlet")
public class ShowServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

		protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String id = request.getParameter("id");
		int idd = Integer.parseInt(id);
		StudentDAO sd = new StudentDAO();
		Student st = sd.getStudent(idd);
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		out.println("<b> Student ID \t NAME \t Course </b> <br><br>");
		out.println(st.getStudentId()+"\t"+st.getName()+"\t"+ st.getCourse());
		
		
		}

}
