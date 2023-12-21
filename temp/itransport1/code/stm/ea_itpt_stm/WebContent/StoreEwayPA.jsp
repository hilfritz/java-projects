<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Store Configured Performance Analysis Information Page</title>

<%@ page language="java" import="java.io.*, java.math.*"  %>
<%@ page language="java" import="java.sql.*,java.awt.*" %>
</head>

<body bgcolor="#CCCCFF">


<%
	int i, j, starti=0;
	int xFlag=0;
	int yFlag=0;
	int mFlag=0;
	String px="";
	String py="";
	String chkchar="";
	String Marker="";
	String selCurve = request.getParameter("Curve");
	

	for(i=0; i<selCurve.length(); i++){
		chkchar = selCurve.substring(i, i+1);
		if(chkchar.equals("(")){
			xFlag=1;
			starti = i+1;
		}
		else if(chkchar.equals(",")){
			if(xFlag == 1){
				px = selCurve.substring(starti, i);
				out.println("x: " + px + "<br>");
				xFlag = 0;
				yFlag = 1;
				starti = i+1;
			}
		}
		else if(chkchar.equals(")")){
			if(yFlag == 1){
				py = selCurve.substring(starti, i);
				out.println("y: " + py);
				yFlag = 0;
			}
			if(mFlag == 1){
				out.println("Mark: " + Marker + "<br>"); 
				mFlag = 0;
			}
			else{
				out.println("<br>");
			}
		}
		else if((chkchar.equals("A"))||(chkchar.equals("B"))||(chkchar.equals("C"))||(chkchar.equals("D"))||(chkchar.equals("E"))){
			Marker = selCurve.substring(i, i+1);
			mFlag = 1;
		}
	}

	
%>

</body>

</html>

