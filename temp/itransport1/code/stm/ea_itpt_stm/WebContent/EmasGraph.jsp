<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Draw Line Page</title>

<script type="text/javascript" src="wz_jsgraphics.js"></script>

<%@ page language="java" import="java.io.*, java.math.*"  %>
<%@ page language="java" import="java.sql.*,java.awt.*" %>
</head>

<body bgcolor="#CCCCFF">
<script type="text/javascript">
<!--
//var jg = new jsGraphics("myCanvas");
//<div id="myCanvas" style="position:relative;height:700px;width:500%;"></div>
var jg = new jsGraphics();
var WIDTH = 1000;			//width of window display
var HEIGHT = 700;
var STARTX = 100;
var STARTY = 600;
var TOTALAREA = 6;
var TOTALCURVEPOINT = 15;
var minx, miny, maxx, maxy, xstep, ystep;
var TotalXStep, TotalYStep;
var noXstep, noYstep;
var xpoint, ypoint;
var xrange, yrange;
//var areaXpoint[] = {0,750,1225,1725,2100,2500,1600};
//var areaYpoint[] = {78,75,72,67,63,43,18};
//var curveXpoint[] = {0,750,1225,1725,2100,2400,2490,2500,2490,2450,2300,2100,1700,1600};
//var curveYpoint[] = {78,75,72,67,63,53,50,43,40,33,27,23,19,18};

function drawXMarks(){
	var startx=STARTX;
	var i, x, y;
	var xvalue="";

	for(i=0; i<= noXstep; i++){
		y = STARTY;
		x = startx + TotalXStep * i;
		jg.drawLine(x, y, x, y+5);
		xvalue = "" + (xstep*i);
		jg.drawString(xvalue, x-10, y +25);
	}
}

function drawYMarks(){
	var starty=STARTY;
	var i, x, y;
	var yvalue="";

	for(i=0; i<= noYstep; i++){
		x = STARTX;
		y = starty - TotalYStep * i;
		jg.drawLine(x, y, x-5, y);
		yvalue = "" + (ystep*i);
		jg.drawString(yvalue, x-25, y);
	}
}

function myDrawFunction()
{
	jg.setColor("#0000FF");

	// setting for expressway
	minx = 0; maxx = 3000; 	xstep = 500; noXstep = (maxx - minx) / xstep;
	miny = 0; maxy = 90;		ystep = 10;	 noYstep = (maxy - miny) / ystep;

	// setting for arterial road
	//minx = 0; maxx = 1000; 	xstep = 100; noXstep = (maxx - minx) / xstep;
	//miny = 0; maxy = 45;		ystep = 5;	 noYstep = (maxy - miny) / ystep;

	xrange = maxx - minx; 	yrange = maxy - miny;
	TotalXStep = ((xstep * 800) / xrange);
	TotalYStep = ((ystep * 500) / yrange);

	jg.drawString("Speed-Traffic Flow Curve For Expressways", WIDTH/2-150,30);
	jg.drawString("Calibrated LOS curve for expressways", WIDTH/2-150,HEIGHT-10);
	jg.drawRect(50,50,WIDTH-100,HEIGHT-80);
	jg.drawLine(STARTX, STARTY, STARTX+800, STARTY);
	jg.drawLine(STARTX, STARTY, STARTX, STARTY-500);

	//jg.setFont(new Font("Serif", Font.BOLD, 12));
	jg.setColor("#000000");
	jg.drawString("Traffic Flaw(veh/h/lane)", WIDTH/2-60, STARTY + 50);
	jg.drawString("Speed(km/h)", STARTX-10, STARTY-520);

	drawXMarks();
	drawYMarks();
	
	jg.paint();
}
myDrawFunction();
-->
</script>

<%
	Connection myConn=null;
	Statement stmt=null;
	PreparedStatement ps=null;
	ResultSet rs=null;
	String showstr="";
	String sql = "select * from dbo.TEWG_CURVE where SYSTEM='EWAY' AND VERSION=1 order by S_NO";

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			//DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
			String url = "jdbc:oracle:thin:@10.66.66.12:1521:tt0103";
			myConn = DriverManager.getConnection(url, "dbo", "dbo");
			stmt = myConn.createStatement();
		
			ps = myConn.prepareStatement(sql);
			rs = ps.executeQuery();
			while (rs.next()) { 
				//if(rs.getString("SYSTEM").equals("Eway")){
					showstr = rs.getString("S_NO");
					//out.println(showstr + "<br>");
					showstr = rs.getString("X");
					//out.println(showstr + "<br>");
					showstr = rs.getString("Y");
					//out.println(showstr + "<br>");
					showstr = rs.getString("FLAG");
				//}
			}  
		    myConn.close();
		} catch (ClassNotFoundException e) {
			out.println("ERROR: exception loading driver class");
		} 
%>

</body>

</html>

