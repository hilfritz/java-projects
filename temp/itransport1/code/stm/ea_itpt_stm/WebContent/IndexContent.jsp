<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>Index Content Page</title>
<base target="main">
</HEAD>

<%@ include file="webaddress.jsp" %>

<script language="javascript">
function popCannotView()
{
	alert("Can not view this page");
	top.document.location = "<%=STATweb%>Template.html";
}
</script>

<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">

<% 
	String sel;
	int viewErrFlag=0;
	String userId = (String) session.getAttribute("userId");
	String password = (String) session.getAttribute("password"); 
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	
	if(deptId == null)
	{
		response.sendRedirect(STATweb + "CheckNull.jsp");	
	}
	else
	{
		sel = request.getParameter("Sel");

		if(sel.equals("EMAS"))
		{
			if(deptId.equals("EMAS")||deptId.equals("ITSC")||deptId.equals("STAT"))
				response.sendRedirect(STATweb + "EmasRepList.jsp");
			else
				viewErrFlag=1;
		}
		else if(sel.equals("EA"))
		{
			if(deptId.equals("EA")||deptId.equals("ITSC")||deptId.equals("STAT"))
				response.sendRedirect(STATweb + "EaRepList.jsp");
			else
				viewErrFlag=1;
		}
		else if(sel.equals("GLIDE"))
		{
			if(deptId.equals("GLIDE")||deptId.equals("ITSC")||deptId.equals("STAT"))
				response.sendRedirect(STATweb + "GlideRepList.jsp");
			else
				viewErrFlag=1;
		}
		else if(sel.equals("TEWG"))
		{
			if(deptId.equals("TEWG")||deptId.equals("ITSC")||deptId.equals("STAT"))
				response.sendRedirect(STATweb + "TEWGRepList.jsp");
			else
				viewErrFlag=1;
		}
		else if(sel.equals("TP"))
		{
			if(deptId.equals("TP")||deptId.equals("STAT"))
				response.sendRedirect(D00002tp + "TrfPlanRepList.jsp");
			else
				viewErrFlag=1;
		}
		else if(sel.equals("TM"))
		{
			if(deptId.equals("TM")||deptId.equals("STAT"))
				response.sendRedirect(STATweb + "TrfManageRepList.jsp");
			else
				viewErrFlag=1;
		}
		else if(sel.equals("CONT"))
		{
			if(deptId.equals("CONT")||deptId.equals("STAT"))
				response.sendRedirect(STATweb + "ContUploadList.jsp");
			else
				viewErrFlag=1;
		}
                else if(sel.equals("RDSEU"))
                {
			if(deptId.equals("RDSEU")||deptId.equals("STAT"))
                                response.sendRedirect(D00003rs + "RDSEURepList.jsp");
                        else
                                viewErrFlag=1;

	        }	
		if(viewErrFlag == 1){
		%>
			<script>popCannotView()</script>
		<%}
	}
%>


</BODY>
</HTML>




