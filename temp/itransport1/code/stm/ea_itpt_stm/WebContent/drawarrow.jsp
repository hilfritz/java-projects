<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title>Draw GLIDE Junction Phase Diagram</title>
<script type="text/javascript" src="wz_jsgraphics.js"></script>
<%@ page language="java" import="java.io.*, java.math.*"  %>

</head>

<body bgcolor="#CCCCFF">
<div id="myCanvas" style="position:relative;height:500px;width:100%;"></div>
<script language="JavaScript">
<!-- 
var jg = new jsGraphics("myCanvas");
var box1_Basex1=100;
var box1_Basey1=50;
var box2_Basex1=220;
var box2_Basey1=50;
var stx, sty;				
var PhaseBox_Distance=120;
var ARMLENGTH=30;
var HANDLENGTH=5;
var MAX_PHASE=4;
var TotalPhase=4;
var PI=3.142;

function drawHead(cx,cy,ang){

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
	
	px = cx; 	py = cy;		px1= px-arm1x;		py1= py-arm1y;		px2= px+arm2x; 	py2= py+arm2y;
	jg.drawLine(px, py, px1, py1);				
	jg.drawLine(px, py, px2, py2);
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
	
	jg.setColor("#000000");
	//if(StartAng == 0)	jg.drawLine(cx, cy, EndX, EndY);		
	//else				jg.drawLine(StartX, StartY, EndX, EndY);	
	
	jg.drawLine(cx, cy, EndX, EndY);

	drawHead(EndX, EndY, EndAng);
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
	
	jg.setColor("#000000");
	//if(StartAng == 0)	jg.drawLine(cx, cy, EndX, EndY);		
	//else				jg.drawLine(StartX, StartY, EndX, EndY);	
	
	jg.drawLine(cx, cy, EndX, EndY);

	drawHead(cx, cy, EndAng);
	drawHead(EndX, EndY, EndAng);
}

/*function drawTRightArm(cx, cy, StartAng, EndAng)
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
	
	jg.setColor("#000000");
	if(StartAng == 0)	jg.drawLine(cx, cy, EndX, EndY);		
	else				jg.drawLine(StartX, StartY, EndX, EndY);		

	drawHead(EndX, EndY, EndAng);
}*/

function testall()
{
	var i;
	for(i=1; i<=12; i++){
		//drawThroughArm(100, 100, 0, i*30);
		drawPedArm(100, 100, 0, i*30);
	}
}

testall();

//testall();
jg.paint();

-->
</script>

</body>
</html>