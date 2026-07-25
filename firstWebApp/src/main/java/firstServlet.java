
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/firstServlet")
public class firstServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{   response.setContentType("text/html");
		String name=request.getParameter("uname");
		String ucity=request.getParameter("ucity");
		
		PrintWriter writer =response.getWriter();
		writer.println("kshitij");
		writer.println("<html><head><title>Registration-App</title></head>");
		writer.println("<body>");
		writer.println("<table>");
		writer.println("<tr><th>NAME</th><th>CITY</th></tr>");
		writer.println("<tr><td>"+name+"</td><td>"+ucity+"</td></tr>");
		writer.println("</table></body>");
		writer.println("</html>");
		writer.close();
		
		
	}

}
