<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Plot curve </title>
<script type="text/javascript" src="wz_jsgraphics.js"></script>
<script>
function cancelEdit(){
	window.close();
}
</script>
</head>

<%@ page language="java" import="java.sql.*,TrafManage.*" %>
<jsp:useBean id="smDboBean" scope="page" class="TrafManage.smDboBean"></jsp:useBean>

<body bgcolor="#CCCCFF">

<script language="JavaScript">
	var queryString="";
	queryString = location.search;
	//document.write ("query: " + queryString + "<br>");
</script>

<%
	//String selVer = request.getParameter("SelVer");
	//String selType= request.getParameter("Type");
	String selVer = "1";
	String selType= "EWAY";
	Connection myConn=null;
	Statement stmt=null;
	PreparedStatement ps=null;
	ResultSet rs=null;
	String showstr="";
	String sql="";
	String filever="";
	String S_No="";
	String FLAG="";
	String ptX="";
	String ptY="";
	String ptStr="";
	String myType="";
	int plotxPoint, plotyPoint;
	int	i;
	int start=0;
	int totalpt=0;
	int	imark=0;
	int[] apx;
	int[] apy;
	int[] plotx;
	int[] ploty;
	int TotalPlots=0;
	String[] apm;
	String Flag="";
	
	apx = new int[100];
	apy = new int[100];
	apm = new String[100];
	plotx = new int[100];
	ploty = new int[100];

	for(i=0; i<100; i++){
		apx[i] = 0;
		apy[i] = 0;
		apm[i] = "0";
		plotx[i] = 0;
		ploty[i] = 0;
	}

	sql = "SELECT * FROM dbo.TEWG_CURVE where SYSTEM='";
	sql = sql.concat(selType);
	sql = sql.concat("' AND VERSION=");
	sql = sql.concat(selVer);
	sql = sql.concat(" order by Y DESC");
	
	i=0;
	smDboBean.setmyPhaseSQLQuery(sql);
	smDboBean.makeConnection();
	if(smDboBean.getPhase()){
		while(smDboBean.getNextPhase()){
			myType = smDboBean.getColumn("SYSTEM");
			if(myType.equals(selType)){	
				apx[i]	= Integer.parseInt(smDboBean.getColumn("X"));
				apy[i]	= Integer.parseInt(smDboBean.getColumn("Y"));
				Flag	= smDboBean.getColumn("FLAG");
				if(Flag.equals("0")){}
				else{
					apm[i] = Flag;
				}
				i++;
			}
		}
	}
	totalpt = i;

	sql = "SELECT * FROM dbo.TEWG_EWAYDATA";
	i=0;
	smDboBean.setmyPhaseSQLQuery(sql);
	smDboBean.makeConnection();
	if(smDboBean.getPhase()){
		while(smDboBean.getNextPhase()){
			plotx[i] = Integer.parseInt(smDboBean.getColumn("X"));
			ploty[i] = Integer.parseInt(smDboBean.getColumn("Y"));
			i++;
		}
		TotalPlots = i;
		ptStr = "" + TotalPlots;
	}
	smDboBean.takeDown();	
	out.println("Total plots :" + ptStr + "<br>");
	out.println("plotx[i] :" + plotx[3] + "<br>");
	out.println("ploty[i] :" + ploty[3] + "<br>");
%>

<script type="text/javascript">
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
var curvePts=<%=totalpt%>;
var mycx=new Array(100);
var mycy=new Array(100);
var mycm=new Array(100);
var PlotX=new Array(100);
var PlotY=new Array(100);
var TotalPoints=<%=TotalPlots%>;

function transfercurvepoints(){
	mycx[0] = <%=apx[0]%>;		mycy[0] = <%=apy[0]%>;		mycm[0] = "<%=apm[0]%>";	
	mycx[1] = <%=apx[1]%>;		mycy[1] = <%=apy[1]%>;		mycm[1] = "<%=apm[1]%>";
	mycx[2] = <%=apx[2]%>;		mycy[2] = <%=apy[2]%>;		mycm[2] = "<%=apm[2]%>";
	mycx[3] = <%=apx[3]%>;		mycy[3] = <%=apy[3]%>;		mycm[3] = "<%=apm[3]%>";
	mycx[4] = <%=apx[4]%>;		mycy[4] = <%=apy[4]%>;		mycm[4] = "<%=apm[4]%>";
	mycx[5] = <%=apx[5]%>;		mycy[5] = <%=apy[5]%>;		mycm[5] = "<%=apm[5]%>";
	mycx[6] = <%=apx[6]%>;		mycy[6] = <%=apy[6]%>;		mycm[6] = "<%=apm[6]%>";
	mycx[7] = <%=apx[7]%>;		mycy[7] = <%=apy[7]%>;		mycm[7] = "<%=apm[7]%>";
	mycx[8] = <%=apx[8]%>;		mycy[8] = <%=apy[8]%>;		mycm[8] = "<%=apm[8]%>";
	mycx[9] = <%=apx[9]%>;		mycy[9] = <%=apy[9]%>;		mycm[9] = "<%=apm[9]%>";
	mycx[10] = <%=apx[10]%>;	mycy[10] = <%=apy[10]%>;	mycm[10] = "<%=apm[10]%>";
	mycx[11] = <%=apx[11]%>;	mycy[11] = <%=apy[11]%>;	mycm[11] = "<%=apm[11]%>";
	mycx[12] = <%=apx[12]%>;	mycy[12] = <%=apy[12]%>;	mycm[12] = "<%=apm[12]%>";
	mycx[13] = <%=apx[13]%>;	mycy[13] = <%=apy[13]%>;	mycm[13] = "<%=apm[13]%>";
	mycx[14] = <%=apx[14]%>;	mycy[14] = <%=apy[14]%>;	mycm[14] = "<%=apm[14]%>";
	mycx[15] = <%=apx[15]%>;	mycy[15] = <%=apy[15]%>;	mycm[15] = "<%=apm[15]%>";
	mycx[16] = <%=apx[16]%>;	mycy[16] = <%=apy[16]%>;	mycm[16] = "<%=apm[16]%>";
	mycx[17]= <%=apx[17]%>;		mycy[17] = <%=apy[17]%>;	mycm[17] = "<%=apm[17]%>";
	mycx[18] = <%=apx[18]%>;	mycy[18] = <%=apy[18]%>;	mycm[18] = "<%=apm[18]%>";
	mycx[19] = <%=apx[19]%>;	mycy[19] = <%=apy[19]%>;	mycm[19] = "<%=apm[19]%>";	

	PlotX[0] = <%=plotx[0]%>;	PlotY[0] = <%=ploty[0]%>;
	PlotX[1] = <%=plotx[1]%>;	PlotY[1] = <%=ploty[1]%>;
	PlotX[2] = <%=plotx[2]%>;	PlotY[2] = <%=ploty[2]%>;
	PlotX[3] = <%=plotx[3]%>;	PlotY[3] = <%=ploty[3]%>;
	PlotX[4] = <%=plotx[4]%>;	PlotY[4] = <%=ploty[4]%>;
}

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

function PlotCurve(){
	var i, x, y;
	var xcor, ycor;

	x = STARTX + (mycx[0]*800/xrange);
	y = STARTY - (mycy[0]*500/yrange);

	jg.setColor("#000000");

	for(i=1; i<curvePts; i++){
		xcor = STARTX + (mycx[i]*800/xrange);
		ycor = STARTY - (mycy[i]*500/yrange);
		jg.drawLine(x, y, xcor, ycor);
		x = xcor;
		y = ycor;
	}
	
}

function PlotArea(){
	var i, x, y;
	var xcor, ycor;
	var str;
	var mark=1;

	x = STARTX;
	y = STARTY;

	jg.setColor("#FF0000");

	for(i=1; i<curvePts; i++){
		if(mycm[i] == "0"){}
		else{
			xcor = STARTX + (mycx[i]*800/xrange);
			ycor = STARTY - (mycy[i]*500/yrange);
			str = "" + mycx[i];
			jg.setColor("#FF0000");
			jg.drawString(str, xcor, ycor);

			jg.setColor("#6600CC");
			str = "" + mycy[i] + " kph";
			jg.drawString(str, xcor+15, ycor+15);

			jg.setColor("#FF0000");
			jg.drawLine(x, y, xcor, ycor);

			py = STARTY - (50*500/yrange);
			if(mark == 1){
				str="A";
				px= STARTX + (200*800/xrange);
				jg.drawString(str, px, py);
				mark = mark + 1;
			}
			else if(mark == 2){
				str="B";
				px= STARTX + (600*800/xrange);
				jg.drawString(str, px, py);
				mark = mark + 1;
			}
			else if(mark == 3){
				str="C";
				px= STARTX + (1000*800/xrange);
				jg.drawString(str, px, py);
				mark = mark + 1;
			}
			else if(mark == 4){
				str="D";
				px= STARTX + (1400*800/xrange);
				jg.drawString(str, px, py);
				mark = mark + 1;
			}
			else if(mark == 5){
				str="E";
				px= STARTX + (1900*800/xrange);
				jg.drawString(str, px, py+20);
				mark = mark + 1;
			}
			//else if(i == 6){
			str="F";
			px = STARTX + (1900*800/xrange);
			py = STARTY - (30*500/yrange);
			jg.drawString(str, px, py+20);
				//}
		}
	}
}

function PlotPoint(){
	var xcor, ycor;
	var xvalue, yvalue;
	var i;

	jg.setColor("#000000");
	
	/*for(i=0; i<TotalPoints; i++){
		xvalue = PlotX[i];
		yvalue = PlotY[i];
		xcor = STARTX + (xvalue*800/xrange);
		ycor = STARTY - (yvalue*500/yrange);

		jg.drawString("*", xcor, ycor);
	}*/
	jg.drawString("********", 300, 200);
}

function myDrawFunction()
{
	jg.setColor("#0000FF");

	// setting for expressway
	minx = 0; maxx = 3000; 		xstep = 500; noXstep = (maxx - minx) / xstep;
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

	PlotCurve();
	PlotArea();
	PlotPoint();

	jg.paint();
}
transfercurvepoints();
myDrawFunction();


</script>

<%
/*	int x, y;
	
	sql = "SELECT * FROM dbo.TEWG_EWAYDATA";
	try {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		String url = "jdbc:oracle:thin:@10.66.66.12:1521:TT0103";
		Connection Conn = DriverManager.getConnection(url, "dbo", "dbo");
		PreparedStatement ps1=null;
		sql = "SELECT * FROM dbo.TEWG_EWAYDATA";
		ps1=Conn.prepareStatement(sql);
		ResultSet myRS = ps1.executeQuery();
		while (myRS.next()) { 
			ptX = myRS.getString("X");    
			ptY = myRS.getString("Y"); 
			x = Integer.parseInt(ptX);
			y = Integer.parseInt(ptY);
		}
		Conn.close();
			
		} catch(SQLException e) {                                                                         
			e.getMessage();                            
		}                                                                         
		catch(ClassNotFoundException e) {                                                                         
			e.getMessage();   
		}      
*/
%>
</body>

</html>

