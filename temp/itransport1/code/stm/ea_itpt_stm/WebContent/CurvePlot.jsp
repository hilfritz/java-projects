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

function popMsg(msg){
	alert(msg);
	window.close();
}
</script>
</head>

<script language="JavaScript1.2">
<!--

/*
Auto Maximize Window Script- By Nick Lowe (nicklowe@ukonline.co.uk)
For full source code, 100's more free DHTML scripts, and Terms Of Use
Visit http://www.dynamicdrive.com
*/

top.window.moveTo(0,0);
if (document.all) {
top.window.resizeTo(screen.availWidth,screen.availHeight);
}
else if (document.layers||document.getElementById) {
if (top.window.outerHeight<screen.availHeight||top.window.outerWidth<screen.availWidth){
top.window.outerHeight = screen.availHeight;
top.window.outerWidth = screen.availWidth;
}
}
//-->
</script>

<script language="Javascript1.2"> 
<!-- // please keep these lines on when you copy the source 
// made by: Nicolas - http://www.javascript-page.com 
var message = "Print this Page"; 
function printpage() 
{ 
window.print(); 
} 
//--> </script>

<%@ include file="webaddress.jsp"%>
<%@ page language="java" import="java.sql.*,itransport.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body bgcolor="#FFFFCC">

<%
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("EMAS")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	
	else{

	
	String selCurveVer = request.getParameter("CurveVer");
	String time1 = request.getParameter("time1");
	String time2 = request.getParameter("time2");
	String startKM = request.getParameter("StartKM");
	String endKM = request.getParameter("EndKM");
	String Dsn = request.getParameter("DSN");
	String EwayCode = request.getParameter("EwayCode");
	String EwayDir = request.getParameter("EwayDir");
	String selDate = request.getParameter("Date");

		
	String selType= "EWAY";
	Connection myConn=null;
	Statement stmt=null;
	PreparedStatement ps=null;
	ResultSet rs=null;
	String showstr="";
	String sql="";
	String filever="";
	String S_No="", FLAG="", ptX="", ptY="", pv="", ptStr="";
	String myType="";
	int plotxPoint, plotyPoint;
	int	i, start=0, totalpt=0, imark=0, countvc=0;
	int[] apx;
	int[] apy;
		
	String[] apm;
	String Flag="";
	
	apx = new int[100];
	apy = new int[100];
	apm = new String[100];
	
	for(i=0; i<100; i++){
		apx[i] = 0;		apy[i] = 0;		apm[i] = "0";
	}

	if((selCurveVer.equals("0"))||(selCurveVer == null)){
	%>
		<script>popMsg('Invalid curve version')</script>
	<%
		
	}

	else{
	sql = "SELECT * FROM dbo.TEWG_CURVE where SYSTEM='";
	sql = sql.concat(selType);
	sql = sql.concat("' AND VERSION=");
	sql = sql.concat(selCurveVer);
	sql = sql.concat(" order by Y DESC");
	
	i=0;	

	MYdboBean.setSQLQuery(sql);	// prepare sql
	try{
		MYdboBean.makeConnection();											
		if(MYdboBean.checkStatement()){											
			if(MYdboBean.RunQuery()){											
				while(MYdboBean.getNextRec()){									
					myType = MYdboBean.getStrColumn("SYSTEM");
					if(myType.equals(selType)){	
						apx[i]	= MYdboBean.getIntColumn("X");
						apy[i]	= MYdboBean.getIntColumn("Y");
						Flag	= MYdboBean.getStrColumn("FLAG");
						if(Flag.equals("0")){
							apm[i] = "0";
						}
						else{
							pv = MYdboBean.getStrColumn("VC_VALUE");
							apm[i] = pv;
						}
						i++;
					}// if(myType.equals(selType)){
				}// while(MYdboBean.getNextRec()){
			}// if(MYdboBean.RunQuery()){
		}// if(MYdboBean.checkStatement()){	
	}catch(Exception e){
		MYdboBean.takeDown();
		%>
			<script>popMsg('Access database error!!')</script>
		<%
	}
	MYdboBean.takeDown();	

	totalpt = i;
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
var linex, liney;
var t='<%=selDate%>';
var t1='<%=time1%>';
var t2='<%=time2%>';
var curvePts=<%=totalpt%>;
var mycx=new Array(100);
var mycy=new Array(100);
var mycm=new Array(100);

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
	var vc;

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
			jg.drawString(str, xcor, ycor-30);

			jg.setColor("#6600CC");
			str = "" + mycy[i] + " kph";
			jg.drawString(str, xcor+15, ycor-15);

			jg.setColor("#FF0000");
			jg.drawLine(x, y, xcor, ycor);

			py = STARTY - (50*500/yrange);
			if(mark == 1){
				str="A";	
				px= STARTX + (200*800/xrange);
				jg.drawString(str, px, py);
				vc = "v/c=" + mycm[i];
				jg.setColor("#FF00FF");
				jg.drawString(vc, xcor-15, ycor-45);
				mark = mark + 1;
			}
			else if(mark == 2){
				str="B";
				px= STARTX + (600*800/xrange);
				jg.drawString(str, px, py);
				vc = "v/c=" + mycm[i];
				jg.setColor("#FF00FF");
				jg.drawString(vc, xcor-15, ycor-45);
				mark = mark + 1;
			}
			else if(mark == 3){
				str="C";
				px= STARTX + (1000*800/xrange);
				jg.drawString(str, px, py);
				vc = "v/c=" + mycm[i];
				jg.setColor("#FF00FF");
				jg.drawString(vc, xcor-15, ycor-45);
				mark = mark + 1;
			}
			else if(mark == 4){
				str="D";
				px= STARTX + (1400*800/xrange);
				jg.drawString(str, px, py);
				vc = "v/c=" + mycm[i];
				jg.setColor("#FF00FF");
				jg.drawString(vc, xcor-15, ycor-45);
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
			jg.drawString("(Unstable region)", px-50, py+40);
				//}
		}
	}
}

function drawCircle(x, y)
{
	jg.drawEllipse(x, y-2, 5, 5);
	jg.fillEllipse(x, y-2, 5, 5);
}


var firstpt=0;
function PlotPoint(xvalue, yvalue){
	/*var xcor, ycor;
	
	jg.setColor("#000000");
	
	xcor = STARTX + (xvalue*800/xrange);
	ycor = STARTY - (yvalue*500/yrange);

	jg.drawString("*", xcor, ycor);
	jg.paint();
	*/
	var xcor, ycor;
	
	jg.setColor("#800080");
	
	if(firstpt == 0){
		linex = xcor;	liney = ycor;
		firstpt = 1;
	}

	xcor = STARTX + (xvalue*800/xrange);
	ycor = STARTY - (yvalue*500/yrange);

	drawCircle(xcor, ycor);

	jg.drawLine(linex, liney, xcor, ycor);
	linex = xcor;
	liney = ycor;

	jg.paint();
}

function DrawTable()
{
	jg.setColor("#000000");
	jg.drawString("Start date/time: ", 100, 730);
	jg.drawString(t+" "+t1, 220, 730);
	jg.drawString("End date/time: ", 400, 730);
	jg.drawString(t+" "+t2, 520, 730);
	jg.drawRect(50,750,650,15);
	jg.fillRect(50,750,650,15);
	jg.setColor("#FFFFFF");
	jg.drawLine(100,750,100,765);
	jg.drawLine(280,750,280,765);
	jg.drawLine(420,750,420,765);
	jg.drawLine(560,750,560,765);
	jg.drawString("S_No", 60,750);
	jg.drawString("Time", 160, 750);
	jg.drawString("Speed", 320, 750);
	jg.drawString("Flow", 470, 750);
	jg.drawString("LOS", 620, 750);
}

function DrawRow(index, datetime, flow, speed, los)
{
	if(index%2 == 0)	jg.setColor("#CCFFFF"); // light blue
	else				jg.setColor("#CCFFCC"); // light green
	jg.drawRect(50,750+index*15,650,15);
	jg.fillRect(50,750+index*15,650,15);

	jg.setColor("#000000");
	jg.drawString(index, 60, 750+index*15);
	jg.drawString(datetime, 110, 750+index*15);
	jg.drawString(speed, 325, 750+index*15);
	jg.drawString(flow, 475, 750+index*15);
	jg.drawString(los, 625, 750+index*15);
	jg.paint();
}

function myDrawFunction()
{
	jg.setColor("#0000FF");

	jg.setPrintable(true);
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
	jg.drawString("Traffic Flow(veh/h/lane)", WIDTH/2-60, STARTY + 50);
	jg.drawString("Speed(km/h)", STARTX-10, STARTY-520);

	drawXMarks();
	drawYMarks();

	PlotCurve();
	PlotArea();
	
	DrawTable();
	jg.paint();
}
transfercurvepoints();
myDrawFunction();

</script>

<%
	int x, y;
	int count=1;
	String strcall="";
	String datetime="";
	String LOSvalue="";
	CallableStatement cs=null;

	/*strcall = "{call dbo.TEWG.EWAY_NW_PERFORM_6_1('";
	strcall = strcall.concat(Dsn);
	strcall = strcall.concat("','");
	strcall = strcall.concat(EwayCode);
	strcall = strcall.concat("','");
	strcall = strcall.concat(EwayDir);
	strcall = strcall.concat("','");
	strcall = strcall.concat(time1);
	strcall = strcall.concat("','");
	strcall = strcall.concat(time2);
	strcall = strcall.concat("','");
	strcall = strcall.concat(startKM);
	strcall = strcall.concat("','");
	strcall = strcall.concat(endKM);
	//strcall = strcall.concat("')}");
	strcall = strcall.concat("','");
	strcall = strcall.concat(selCurveVer);
	strcall = strcall.concat("')}");*/

	strcall = "{call dbo.TEWG.EWAY_NW_PERFORM_6_1('";
	strcall = strcall.concat(Dsn);
	strcall = strcall.concat("',");
	strcall = strcall.concat(EwayCode);
	strcall = strcall.concat(",");
	strcall = strcall.concat(EwayDir);
	strcall = strcall.concat(",to_date('");
	strcall = strcall.concat(selDate);
	strcall = strcall.concat("','DD/MM/YYYY'),");
	strcall = strcall.concat(time1);
	strcall = strcall.concat(",");
	strcall = strcall.concat(time2);
	strcall = strcall.concat(",");
	strcall = strcall.concat(startKM);
	strcall = strcall.concat(",");
	strcall = strcall.concat(endKM);
	//strcall = strcall.concat("')}");
	strcall = strcall.concat(",");
	strcall = strcall.concat(selCurveVer);
	strcall = strcall.concat(")}");

	//out.println("call: " + strcall + "<br>");

	try{
		MYdboBean.makeConnection();												// connect
		if(MYdboBean.checkCallStatement(strcall)){								// get cs
			cs = MYdboBean.getcs();
			ResultSet rs1 = cs.executeQuery();
			
			sql = "SELECT * FROM dbo.TEWG_EWAYDATA order by TIME";
			MYdboBean.setSQLQuery(sql);	// prepare sql
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					ResultSet rs2 = MYdboBean.getResultSet(); 
					while(MYdboBean.getNextRec()){			
						x = MYdboBean.getIntColumn("VOL_LANE");
						y = MYdboBean.getIntColumn("SPEED");
						datetime = MYdboBean.getStrColumn("TIME");
						LOSvalue = MYdboBean.getStrColumn("LOS");
						if((x != 0) && (y != 0)){
						%>
						<script>PlotPoint(<%=x%>,<%=y%>);</script>
						<script>DrawRow(<%=count++%>,'<%=datetime%>',<%=x%>,<%=y%>, '<%=LOSvalue%>');</script>
						<%
						}
					}
				}
			}
		}
	}catch(Exception e){
		MYdboBean.takeDown();
		%>
			<script>popMsg('Access database error!!')</script>
		<%
	}
	MYdboBean.takeDown();	
	
	
	}
	}
%>
</body>

</html>

