<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>Dispatch TM Page</title>
<base target="main">
</HEAD>

<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">

<% 
	String sel;
	sel = request.getParameter("Sel");

	if(sel.equals("1")){
		response.sendRedirect("ERPTrigger.html");
	}
	else if(sel.equals("1")){

	}
	else if(sel.equals("3")){
		response.sendRedirect("http://10.66.8.168:8888/reports/examples/Tools/ERPRATE.jsp?userid=SCOTT/tiger@tt0103");
		//response.sendRedirect("http://10.66.8.168:8888/reports/rwservlet?report=emas2722_zcha.rdf&userid=SCOTT/tiger@tt0103&desformat=HTMLcss&P_selectedmonth=200301&destype=cache");
	}
%>


</BODY>
</HTML>




