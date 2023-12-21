<!-- begin jsp\app\userreg\userreg.jsp -->

<%--
***************************************************************************************
Name	:	userreg.jsp

This page is used for signing-in new users(User Registration Wizard). It allows them to
self-register by providing a preferred username,password, their supervisor  and all
required and optional profile information.
***************************************************************************************
Copyright 2000 MRO Software, Inc.
***************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.jsp.app.userreg.*, psdi.jsp.app.changepwd.*" %>


<%

	SAContext sacontex = SAContext.get(request);
	String pcardtp = request.getParameter("pcardtype");
	if (!Util.isNull(pcardtp))
	    sacontex.putValue("pcardtype",pcardtp);
	String expyr = request.getParameter("pcardExpYear");
	if (!Util.isNull(expyr))
	    sacontex.putValue("pcardExpYear",expyr);
	String expmo = request.getParameter("pcardExpMonth");
	if (!Util.isNull(expmo))
	    sacontex.putValue("pcardExpMonth",expmo);


%>
<%@ include file="loginheader.jsp"%>

<html xmlns:mro>

<style>

@media all
{
mro\:iframez {position:absolute; behavior: url(<%= request.getContextPath() %>/jsp/javascript/winlessmovable.htc);}
.iframez{background:#80A0C0 ; border:1px solid black; position:absolute; cursor:hand; color:black}
.iframepage{background:#80A0C0 ; border:1px solid black; cursor:hand; color:black;}
}

</style>



<%
if(session.getValue("BROWSER") == null)
{
	if(request.getHeader("User-Agent").indexOf("MSIE") >= 0)
	{
		session.putValue("BROWSER", "ie");
	}
	else
	{
		session.putValue("BROWSER", "nav");
	}
}
%>

<psdi:usembosetbean scope="sacontext" id="userreg" mboname="ADDUSER" actionset="true" classname="psdi.jsp.beans.MboSetBean"/>

<psdi:usembosetbean scope="sacontext" mboname="MAXUSERGROUPS" id="userRegMaxUsrGrpSet" classname="psdi.jsp.app.userreg.UserRegBean" />

<psdi:handlerequest classname="psdi.jsp.app.userreg.UserRegHandler" />

<html>

<head>

	<!-- import the style sheets -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - User Registration</title>

</head>

<body>

<psdi:dialogtitle title="User Registration" />


<%@ include file="../../app/userreg/menubar.jsp" %>

<br>

<%-- ----Personal Information------ --%>


<form name="mainForm" method="post" action="userreg.jsp?mboSetBeanId=userreg">
  <table width="98%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td rowspan="4" align="right" valign="top" width="247"><img src="../../images/hpuserreg_circleimage.jpg" width="247" height="205"></td>
      <td height="74"><img src="../../images/spacer_transparentpixel.gif" width="20" height="74"></td>
    </tr>
    <tr>
      <td background="../../images/hpuserreg_maximologobg.gif" height="57" valign="bottom">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
	  <font style="font-size:30px; color:#336699">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;User Registration</font></td>
    </tr>
    <tr>
      <td background="../../images/hpuserreg_underlinebg.gif"><img src="images/spacer_transparentpixel.gif" width="1" height="1"></td>
    </tr>
    <tr>
      <td valign="top" height="74">
        <p><span class="prompt"><font size="2"><br>
          Welcome to MAXIMO's user registration form.&nbsp;</span>The information you
          provide here will be added to your labor record and used throughout
          MAXIMO.</font></p>
      </td>
    </tr>
    <tr>
      <td align="right" valign="top" width="247">&nbsp;</td>
      <td class="txtbody1">&nbsp;</td>
    </tr>
  </table>



<%
	String currpcardType = (String)sacontex.getValue("pcardtype");

	String pcardType ="<select name = pcardtype>";
	psdi.mbo.MboSetRemote list = userRegMaxUsrGrpSet.laborRemote.getList("pcardtype");

	for(int i=0;i<list.count();i++)
	{
	    if ( !Util.isNull(currpcardType) && currpcardType.equalsIgnoreCase(list.getMbo(i).getString("value")))
		pcardType = pcardType + " <option selected>" + list.getMbo(i).getString("value");
	    else
		pcardType = pcardType + " <option>" + list.getMbo(i).getString("value");
	}
	pcardType = pcardType + " </select>" ;

	String expMonth = (String)sacontex.getValue("pcardExpMonth");
	String expYear = (String)sacontex.getValue("pcardExpYear");

	String pCardExp= "<select name = pcardExpMonth>";
	for (int i = 1 ; i <= 12 ; i++ )
	{
	    String moStr = String.valueOf(i);
	    if ( i < 10 ) moStr = "0" + moStr;
	    if ( !Util.isNull(expMonth) && expMonth.equalsIgnoreCase(moStr))
		pCardExp = pCardExp + " <option selected> " + moStr;
	    else
		pCardExp = pCardExp + " <option> " + moStr;
	}
	pCardExp = pCardExp + " </select>" ;


	pCardExp=pCardExp +"&nbsp;<select name = pcardExpYear>";
	int year = ChangePasswordHandler.getCurrentYear(pageContext);
	for(int i=0;i<16;i++)
	{
	        int currYr = year + i ;
		if ( !Util.isNull(expYear) && expYear.equalsIgnoreCase(String.valueOf(currYr)))
			pCardExp = pCardExp +	"<option selected>" + currYr ;
	        else
			pCardExp = pCardExp +	"<option>" + currYr ;
	}
	pCardExp = pCardExp +	" </select>";

%>


<div align="left">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<img src="../../images/flg_square.gif" width="4" height="4" align="absmiddle" hspace="5"><font size="2" color="#336699"><b>Sign In Information</b></font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
<span class="reqfield">*</span> <font size="1" color="#336699">required field</font></div>
<hr noshade size="1" width="900">

<psdi:grid id="grid1" left="17" colwidths="962"  form="mainForm"  border="false"  style="background-color:#FFFFFF">
	<psdi:grid id="grid3" colwidths="216,316,430" border="false" vspacing="10" form="mainForm" style="background-color:#FFFFFF" >
		<psdi:textinput label="Full Name:" gridrow="1" gridcol="2" mbosetid="userreg" mboattribute="NAME"  displaytype="NAME"/>
		<psdi:textinput label="User Name:" gridrow="2" gridcol="2" mbosetid="userreg" mboattribute="USERNAME"  displaytype="NAME"/>
		<psdi:label style="userhelptext" text='Must be at least 6 characters long and begin with a letter.'  gridrow="2" gridcol="3" adjtop="-5"/>
		<psdi:textinput label="Password:" gridrow="3" gridcol="2" mbosetid="userreg" mboattribute="PASSWORD" type="password" displaytype="NAME"/>
		<psdi:textinput label="Confirm Password:" gridrow="4" gridcol="2" mbosetid="userreg" mboattribute="PASSWORDCHECK" type="password" displaytype="NAME"/>
		<psdi:textinput label="Site:" gridrow="5" gridcol="2" mbosetid="userreg"   mboattribute="siteid" lookup="site" displaytype="DESCRIPTION"/>
		<psdi:label style="userhelptext"  text='Specify your work site.'  gridrow="5" gridcol="3" adjtop="-5"/>
		<psdi:textinput label="Supervisor:"	gridrow="6" gridcol="2" mbosetid="userreg" mboattribute="SUPERVISOR" lookup="laboronly" displaytype="DESCRIPTION"/>
</psdi:grid>

<br><br>

<div align="left">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<img src="../../images/flg_square.gif" width="4" height="4" align="absmiddle" hspace="5"><font size="2" color="#336699"><b>Personal Information</b></font></div>
<hr noshade size="1" width="900">


	<psdi:grid id="grid4" colwidths="962" left="0" top="210" height="439" border="false"  form="mainForm" style="background-color:#FFFFFF" >
		<psdi:grid id="grid5"  debug="true" border="false" colwidths="216,316,430"  form="mainForm" style="background-color:#FFFFFF" >
			<psdi:textinput label="Work Address:"			gridrow="1" gridcol="2"	mboattribute="ADDRESS1"	mbosetid="userreg"	displaytype="DESCRIPTION"/>
			<psdi:textinput label="City:"					gridrow="2" gridcol="2"	mboattribute="ADDRESS2"		mbosetid="userreg"	displaytype="DESCRIPTION"/>
			<psdi:textinput label="State/Province/Region:"	gridrow="3" gridcol="2"	mboattribute="ADDRESS3"	mbosetid="userreg"	displaytype="DESCRIPTION"/>
			<psdi:textinput label="Zip/Postal Code:"		gridrow="4" gridcol="2"	mboattribute="ADDRESS4"	mbosetid="userreg"	displaytype="DESCRIPTION"/>
			<psdi:textinput label="Work Phone #:"			gridrow="6" gridcol="2"	mboattribute="CALLID"	mbosetid="userreg"	displaytype="PHONE"/>
			<psdi:textinput label="Home Phone #:"			gridrow="7" gridcol="2"	mboattribute="PHONENUM"	mbosetid="userreg"	displaytype="PHONE"/>
			<psdi:textinput label="Birth Date:"				gridrow="8" gridcol="2"	mboattribute="BIRTHDATE"	mbosetid="userreg"	lookup="datelookup" displaytype="DEFAULT" />
			<psdi:textinput label="Work e-mail Address:"	gridrow="9" gridcol="2"	mboattribute="PAGEPIN"	mbosetid="userreg"	displaytype="DESCRIPTION"/>
		</psdi:grid>
	</psdi:grid>
	<br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br>


<div align="left">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<img src="../../images/flg_square.gif" width="4" height="4" align="absmiddle" hspace="5"><font size="2" color="#336699"><b>E-mail Notifications</b></font></div>
<hr noshade size="1" width="900">


	<psdi:grid id="grid17" colwidths="962" left="0" top="440" height="300" border="false"  form="mainForm" style="background-color:#FFFFFF" >
		<psdi:grid id="grid18"  debug="true" border="false" colwidths="216,316,430" vspacing="20" form="mainForm" style="background-color:#FFFFFF" >
			<psdi:textinput label="Workflow Notifications:"	gridrow="2" gridcol="2"	mboattribute="WFMAILELECTION"	mbosetid="userreg"	lookup="valuelist" displaytype="NAME"/>
			<psdi:label style="userhelptext"  text='If your company uses Workflow, specify when you would like to receive e-mail messages about tasks assigned to you.'  gridrow="2" gridcol="3" adjtop="-5" />
			<psdi:textinput label="Transaction Notifications:"	gridrow="4" gridcol="2"	mboattribute="TRANSEMAILELECTION"	mbosetid="userreg"	lookup="valuelist" displaytype="NAME"/>
			<psdi:label style="userhelptext"  text='Specify if and when you want to receive e-mails from suppliers about your e-commerce requisitions.'  gridrow="4" gridcol="3" adjtop="-5" />
		</psdi:grid>
	</psdi:grid>
		<br><br>


<br><br><br><br><br><br>
<div align="left">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<img src="../../images/flg_square.gif" width="4" height="4" align="absmiddle" hspace="5"><font size="2" color="#336699"><b>Requisition Information</b></font></div>
<hr noshade size="1" width="900">

		<br>

	<psdi:grid id="grid36"  colwidths="962" left="0" top="615" height="498" border="false"  form="mainForm" style="background-color:#FFFFFF" >
		<psdi:grid id="grid37" debug="true" border="false" colwidths="216,316,430" vspacing="10" form="mainForm" style="background-color:#FFFFFF" >
			<psdi:textinput label="Ship to Location:"	gridrow="1" gridcol="2"	mboattribute="SHIPTOLOCATION"	mbosetid="userreg" displaytype="DESCRIPTION" lookup="address"/>
			<psdi:textinput label="Ship to Address:"	gridrow="2" gridcol="2"	mboattribute="SHIPADDRESS1"	mbosetid="userreg"	displaytype="DESCRIPTION"/>
			<psdi:textinput label="City"				gridrow="3" gridcol="2"	mboattribute="SHIPADDRESS2"	mbosetid="userreg"	displaytype="DESCRIPTION"/>
			<psdi:textinput label="State/Province/Region"	gridrow="4" gridcol="2"	mboattribute="SHIPADDRESS3"	mbosetid="userreg"	displaytype="DESCRIPTION"/>
			<psdi:textinput label="Zip/Postal Code"		gridrow="5" gridcol="2"	mboattribute="SHIPADDRESS4"	mbosetid="userreg"	displaytype="DESCRIPTION"/>
			<psdi:textinput label="Delivery Point:"	gridrow="7" gridcol="2"	mboattribute="DROPPOINT"	mbosetid="userreg"	displaytype="DESCRIPTION"/>
			<psdi:textinput label="GL Account:"	gridrow="8" gridcol="2"	mboattribute="GLACCOUNT"	mbosetid="userreg"	displaytype="DESCRIPTION" lookup="glnavigator"/>
			<psdi:textinput label="Default Storeroom:"	gridrow="9" gridcol="2"	mboattribute="DEFAULTSTORELOC"	mbosetid="userreg"	displaytype="DESCRIPTION" lookup="storeroom"/>
			<psdi:label text='PCard Type:'  gridrow="11" gridcol="1" adjtop="-5"/>
			<psdi:label style="promptleft"  text='<%=pcardType%>'  gridrow="11" gridcol="2" adjleft="0" adjtop="-5"/>
			<psdi:textinput label="PCard #:"	gridrow="12" gridcol="2"	mboattribute="PCARDNUM"	mbosetid="userreg"	displaytype="CARDNUM"/>
			<psdi:label style="userhelptext"  text='No spaces or dashes.'  gridrow="12" gridcol="3" adjtop="-5" />
			<psdi:textinput label="PCard Verification #:"	gridrow="13" gridcol="2"	mboattribute="PCARDVERIFICATION"	mbosetid="userreg"	displaytype="DEFAULT"/>
			<psdi:label style="userhelptext"  text='This is the 3- or 4-digit number found on either the front or back of your card.'  gridrow="13" gridcol="3" adjtop="-5" />
			<psdi:label text='PCard Expiration Date:'  gridrow="15" gridcol="1" adjtop="-5" />
			<psdi:label style="promptleft"  text='<%=pCardExp%>'  gridrow="15" gridcol="2"  adjleft="0" adjtop="-5"/>
		</psdi:grid>
		<BR>
		<psdi:grid id="buttongrid1" buttons="2" colwidths="960" left="16" form="mainForm">
					<psdi:button text="Submit" name="savelogin" />
					<psdi:button text="Cancel" name="cancel"/>
		</psdi:grid>
		<br><br>
	</psdi:grid>


</psdi:grid>

</form>

</body>

</html>


<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\userreg\userreg.jsp-->

