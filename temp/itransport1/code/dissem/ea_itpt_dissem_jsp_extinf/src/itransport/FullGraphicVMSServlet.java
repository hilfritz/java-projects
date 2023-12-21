package itransport;

import itransport.tim.diss.mysqlbean.MySqlSvc;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class FullGraphicVMSServlet
 */
public class FullGraphicVMSServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public FullGraphicVMSServlet() {
       
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
           String equipmentid = request.getParameter("equipmentid"); 
           MySqlSvc mySqlSvc = new MySqlSvc();
           mySqlSvc.connect();
           byte[] image = mySqlSvc.getImageFile(equipmentid);
           mySqlSvc.disconnect();
           response.reset();  	
           response.setContentType("image/bmp");  
           response.getOutputStream().write(image);  
           response.getOutputStream().flush();  
           response.getOutputStream().close();
	}
}
