package dao;
import java.sql.*;
import model.Student;

public class StudentDAO {

    public void addStudent(Student s) {
    	try {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps;
		
			ps = con.prepareStatement("INSERT INTO students(student_id, name, email, course, percentage) VALUES(?, ?, ?, ?, ?)");
		
        ps.setInt(1, s.getStudentId());
        ps.setString(2, s.getName());
        ps.setString(3, s.getEmail());
        ps.setString(4, s.getCourse());
        ps.setDouble(5, s.getPercentage());
        ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}

    public Student getStudent(int id) {
    	try {
    	Connection con = DBUtil.getConnection();
        PreparedStatement ps;
		
			ps = con.prepareStatement("SELECT * FROM students WHERE student_id=?");
	    ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            Student s = new Student();
            s.setStudentId(rs.getInt(1));
            s.setName(rs.getString(2));
            s.setEmail(rs.getString(3));
            s.setCourse(rs.getString(4));
            s.setPercentage(rs.getDouble(5));
            return s;
        }
    	} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    
        return null;
    }

    public void updateStudent(Student s) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps =
            con.prepareStatement(
            "UPDATE students SET name=?, email=?, course=?, percentage=? WHERE student_id=?");
        ps.setString(1, s.getName());
        ps.setString(2, s.getEmail());
        ps.setString(3, s.getCourse());
        ps.setDouble(4, s.getPercentage());
        ps.setInt(5, s.getStudentId());
        ps.executeUpdate();
    }

    public void deleteStudent(int id) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps =
            con.prepareStatement("DELETE FROM students WHERE student_id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}