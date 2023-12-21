package TrafManage;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import javax.sql.DataSource;
import javax.naming.InitialContext;
import TrafManage.*;


public class PlotGph extends HttpServlet {

	public static int WIDTH = 1000;			//width of window display
	public static int HEIGHT = 700;
	public static int STARTX = 100;
	public static int STARTY = 600;
	public static int TOTALAREA = 6;
	public static int TOTALCURVEPOINT = 15;

	public String RepType="";		// report type
	public String RepVer="";		// report version
	public int minx, miny, maxx, maxy, xstep, ystep;
	public int TotalXStep, TotalYStep;
	public int noXstep, noYstep;
	public int xpoint, ypoint;
	public int xrange, yrange;
	public int areaXpoint[] = {0,750,1225,1725,2100,2500,1600};
	public int areaYpoint[] = {78,75,72,67,63,43,18};
	public int curveXpoint[] = {0,750,1225,1725,2100,2400,2490,2500,2490,2450,2300,2100,1700,1600};
	public int curveYpoint[] = {78,75,72,67,63,53,50,43,40,33,27,23,19,18};

 	public void init() throws javax.servlet.ServletException {
        
	}

	protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response)
      throws javax.servlet.ServletException, IOException {

	response.setContentType("Text/html");
	PrintWriter out = response.getWriter();
	
  	String selCurve = request.getParameter("CurvePoints");
	//String RepVer= request.getParameter("RepVer");
	RepType = "Eway";
	RepVer = "1";
	
	int i, j, starti=0;
	int xFlag=0;
	int yFlag=0;
	int mFlag=0;
	String px="";
	String py="";
	String chkchar="";
	String Marker="";
		
	for(i=0; i<selCurve.length(); i++){
		chkchar = selCurve.substring(i, i+1);
		if(chkchar.equals("(")){
			xFlag=1;
			starti = i+1;
		}
		else if(chkchar.equals(",")){
			if(xFlag == 1){
				px = selCurve.substring(starti, i);
				out.println("x: " + px + "<br>");
				xFlag = 0;
				yFlag = 1;
				starti = i+1;
			}
		}
		else if(chkchar.equals(")")){
			if(yFlag == 1){
				py = selCurve.substring(starti, i);
				out.println("y: " + py);
				yFlag = 0;
			}
			if(mFlag == 1){
				out.println("Mark: " + Marker + "<br>"); 
				mFlag = 0;
			}
			else{
				out.println("<br>");
			}
		}
		else if((chkchar.equals("A"))||(chkchar.equals("B"))||(chkchar.equals("C"))||(chkchar.equals("D"))||(chkchar.equals("E"))){
			Marker = selCurve.substring(i, i+1);
			mFlag = 1;
		}
	}


	/*Connection conn = null;
      try
      {
        Class.forName("oracle.jdbc.driver.OracleDriver");                                                                                
        conn = DriverManager.getConnection(                                    
                   "jdbc:oracle:thin:@10.66.66.12:1521:TT0103",      
                   "DBO",                                                   
                   "DBO");                                                  
                                                                                
        Statement stmt = conn.createStatement();  
		 
		String sql = "Select * from dbo.TEWG_CURVE_CONFIG where SYSTEM='";
		sql = sql.concat(RepType);
		sql = sql.concat("' AND VERSION=");
		sql = sql.concat(RepVer);

		out.println("sql :" + sql + "<br>");

		ResultSet rs = stmt.executeQuery(sql);         
                           
		 while(rs.next())                                                       
         {       
			out.println("x1: " + rs.getString("X1") + "<br>");
			out.println("x2: " + rs.getString("X2") + "<br>");
			out.println("x3: " + rs.getString("X3") + "<br>");
			out.println("x4: " + rs.getString("X4") + "<br>");
			out.println("x5: " + rs.getString("X5") + "<br>");
         }    
         conn.close();
      } catch(SQLException e)                                                     
      {                                                                         
         out.println("SQLException: " + e.getMessage() + "<BR>");               
         while((e = e.getNextException()) != null)                              
            out.println(e.getMessage() + "<BR>");                               
      }                                                                         
      catch(ClassNotFoundException e)                                           
      {                                                                         
         out.println("ClassNotFoundException: " + e.getMessage() + "<BR>");     
      }                                                                         
      finally                                                                   
      {                                                                         
         //Clean up resources, close the connection.                            
         if(conn != null)                                                       
         {                                                                      
            try                                                                 
            {                                                                   
               conn.close();                                                    
            }                                                                   
            catch (Exception ignored) {}                                        
         }                                                                      
      }*/               
  }
	  public void paint(Graphics g) {
		String sql = "Select * from dbo.TEWG_CURVE_CONFIG where SYSTEM='";
		sql = sql.concat(RepType);
		sql = sql.concat("' AND VERSION=");
		sql = sql.concat(RepVer);
		
		System.out.println("Sql: " + sql + "<br>");
	}

}
