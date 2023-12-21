<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title>Draw GLIDE Junction Phase Diagram</title>
<script type="text/javascript" src="wz_jsgraphics.js"></script>

</head>

<body bgcolor="#CCCCFF">
<%
	String siteid;
	String totalphase;
	String arminfo;
	String redirectstr;
	String armstr;
	
	siteid = (String)session.getAttribute("siteid");
	totalphase = (String)session.getAttribute("totalph");
	arminfo = (String)session.getAttribute("arminfo");

	armstr = "&ARM=".concat(arminfo);
	redirectstr = "ShowPhase.htm?Box=2&PH=".concat(totalphase);
	redirectstr = redirectstr.concat(armstr);

	//out.println(redirectstr);
	//response.sendRedirect (redirectstr);
%>

<script language="_JavaScript">
<!--
 // one time initialization of the _JavaScript variable
 var totalph = '<%= session.getAttribute("totalph") %>'; 
 var armdetail = '<%= session.getAttribute("arminfo") %>'; 
 
 var queryString="";
 var totalbox="";

 var armPHA, armPHB, armPHC, armPHD;
 var StartB, StartC, StartD, StartE;

 totalbox= "2";
 //totalphase = session.getAttribute("totalph");
 document.write ("totalbox: " + totalbox);
 document.write ("    totalph: " + totalph+ "<br>");
 document.write ("Arm info: " + armdetail + "<br>");

 -->
</script>

<div id="myCanvas" style="position:relative;height:500px;width:100%;"></div>
<script language="JavaScript">
<!--
//var jg_doc = new jsGraphics(); 
var jg = new jsGraphics("myCanvas");
var box1_Basex1=100;
var box1_Basey1=50;
var box2_Basex1=220;
var box2_Basey1=50;
var stx, sty;				
var PhaseBox_Distance=120;
var MAX_PHASE=4;
var TotalPhase=4;
var myBox1PHAarray= new Array(4);
var myBox1PHBarray= new Array(4);
var myBox1PHCarray= new Array(4);
var myBox1PHDarray= new Array(4);

function drawThroughArm(cx, cy, armAng)
{
	var px1, px2, py1, py2;
	var px, py;

	if((armAng == 0)||(armAng == 180)){
		jg.drawLine(cx, cy, cx+15, cy);			jg.drawLine(cx, cy, cx-15, cy);
		if(armAng == 0){
			px = cx-15; 	py = cy;		px1= px+4;		py1= py-3;		px2= px+4; 	py2= py+3;
		}
		else{
			px = cx+15; 	py = cy;		px1= px-4;		py1= py-3;		px2= px-4; 	py2= py+3;
		}
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
	}
	else if((armAng == 30)||(armAng == 210)){
		jg.drawLine(cx, cy, cx+12, cy+7);			jg.drawLine(cx, cy, cx-12, cy-7);	
		if(armAng == 30){
			px = cx-12; 	py = cy-7;		px1= px+3;		py1= py+5;		px2= px+5; 	py2= py;
		}
		else{
			px = cx+12; 	py = cy+7;		px1= px-3;		py1= py-5;		px2= px-6; 	py2= py;
		}
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
	}
	else if((armAng == 60)||(armAng == 240)){
		jg.drawLine(cx, cy, cx+7, cy+12);			jg.drawLine(cx, cy, cx-7, cy-12);
		if(armAng == 60){
			px = cx-7; 	py = cy-12;	px1= px;		py1= py+6;		px2= px+6; 	py2= py+4;
		}
		else{
			px = cx+7; 	py = cy+12;	px1= px;		py1= py-6;		px2= px-6; 	py2= py-4;
		}
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
	}
	else if((armAng == 90)||(armAng == 270)){
		jg.drawLine(cx, cy, cx, cy+15);			jg.drawLine(cx, cy, cx, cy-15);
		if(armAng == 90){
			px = cx; 		py = cy-15;	px1= px+3;		py1= py+4;		px2= px-3; 	py2= py+4;
		}
		else{
			px = cx; 		py = cy+15;	px1= px+3;		py1= py-4;		px2= px-3; 	py2= py-4;
		}
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
	}
	else if((armAng == 120)||(armAng == 300)){
		jg.drawLine(cx, cy, cx-7, cy+12);			jg.drawLine(cx, cy, cx+7, cy-12);
		if(armAng == 120){
			px = cx+7; 	py = cy-12;	px1= px;		py1= py+6;		px2= px-6; 	py2= py+4;
		}
		else{
			px = cx-7; 	py = cy+12;	px1= px;		py1= py-6;		px2= px+6; 	py2= py-4;
		}
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);	
	}
	else if((armAng == 150)||(armAng == 330)){
		jg.drawLine(cx, cy, cx-12, cy+7);			jg.drawLine(cx, cy, cx+12, cy-7);	
		if(armAng == 150){
			px = cx+12; 	py = cy-7;		px1= px-5;		py1= py;		px2= px-3; 	py2= py+5;
		}
		else{
			px = cx-12; 	py = cy+7;		px1= px+3;		py1= py-5;		px2= px+5; 	py2= py;
		}
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);	
	}
}

function drawTurnRightArm(cx, cy, armAng)
{
	var px1, px2, py1, py2;
	var px, py;

	if((armAng == 0)||(armAng == 180)){
		if(armAng == 0){
			jg.drawLine(cx, cy, cx+15, cy);	
			jg.drawLine(cx, cy, cx-8, cy);	
			jg.drawLine(cx-8, cy, cx-16, cy-8);
			px = cx-16; 	py = cy-8;		
			px1= px;		py1= py+4;		
			px2= px+4; 	py2= py;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
		else{
			jg.drawLine(cx, cy, cx-15, cy);	
			jg.drawLine(cx, cy, cx+6, cy);	
			jg.drawLine(cx+6, cy, cx+16, cy+10);
			px = cx+16; 	py = cy+10;		
			px1= px;		py1= py-4;		
			px2= px-4; 	py2= py;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
	}
	else if((armAng == 30)||(armAng == 210)){
		if(armAng == 30){
			jg.drawLine(cx, cy, cx+12, cy+7);
			jg.drawLine(cx, cy, cx-3, cy-3);	
			jg.drawLine(cx-3, cy-3, cx-5, cy-13);
			px = cx-5; 	py = cy-13;		
			px1= px+3;		py1= py+4;		
			px2= px-3; 	py2= py+4;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
		else{
			jg.drawLine(cx, cy, cx-12, cy-7);
			jg.drawLine(cx, cy, cx+3, cy+3);	
			jg.drawLine(cx+3, cy+3, cx+5, cy+13);

			px = cx+5; 	py = cy+13;		
			px1= px-3;		py1= py-4;		
			px2= px+3; 	py2= py-4;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
	}
	else if((armAng == 60)||(armAng == 240)){
		if(armAng == 60){
			jg.drawLine(cx, cy, cx+7, cy+12);
			jg.drawLine(cx, cy, cx-3, cy-6);	
			jg.drawLine(cx-3, cy-6, cx-3, cy-16);
			px = cx-3; 	py = cy-16;		
			px1= px+3;		py1= py+4;		
			px2= px-3; 	py2= py+4;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
		else{
			jg.drawLine(cx, cy, cx-5, cy-10);
			jg.drawLine(cx, cy, cx+5, cy+8);	
			jg.drawLine(cx+5, cy+8, cx+5, cy+16);
			px = cx+5; 	py = cy+16;		
			px1= px+3;		py1= py-4;		
			px2= px-3; 	py2= py-4;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
	}
	else if((armAng == 90)||(armAng == 270)){
		if(armAng == 90){
			jg.drawLine(cx, cy, cx, cy+15);
			jg.drawLine(cx, cy, cx, cy-5);	
			jg.drawLine(cx, cy-5, cx+5, cy-15);
			px = cx+5; 	py = cy-15;		
			px1= px;		py1= py+6;		
			px2= px-6; 	py2= py+2;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
		else {
			jg.drawLine(cx, cy, cx, cy-15);
			jg.drawLine(cx, cy, cx, cy+10);	
			jg.drawLine(cx, cy+10, cx-5, cy+15);
			px = cx-5; 	py = cy+15;		
			px1= px;		py1= py-4;		
			px2= px+4; 	py2= py;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
	}
	else if((armAng == 120)||(armAng == 300)){
		if(armAng == 120){
			jg.drawLine(cx, cy, cx-7, cy+12);
			jg.drawLine(cx, cy, cx+3, cy-8);	
			jg.drawLine(cx+3, cy-8, cx+13, cy-8);
			px = cx+13; 	py = cy-8;		
			px1= px-4;		py1= py-3;		
			px2= px-4; 	py2= py+3;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
		else {
			jg.drawLine(cx, cy, cx+7, cy-12);
			jg.drawLine(cx, cy, cx-3, cy+8);	
			jg.drawLine(cx-3, cy+8, cx-11, cy+8);
			px = cx-11; 	py = cy+8;		
			px1= px+4;		py1= py-3;		
			px2= px+4; 	py2= py+3;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
	}
	else if((armAng == 150)||(armAng == 330)){
		if(armAng == 150){
			jg.drawLine(cx, cy, cx-12, cy+7);
			jg.drawLine(cx, cy, cx+4, cy-3);	
			jg.drawLine(cx+4, cy-3, cx+16, cy-3);
			px = cx+16; 	py = cy-3;		
			px1= px-4;		py1= py-3;		
			px2= px-4; 	py2= py+3;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
		else {
			jg.drawLine(cx, cy, cx+12, cy-7);
			jg.drawLine(cx, cy, cx-4, cy+3);	
			jg.drawLine(cx-4, cy+3, cx-16, cy+3);
			px = cx-16; 	py = cy+3;		
			px1= px+4;		py1= py-3;		
			px2= px+4; 	py2= py+3;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}	
	}
}

function drawTurnLeftArm(cx, cy, armAng)
{
	var px1, px2, py1, py2;
	var px, py;

	if((armAng == 0)||(armAng == 180)){
		if(armAng == 0){
			jg.drawLine(cx, cy, cx+15, cy);	
			jg.drawLine(cx, cy, cx-8, cy);	
			jg.drawLine(cx-8, cy, cx-16, cy+8);
			px = cx-16; 	py = cy+8;		
			px1= px;		py1= py-4;		
			px2= px+4; 	py2= py;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
		else{
			jg.drawLine(cx, cy, cx-15, cy);	
			jg.drawLine(cx, cy, cx+8, cy);	
			jg.drawLine(cx+8, cy, cx+16, cy-8);
			px = cx+16; 	py = cy-8;		
			px1= px-4;		py1= py;		
			px2= px; 		py2= py+4;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
	}
	else if((armAng == 30)||(armAng == 210)){
		if(armAng == 30){
			jg.drawLine(cx, cy, cx+12, cy+7);
			jg.drawLine(cx, cy, cx-6, cy-3);	
			jg.drawLine(cx-6, cy-3, cx-14, cy-3);
			px = cx-14; 	py = cy-3;		
			px1= px+4;		py1= py-3;		
			px2= px+4; 	py2= py+3;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
		else{
			jg.drawLine(cx, cy, cx-12, cy-7);
			jg.drawLine(cx, cy, cx+6, cy+3);	
			jg.drawLine(cx+6, cy+3, cx+14, cy+3);

			px = cx+14; 	py = cy+3;		
			px1= px-4;		py1= py-3;		
			px2= px-4; 	py2= py+3;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
	}
	else if((armAng == 60)||(armAng == 240)){
		if(armAng == 60){
			jg.drawLine(cx, cy, cx+7, cy+12);
			jg.drawLine(cx, cy, cx-3, cy-8);	
			jg.drawLine(cx-3, cy-8, cx-11, cy-8);
			px = cx-11; 	py = cy-8;		
			px1= px+4;		py1= py-3;		
			px2= px+4; 	py2= py+3;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
		else{
			jg.drawLine(cx, cy, cx-5, cy-10);
			jg.drawLine(cx, cy, cx+5, cy+8);	
			jg.drawLine(cx+5, cy+8, cx+13, cy+8);
			px = cx+13; 	py = cy+8;		
			px1= px-4;		py1= py-3;		
			px2= px-4; 	py2= py+3;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
	}
	else if((armAng == 90)||(armAng == 270)){
		if(armAng == 90){
			jg.drawLine(cx, cy, cx, cy+15);
			jg.drawLine(cx, cy, cx, cy-5);	
			jg.drawLine(cx, cy-5, cx-5, cy-15);
			px = cx-5; 	py = cy-15;		
			px1= px;		py1= py+6;		
			px2= px+6; 	py2= py+2;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
		else {
			jg.drawLine(cx, cy, cx, cy-15);
			jg.drawLine(cx, cy, cx, cy+5);	
			jg.drawLine(cx, cy+5, cx+5, cy+15);
			px = cx+5; 	py = cy+15;		
			px1= px;		py1= py-6;		
			px2= px-6; 	py2= py-2;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
	}
	else if((armAng == 120)||(armAng == 300)){
		if(armAng == 120){
			jg.drawLine(cx, cy, cx-7, cy+12);
			jg.drawLine(cx, cy, cx+3, cy-8);	
			jg.drawLine(cx+3, cy-8, cx+3, cy-18);
			px = cx+3; 	py = cy-18;		
			px1= px+3;		py1= py+4;		
			px2= px-3; 	py2= py+4;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
		else {
			jg.drawLine(cx, cy, cx+7, cy-12);
			jg.drawLine(cx, cy, cx-3, cy+8);	
			jg.drawLine(cx-3, cy+8, cx-3, cy+18);
			px = cx-3; 	py = cy+18;		
			px1= px+3;		py1= py-4;		
			px2= px-3; 	py2= py-4;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
	}
	else if((armAng == 150)||(armAng == 330)){
		if(armAng == 150){
			jg.drawLine(cx, cy, cx-12, cy+7);
			jg.drawLine(cx, cy, cx+5, cy-3);	
			jg.drawLine(cx+5, cy-3, cx+5, cy-11);
			px = cx+5; 	py = cy-11;		
			px1= px-3;		py1= py+4;		
			px2= px+3; 	py2= py+4;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}
		else {
			jg.drawLine(cx, cy, cx+12, cy-7);
			jg.drawLine(cx, cy, cx-8, cy+3);	
			jg.drawLine(cx-8, cy+3, cx-8, cy+13);
			px = cx-8; 	py = cy+13;		
			px1= px+3;		py1= py-4;		
			px2= px-3; 	py2= py-4;
			jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		}	
	}
}

function drawPedestrianArm(cx, cy, armAng)
{
	var px1, px2, py1, py2;
	var px, py;

	if((armAng == 0)||(armAng == 180)){
		jg.drawLine(cx, cy, cx+8, cy);			
		jg.drawLine(cx, cy, cx-8, cy);
		px = cx-8; 	py = cy;		px1= px+4;		py1= py-3;			px2= px+4; 	py2= py+3;
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		
		px = cx+8; 	py = cy;		px1= px-4;		py1= py-3;			px2= px-4; 	py2= py+3;
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
	}
	else if((armAng == 30)||(armAng == 210)){
		jg.drawLine(cx, cy, cx+8, cy+4);			jg.drawLine(cx, cy, cx-8, cy-4);	
		px = cx-8; 	py = cy-4;		px1= px+3;		py1= py+5;		px2= px+5; 	py2= py;
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
	
		px = cx+8; 	py = cy+4;		px1= px-3;		py1= py-5;		px2= px-6; 	py2= py;
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
	}
	else if((armAng == 60)||(armAng == 240)){
		jg.drawLine(cx, cy, cx+4, cy+8);			jg.drawLine(cx, cy, cx-4, cy-8);
		px = cx-4; 	py = cy-8;	px1= px;			py1= py+6;		px2= px+6; 	py2= py+4;
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		px = cx+4; 	py = cy+8;	px1= px;			py1= py-6;		px2= px-6; 	py2= py-4;
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
	}
	else if((armAng == 90)||(armAng == 270)){
		jg.drawLine(cx, cy, cx, cy+8);				jg.drawLine(cx, cy, cx, cy-8);
		px = cx; 		py = cy-8;	px1= px+3;			py1= py+4;		px2= px-3; 	py2= py+4;
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		px = cx; 		py = cy+8;	px1= px+3;			py1= py-4;		px2= px-3; 	py2= py-4;
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
	}
	else if((armAng == 120)||(armAng == 300)){
		jg.drawLine(cx, cy, cx-4, cy+8);			jg.drawLine(cx, cy, cx+4, cy-8);
		px = cx+4; 	py = cy-8;	px1= px;			py1= py+6;		px2= px-6; 	py2= py+4;
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);	
		px = cx-4; 	py = cy+8;	px1= px;			py1= py-6;		px2= px+6; 	py2= py-4;
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);	
	}
	else if((armAng == 150)||(armAng == 330)){
		jg.drawLine(cx, cy, cx-8, cy+4);			jg.drawLine(cx, cy, cx+8, cy-4);	
		px = cx+8; 	py = cy-4;		px1= px-5;		py1= py;		px2= px-3; 	py2= py+5;
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);
		px = cx-8; 	py = cy+4;		px1= px+3;		py1= py-5;		px2= px+5; 	py2= py;
		jg.drawLine(px, py, px1, py1);				jg.drawLine(px, py, px2, py2);	
	}
}

function drawArm(armType, cx, cy, armAng)
{
	if(armType == 1){
		drawThroughArm(cx, cy, armAng);
	}
	else if(armType == 2){
		drawTurnRightArm(cx, cy, armAng);
	}
	else if(armType == 3){
		drawTurnLeftArm(cx, cy, armAng);
	}
	else if(armType == 4){
		drawPedestrianArm(cx, cy, armAng);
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
			starty = sty + j*120;
			jg.setColor("#0033cc"); // blue
			jg.fillRect(startx, starty, 100, 100);
			jg.paint();
			jg.drawRect(startx, starty, 100, 100);
							
			jg.setColor("#ffffff");

			if(j == 0)			phChar = "A";
			else if(j == 1)	 	phChar = "B";
			else if(j == 2)	 	phChar = "C";
			else if(j == 3)	 	phChar = "D";
			
			jg.drawString(phChar , startx+5, starty+100-15);
			
			
			if(i == 1){
				//getArmInfo(j, startx+50, starty+50);
			}
		}
	} 
}

function drawPhaseArm(arminfo, x, y)
{
	var armtype;
	var armangle;
	
	armtype 	= arminfo.slice(3,4);
	armAng		= arminfo.slice(4,7);
	drawArm(armtype, x, y, armAng)
	
	if(arminfo.length > 7){
		armtype 	= arminfo.slice(10,11);
		armAng		= arminfo.slice(11,14);
		drawArm(armtype, x, y-10, armAng)
	}
	if(arminfo.length > 14){
		armtype 	= arminfo.slice(17,18);
		armAng		= arminfo.slice(18,21);
		drawArm(armtype, x, y+10, armAng)
	}
	if(arminfo.length > 21){
		armtype 	= arminfo.slice(24,25);
		armAng		= arminfo.slice(25,28);
		drawArm(armtype, x, y+20, armAng)
	}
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
				drawPhaseArm(armPHA, x, y);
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
				drawPhaseArm(armPHB, x, y);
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
				drawPhaseArm(armPHC, x, y);	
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
				drawPhaseArm(armPHD, x, y);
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

-->
</script>

</body>
</html>