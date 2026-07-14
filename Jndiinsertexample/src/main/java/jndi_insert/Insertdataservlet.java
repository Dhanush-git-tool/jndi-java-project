package jndi_insert;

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
import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

/**
 * Servlet implementation class Insertdataservlet
 */
@WebServlet("/insertdata")
public class Insertdataservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Insertdataservlet() {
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
		String name=request.getParameter("name");
		String sec=request.getParameter("section");
		String phoneno=request.getParameter("phoneno");
		String group=request.getParameter("group");
		String date=request.getParameter("date");
		
		Connection con=null;
		
		PreparedStatement ps=null;
		try {
			InitialContext ctx=new InitialContext();
			DataSource ds=(DataSource)ctx.lookup("java:/comp/env/jdbc/MyDB");
			con=ds.getConnection();
			ps=con.prepareStatement("""
														insert into student_info(stud_name,stud_sec,stud_phno,stud_group,join_date) 
														values(?,?,?,?,?)
															""");
			ps.setString(1,name);
			ps.setString(2,sec);
			ps.setString(3, phoneno);
			ps.setString(4,group);
			
			SimpleDateFormat sdate=new SimpleDateFormat("yyyy-MM-dd");
			java.util.Date d=sdate.parse(date);
			java.sql.Date sqldate=new java.sql.Date(d.getTime());
			ps.setDate(5,sqldate);
			int row=ps.executeUpdate();
			System.out.println(row+" rows affected!!");
			response.setContentType("text/html");
			PrintWriter out=response.getWriter();
			out.println("<div>");
			out.println("<h1>"+row+" rows affected<h1>");
			out.println("</div>");
			}
		
			
		catch(SQLException | NamingException | ParseException se) {
			System.out.println(se);
		}
		finally{
			try {
				if(ps!=null){
					ps.close();
				}
				
				if(con!=null) {
					con.close();
				}
				
			}
			catch(SQLException se) {
				System.out.println(se);
			}
		}
		
	}

}
