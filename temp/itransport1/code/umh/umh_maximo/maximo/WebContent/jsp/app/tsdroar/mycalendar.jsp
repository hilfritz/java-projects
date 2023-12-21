<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<meta name="author" content="Adji Yuwonoardhi Saleh">
<meta HTTP-EQUIV="expires" CONTENT="0">
<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<title>TLS Road Opening Restriction Calendar Page</title>
<script language="JavaScript">

		var ns6=document.getElementById&&!document.all
		var ie4=document.all

		var Selected_Month;
		var Selected_Year;
		var Current_Date = new Date();
		
		var Current_Month = Current_Date.getMonth();
		var Current_Year = Current_Date.getYear();
		var Today = Current_Date.getDate();
		
		var Days_in_Month = new Array(31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31);
		var Month_Label = new Array('January', 'February', 'March', 'April', 'May', 'June', 'July', 'August', 'September', 'October', 'November', 'December');

		
		if (Current_Year < 1000)
		Current_Year+=1900


		

		function Header(Year, Month) {

		if (Month == 1) {
		Days_in_Month[1] = ((Year % 400 == 0) || ((Year % 4 == 0) && (Year % 100 !=0))) ? 29 : 28;
		}
		var Header_String = Month_Label[Month] + ' ' + Year;
		return Header_String;
		}



		function Make_Calendar(Year, Month) {
		var First_Date = new Date(Year, Month, 1);
		var Heading = Header(Year, Month);
		var First_Day = First_Date.getDay() + 1;
		if (((Days_in_Month[Month] == 31) && (First_Day >= 6)) ||
			((Days_in_Month[Month] == 30) && (First_Day == 7))) {
			var Rows = 6;
		}
		else if ((Days_in_Month[Month] == 28) && (First_Day == 1)) {
			var Rows = 4;
		}
		else {
			var Rows = 5;
		}

		var HTML_String = '<table><tr><td valign="top"><table BORDER=0 CELLSPACING=0 cellpadding=3  BGCOLOR="C0C0C0" >';

		HTML_String += '<tr><th colspan=7 BGCOLOR="#003399" ><font color="#CCCCFF">' + Heading + '</font></th></tr>';

		HTML_String += '<tr bgcolor="#99CCCC"><th width=50 ALIGN="CENTER" ><font color="#336666" style="font-size : 12px;">Sun</font></th><th width=50 ALIGN="CENTER" ><font color="#336666" style="font-size : 12px;">Mon</th><th width=50 ALIGN="CENTER" ><font color="#336666" style="font-size : 12px;">Tue</th><th width=50 ALIGN="CENTER" ><font color="#336666" style="font-size : 12px;">Wed</th>';

		HTML_String += '<th width=50 ALIGN="CENTER" ><font color="#336666" style="font-size : 12px;">Thu</th><th width=50 ALIGN="CENTER" ><font color="#336666" style="font-size : 12px;">Fri</th><th width=50 ALIGN="CENTER" ><font color="#336666" style="font-size : 12px;">Sat</th></tr>';

		var Day_Counter = 1;
		var Loop_Counter = 1;
		for (var j = 1; j <= Rows; j++) {
			HTML_String += '<tr ALIGN="left" VALIGN="top">';
			for (var i = 1; i < 8; i++) {
				if ((Loop_Counter >= First_Day) && (Day_Counter <= Days_in_Month[Month])) {
					if ((Day_Counter == Today) && (Year == Current_Year) && (Month == Current_Month)) {
					HTML_String += '<td	style="CURSOR: hand;" onclick=setDate(' + Day_Counter + ',' + Year + ',' + Month + ') onmouseout=changeColor(' + Day_Counter + ',2) onmouseover=changeColor(' + Day_Counter + ',1) id=' + Day_Counter + ' align=center BGCOLOR="FFFFFF" BORDERCOLOR="000000"><strong><font color="red" style="font-size : 12px;">' + Day_Counter + '</font></strong></td>';
					}
					else {
					if( i == 1 || i ==7) HTML_String += '<td style="CURSOR: hand;" onclick=setDate(' + Day_Counter + ',' + Year + ',' + Month + ') onmouseout=changeColor(' + Day_Counter + ',2) onmouseover=changeColor(' + Day_Counter + ',1) id=' + Day_Counter + ' align=center BGCOLOR="#CCCCFF" ><font style="font-size : 12px;">' + Day_Counter + '</td>';
					else	
							HTML_String += '<td style="CURSOR: hand;" onclick=setDate(' + Day_Counter + ',' + Year + ',' + Month + ') onmouseout=changeColor(' + Day_Counter + ',2) onmouseover=changeColor(' + Day_Counter + ',1) id=' + Day_Counter + ' align="center" BGCOLOR="FFFFFF" ><font style="font-size : 12px;">' + Day_Counter + '</td>';
					}
					Day_Counter++;    
				}
				else {
					HTML_String += '<td BGCOLOR="ffffff"> &nbsp;</td>';
				}
				Loop_Counter++;
			}
			HTML_String += '</tr>';
		}
		HTML_String += '</table></td></tr></table>';
		cross_el=ns6? document.getElementById("Calendar") : document.all.Calendar
		cross_el.innerHTML = HTML_String;
		}


		function Check_Nums() {
		if ((event.keyCode < 48) || (event.keyCode > 57)) {
			return false;
		}
		}



		function On_Year() {
		var Year = document.when.year.value;
		if (Year.length == 4) {
			Selected_Month = document.when.month.selectedIndex;
			Selected_Year = Year;
			Make_Calendar(Selected_Year, Selected_Month);
		}
		}

		function On_Month() {
		var Year = document.when.year.value;
		if (Year.length == 4) {
			Selected_Month = document.when.month.selectedIndex;
			Selected_Year = Year;
			Make_Calendar(Selected_Year, Selected_Month);
		}
		else {
			alert('Please enter a valid year.');
			document.when.year.focus();
		}
		}


		function Defaults() {
		
			if (!ie4&&!ns6)
			return
			var Mid_Screen = Math.round(document.body.clientWidth / 2);
			document.when.month.selectedIndex = Current_Month;
			document.when.year.value = Current_Year;
			Selected_Month = Current_Month;
			Selected_Year = Current_Year;
			Make_Calendar(Current_Year, Current_Month);
			
		}


		function Skip(Direction) {
		if (Direction == '+') {
			if (Selected_Month == 11) {
				Selected_Month = 0;
				Selected_Year++;
			}
			else {
				Selected_Month++;
			}
		}
		else {
			if (Selected_Month == 0) {
				Selected_Month = 11;
				Selected_Year--;
			}
			else {
				Selected_Month--;
			}
		}
		Make_Calendar(Selected_Year, Selected_Month);
		document.when.month.selectedIndex = Selected_Month;
		document.when.year.value = Selected_Year;
		}

        function changeColor(i,j){
         
         if(j==1){
			document.getElementById(i).style.color = "red" ;
			
			} 
         else if(j==2) document.getElementById(i).style.color = "navy";
         else if(j==3) document.getElementById(i).style.color = "white";
         
        } 

		function setDate(day,year,month){
		
			if (closing)
			opener.updateDataCalendar(day,year,month);
			
			window.close();


		}
		


		</script>
</head>
<body>

<link rel=stylesheet type="text/css" href="../../css/power.css">
<BODY topmargin="0" leftmargin="0" onload="Defaults();window.focus();closing=true;" BGCOLOR="#ffffff" TEXT="navy">
		<form name="when">
			<table>
				<TBODY>
					<tr>
						<td align="right"><table cellSpacing="0" cellPadding="0" border="0">
								<tr>
									<td width="50%"></td>
									<td vAlign="center" align="center"">
									<input onClick="Skip('-')" type="button" value="Prev"  id="Prev" style="WIDTH: 50px;cursor:hand;"
								 ></td>
									<td width="50%"></td>
								</tr>
							</table>
						</td>
						<td>
						</td>
						<td nowrap align="center"><select name="month" onChange="On_Month()">
								<script language="javascript">
											if (ie4||ns6){
											for (j=0;j<Month_Label.length;j++) {
												document.writeln('<option value=' + j + '>' + Month_Label[j]);
											}
											}
								</script>
							</select>
						</td>
						<td><input type="text" style="text-align:right;" name="year" size="2" maxlength="4" onKeyPress="return Check_Nums()" onKeyUp="On_Year()"></td>
						<td>
						</td>
						<td><table cellSpacing="0" cellPadding="0" border="0">
								<tr>
									<td width="50%"></td>
									
									<td vAlign="center" align="center"">
									<input onClick="Skip('+')" type="button" value="Next"  id="Next" style="WIDTH: 40px;cursor:hand;" 
								 ></td>
									<td width="50%"></td>
								</tr>
							</table>
						</td>
					</tr>
		</form>
		<tr>
			<td colspan="6">
				<div id="Calendar" style="LEFT:-2px;WIDTH:320px;POSITION:relative;TOP:-2px" align="left"></div>
				<input type="hidden" id="selDate" name="selDate">
			</td>
		</tr>
		</TBODY></TABLE>
</body>
</html>