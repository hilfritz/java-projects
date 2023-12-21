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

function drawPhaseArm(arminfo, x, y)
{
	var armtype;
	var armangle;
	
	//A302180A313180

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
