<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Draw Line Page</title>

<script type="text/javascript" src="wz_jsgraphics.js"></script>

<%@ page language="java" import="java.io.*, java.math.*"  %>
</head>

<body bgcolor="#CCCCFF">


<script language="JavaScript">
var queryString="";
var totalbox="";
var totalph="";
var armPHA, armPHB, armPHC, armPHD;
var StartB, StartC, StartD, StartE;
var ArmCount;
var Type1=0, Type2=0, Type3=0, Type4=0;
var Ang1=0, Ang2=0, Ang3=0, Ang4=0;

var Arm1TPH1, Arm1APH1;
var Arm2TPH1, Arm2APH1;
var Arm3TPH1, Arm3APH1;
var Arm4TPH1, Arm4APH1;

queryString = location.search;

//Box=2&PH=4&Arm=1000100010001000
//totalbox= queryString.slice(5,6);
//totalph = queryString.slice(10,11);
//<%@ page import="java.sql.*,javax.sql.*,javax.naming.*, java.math.*, java.lang.Object, java.awt.Graphics" %>

totalbox = <%=request.getParameter("Box")%>;
totalph = <%=request.getParameter("PH")%>;

document.write ("totalbox: " + totalbox);
document.write ("    totalph: " + totalph+ "<br>");
document.write ("Arm info: " + queryString.slice(12, queryString.length) + "<br>");

document.write ("query: " + queryString + "<br>");

</script>

<div id="myCanvas" style="position:relative;height:500px;width:100%;"></div>
<script type="text/javascript">
<!--
var jg_doc = new jsGraphics(); // draw directly into document
var jg = new jsGraphics("myCanvas");
var box1_Basex1=100;
var box1_Basey1=50;
var box2_Basex1=220;
var box2_Basey1=50;
var stx, sty;				// starting box x & y coordinates;
var PhaseBox_Distance=120;
var MAX_PHASE=4;
var TotalPhase=4;

var ARMLENGTH=30;
var TURNLENGTH=10;
var HANDLENGTH=5;
var PI=3.142;
var i, startx=100, starty=1;

function drawThroughArm(mode, cx, cy, armAng)
{
	var px1, px2, py1, py2;
	var px, py;
	var diffx, diffy;
	var arm1x, arm1y, arm2x, arm2y;
	var armAngle1, armAngle2;
	var chkAng;
	var angDegree;
	var len;

	if(mode == 1){
		len = ARMLENGTH;
		
	}
	else if((mode == 2) || (mode == 3)){
		len = TURNLENGTH;
		//jg.drawString("armAng: " + armAng, 100, 420);
	}

	angDegree = armAng * PI / 180;
	diffx = (len*Math.cos(angDegree));
	diffy = (len*Math.sin(angDegree));
	
	jg.setColor("#ffffff");
	jg.drawLine(cx, cy, cx-diffx, cy-diffy);		
	
	
	if(armAng.slice(0,1) == "0"){
		chkAng = armAng.slice(1,3);
	}
	else
		chkAng = armAng;
	

	var myangle1 = parseInt(-135 + parseInt(chkAng));
	var myangle2 = parseInt(-45 + parseInt(chkAng));

	armAngle1  = myangle1 * PI / 180;
	armAngle2  = myangle2 * PI / 180;

	//jg.drawString("ang1: " + parseInt(chkAng), 100, 420);
	//jg.drawString("ang2: " + myangle2, 100, 440);

	arm1x = (HANDLENGTH*Math.cos(armAngle1));
	arm1y = (HANDLENGTH*Math.sin(armAngle1));

	arm2x = (HANDLENGTH*Math.cos(armAngle2));
	arm2y = (HANDLENGTH*Math.sin(armAngle2));
	
	//jg.drawString("arm1x: " + arm1x + "    arm1y: " + arm1y + "<br>", 100, 500);
	//jg.drawString("arm2x: " + arm2x + "    arm2y: " + arm2y + "<br>", 100, 520);

	px = cx-diffx; 	py = cy-diffy;		px1= px-arm1x;		py1= py-arm1y;		px2= px+arm2x; 	py2= py+arm2y;
	jg.drawLine(px, py, px1, py1);				
	jg.drawLine(px, py, px2, py2);

	//jg.setColor("#aaaa00");
	//jg.drawEllipse(px-2,py-2,3,3);
	//jg.fillEllipse(px-2,py-2,3,3);

}

function drawPedArm(cx, cy, armAng)
{
	var px1, px2, py1, py2;
	var px, py;
	var diffx, diffy;
	var arm1x, arm1y, arm2x, arm2y;
	var armAngle1, armAngle2;
	var angDegree;
	
	angDegree = armAng * PI / 180;
	diffx = (15*Math.cos(angDegree));
	diffy = (15*Math.sin(angDegree));
	
	jg.setColor("#ffffff");
	jg.drawLine(cx, cy, cx-diffx, cy-diffy);		
	
	if(armAng.slice(0,1) == "0"){
		chkAng = armAng.slice(1,3);
	}
	else
		chkAng = armAng;

	var myangle1 = parseInt(-135 + parseInt(chkAng));
	var myangle2 = parseInt(-45 + parseInt(chkAng));

	armAngle1  = myangle1 * PI / 180;
	armAngle2  = myangle2 * PI / 180;

	arm1x = (5*Math.cos(armAngle1));
	arm1y = (5*Math.sin(armAngle1));

	arm2x = (5*Math.cos(armAngle2));
	arm2y = (5*Math.sin(armAngle2));

	px = cx-diffx; 	py = cy-diffy;		px1= px-arm1x;		py1= py-arm1y;		px2= px+arm2x; 	py2= py+arm2y;
	jg.drawLine(px, py, px1, py1);				
	jg.drawLine(px, py, px2, py2);

	px = cx; 	py = cy;		px1= px-(-arm1x);		py1= py-(-arm1y);		px2= px+(-arm2x); 	py2= py+(-arm2y);
	jg.drawLine(px, py, px1, py1);				
	jg.drawLine(px, py, px2, py2);
	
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

	if(armAng.slice(0,1) == "0"){
		chkAng = armAng.slice(1,3);
	}
	else
		chkAng = armAng;
	
	angDegree = armAng * PI / 180;
	diffx = (20*Math.cos(angDegree));
	diffy = (20*Math.sin(angDegree));
	
	jg.setColor("#ffffff");
	jg.drawLine(cx, cy, cx-diffx, cy-diffy);
	
	turnAng = parseInt(parseInt(chkAng + 30));
	if(turnAng < 100){
		strAng = strAng.concat(turnAng.toString());
	}
	else
		strAng = turnAng.toString();
	
	drawThroughArm(2, cx-diffx, cy-diffy, strAng);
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

	if(armAng.slice(0,1) == "0"){
		chkAng = armAng.slice(1,3);
	}
	else
		chkAng = armAng;
	
	angDegree = armAng * PI / 180;
	diffx = (20*Math.cos(angDegree));
	diffy = (20*Math.sin(angDegree));
	
	jg.setColor("#ffffff");
	jg.drawLine(cx, cy, cx-diffx, cy-diffy);	
	
	turnAng = parseInt(parseInt(chkAng - 30));
	if(turnAng < 100){
		strAng = strAng.concat(turnAng.toString());
	}
	else
		strAng = turnAng.toString();

	jg.drawString("armAng: " + strAng, 100, 420);
	drawThroughArm(3, cx-diffx, cy-diffy, strAng);
}

function drawArm(armType, cx, cy, armAng)
{
	if(armType == 1){
		drawThroughArm(1, cx, cy, armAng);
	}
	else if(armType == 2){
		drawTRightArm(cx, cy, armAng);
	}
	else if(armType == 3){
		drawTLeftArm(cx, cy, armAng);
	}
	else if(armType == 4){
		drawPedArm(cx, cy, armAng);
	}
}

function drawBox()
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
		//for(j=0; j<1; j++){ 
			starty = sty + j*120;
			jg.setColor("#0033cc"); // blue
			jg.fillRect(startx, starty, 100, 100);
			
			jg.drawRect(startx, starty, 100, 100);
							
			jg.setColor("#ffffff");

			if(j == 0)			phChar = "A";
			else if(j == 1)	 	phChar = "B";
			else if(j == 2)	 	phChar = "C";
			else if(j == 3)	 	phChar = "D";
			
			jg.drawString(phChar , startx+5, starty+100-15);
			
			
			if(i == 1){
				getArmInfo(j, startx+50, starty+50);
			}
		}
	} 
}

function drawPhaseArm(armcount, x, y)
{
	var i, xcor, ycor;
	var diffx, diffy;
	var type=0;
	var ang=0;
	var angDeg=0.00;
	var startx=0, starty=0;
	
	jg.setColor("#ffffff");

	startx = x;	starty = y;
	for(i=1; i<=armcount; i++){

		if(i==1)	 {	angDeg = Ang1 * PI / 180;	type = Type1;	ang = Ang1;}
		else if(i==2){	angDeg = Ang2 * PI / 180;	type = Type2;	ang = Ang2;}
		else if(i==3){	angDeg = Ang3 * PI / 180;	type = Type3;	ang = Ang3;}
		else if(i==4){	angDeg = Ang4 * PI / 180;	type = Type4;	ang = Ang4;}
		
		if(type == 1){
			drawThroughArm(1,startx,starty,ang);
		}
		else if(type == 2){
			drawTRightArm(startx,starty,ang);
		}
		else if(type == 3){
			//drawTLeftArm(startx,starty,ang);
		}
		else if(type == 4){
			drawPedArm(startx,starty,ang);
		}
	
		if((ang == 0) || (ang == 180)){
			starty = starty + 10;
		}
		else if((ang == 90) || (ang == 270)){
			startx = startx + 10;
		}
		else{
			diffx = (ARMLENGTH*Math.cos(angDeg));
			diffy = (ARMLENGTH*Math.sin(angDeg));
			startx= startx + diffx + 10;
			starty= starty + diffy + 10;		
		}		
	
	}
	

/*	var i=1;
	var st1=0, st2=0, st3=0, st4=0;
	var found;
	
	// draw the first straight arm
	if(Type1==1){
		drawThroughArm(1, x, y, Ang1);
		st1=1;
	}
	else if(Type2==1){
		drawThroughArm(1, x, y, Ang2);
		st2=1;
	}
	else if(Type3==1){
		drawThroughArm(1, x, y, Ang3);
		st3=1;
	}
	else if(Type4==1){
		drawThroughArm(1, x, y, Ang4);
		st4=1;
	}

	// look for 2nd straight arm
	if(st1 == 1){
		if(Type2==1){
			if((Ang1 == 0) || (Ang1 == 180))
				drawThroughArm(1, x, y+10, Ang2);
			else if((Ang1 == 90) || (Ang1 == 270))
				drawThroughArm(1, x+10, y, Ang2);
			st2=1;
		}
		else if(Type3==1){
			if((Ang1 == 0) || (Ang1 == 180))
				drawThroughArm(1, x, y+10, Ang3);
			else if((Ang1 == 90) || (Ang1 == 270))
				drawThroughArm(1, x+10, y, Ang3);
			st3=1;
		}
		else if(Type4==1){
			if((Ang1 == 0) || (Ang1 == 180))
				drawThroughArm(1, x, y+10, Ang4);
			else if((Ang1 == 90) || (Ang1 == 270))
				drawThroughArm(1, x+10, y, Ang4);
			st4=1;
		}
	}
*/
	

	/*i=0;
	while(i<armcount){		//draw through arrow 
		if(Type1 == 1){
			drawThroughArm(1, x, y, Ang1);
			if((Ang1 == 0)||(Ang1 == 180)){
				if(Type2 == 1){
					drawThroughArm(1, x, y+10, Ang2);
				}
				else if(Type2 == 2){
					drawTRightArm(x, y+10, Ang2);
					i++;
				}
				else if(Type2 == 3){
					drawTLeftArm(x, y-10, Ang2);
					i++;
				}
			}
		}
	}
	*/

}

// A011180  A023180  A034090  A044270
function countarm(armChar, armPH, hg, x, y)
{
	var i;
	var ct;

	i=0;
	ct = 1;
	ArmCount = 0;
	Type1 = Type2 = Type3 = Type4 = 0;

	while(i <=armPH.length){
		if(armPH.slice(i,i+1) == armChar){
			ArmCount++;
			if(ct==1){
				Type1 = armPH.slice(i+3,i+4);
				Ang1 = armPH.slice(i+4, i+7);
				//jg.drawString("t1: " + Type1, 500, hg);
				//jg.drawString("a1: " + Ang1, 550, hg);
			}
			else if(ct==2){
				Type2 = armPH.slice(i+3,i+4);
				Ang2 = armPH.slice(i+4, i+7);
				//jg.drawString("t2: " + Type2, 600, hg);
				//jg.drawString("a2: " + Ang2, 650, hg);
			}
			else if(ct==3){
				Type3 = armPH.slice(i+3,i+4);
				Ang3 = armPH.slice(i+4, i+7);
				//jg.drawString("t3: " + Type3, 700, hg);
				//jg.drawString("a3: " + Ang3, 750, hg);
			}
			else if(ct==4){
				Type4 = armPH.slice(i+3,i+4);
				Ang4 = armPH.slice(i+4, i+7);
				//jg.drawString("t4: " + Type4, 800, hg);
				//jg.drawString("a4: " + Ang4, 850, hg);
			}
			ct = ct + 1;
		}
		i++;
	}
	drawPhaseArm(ArmCount, x, y);
}

function getArmInfo(ph, x, y)
{
	var PHcount=1;
	var chkChar;
	var i, found=0;
	
	armPHA = "";	armPHB = "";	armPHC = "";	armPHD = "";

	if(ph == 0){
		i=15;
		while((i <=queryString.length) && (found==0)){
			chkChar = queryString.slice(i,i+1);
			if((chkChar == "B")||(i==queryString.length)){
				armPHA = armPHA+queryString.slice(16, i);
				found = 1;
				jg.setColor("#000000");
				//jg.drawString("phaseA: " + armPHA, 100, 400);
				countarm('A', armPHA, 400, x, y);
				StartB = i;
			}
			else i++;
		}
	}
	else if(ph == 1){
		found = 0;
		i=StartB;
		while((i <=queryString.length) && (found==0)){
			chkChar = queryString.slice(i,i+1);
			if((chkChar == "C")||(i==queryString.length)){
				armPHB = armPHB+queryString.slice(StartB, i);
				found = 1;
				jg.setColor("#000000");
				//jg.drawString("phaseB: " + armPHB, 100, 420);
				countarm('B', armPHB, 420, x, y);
				
				StartC = i;
			}
			else i++;
		}
	}
	else if(ph == 2){
		found = 0;
		i=StartC;
		while((i <=queryString.length) && (found==0)){
			chkChar = queryString.slice(i,i+1);
			if((chkChar == "D")||(i==queryString.length)){
				armPHC = armPHC+queryString.slice(StartC, i);
				found = 1;
				jg.setColor("#000000");
				//jg.drawString("phaseC: " + armPHC, 100, 440);
				countarm('C', armPHC, 440, x, y);
				StartD = i;
			}
			else i++;
		}
	}
	else if(ph == 3){
		found = 0;
		i=StartD;
		while((i <=queryString.length) && (found==0)){
			chkChar = queryString.slice(i,i+1);
			if((chkChar == "E")||(i==queryString.length)){
				armPHD = armPHD+queryString.slice(StartD, i);
				found = 1;
				jg.setColor("#000000");
				//jg.drawString("phaseD: " + armPHD, 100, 460);
				//countarm('D', armPHD, 460, x, y);
				StartE = i;
			}
			else i++;
		}
	}

}

function myDrawFunction()
{
	jg.setColor("#aa0000"); 

	// define starting phase box location	
	if((totalph == 1)||(totalph == 2)){
		stx = box1_Basex1;	sty = box1_Basey1+240;
	}
	else if((totalph == 3)||(totalph == 4)){
		stx = box1_Basex1;	sty = box1_Basey1+120;
	}
	if((totalph == 5)||(totalph == 6)){
		stx = box1_Basex1;	sty = box1_Basey1;
	}
	
	drawBox();

	jg.paint();
}
myDrawFunction();
//-->
//<applet code=DrawArrow.class name=TestGear width=300 height=300>	<param name="bgcolor" value="ffffff">	<param //name="fontcolor" value="000000">	Your browser is not Java enabled.</applet>

</script>

<!--
<applet code=DrawArrow.class name=TestGear width=300 height=300>	<param name="bgcolor" value="ffffff">	<param name="fontcolor" value="000000">	Your browser is not Java enabled.</applet>
-->
</body>

</html>

