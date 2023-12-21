<%@ page language="java" import="java.util.Calendar, 
                                 java.util.List,
                                 java.util.ArrayList,
                                 itransport.stm.constants.basecode.AccessLevelCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   List accessLevelList = new ArrayList();
   accessLevelList.add(AccessLevelCode.ADMINISTRATOR.getKey());
   accessLevelList.add(AccessLevelCode.NORMAL_USER.getKey());
   if (!sessionUtil.checkAccessLevel(accessLevelList, true))
     return;
%>

<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>Save PCU Page</title>
<base target="main">

<%@ include file="../webaddress.jsp"%>
<script language="javascript">
function popNoAutho(AlertMsg)
{
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.jsp";
}

function popAlert(AlertMsg)
{
	alert(AlertMsg);
}

function popErrMsg(Msg)
{
	alert(Msg);
	document.location="<%=STATweb%>EditPCU.jsp";
}
</script>
</HEAD>


<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">

<% 
	/*String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null)
	{
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TP")&&(!deptId.equals("STAT")))
	{
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2)
	{	*/
		
	/*}
	else
	{*/

	String sql="";
	String classname="";
	int i, j=0, totclass=0;
	int formatErr = 0;
	//Float floatvalue=0.0;
	String Btn="";
	String[] newrate;
	String temp="";

	newrate = new String[10];
	
	Btn		= request.getParameter("Btn");
	
	if(Btn.equals("Cancel"))
	{
		response.sendRedirect(STATweb + "TrfPlanRepList.jsp");
	}
	else
	{
		totclass = Integer.parseInt(request.getParameter("totclass"));
		
		for(i=1; i<=totclass; i++)
		{
			classname = "C";
			temp = "" + i;
			classname = classname.concat(temp);
			classname = classname.concat("value");
			//out.println(classname + "<br>");
			newrate[i]= request.getParameter(classname);
			if((newrate[i].length() == 0) || newrate[i].equals("") || newrate[i]==null)
			{
				formatErr = 1;
				%>
					<script>popErrMsg('Data Error: Please fill in all the fields')</script>
				<%
			}
			try 
			{
				float floatvalue = Float.parseFloat(newrate[i]);
			} 
			catch (NumberFormatException e) 
			{
				formatErr=1;
				%>
					<script>popErrMsg('Wrong Data Format: Must be number(s)')</script>
				<%
			}
		}
		
		if(formatErr == 0)
		{
			for(i=1; i<=totclass; i++)
			{
				sql = "update dbo.TP_PCU set curr_rate='";
				sql = sql.concat(newrate[i]);
				sql = sql.concat("' where VEH_CLASS='");
				temp = "" + i;
				sql = sql.concat(temp);
				sql = sql.concat("'");

				MYdboBean.setSQLQuery(sql);	// prepare sql
				try
				{
					MYdboBean.makeConnection();												// connect
					if(MYdboBean.checkStatement())
					{							// create stmt
						//MYdboBean.RunQuery();
						MYdboBean.RunUpdate();
					}
				}
				catch(Exception e)
				{
					MYdboBean.takeDown();
					%>
						<script>popErrMsg('Access database error!!')</script>
					<%
				}
				MYdboBean.takeDown();
			}
		}
		
	%>
		<script>popAlert('PCU values updated!!')</script>
		<meta http-equiv="refresh" content=1;url="<%=STATweb%>ReportConfiguration.jsp">
	<%
	}
%>


</BODY>
</HTML>




