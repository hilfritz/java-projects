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
	String[] PHName;
	int LeftToRight=0;
	int[][] SigGrpNo = new int[10][10];
	int i, j, m;
	int	TotalArm=0, TotalPH=0;
	int count=0, itemp1=0, itemp2=0, SigGrpCount=0;
	int[] ArmNo;
	int[] ArmAngle;
	int[] PHSigGrp;
	int[] PHArrow;
	int SigGrpNumber=0, DirType=0, EntryArm=0, ExitArm=0;
	int StartAngle=0, EndAngle=0;

	ArmNo = new int[10];
	ArmAngle = new int[10];
	PHName= new String[10];
	PHSigGrp= new int[10];
	PHArrow= new int[10];

	for(i=0; i<10; i++){
		ArmNo[i] = 0;
		ArmAngle[i] = 0;
		PHName[i] = "0";
		PHSigGrp[i] = 0;
		PHArrow[i] = 0;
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
var LtoR=<%=LeftToRight%>;

var armPHA, armPHB, armPHC, armPHD;
var StartB, StartC, StartD, StartE;

var box1_Basex1=10;
var box1_Basey1=50;
var box2_Basex1=120;
var box2_Basey1=50;
var stx, sty;				
var PHBox_Distance=120;
var MAX_PHASE=4;
var Type1=0, Type2=0, Type3=0, Type4=0;
var Ang1=0, Ang2=0, Ang3=0, Ang4=0;
//var ARMLENGTH=30;
//var TURNLENGTH=10;
var ARMLENGTH=30;
var TURNLENGTH=10;
var HANDLENGTH=5;
var PI=3.142;
var jg = new jsGraphics("myCanvas");

function drawHead(mode, cx, cy, ang){

	var px1, px2, py1, py2;
	var px, py;
	var arm1x, arm1y, arm2x, arm2y;
	var armAngle1, armAngle2;
	var myangle1, myangle2;

	//myangle1 = parseInt(-135 + parseInt(ang));
	//myangle2 = parseInt(-45 + parseInt(ang));

	myangle1 = -135 + ang;
	myangle2 = -45 + ang;

	armAngle1  = myangle1 * PI / 180;
	armAngle2  = myangle2 * PI / 180;

	arm1x = (HANDLENGTH*Math.cos(armAngle1));
	arm1y = (HANDLENGTH*Math.sin(armAngle1));

	arm2x = (HANDLENGTH*Math.cos(armAngle2));
	arm2y = (HANDLENGTH*Math.sin(armAngle2));
	
	if(mode == 1){
		px = cx; 	py = cy;		px1= px-arm1x;		py1= py-arm1y;		px2= px+arm2x; 	py2= py+arm2y;
		jg.drawLine(px, py, px1, py1);				
		jg.drawLine(px, py, px2, py2);
	}
	else{		
		px = cx; 	py = cy;	px1= px-(-arm1x);	py1= py-(-arm1y);	px2= px+(-arm2x); 	py2= py+(-arm2y);
		jg.drawLine(px, py, px1, py1);				
		jg.drawLine(px, py, px2, py2);
	}
}

function drawThroughArm(cx, cy, StartAng, EndAng)
{
	var px1, px2, py1, py2;
	var px, py;
	var diffx, diffy;
	var StartDeg, EndDeg;
	var StartDiffx, StartDiffy;
	var EndDiffx, EndDiffy;
	var StartX, StartY;
	var EndX, EndY;
	
	StartDeg = StartAng * PI / 180;
	EndDeg = EndAng * PI / 180;

	StartDiffx = (String)(ARMLENGTH*Math.cos(StartDeg));
	StartDiffy = (String)(ARMLENGTH*Math.sin(StartDeg));
	StartX = cx - StartDiffx;
	StartY = cy - StartDiffy;

	EndDiffx = (String)(ARMLENGTH*Math.cos(EndDeg));
	EndDiffy = (String)(ARMLENGTH*Math.sin(EndDeg));
	EndX = cx - EndDiffx;
	EndY = cy - EndDiffy;
	
	jg.setColor("#FFFFFF");
	//if((StartAng == 0)||(EndAng == 0))	jg.drawLine(cx, cy, EndX, EndY);		
	//else				jg.drawLine(StartX, StartY, EndX, EndY);		
	jg.drawLine(cx, cy, EndX, EndY);

	drawHead(1, EndX, EndY, EndAng);
}

/*function drawThroughArm(mode, cx, cy, armAng, arrow)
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
}*/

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

	angDegree = armAng * PI / 180;
	diffx = (20*Math.cos(angDegree));
	diffy = (20*Math.sin(angDegree));
	
	jg.setColor("#ffffff");
	jg.drawLine(cx, cy, cx-diffx, cy-diffy);
	
	turnAng = parseInt(parseInt(armAng) + 30);
	if(turnAng < 100){
		strAng = strAng.concat(turnAng.toString());
	}
	else
		strAng = turnAng.toString();
	
	//drawThroughArm(2, cx-diffx, cy-diffy, strAng, 1);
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
	
	turnAng = parseInt(parseInt(armAng) - 30);
	if(turnAng < 100){
		strAng = strAng.concat(turnAng.toString());
	}
	else
		strAng = turnAng.toString();

	//drawThroughArm(3, cx-diffx, cy-diffy, strAng, 1);
}

function drawPedArm(cx, cy, StartAng, EndAng)
{
	var px1, px2, py1, py2;
	var px, py;
	var diffx, diffy;
	var StartDeg, EndDeg;
	var StartDiffx, StartDiffy;
	var EndDiffx, EndDiffy;
	var StartX, StartY;
	var EndX, EndY;
	
	StartDeg = StartAng * PI / 180;
	EndDeg = EndAng * PI / 180;

	StartDiffx = (String)(ARMLENGTH*Math.cos(StartDeg));
	StartDiffy = (String)(ARMLENGTH*Math.sin(StartDeg));
	StartX = cx - StartDiffx;
	StartY = cy - StartDiffy;

	EndDiffx = (String)(ARMLENGTH*Math.cos(EndDeg));
	EndDiffy = (String)(ARMLENGTH*Math.sin(EndDeg));
	EndX = cx - EndDiffx;
	EndY = cy - EndDiffy;
	
	jg.setColor("#FFFFFF");
	//if(StartAng == 0)	jg.drawLine(cx, cy, EndX, EndY);		
	//else				jg.drawLine(StartX, StartY, EndX, EndY);	
	
	jg.drawLine(cx, cy, EndX, EndY);

	drawHead(cx, cy, EndAng);
	drawHead(EndX, EndY, EndAng);
}

/*function drawPedArm(cx, cy, armAng)
{
	var px1, px2, py1, py2;
	var px, py;
	var diffx, diffy;
	var arm1x, arm1y, arm2x, arm2y;
	var armAngle1, armAngle2;
	var myangle1, myangle2;
	var angDegree;
	
	angDegree = armAng * PI / 180;
	diffx = (15*Math.cos(angDegree));
	diffy = (15*Math.sin(angDegree));
	
	jg.setColor("#ffffff");
	jg.drawLine(cx, cy, cx-diffx, cy-diffy);		
	
	chkAng = armAng;

	myangle1 = parseInt(-135 + parseInt(chkAng));
	myangle2 = parseInt(-45 + parseInt(chkAng));

	armAngle1  = myangle1 * PI / 180;
	armAngle2  = myangle2 * PI / 180;

	arm1x = (5*Math.cos(armAngle1));
	arm1y = (5*Math.sin(armAngle1));

	arm2x = (5*Math.cos(armAngle2));
	arm2y = (5*Math.sin(armAngle2));

	px = cx-diffx; 	py = cy-diffy;		px1= px-arm1x;		py1= py-arm1y;		px2= px+arm2x; 	py2= py+arm2y;
	jg.drawLine(px, py, px1, py1);				
	jg.drawLine(px, py, px2, py2);

	px = cx; 	py = cy;	px1= px-(-arm1x);	py1= py-(-arm1y);	px2= px+(-arm2x); 	py2= py+(-arm2y);
	jg.drawLine(px, py, px1, py1);				
	jg.drawLine(px, py, px2, py2);
	
}*/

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
	
	if(boxNo == 1){
		if(phNo == 0){		startx = box1_Basex1;	starty = box1_Basey1};		
		else if(phNo == 1){	startx = box1_Basex1;	starty = box1_Basey1+120};		
		else if(phNo == 2){	startx = box1_Basex1;	starty = box1_Basey1+240};		
		else if(phNo == 3){	startx = box1_Basex1;	starty = box1_Basey1+360};

		if(LtoR == 0){
			ang = endAngle - startAngle;
			if(endAngle == 0)	ang = startAngle;
			if(ang < 0){	
				if(-ang > 90)	ang = ang + 360;
				else			ang = ang + 180;
				if(ang < 0){
					ang = startAngle;
				}
			}

			if(dirNo == 1){			// signal group type is thru
				stepy = parseInt(100 / (totSigCount + 1));
				stepy = stepy * sigGrpNo;			
				//drawThroughArm(1, startx+50, starty+stepy, startAngle, 0);
				//drawThroughArm(1, startx+50, starty+stepy, endAngle, 1);
				drawThroughArm(startx+50, starty+stepy, startAngle, endAngle);
			}
			else if(dirNo == 2){			// signal group type is turn right
				stepy = parseInt(100 / (totSigCount + 1));
				stepy = stepy * sigGrpNo;			
				drawTRightArm(startx+50, starty+stepy, ang, 1);
			}
			else if(dirNo == 3){			// signal group type is turn left
				stepy = parseInt(100 / (totSigCount + 1));
				stepy = stepy * sigGrpNo;			
				drawTLeftArm(startx+50, starty+stepy, ang, 1);
			}
			else if(dirNo == 4){			// signal group type is turn left
				stepy = parseInt(100 / (totSigCount + 1));
				stepy = stepy * sigGrpNo;			
				drawPedArm(startx+50, starty+stepy, startAngle, endAngle);
			}
		}
		else{
			/*ang = endAngle - startAngle;
			if(endAngle == 0)	ang = startAngle;
			if(ang < 0){	
				if(-ang > 90)	ang = ang + 360;
				else			ang = ang + 180;
				if(ang < 0){
					ang = startAngle;
				}
			}

			if(dirNo == 1){			// signal group type is thru
				stepx = parseInt(100 / (totSigCount + 1));
				stepx = stepx * sigGrpNo;			
				drawThroughArm(1, startx+stepx, starty+50, startAngle, 0);
				drawThroughArm(1, startx+stepx, starty+50, endAngle, 1);
			}
			else if(dirNo == 2){			// signal group type is turn right
				stepx = parseInt(100 / (totSigCount + 1));
				stepx = stepx * sigGrpNo;			
				drawTRightArm(startx+stepx, starty+50, ang, 1);
			}
			else if(dirNo == 3){			// signal group type is turn left
				stepy = parseInt(100 / (totSigCount + 1));
				stepy = stepy * sigGrpNo;			
				drawTLeftArm(startx+stepx, starty+50, ang, 1);
			}
			else if(dirNo == 4){			// signal group type is turn left
				stepy = parseInt(100 / (totSigCount + 1));
				stepy = stepy * sigGrpNo;			
				drawPedArm(startx+stepx, starty+50, ang);
			}*/
		}
	}

	else{

	}
	jg.paint();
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
		// Arm 1 - 0 deg; Arm 2 - 180 deg; Arm 3 - 270 deg;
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
						if((itemp2 >= 45) || (itemp2 <= 225))	LeftToRight=1;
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
		// A, B, C, D
		try{
			sql = "SELECT PHASE_NAME FROM dbo.SITE_PHASE_CONFIG where site_id=";
			sql = sql.concat(siteid);
			sql = sql.concat(" order by PHASE_NAME");
			MYdboBean.setSQLQuery(sql);
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){									
						str1 = MYdboBean.getStrColumn("PHASE_NAME");
						PHName[TotalPH] = str1;
						TotalPH++;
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
		<script>drawBox(<%=TotalPH%>, '<%=PHName[0]%>', '<%=PHName[1]%>', '<%=PHName[2]%>', '<%=PHName[3]%>', '<%=PHName[4]%>', '<%=PHName[5]%>')</script>
		<%

		// ************* get signal group information of the selected site id ************** // 
		// Phase A - 1, 2; Phase B - 5; Phase C - 6; Phase D - 1
		for(i=0; i<TotalPH; i++){
			j=0;
			try{
				sql = "SELECT * FROM table(select SIGNAL_GRP_NO_LIST from dbo.SITE_PHASE_CONFIG where site_id=";
				sql = sql.concat(siteid);
				sql = sql.concat("and PHASE_NAME='");
				sql = sql.concat(PHName[i]);
				sql = sql.concat("')");
				MYdboBean.setSQLQuery(sql);
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){											
						while(MYdboBean.getNextRec()){									
							str1 = MYdboBean.getStrColumn("COLUMN_VALUE");
							SigGrpNo[i][j++] = Integer.parseInt(str1);
						}
						PHSigGrp[i] = j;	// total number of signal group in one phase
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

		// ************* get total number of arrow per phase ************** // 
		// phase A: 2; phase B: 2; phase C: 1; phase D: 1	site_id=5000
		itemp1 = 0;
		for(i=0; i<TotalPH; i++){
			count = 0;
			for(j=0; j<PHSigGrp[i]; j++){
				sql = "SELECT SIGNAL_GRP_NO FROM dbo.SITE_SIGNAL_GRP_CONFIG where SITE_ID=";
				sql = sql.concat(siteid);
				sql = sql.concat(" and SIGNAL_GRP_NO=");
				sql = sql.concat("" + SigGrpNo[i][j]);
				MYdboBean.setSQLQuery(sql);
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){
						while(MYdboBean.getNextRec()){
							itemp1 = MYdboBean.getIntColumn("SIGNAL_GRP_NO");
							count = count+1;
						}
					}
				}
			}
			PHArrow[i] = count;
			out.println("phase: " + i + "-TotArrow: " + PHArrow[i] + "<br>");
		}
		

		for(i=0; i<TotalPH; i++){			
			SigGrpCount = 0;
			for(j=0; j<PHArrow[i]; j++){
				if(SigGrpNo[i][j] != 0){
					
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
								
								for(m=0; m<TotalArm; m++){
									if(ArmNo[m] == EntryArm){
										StartAngle = ArmAngle[m];							
									}
								}
							
								for(m=0; m<TotalArm; m++){
									if(ArmNo[m] == ExitArm){
										EndAngle = ArmAngle[m];							
									}
								}
										
								//if(DirType == 2){StartAngle=130; EndAngle=0;}
							%>	
								<script>DrawSigGrp(1, <%=i%>, <%=PHSigGrp[i]%>, <%=SigGrpCount%>, <%=DirType%>, <%=StartAngle%>, <%=EndAngle%>)</script>
							<%	
							}// while(MYdboBean.getNextRec()){
						}// if(MYdboBean.RunQuery()){
					}// if(MYdboBean.checkStatement()){	
					
				}// try
				catch(Exception e){
					MYdboBean.takeDown();
					%>	
						<script>popMsg('Access database error!!')</script>
					<%
				}
				}// if(SigGrpNo[i][j] != 0){
			}// for(j=0; j<PHSigGrp[i]; j++){
			out.println("<br>");
		}// for(i=0; i<TotalPH; i++){
		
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