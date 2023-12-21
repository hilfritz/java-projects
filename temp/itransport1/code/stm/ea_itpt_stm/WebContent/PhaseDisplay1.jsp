<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title>Draw GLIDE Junction Phase Diagram</title>
<script type="text/javascript" src="wz_jsgraphics.js"></script>
</head>

<%@ page language="java" import="TrafManage.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="TrafManage.DboBean"></jsp:useBean>

<%
	String siteid;
	String sql="";
	String str1="", str2="";
	String[] PhaseName;
	int[][] SigGrpNo = new int[10][10];
	int i, j, m;
	int	TotalArm=0, TotalPhase=0;
	int itemp1, itemp2, SigGrpCount;
	int[] ArmNo;
	int[] ArmAngle;
	int[] PhaseSigGrp;
	int SigGrpNumber=0, DirType=0, EntryArm=0, ExitArm=0;
	int StartAngle=0, EndAngle=0;

	ArmNo = new int[10];
	ArmAngle = new int[10];
	PhaseName= new String[10];
	PhaseSigGrp= new int[10];

	for(i=0; i<10; i++){
		ArmNo[i] = 0;
		ArmAngle[i] = 0;
		PhaseName[i] = "0";
		PhaseSigGrp[i] = 0;
		for(j=0; j<10; j++){
			SigGrpNo[i][j] = 0;
		}
	}

%>

<script language="javascript">

function popMsg(Msg){
	alert(Msg);
	top.document.location = "Template.html";
}
</script>

<body bgcolor="#FFFFCC">
<%
	siteid = (String)session.getAttribute("siteid");
	
	out.println ("SITE_ID: " + siteid + "<br>");
%>

<div id="myCanvas" style="position:relative;height:500px;width:100%;"></div>
<script language="javascript">
<!--

// one time initialization of the _JavaScript variable
//var totalph = '<%= session.getAttribute("totalph") %>'; 

var armdetail = '<%= session.getAttribute("arminfo") %>'; 
var queryString="";
var totalbox=1;

var armPHA, armPHB, armPHC, armPHD;
var StartB, StartC, StartD, StartE;

var box1_Basex1=10;
var box1_Basey1=50;
var box2_Basex1=120;
var box2_Basey1=50;
var stx, sty;				
var PhaseBox_Distance=120;
var MAX_PHASE=4;
var Type1=0, Type2=0, Type3=0, Type4=0;
var Ang1=0, Ang2=0, Ang3=0, Ang4=0;
var ARMLENGTH=30;
var TURNLENGTH=10;
var HANDLENGTH=5;
var PI=3.142;
var jg = new jsGraphics("myCanvas");

function drawThroughArm(mode, cx, cy, armAng, arrow)
{
	var px1, px2, py1, py2;
	var px, py;
	var diffx, diffy;
	var arm1x, arm1y, arm2x, arm2y;
	var armAngle1, armAngle2;
	var myangle1, myangle2;
	var chkAng;
	var angDegree;
	var len;

	if(mode == 1){
		len = ARMLENGTH;
	}
	else if((mode == 2) || (mode == 3)){
		len = TURNLENGTH;
	}

	angDegree = armAng * PI / 180;
	//document.write("ang: " + angDegree + "<br>");
	diffx = (len*Math.cos(angDegree));
	diffy = (len*Math.sin(angDegree));
	//document.write("diffx: " + diffx + "<br>");
	
	jg.setColor("#ffffff");
	jg.drawLine(cx, cy, cx-diffx, cy-diffy);		
	
	if(arrow == 1){
		chkAng = armAng;
	
		myangle1 = parseInt(-135 + parseInt(chkAng));
		myangle2 = parseInt(-45 + parseInt(chkAng));

		armAngle1  = myangle1 * PI / 180;
		armAngle2  = myangle2 * PI / 180;

		arm1x = (HANDLENGTH*Math.cos(armAngle1));
		arm1y = (HANDLENGTH*Math.sin(armAngle1));

		arm2x = (HANDLENGTH*Math.cos(armAngle2));
		arm2y = (HANDLENGTH*Math.sin(armAngle2));
	
		px = cx-diffx; 	py = cy-diffy;		px1= px-arm1x;		py1= py-arm1y;		px2= px+arm2x; 	py2= py+arm2y;
		jg.drawLine(px, py, px1, py1);				
		jg.drawLine(px, py, px2, py2);
		jg.paint();
	}
}

function drawTRightArm(cx, cy, armAng)
{
	var px1, px2, py1, py2;
	var px, py;
	var diffx, diffy;
	var arm1x, arm1y, arm2x, arm2y;
	var armAngle1, armAngle2;
	var angDegree;
	var chkAng="";
	var turnAng=0;
	var strAng="0";

	chkAng = armAng;
	
	angDegree = armAng * PI / 180;
	diffx = (20*Math.cos(angDegree));
	diffy = (20*Math.sin(angDegree));
	
	jg.setColor("#ffffff");
	jg.drawLine(cx, cy, cx-diffx, cy-diffy);
	
	turnAng = parseInt(parseInt(chkAng) + 30);
	if(turnAng < 100){
		strAng = strAng.concat(turnAng.toString());
	}
	else
		strAng = turnAng.toString();
	
	drawThroughArm(2, cx-diffx, cy-diffy, strAng, 1);
}

function drawTLeftArm(cx, cy, armAng)
{
	var px1, px2, py1, py2;
	var px, py;
	var diffx, diffy;
	var arm1x, arm1y, arm2x, arm2y;
	var armAngle1, armAngle2;
	var angDegree;
	var chkAng="";
	var turnAng=0;
	var strAng="0";
	
	angDegree = armAng * PI / 180;
	diffx = (20*Math.cos(angDegree));
	diffy = (20*Math.sin(angDegree));
	
	jg.setColor("#ffffff");
	jg.drawLine(cx, cy, cx-diffx, cy-diffy);	
	
	turnAng = parseInt(parseInt(chkAng) - 30);
	if(turnAng < 100){
		strAng = strAng.concat(turnAng.toString());
	}
	else
		strAng = turnAng.toString();

	drawThroughArm(3, cx-diffx, cy-diffy, strAng, 1);
}

function DrawSigGrp(boxNo, phNo, totSigCount, sigGrpNo, dirNo, startAngle, endAngle)
{
	var startx, starty;
	var stepx, stepy;
	var cx, cy, sx, sy, ex, ey;
	var ang, angDeg, len;
	var myangle1, myangle2;
	var armAngle1, armAngle2;
	var arm1x, arm1y, arm2x, arm2y;
	var px, px1, px2, py, py1, py2;

	len = ARMLENGTH;

	document.write("ph: " + phNo + "-totsig: " + totSigCount + "-sig: " + sigGrpNo + "-dir: " + dirNo + "-startAng: " + startAngle + "--endAng: " + endAngle + "<br>");
	
	/*if(boxNo == 1){
		if(phNo == 0){		startx = box1_Basex1;	starty = box1_Basey1};		
		else if(phNo == 1){	startx = box1_Basex1;	starty = box1_Basey1+120};		
		else if(phNo == 2){	startx = box1_Basex1;	starty = box1_Basey1+240};		
		else if(phNo == 3){	startx = box1_Basex1;	starty = box1_Basey1+360};		

		if(dirNo == 1){			// signal group type is thru
			stepy = parseInt(100 / (totSigCount + 1));
			stepy = stepy * sigGrpNo;
			document.write("stepy: " + stepy + "<br>");
			if(startAngle == 0)	ang = endAngle;
			else{
				ang = endAngle - startAngle;
				if(ang < 0)	ang = ang + 180;
			}
			
			if(ang > 0)		drawThroughArm(1,startx+30,starty+stepy,ang);
			else			drawThroughArm(1,startx+60,starty+stepy,ang);
			
			//drawThroughArm(1,startx+30,starty+stepy,ang);
		}
	}*/
	if(boxNo == 1){
		if(phNo == 0){		startx = box1_Basex1;	starty = box1_Basey1};		
		else if(phNo == 1){	startx = box1_Basex1;	starty = box1_Basey1+120};		
		else if(phNo == 2){	startx = box1_Basex1;	starty = box1_Basey1+240};		
		else if(phNo == 3){	startx = box1_Basex1;	starty = box1_Basey1+360};		

		if(dirNo == 1){			// signal group type is thru
			stepy = parseInt(100 / (totSigCount + 1));
			stepy = stepy * sigGrpNo;			
			cx =  startx + 50;	cy = starty + stepy;
			drawThroughArm(1, startx+50, starty+stepy, startAngle, 0);
			drawThroughArm(1, startx+50, starty+stepy, endAngle, 1);
		}
		else if(dirNo == 2){			// signal group type is turn right
			stepy = parseInt(100 / (totSigCount + 1));
			stepy = stepy * sigGrpNo;			
			cx =  startx + 50;	cy = starty + stepy;
			drawTRightArm(startx+50, starty+stepy, startAngle-endAngle);
		}
		else if(dirNo == 3){			// signal group type is turn left
			stepy = parseInt(100 / (totSigCount + 1));
			stepy = stepy * sigGrpNo;			
			cx =  startx + 50;	cy = starty + stepy;
			drawTLeftArm(startx+50, starty+stepy, startAngle);
		}
	}

	else{

	}
	jg.paint();
}

function myDrawFunction(totalph)
{
	jg.setColor("#aa0000"); 
	drawBox(totalph);
	//jg.paint();
}

function drawBox(totalph, ph1name, ph2name, ph3name, ph4name, ph5name, ph6name)
{
	var i, j, m, ang;
	var startx, starty;
	var xx, yy;
	var phChar;
	
	ang = 0;
	
	// to be removed if want to centralise the box display
	stx = box1_Basex1;
	sty = box1_Basey1;
	
	// ************************ //
	startx = stx;
	starty = sty;
			
	for(i=1; i<=totalbox; i++){
		jg.setColor("#000000");
							
		if(i==1){
			jg.drawString("BOX ", box1_Basex1, box1_Basey1-45);
			jg.drawString(i, box1_Basex1+30, box1_Basey1-45);
			jg.drawString(totalph, box1_Basex1, box1_Basey1-15);
			jg.drawString("PHASE", box1_Basex1+8, box1_Basey1-15);
		}
		else{
			jg.drawString("BOX ", box2_Basex1, box2_Basey1-45);
			jg.drawString(i, box2_Basex1+30, box2_Basey1-45);
		}
		jg.setColor("#aa0000");
		
		if (i==2){
			startx = stx+120;
			starty = sty;
		}
		
		for(j=0; j<totalph; j++){ 
			starty = sty + j*120;
			jg.setColor("#0033cc"); // blue
			jg.fillRect(startx, starty, 100, 100);
			jg.drawRect(startx, starty, 100, 100);
							
			// write phase A, B, C,... into the phase box
			jg.setColor("#ffffff");
		
			if(j == 0)		phChar = ph1name;
			else if(j == 1)	phChar = ph2name;
			else if(j == 2)	phChar = ph3name;
			else if(j == 3)	phChar = ph4name;
			else if(j == 4)	phChar = ph5name;
			else if(j == 5)	phChar = ph6name;

			jg.drawString(phChar , startx+5, starty+100-15);
			
			if(i == 1){
				//getArmInfo(j, startx+50, starty+50);
			}
		}
	} 
	jg.paint();
}
-->

</script>

<%
	try{
		MYdboBean.makeConnection();			
		
		// ************* get arm information of the selected site id ************** // 
		try{
			sql = "SELECT ARM_NO, ARM_ANGLE FROM dbo.SITE_ARM_CONFIG where site_id=";
			sql = sql.concat(siteid);
			sql = sql.concat(" order by ARM_NO");
			MYdboBean.setSQLQuery(sql);
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){									
						itemp1 = MYdboBean.getIntColumn("ARM_NO");
						itemp2 = MYdboBean.getIntColumn("ARM_ANGLE");
						ArmNo[TotalArm] = itemp1;
						ArmAngle[TotalArm] = itemp2;
						TotalArm++;
					}
				}
			}
		}
		catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		

		// ************* get phase information of the selected site id ************** // 
		try{
			sql = "SELECT PHASE_NAME FROM dbo.SITE_PHASE_CONFIG where site_id=";
			sql = sql.concat(siteid);
			sql = sql.concat(" order by PHASE_NAME");
			MYdboBean.setSQLQuery(sql);
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){									
						str1 = MYdboBean.getStrColumn("PHASE_NAME");
						PhaseName[TotalPhase] = str1;
						TotalPhase++;
					}
				}
			}
		}
		catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		
		%>
		<script>drawBox(<%=TotalPhase%>, '<%=PhaseName[0]%>', '<%=PhaseName[1]%>', '<%=PhaseName[2]%>', '<%=PhaseName[3]%>')</script>
		<%

		// ************* get signal group information of the selected site id ************** // 
		for(i=0; i<TotalPhase; i++){
			j=0;
			try{
				sql = "SELECT * FROM table(select SIGNAL_GRP_NO_LIST from dbo.SITE_PHASE_CONFIG where site_id=";
				sql = sql.concat(siteid);
				sql = sql.concat("and PHASE_NAME='");
				sql = sql.concat(PhaseName[i]);
				sql = sql.concat("')");
				MYdboBean.setSQLQuery(sql);
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){											
						while(MYdboBean.getNextRec()){									
							str1 = MYdboBean.getStrColumn("COLUMN_VALUE");
							SigGrpNo[i][j++] = Integer.parseInt(str1);
						}
						PhaseSigGrp[i] = j;
					}
				}
			}
			catch(Exception e){
				MYdboBean.takeDown();
				%>	
					<script>popMsg('Access database error!!')</script>
				<%
			}
		}
		
		for(i=0; i<TotalPhase; i++){
			//out.println("Phase: " + i + "<br>");
			SigGrpCount = 0;
			for(j=0; j<PhaseSigGrp[i]; j++){
				if(SigGrpNo[i][j] != 0){
					//out.println("SigGrp: " + j + "<br>");
					SigGrpCount++;
				try{
					sql = "SELECT * FROM dbo.SITE_SIGNAL_GRP_CONFIG where SITE_ID=";
					sql = sql.concat(siteid);
					sql = sql.concat(" and SIGNAL_GRP_NO=");
					sql = sql.concat("" + SigGrpNo[i][j]);
					MYdboBean.setSQLQuery(sql);
					if(MYdboBean.checkStatement()){											
						if(MYdboBean.RunQuery()){											
							while(MYdboBean.getNextRec()){									
								SigGrpNumber	= MYdboBean.getIntColumn("Signal_Grp_No");
								DirType			= MYdboBean.getIntColumn("Dir_Type");
								EntryArm		= MYdboBean.getIntColumn("Entry_Arm_No");
								ExitArm			= MYdboBean.getIntColumn("Exit_Arm_No");
								//out.println("No: " + SigGrpNumber + "--Dir: " + DirType + "--Entry: " + EntryArm + "**Angle: ");
								for(m=0; m<TotalArm; m++){
									if(ArmNo[m] == EntryArm){
										StartAngle = ArmAngle[m];
										//out.println(StartAngle);
									}
								}
								//out.println("--Exit: " + ExitArm + "**Angle: ");
								for(m=0; m<TotalArm; m++){
									if(ArmNo[m] == ExitArm){
										EndAngle = ArmAngle[m];
										//out.println(EndAngle);
									}
								}
								// DrawSigGrp(phase number, signal group count, direction, startangle, endangle)
								%>
								<script>DrawSigGrp(1, <%=i%>, <%=PhaseSigGrp[i]%>, <%=SigGrpCount%>, <%=DirType%>, <%=StartAngle%>, <%=EndAngle%>)</script>
								<%
								//out.println("<br>");
							}
						}
					}
				}
				catch(Exception e){
					MYdboBean.takeDown();
					%>	
						<script>popMsg('Access database error!!')</script>
					<%
				}
				}// if(SigGrpNo[i][j] != 0){
			}
			out.println("<br>");
		}

	}catch(Exception e){
		MYdboBean.takeDown();
		%>
			<script>popMsg('Access database error!!')</script>
		<%
	}
	MYdboBean.takeDown();
%>


</body>
</html>