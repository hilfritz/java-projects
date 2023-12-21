<%@ page language="java" import="java.sql.*,java.lang.Math,java.util.Calendar, itransport.stm.*,
                                 itransport.stm.constants.basecode.FunctionTypeCode,
                                 itransport.stm.DboBean,
								 itransport.stm.constants.basecode.AccessLevelCode,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "?rptType="+rptType;

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-019", rptType, true))
      return;
%>

<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<%@ include file="webaddress.jsp"%>
<title>Plot Arterial Road Network Performance Analysis Curve </title>
<script type="text/javascript" src="wz_jsgraphics.js"></script>
<script>


function cancelEdit(){
	window.close();
}

function popMsg(msg){
	alert(msg);
	document.location = "<%=STATweb%>TEWG602_ArtNetPA.html";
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

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<jsp:useBean id="MYdboBean1" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<jsp:useBean id="MYdboBean2" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<jsp:useBean id="MYdboBean3" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<jsp:useBean id="MYdboBean4" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<jsp:useBean id="MYdboBean5" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<jsp:useBean id="MYdboBean6" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<jsp:useBean id="MYgisusrBean" scope="page" class="itransport.stm.GisusrBean"></jsp:useBean>

<body bgcolor="#FFFFCC">

<%

//103072952,103073012,103057317,103074209,103066193,103055520,103071264,103072085,103054668,103054672,103054644,103054664
/*
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("EMAS")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	
	else{
*/	
	String sql="";
	String chkchar="";
	String linkid="";
	String temp="";
	
	String selLOSVer = "";
	selLOSVer = request.getParameter("SelLOSVer");
	
	String startD = request.getParameter("StartDate");
	String endD = request.getParameter("EndDate");
	String selCapacity = request.getParameter("Capacity");
	String selInterval = request.getParameter("Interval");
	String selLink	= request.getParameter("RouteLinkID");
	String selType= "ARTERIAL";
	String RoadName="";
	String chkday="";
	String strTotalDay="";
	String day2="", day3="", day4="", day5="";
	String tempday="", tempmon="", tempyer="";
	int intValue=0, dataErr=0;
	int myday=0, mymon=0, myyer=0;
	int	totalDay=0;
	int s_no;
	
	if((selCapacity.equals("")) || (selLink.equals("")) || (startD.equals("")) || (endD.equals("")))
	{
	%>
		<script>popMsg('Invalid configuration information')</script>;
	<%
	}

	if((!startD.equals("")) && (!endD.equals(""))){
		Calendar cal1 = Calendar.getInstance();
		cal1.set(Calendar.YEAR,Integer.parseInt(startD.substring(6,10)));
		cal1.set(Calendar.MONTH,Integer.parseInt(startD.substring(3,5))-1);
		cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(startD.substring(0,2)));
	
		Calendar cal2 = Calendar.getInstance();
		cal2.set(Calendar.YEAR,Integer.parseInt(endD.substring(6,10)));
		cal2.set(Calendar.MONTH,Integer.parseInt(endD.substring(3,5))-1);
		cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(endD.substring(0,2)));
	
		//out.println("cal1 day: " + cal1.get(Calendar.DAY_OF_YEAR) + "<br>");
		//out.println("cal2 day: " + cal2.get(Calendar.DAY_OF_YEAR) + "<br>");

		totalDay = cal2.get(Calendar.DAY_OF_YEAR) - cal1.get(Calendar.DAY_OF_YEAR) + 1;
			
		for(int d=1; d<5; d++){
			tempday =""; tempmon="";
			cal1.add(Calendar.DATE, 1);
			myday = cal1.get(Calendar.DAY_OF_MONTH);
			if(myday < 10)	tempday = "0";
			tempday = tempday.concat("" + myday);

			mymon = cal1.get(Calendar.MONTH);
			mymon = mymon + 1;
			if(mymon < 10)	tempmon = "0";
			tempmon = tempmon.concat("" + mymon);

			myyer = cal1.get(Calendar.YEAR);
			tempyer = "" + myyer;

			if(d == 1){
				day2 = tempday;
				day2 = day2.concat("/");
				day2 = day2.concat(tempmon);
				day2 = day2.concat("/");
				day2 = day2.concat(tempyer);
				//out.println("day 2: " + day2 + "<br>");
			}
			else if(d == 2){
				day3 = tempday;
				day3 = day3.concat("/");
				day3 = day3.concat(tempmon);
				day3 = day3.concat("/");
				day3 = day3.concat(tempyer);
				//out.println("day 3: " + day3 + "<br>");
			}
			else if(d == 3){
				day4 = tempday;
				day4 = day4.concat("/");
				day4 = day4.concat(tempmon);
				day4 = day4.concat("/");
				day4 = day4.concat(tempyer);
				//out.println("day 4: " + day4 + "<br>");
			}
			else if(d == 4){
				day5 = tempday;
				day5 = day5.concat("/");
				day5 = day5.concat(tempmon);
				day5 = day5.concat("/");
				day5 = day5.concat(tempyer);
				//out.println("day 5: " + day5 + "<br>");
			}
		}// for(int d=1; d<5; d++)
	}// if((!startD.equals("")) && (!endD.equals("")))
	
	// *********************** get road name from 1st link of selected link list *********

	if(selLink.length() > 8){

		// ************* get ROADNAME from 1st link of the user selected link list *********
		String firstroute=selLink.substring(0,9);
		
		try{
			ResultSet rs = null;
			sql = "SELECT DISTINCT ROADNAME FROM GIS_CARRIAGEWAY where LINK_ID=";
			sql = sql.concat(firstroute);
			MYgisusrBean.makeConnection();
			MYgisusrBean.setSQLQuery(sql);	
			if(MYgisusrBean.checkStatement()){											
	//			out.println("1");
				if(MYgisusrBean.RunQuery()){											
		//		if(MYgisusrBean.executeUpdate())											
					rs = MYgisusrBean.getResultSet(); 
					if(MYgisusrBean.getNextRec())
						RoadName = rs.getString("ROADNAME");										
				}
			}
		}catch(Exception e){
 			out.println(e.toString());
			MYgisusrBean.takeDown();
			%>
				<script>popMsg('Access database error 1!!')</script>

			<%
		}
		MYgisusrBean.takeDown();
		// ************* get ROADNAME from 1st link of the user selected link list END *********

		// ************* extract links from link list, stored into TEWG62LINK *********
		int starti=0;
		s_no=1;
		for(int m=0; m<selLink.length(); m++){
			chkchar = selLink.substring(m, m+1);
			if(chkchar.equals(",")){
				linkid = temp;
				try {
					intValue = Integer.parseInt(linkid);
				} catch (NumberFormatException e) {
					dataErr = 1;
					%>
						<script>popMsg('Invalid link ID')</script>
					<%
				}

				if(dataErr == 0){
					/*try{
						MYdboBean1.makeConnection();
						
						PreparedStatement ps1=null;
						String sqlt="";
						
						sqlt = "truncate table dbo.TEWG62LINK"; 
						ps1 = MYdboBean1.getps(sqlt);
						ps1.executeUpdate();
															
					}catch(Exception e){
						MYdboBean1.takeDown();
						
						<script>popMsg('Access database error 2!!')</script>
						
					}	
					MYdboBean1.takeDown();
					*/
					
					try{
						MYdboBean2.makeConnection();
							
						
						sql = "insert into dbo.TEWG62LINK (S_NO, LINK_ID) VALUES(";
						sql = sql.concat("" + s_no);
						sql = sql.concat(", ");
						sql = sql.concat(linkid);
						sql = sql.concat(")");
						
						MYdboBean2.setSQLQuery(sql);	
						if(MYdboBean2.checkStatement()){											
						//	MYdboBean2.RunQuery();
							MYdboBean2.RunUpdate();
						}
						//out.println("sql: " + sql + "<br>");
					}catch(Exception e){
						MYdboBean2.takeDown();
						%>
						<script>popMsg('Access database error 3!!')</script>
						<%
					}	
					MYdboBean2.takeDown();
				}
				
				s_no = s_no + 1;
				temp = "";
				starti = m+1;
			}
			else if(m+1 == selLink.length()){
				linkid = selLink.substring(starti, m+1);

				try {
					intValue = Integer.parseInt(linkid);
				} catch (NumberFormatException e) {
					dataErr = 1;
					%>
						<script>popMsg('Invalid link ID')</script>
					<%
				}

				if(dataErr == 0){
					try{
						sql = "insert into dbo.TEWG62LINK (S_NO, LINK_ID) VALUES(";
						sql = sql.concat("" + s_no);
						sql = sql.concat(", ");
						sql = sql.concat(linkid);
						sql = sql.concat(")");
						MYdboBean3.makeConnection();
						MYdboBean3.setSQLQuery(sql);	
						if(MYdboBean3.checkStatement()){											
						//	MYdboBean3.RunQuery();
							MYdboBean3.RunUpdate();
						}
						//out.println("sql: " + sql + "<br>");
					}catch(Exception e){
						MYdboBean3.takeDown();
						%>
						<script>popMsg('Access database error 4!!')</script>
						<%
					}	
					MYdboBean3.takeDown();
				}
			}
			else{
				temp = temp.concat(chkchar);
			}
		}// for (int m=0; m<selLink.length(); m++)

		// ************* extract links from link list, stored into TEWG62LINK *********

	}// if(selLink.length() > 8)
	
	

	String showstr="";
	String filever="";
	String S_No="";
	String FLAG="";
	String ptX="", ptY="", pv="";
	String ptStr="";
	String myType="";
	int plotxPoint, plotyPoint;
	int	i;
	int start=0;
	int totalpt=0, totalLevel=0;
	int	imark=0;
	int countvc=0;
	int[] apx;
	int[] apy;
		
	String[] apm;
	String Flag="";

	String [] LOS;
	
	apx = new int[100];
	apy = new int[100];
	apm = new String[100];

	LOS = new String[10];
	
	for(i=0; i<100; i++){
		apx[i] = 0;
		apy[i] = 0;
		apm[i] = "0";
	}

if(dataErr == 0){
	sql = "SELECT * FROM dbo.TEWG_CURVE where SYSTEM='";
	sql = sql.concat(selType);
	sql = sql.concat("' AND VERSION=");
	sql = sql.concat(selLOSVer);
	sql = sql.concat(" order by Y");
	
	i=0;	

	MYdboBean4.setSQLQuery(sql);	// prepare sql
	try{
		MYdboBean4.makeConnection();												
		if(MYdboBean4.checkStatement()){											
			if(MYdboBean4.RunQuery()){											
				while(MYdboBean4.getNextRec()){									
					apx[i]	= Integer.parseInt(MYdboBean4.getStrColumn("X"));
					apy[i]	= Integer.parseInt(MYdboBean4.getStrColumn("Y"));
					i++;
				}
			}
		}
	}catch(Exception e){
		MYdboBean4.takeDown();
		%>
			<script>popMsg('Access database error 5!!')</script>
		<%
	}
	MYdboBean4.takeDown();
	totalLevel = i;
%>

<script type="text/javascript">
//var jg = new jsGraphics("myCanvas");
//<div id="myCanvas" style="position:relative;height:700px;width:500%;"></div>
var jg = new jsGraphics();
var WIDTH = 1000;			//width of window display
var HEIGHT = 700;
var STARTX = 100;
var STARTY = 600;
var minx, miny, maxx, maxy, xstep, ystep;
var TotalXStep, TotalYStep;
var noXstep, noYstep;
var linex, liney;
var xpoint, ypoint;
var xrange, yrange;

var t1='<%=startD%>';
var t2='<%=endD%>';
var curvePts=<%=totalpt%>;
var interval=<%=selInterval%>;

var mycx=new Array(100);
var mycy=new Array(100);
var mycm=new Array(100);

var day1colour="#6600CC";
var day2colour="#339966";
var day3colour="#FF0000";
var day4colour="#FF66CC";
var day5colour="#993399";

function PlotLevel(yvalue, cnt){
	var xcor, ycor;
	var totlevel=<%=totalLevel%>;

	jg.setColor("#FF9900");
	
	xcor = STARTX;
	ycor = STARTY - (yvalue*500/yrange);

	jg.drawLine(STARTX, ycor, STARTX+800, ycor);

	jg.drawRect(STARTX+20, ycor+10, 50, 20);
	jg.fillRect(STARTX+20, ycor+10, 50, 20);
	if(cnt == (totlevel-1)){
		jg.drawRect(STARTX+20, ycor-30, 50, 20);
		jg.fillRect(STARTX+20, ycor-30, 50, 20);
	}
	
	jg.setColor("#FFFFFF");
	jg.setFont("Time New Roman", "15px", "BOLD");
	if(cnt == 0)		jg.drawString("LOS A", STARTX+25, ycor+15);
	else if(cnt == 1)	jg.drawString("LOS B", STARTX+25, ycor+15);
	else if(cnt == 2)	jg.drawString("LOS C", STARTX+25, ycor+15);
	else if(cnt == 3)	jg.drawString("LOS D", STARTX+25, ycor+15);
	else if(cnt == 4)	{
		jg.drawString("LOS E", STARTX+25, ycor+15);
		jg.drawString("LOS F", STARTX+25, ycor-25);
	}

	jg.paint();	
}

function PaintLegendBox()
{
	jg.setColor("#0000FF");
	jg.drawString("Legend", STARTX+650, 60);
	jg.drawRect(STARTX+700, 60, 120, 150);
	jg.setColor("#CCFFFF");
	jg.fillRect(STARTX+700, 60, 120, 150);
	
	if(<%=totalDay%> > 0){
		//jg.setColor("#FF0000");
		jg.setColor(day1colour);
		jg.drawLine(STARTX+700+5, 70, STARTX+700+30, 70);
		jg.drawString("<%=startD%>", STARTX+700+40, 65);
		//jg.drawString("*", STARTX+700+15, 65);
		drawTriangle(STARTX+700+17, 70);
	}

	if(<%=totalDay%> > 1){
		//jg.setColor("#99CC00");
		jg.setColor(day2colour);
		jg.drawLine(STARTX+700+5, 100, STARTX+700+30, 100);
		jg.drawString("<%=day2%>", STARTX+700+40, 95);
		//jg.drawString("*", STARTX+700+15, 95);
		drawDiamond(STARTX+700+17, 100);
	}

	if(<%=totalDay%> > 2){
		//jg.setColor("#66CCFF");
		jg.setColor(day3colour);
		jg.drawLine(STARTX+700+5, 130, STARTX+700+30, 130);
		jg.drawString("<%=day3%>", STARTX+700+40, 125);
		//jg.drawString("*", STARTX+700+15, 125);
		drawCircle(STARTX+700+15, 130);
	}

	if(<%=totalDay%> > 3){
		//jg.setColor("#CCCCFF");
		jg.setColor(day4colour);
		jg.drawLine(STARTX+700+5, 160, STARTX+700+30, 160);
		jg.drawString("<%=day4%>", STARTX+700+40, 155);
		drawSquare(STARTX+700+17, 160);
		//jg.drawString("*", STARTX+700+15, 155);
	}

	if(<%=totalDay%> > 4){
		//jg.setColor("#CCCCCC");
		jg.setColor(day5colour);
		jg.drawLine(STARTX+700+5, 190, STARTX+700+30, 190);
		jg.drawString("<%=day5%>", STARTX+700+40, 185);
		//jg.drawString("*", STARTX+700+15, 185);
		drawStar(STARTX+700+17, 190);
	}

	jg.paint();
	
}

function drawXMarks(){
	var startx=STARTX;
	var i, x, y;
	var xvalue="";
	var j=0;
	var step;

	if(interval == 15)	step = 4;
	else				step = 2;

	for(i=0; i<= xstep; i++){
		y = STARTY;
		x = startx + (TotalXStep * i);
	
		if(i % step == 0){	
			xvalue = "" + (j++);
			jg.drawString(xvalue, x-10, y +25);
			jg.drawLine(x, y, x, y+10);
			
		}
		else{
			jg.drawLine(x, y, x, y+5);
		}	
	}
}

function drawYMarks(){
	var starty=STARTY;
	var i, x, y;
	var ystep1;
	var yvalue="";

	for(i=0; i<= noYstep+1; i++){
		x = STARTX;
		y = starty - TotalYStep * i;
		jg.drawLine(x, y, x-5, y);
		ystep1 = 10*i/100;
		//if((ystep1-i*10) <= 5)	ystep1 = i*10/100;
		//else					ystep1 = (i+1)*10/100;

		yvalue = "" + ystep1;
		if(i == 10)	yvalue = yvalue.concat(".0");
		jg.drawString(yvalue, x-25, y);
	}
}

function DrawRow(index, datetime, s_no, flow, los)
{
	if(index%2 == 0)	jg.setColor("#CCFFFF"); // light blue
	else			jg.setColor("#CCFFCC"); // light green
	jg.drawRect(50,750+index*15,500,15);
	jg.fillRect(50,750+index*15,500,15);

	jg.setColor("#000000");
	//jg.drawString(index, 100, 750+index*15);
	//jg.drawString(s_no/50,60,750+index*15);
        jg.drawString(s_no,60,750+index*15);
	jg.drawString(datetime, 105, 750+index*15);
	jg.drawString(flow, 320, 750+index*15);
	//jg.drawString(s_no, 475, 750+index*15);
	//jg.drawString(los, 625, 750+index*15);
	
	jg.drawString(los, 465, 750+index*15);
	
	
	jg.paint();
}

function DrawTable()
{
	/*jg.setColor("#000000");
	jg.drawString("Start date/time: ", 100, 730);
	jg.drawString(t1, 220, 730);
	jg.drawString("End date/time: ", 400, 730);
	jg.drawString(t2, 520, 730);
	jg.drawRect(100,750,600,15);
	jg.fillRect(100,750,600,15);
	jg.setColor("#FFFFFF");
	jg.drawLine(250,750,250,765);
	jg.drawLine(400,750,400,765);
	jg.drawLine(550,750,550,765);
	jg.drawString("Time", 150, 750);
	jg.drawString("FLOW", 300, 750);
	jg.drawString("S_NO", 450, 750);
	jg.drawString("LOS", 600, 750);*/
	
	jg.setColor("#000000");
	jg.drawString("Start date/time: ", 50, 730);
	jg.drawString(t1, 160, 730);
	jg.drawString("End date/time: ", 350, 730);
	jg.drawString(t2, 450, 730);
	jg.drawRect(50,750,500,15);
	jg.fillRect(50,750,500,15);
	jg.setColor("#FFFFFF");
	jg.drawLine(100,750,100,765);
	jg.drawLine(250,750,250,765);
	jg.drawLine(400,750,400,765);
	jg.drawLine(550,750,550,765);
	jg.drawString("S_No", 60,750);
	jg.drawString("Time", 150, 750);
	jg.drawString("FLOW", 300, 750);
	jg.drawString("LOS", 450, 750);
	
}

function myDrawFunction()
{
	var cnt;
	jg.setColor("#0000FF");

	jg.setPrintable(true);
	/*if(interval == 15){
		minx = 0; maxx = 3024; 		xstep = 125;	noXstep = ((maxx - minx) / xstep) * 4;
		miny = 0; maxy = 110;		ystep = 10;		noYstep = (maxy - miny) / ystep;	
		xrange = maxx - minx; 	yrange = maxy - miny;
		TotalXStep = ((xstep * 800) / xrange) / 4;
	}
	else{
		minx = 0; maxx = 3000; 		xstep = 125;	noXstep = ((maxx - minx) / xstep) * 2;
		miny = 0; maxy = 110;		ystep = 10;		noYstep = (maxy - miny) / ystep;
		xrange = maxx - minx; 	yrange = maxy - miny;
		TotalXStep = ((xstep * 800) / xrange) / 2;
	}*/
	if(interval == 15){
		minx = 0; maxx = 2400; 		xstep = 96;		noXstep = ((maxx - minx) / xstep); // noXstep = 25
		miny = 0; maxy = 110;		ystep = 11;		noYstep = (maxy - miny) / ystep;   // noYstep = 10	
		xrange = maxx - minx; 	yrange = maxy - miny;
		TotalXStep = ((noXstep * 800) / xrange);	// TotalXStep = 8.33
		
	}
	else{
		minx = 0; maxx = 2400; 		xstep = 48;		noXstep = ((maxx - minx) / xstep) ; // noXstep = 50
		miny = 0; maxy = 110;		ystep = 11;		noYstep = (maxy - miny) / ystep;	// noYstep = 10
		xrange = maxx - minx; 	yrange = maxy - miny;
		TotalXStep = ((noXstep * 800) / xrange);	// TotalXStep = 16.67
		
	}
	//TotalYStep = ((ystep * 500) / yrange);
	TotalYStep = ((noYstep * 500) / yrange);		// TotalYStep = 45

	jg.drawString("Arterial Road Network Performance Analysis", WIDTH/2-150,30);
	jg.drawString("Traffic Data for Corridor (arterial road) & Associated Entrance & Exit",WIDTH/2-150,HEIGHT-10);

	jg.drawRect(50,50,WIDTH-100,HEIGHT-80);
	jg.drawLine(STARTX, STARTY, STARTX+800, STARTY);
	jg.drawLine(STARTX, STARTY, STARTX, STARTY-500);

	//jg.setFont(new Font("Serif", Font.BOLD, 12));
	jg.setColor("#000000");
	if(interval == 15)
		jg.drawString("Time(15min interval)", WIDTH/2-60, STARTY + 50);
	else
		jg.drawString("Time(30min interval)", WIDTH/2-60, STARTY + 50);

	jg.drawString("V/C", STARTX-10, STARTY-520);

	drawXMarks();
	drawYMarks();

	DrawTable();

	for(cnt=0; cnt < <%=totalLevel%>; cnt++){
		if(cnt == 0)		PlotLevel(<%=apy[0]%>, cnt);
		if(cnt == 1)		PlotLevel(<%=apy[1]%>, cnt);
		if(cnt == 2)		PlotLevel(<%=apy[2]%>, cnt);
		if(cnt == 3)		PlotLevel(<%=apy[3]%>, cnt);
		if(cnt == 4)		PlotLevel(<%=apy[4]%>, cnt);
	}

	// draw legend box & details
	PaintLegendBox();

	// setFont("font-family","size+unit",style)
	// FONT.PLAIN, FONT.BOLD, FONT.ITALIC, FONT.ITALIC_BOLD, FONT.BOLD_ITALIC
	jg.setColor("#FF9900");
	jg.setFont("Time New Roman", "25px", "bold");
	jg.drawString("<%=RoadName%>", WIDTH/2-150, 50);

	jg.paint();
}
myDrawFunction();

function drawCircle(x, y)
{
	jg.drawEllipse(x, y-2, 5, 5);
	jg.fillEllipse(x, y-2, 5, 5);
}

function drawDiamond(x, y)
{
	jg.drawLine(x, y-3, x-3, y);
	jg.drawLine(x-3, y, x, y+3);
	jg.drawLine(x, y+3, x+3, y);
	jg.drawLine(x+3, y, x, y-3);
}

function drawSquare(x, y)
{
	jg.drawLine(x-3, y-3, x+3, y-3);
	jg.drawLine(x-3, y-3, x-3, y+3);
	jg.drawLine(x-3, y+3, x+3, y+3);
	jg.drawLine(x+3, y+3, x+3, y-3);
}

function drawStar(x, y)
{
	jg.drawLine(x, y-3, x, y+3);
	jg.drawLine(x-3, y, x+3, y);
	jg.drawLine(x-3, y-3, x+3, y+3);
	jg.drawLine(x-3, y+3, x+3, y-3);
}

function drawTriangle(x, y)
{
	jg.drawLine(x, y-3, x-3, y+3);
	jg.drawLine(x-3, y+3, x+3, y+3);
	jg.drawLine(x+3, y+3, x, y-3);
}

function PlotPoint(initvalue, whichday, xvalue, yvalue){
	var xcor, ycor;
	
	//xvalue = 1200;
	//yvalue = 55;

	if(initvalue == 0){
		linex = STARTX; liney = STARTY;
	}

	xcor = STARTX + (xvalue*800/xrange);
	ycor = STARTY - (yvalue*500/yrange);

	if(whichday == 1){
		//jg.setColor("#CCCCFF");
		jg.setColor(day1colour);
		drawTriangle(xcor, ycor);
	}
	else if(whichday == 2){
		//jg.setColor("#CC66FF");
		jg.setColor(day2colour);
		drawDiamond(xcor, ycor);
	}
	else if(whichday == 3){
		//jg.setColor("#FFCCCC");
		jg.setColor(day3colour);
		drawCircle(xcor, ycor);
	}
	else if(whichday == 4){
		//jg.setColor("#FF66CC");
		jg.setColor(day4colour);
		drawSquare(xcor, ycor);		
	}
	else if(whichday == 5){
		//jg.setColor("#993399");
		jg.setColor(day5colour);
		drawStar(xcor, ycor);
	}

	jg.setFont("Time New Roman", "15px", "bold");
	//xcor = STARTX + (xvalue*800/xrange);
	//ycor = STARTY - (yvalue*500/yrange);

	

	//jg.drawString("*", xcor, ycor);
	//jg.drawRect(xcor, ycor, 2,2);
	//drawDiamond(xcor, ycor);
	
	jg.drawLine(linex, liney, xcor, ycor);
	linex = xcor;
	liney = ycor;
	
	jg.paint();
	
}

</script>

<%
	int x=0, y=0, q=0;
	int count=1;
	String strcall="";
	double my=0.0;
	CallableStatement cs=null;
	ResultSet rs1=null;
	String datetime=null;
	String LOSvalue=null;

	strcall = "{call dbo.TEWG.ARTERIA_ROAD_PERFORM_6_2(to_date('";
	strcall = strcall.concat(startD);
	strcall = strcall.concat("', 'DD/MM/YYYY'), to_date('");
	strcall = strcall.concat(endD);
	strcall = strcall.concat("', 'DD/MM/YYYY'),");
	strcall = strcall.concat(selCapacity);
	strcall = strcall.concat(",");
	strcall = strcall.concat(selInterval);
	strcall = strcall.concat(",");
	strcall = strcall.concat(selLOSVer);
	strcall = strcall.concat(")}");
	
	//strcall = strcall.concat(")}");
	//out.println("call: " + strcall + "<br>");
	
	//MYdboBean5.setSQLQuery("Select * from dbo.TEWG_CURVE");
	try{
		MYdboBean5.makeConnection();
		MYdboBean5.checkStatement();
		if(MYdboBean5.checkCallStatement(strcall)){
			cs = MYdboBean5.getcs();
			rs1= cs.executeQuery();
		}
		
	
	}catch(Exception e){
		MYdboBean5.takeDown();
		%>
		<script>popMsg('Access database error 6!!')</script>
		<%
	}
	MYdboBean5.takeDown();
	for(int p=0; p<totalDay; p++){
		sql = "SELECT * FROM dbo.TEWG_ARTERIALROAD where to_char(DATE_TIME,'DD/MM/YYYY')='";
		if(p == 0){
			sql = sql.concat(startD);		
		}
		else if(p == 1){
			sql = sql.concat(day2);	
		}
		else if(p == 2){
			sql = sql.concat(day3);	
		}
		else if(p == 3){
			sql = sql.concat(day4);	
		}
		else if(p == 4){
			sql = sql.concat(day5);	
		}
		//sql = sql.concat("','DD/MM/YYYY')");
		sql = sql.concat("'");
		
		//out.println("sql: " + sql + "<br>");
		
		q = 0;
		try{
			MYdboBean6.makeConnection();
			MYdboBean6.setSQLQuery(sql);													
			if(MYdboBean6.checkStatement()){											
				if(MYdboBean6.RunQuery()){											
					while(MYdboBean6.getNextRec()){	
						y = 0;
													
						x = MYdboBean6.getIntColumn("S_NO");
						y = MYdboBean6.getIntColumn("FLOW");
						datetime = MYdboBean6.getStrColumn("DATE_TIME");
						LOSvalue = MYdboBean6.getStrColumn("LOS"); 
						
						
						//if((x != 0) && (y != 0)){
                                                        /*
							if(selInterval.equals("30")){
								x = x * 50;//80;//30
							}
							else{
								x = x * 25;//160;//15
							}
                                                        */							
							if(q == 0){
							%>
								<script>PlotPoint(0, <%=p%>+1, <%=x%>,<%=y%>);</script>
								<script>DrawRow(<%=count++%>,'<%=datetime%>',<%=x%>,<%=y%>, '<%=LOSvalue%>');</script>
							<%
								q = 1;
							}
							else{
							%>
								<script>PlotPoint(1, <%=p%>+1, <%=x%>,<%=y%>);</script>
								<script>DrawRow(<%=count++%>,'<%=datetime%>',<%=x%>,<%=y%>, '<%=LOSvalue%>');</script>
							<%
							}						
						//}
					}// while
				}// if(MYdboBean6.RunQuery())
			}// if(MYdboBean6.checkStatement())
		}catch(Exception e){
		MYdboBean6.takeDown();
		%>
		<script>popMsg('Access database error6!!')</script>
		<%
		}
		MYdboBean6.takeDown();				
	}// for	
	}
	//}// if(dataErr == 0)
%>

</body>

</html>

