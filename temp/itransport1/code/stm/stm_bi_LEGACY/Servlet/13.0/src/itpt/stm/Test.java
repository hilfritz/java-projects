package itpt.stm;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.http.HttpServlet;

public class Test extends HttpServlet {
	protected void doGet(javax.servlet.http.HttpServletRequest request, 
            javax.servlet.http.HttpServletResponse response) throws javax.servlet.ServletException, 
                                                                    IOException {
		response.setContentType("Text/html");        
        PrintWriter out = response.getWriter();
        out.println("Hello World");
        
        out.close();
	}
}
