package jndi_delete;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;
import javax.naming.*;
import javax.sql.*;
import java.io.*;

/**
 * Servlet implementation class Deletedataservlet
 */
@WebServlet("/deletedata")
public class Deletedataservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Deletedataservlet() {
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
		Connection con=null;
		PreparedStatement ps=null;
		try {
			InitialContext ctx=new InitialContext();
			DataSource ds=(DataSource)ctx.lookup("java:/comp/env/jdbc/MyDB");
			con=ds.getConnection();
			ps=con.prepareStatement("""
										delete from student_info
										Where stud_id=?
											""");
			ps.setString(1,request.getParameter("studentid"));
			int row=ps.executeUpdate();
			System.out.println(row+" rows affected !!");
			response.setContentType("text/html");
			PrintWriter out=response.getWriter();
			out.println("<body>");
			
			out.println("<h1 style=color:red;>"+row+" rows affected !!!</h1>");
			out.println("</body>");
		}
		catch(SQLException | NamingException  se) {
			System.out.println(se);
		}
	}

}
