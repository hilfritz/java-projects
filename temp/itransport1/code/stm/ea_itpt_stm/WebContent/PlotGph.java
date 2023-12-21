/*
 * @(#)PlotGph.java 1.0 03/10/04
 *
 * You can modify the template of this file in the
 * directory ..\JCreator\Templates\Template_2\Project_Name.java
 *
 * You can also create your own project template by making a new
 * folder in the directory ..\JCreator\Template\. Use the other
 * templates as examples.
 *
 */

import java.awt.*;

import java.applet.*;

import javax.servlet.*;
import javax.servlet.http.*;

import java.io.*;

import java.sql.*;

import javax.sql.DataSource;

import oracle.jdbc.driver.*;

import javax.naming.InitialContext;


public class PlotGph extends Applet {
    public static int WIDTH = 1000; //width of window display
    public static int HEIGHT = 700;
    public static int STARTX = 100;
    public static int STARTY = 600;
    public static int TOTALAREA = 6;
    public static int TOTALCURVEPOINT = 15;

    public String RepType = ""; // report type
    public String RepVer = ""; // report version
    public int minx, miny, maxx, maxy, xstep, ystep;
    public int TotalXStep, TotalYStep;
    public int noXstep, noYstep;
    public int xpoint, ypoint;
    public int xrange, yrange;
    public int areaXpoint[] = { 0, 750, 1225, 1725, 2100, 2500, 1600 };
    public int areaYpoint[] = { 78, 75, 72, 67, 63, 43, 18 };
    public int curveXpoint[] = 
    { 0, 750, 1225, 1725, 2100, 2400, 2490, 2500, 2490, 2450, 2300, 2100, 1700, 
      1600 };
    public int curveYpoint[] = 
    { 78, 75, 72, 67, 63, 53, 50, 43, 40, 33, 27, 23, 19, 18 };

    //PrintWriter out = response.getWriter();

    public void init() {

    }

    public void drawXMarks(Graphics g) {
        int startx = STARTX;
        int i, x, y;
        String xvalue = "";

        for (i = 0; i <= noXstep; i++) {
            y = STARTY;
            x = startx + TotalXStep * i;
            g.drawLine(x, y, x, y + 5);
            xvalue = "" + (xstep * i);
            g.drawString(xvalue, x - 10, y + 25);
        }
    }

    public void drawYMarks(Graphics g) {
        int starty = STARTY;
        int i, x, y;
        String yvalue = "";

        for (i = 0; i <= noYstep; i++) {
            x = STARTX;
            y = starty - TotalYStep * i;
            g.drawLine(x, y, x - 5, y);
            yvalue = "" + (ystep * i);
            g.drawString(yvalue, x - 25, y);
        }
    }

    public void plotpoint(Graphics g, int xvalue, int yvalue) {
        int xcor, ycor;

        xcor = STARTX + (xvalue * 800 / xrange);
        ycor = STARTY - (yvalue * 500 / yrange);

        g.drawString(".", xcor, ycor);
    }

    public void plotcurve(Graphics g) {
        int i, x, y;
        int xcor, ycor;

        x = STARTX + (curveXpoint[0] * 800 / xrange);
        y = STARTY - (curveYpoint[0] * 500 / yrange);

        g.setColor(Color.black);

        for (i = 1; i < TOTALCURVEPOINT; i++) {
            xcor = STARTX + (curveXpoint[i] * 800 / xrange);
            ycor = STARTY - (curveYpoint[i] * 500 / yrange);

            //g.drawString(".", xcor, ycor);
            g.drawLine(x, y, xcor, ycor);
            x = xcor;
            y = ycor;
        }

    }

    public void plotarea(Graphics g) {
        int i, x, y;
        int px, py;
        int xcor, ycor;
        String str;

        x = STARTX;
        y = STARTY;

        g.setColor(Color.red);

        for (i = 1; i < TOTALAREA; i++) {
            xcor = STARTX + (areaXpoint[i] * 800 / xrange);
            ycor = STARTY - (areaYpoint[i] * 500 / yrange);
            str = "" + areaXpoint[i];
            g.setColor(Color.red);
            g.drawString(str, xcor, ycor);

            g.setColor(Color.magenta);
            str = "" + areaYpoint[i] + " kph";
            g.drawString(str, xcor + 15, ycor + 15);

            g.setColor(Color.red);
            g.drawLine(x, y, xcor, ycor);

            py = STARTY - (50 * 500 / yrange);
            if (i == 1) {
                str = "A";
                px = STARTX + (200 * 800 / xrange);
                g.drawString(str, px, py);
            } else if (i == 2) {
                str = "B";
                px = STARTX + (700 * 800 / xrange);
                g.drawString(str, px, py);
            } else if (i == 3) {
                str = "C";
                px = STARTX + (1100 * 800 / xrange);
                g.drawString(str, px, py);
            } else if (i == 4) {
                str = "D";
                px = STARTX + (1500 * 800 / xrange);
                g.drawString(str, px, py);
            } else if (i == 5) {
                str = "E";
                px = STARTX + (2000 * 800 / xrange);
                g.drawString(str, px, py + 20);
            }
            //else if(i == 6){
            str = "F";
            px = STARTX + (2000 * 800 / xrange);
            py = STARTY - (30 * 500 / yrange);
            g.drawString(str, px, py + 20);
            //}
        }


    }

    public void paint(Graphics g) {

        //Rectangle r=getBounds();
        String str = "";

        /*String sql = "Select * from dbo.TEWG_CURVE_CONFIG where SYSTEM='";
		sql = sql.concat(RepType);
		sql = sql.concat("' AND VERSION=");
		sql = sql.concat(RepVer);
		*/
        String sql = 
            "Select * from dbo.TEWG_CURVE_CONFIG where SYSTEM='Eway' AND Version=1";
        String showstr = "";

        g.drawString(sql, 100, 100);


        /* try
      {
		  Connection conn = null;
         Class.forName("oracle.jdbc.driver.OracleDriver");
         conn = DriverManager.getConnection(
                   "jdbc:oracle:thin:@10.66.66.12:1521:TT0103",
                   "dbo",
                   "dbo");

         Statement stmt = conn.createStatement();
         //ResultSet rs = stmt.executeQuery("SELECT * FROM USER_M");
		 ResultSet rs = stmt.executeQuery("SELECT * FROM STAT_USER");
       */

        Connection myConn = null;
        Statement stmt = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            //DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());

            String url = "jdbc:oracle:thin:@10.66.66.12:1521:tt0103";
            myConn = DriverManager.getConnection(url, "dbo", "dbo");
            stmt = myConn.createStatement();

            ps = myConn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                if (rs.getString("System").equals(RepType)) {
                    showstr = rs.getString("X1");
                    g.drawString(showstr, 100, 120);
                    showstr = rs.getString("X2");
                    g.drawString(showstr, 100, 140);
                    showstr = rs.getString("X3");
                    g.drawString(showstr, 100, 160);
                    showstr = rs.getString("X4");
                    g.drawString(showstr, 100, 180);
                    showstr = rs.getString("X5");
                    g.drawString(showstr, 100, 200);
                }
            }
            myConn.close();
        } catch (Exception e) {
            g.drawString("ERROR: exception loading driver class", 100, 300);
        }

        /*catch (ClassNotFoundException e) {
			System.out.println("ERROR: exception loading driver class");
		}*/

        /*	setSize(WIDTH, HEIGHT);
		g.setFont(new Font("Serif", Font.BOLD, 18));
		g.setColor(Color.blue);
		g.drawString("Speed-Traffic Flow Curve For Expressways", WIDTH/2-150,40);
		g.drawString("Calibrated LOS curve for expressways", WIDTH/2-150,HEIGHT-10);
		g.drawRect(50,50,WIDTH-100,HEIGHT-80);
		g.drawLine(STARTX, STARTY, STARTX+800, STARTY);
		g.drawLine(STARTX, STARTY, STARTX, STARTY-500);

		g.setFont(new Font("Serif", Font.BOLD, 12));
		g.setColor(Color.black);
		g.drawString("Traffic Flaw(veh/h/lane)", WIDTH/2-60, STARTY + 50);
		g.drawString("Speed(km/h)", STARTX-10, STARTY-520);

		g.setColor(Color.blue);

		// setting for expressway
		minx = 0; maxx = 3000; 	xstep = 500; noXstep = (maxx - minx) / xstep;
		miny = 0; maxy = 90;		ystep = 10;	 noYstep = (maxy - miny) / ystep;

		// setting for arterial road
		//minx = 0; maxx = 1000; 	xstep = 100; noXstep = (maxx - minx) / xstep;
		//miny = 0; maxy = 45;		ystep = 5;	 noYstep = (maxy - miny) / ystep;

		xrange = maxx - minx; 	yrange = maxy - miny;
		TotalXStep = ((xstep * 800) / xrange);
		TotalYStep = ((ystep * 500) / yrange);

		drawXMarks(g);
		drawYMarks(g);

		plotarea(g);
		plotcurve(g);

		//plotpoint(g, 750, 75);

	*/ //g.drawArc(STARTX,STARTY,800,500,0,-180);

    }
}
