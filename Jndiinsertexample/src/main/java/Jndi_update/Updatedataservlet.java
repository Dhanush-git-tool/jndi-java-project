package Jndi_update;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

/**
 * Servlet implementation class Updatedataservlet
 */
@WebServlet("/updatestudents")
public class Updatedataservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Updatedataservlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		String id=request.getParameter("stud_id");
		String name=request.getParameter("stud_name");
		String section=request.getParameter("stud_sec");
		String phoneno=request.getParameter("stud_phno");
		String group=request.getParameter("stud_group");
		String date=request.getParameter("date");
		
		Connection con=null;
		PreparedStatement ps=null;
		try {
			InitialContext ctx=new InitialContext();
			DataSource ds=(DataSource)ctx.lookup("java:/comp/env/jdbc/MyDB");
			con=ds.getConnection();
			if(request.getParameter("updatename")!=null) {
				ps=con.prepareStatement("""
															update student_info
															set stud_name=?
															where stud_id=?
															""");
				ps.setString(1,name);
				ps.setString(2,id);
			}
			if(request.getParameter("updatesec")!=null) {
				ps=con.prepareStatement("""
											update student_info
											set stud_sec=?
											Where stud_id=?
												""");
				ps.setString(1,section );
				ps.setString(2,id);
			}
			if(request.getParameter("updatephoneno")!=null) {
				ps=con.prepareStatement("""
						update student_info
						set stud_phno=?
						Where stud_id=?
							""");
				ps.setString(1,phoneno );
				ps.setString(2,id);
			}
			if(request.getParameter("updategroup")!=null) {
				ps=con.prepareStatement("""
						update student_info
						set stud_group=?
						Where stud_id=?
							""");
				ps.setString(1,group);
				ps.setString(2,id);
			}
			if(request.getParameter("updatedate")!=null) {
				LocalDate dates=LocalDate.parse(date);
				ps=con.prepareStatement("""
						update student_info
						set join_date=?
						Where stud_id=?
							""");
				ps.setObject(1, dates);
				ps.setString(2,id);
			}
			int row=ps.executeUpdate();
			System.out.println(row+" rows affected!!");
			response.setContentType("text/html");
			PrintWriter out=response.getWriter();
			out.println("<body>");
			out.println("<h2>"+row+" rows affected!!</h2>");
			out.println("</body>");
		}
		catch(SQLException | NamingException se) {
			System.out.println(se);
		}
		finally {
			try {
				if(con!=null) {
					con.close();
				}
				if(ps!=null) {
					ps.close();
				}
			}
			catch(Exception se ) {
				System.out.println(se);
			}
		}

		
	}

}
