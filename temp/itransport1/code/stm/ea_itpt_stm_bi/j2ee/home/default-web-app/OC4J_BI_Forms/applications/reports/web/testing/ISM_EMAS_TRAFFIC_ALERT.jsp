<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel"%>
<%
String token = (request.getParameter("token") == null) ? "00001" : request.getParameter("token");
javax.servlet.http.Cookie cookie = new javax.servlet.http.Cookie("fileDownloadToken", token);
cookie.setPath("/");
response.addCookie(cookie);
response.setHeader("Content-Disposition", "attachment; filename=ISM_EMAS_TRAFFIC_ALERT.xls");
%>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="ISM_EMAS_TRAFFIC_ALERT" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="ISM_EMAS_TRAFFIC_ALERT" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="p_sdate" datatype="date" precision="10"
     inputMask="DD/MM/RRRR HH24:MI" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_edate" datatype="date" precision="10"
     inputMask="DD/MM/RRRR HH24:MI" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_ds" datatype="character" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL EMAS220.ALERT_SOURCE, to_char(EMAS220.DATE_TIME,'dd/mm/yyyy hh24:mi') DATE_TIME, to_char(EMAS220.ACK_TIME,'dd/mm/yyyy hh24:mi') ACK_TIME, 
EMAS220.ALERT_CODE, EMAS220.QUALIFICATION, EMAS220.ALERT_DESC
FROM EMAS_TRAFFIC_ALERT EMAS220 
order by EMAS220.DATE_TIME,alert_source asc]]>
      </select>
      <displayInfo x="1.65002" y="1.00000" width="0.69995" height="0.19995"/>
      <group name="G_ALERT_SOURCE">
        <displayInfo x="1.19421" y="1.94995" width="1.61169" height="1.33936"
        />
        <dataItem name="ALERT_SOURCE" datatype="vchar2" columnOrder="14"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Alert Source">
          <dataDescriptor expression="EMAS220.ALERT_SOURCE"
           descriptiveExpression="ALERT_SOURCE" order="1" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DATE_TIME" datatype="vchar2" columnOrder="15"
         width="16" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Date Time">
          <dataDescriptor
           expression="to_char ( EMAS220.DATE_TIME , &apos;dd/mm/yyyy hh24:mi&apos; )"
           descriptiveExpression="DATE_TIME" order="2" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ACK_TIME" datatype="vchar2" columnOrder="16"
         width="16" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Ack Time">
          <dataDescriptor
           expression="to_char ( EMAS220.ACK_TIME , &apos;dd/mm/yyyy hh24:mi&apos; )"
           descriptiveExpression="ACK_TIME" order="3" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ALERT_CODE" datatype="vchar2" columnOrder="17"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Alert Code">
          <dataDescriptor expression="EMAS220.ALERT_CODE"
           descriptiveExpression="ALERT_CODE" order="4" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="QUALIFICATION" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="18" width="1"
         defaultWidth="10000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Qualification">
          <dataDescriptor expression="EMAS220.QUALIFICATION"
           descriptiveExpression="QUALIFICATION" order="5" width="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ALERT_DESC" datatype="vchar2" columnOrder="19"
         width="256" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Alert Desc">
          <dataDescriptor expression="EMAS220.ALERT_DESC"
           descriptiveExpression="ALERT_DESC" order="6" width="256"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  
  SP_EMAS_TRAFFIC_ALERT(:p_sdate,:p_edate,:p_DS);
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate defaultReportType="tabular" versionFlags2="0" templateName=""
   sectionTitle="ISM_EMAS_TRAFFIC_ALERT"/>
  <reportWebSettings>
  <![CDATA[]]>
  </reportWebSettings>
</report>
</rw:objects>




<html xmlns:o="urn:schemas-microsoft-com:office:office"
xmlns:x="urn:schemas-microsoft-com:office:excel"
xmlns="http://www.w3.org/TR/REC-html40">

<head>
<meta http-equiv=Content-Type content="text/html; charset=windows-1252">
<meta name=ProgId content=Excel.Sheet>
<meta name=Generator content="Microsoft Excel 10">

<style>
    
<!--table
	{mso-displayed-decimal-separator:"\.";
         mso-displayed-decimal-separator:"\:";
	mso-displayed-thousand-separator:"\,";}
@page
	{margin:1.0in .75in 1.0in .75in;
	mso-header-margin:.5in;
	mso-footer-margin:.5in;}
tr, col
	{mso-height-source:auto;}
br
	{mso-data-placement:same-cell;}

.style0, td{
    mso-number-format:General;
    text-align:general;
    vertical-align:bottom;
    border:none;
    mso-generic-font-family:auto;
    mso-font-charset:0;
    mso-background-source:auto;
    mso-pattern:auto;
    mso-protection:unlocked visible;
    font-size:10.0pt;
    font-weight:400;
    font-style:normal;
    text-decoration:none;
    font-family:Arial;
    color:windowtext;
    white-space:nowrap;
    mso-rotate:0;
}

.style0{
    mso-generic-font-family:auto;
    mso-font-charset:0;
    mso-style-name:Normal;
    mso-style-id:0;}

td{
    mso-style-parent:style0;
    padding-top:1px;
    padding-right:1px;
    padding-left:1px;
    mso-ignore:padding;
}
        
.common, .highlight, .number_format, .weight_bold, .date_time_style, .time_style{
    border-top:.5pt solid windowtext;
    border-right:.5pt solid windowtext;
    border-bottom:.5pt solid windowtext;
    border-left:.5pt solid windowtext;
    mso-style-parent:style0;
    font-family:Arial, sans-serif;
    mso-font-charset:0;
    text-align:center;
    vertical-align:middle;
    mso-protection:unlocked visible;
    white-space:normal;
}

.title_heading{
    mso-style-parent:style0;
    font-family:Arial;
    mso-font-charset:0;
	font-weight:700;
    text-align:center;
    vertical-align:middle;
    mso-protection:unlocked visible;
    white-space:normal;
}

.date_time_style{
    font-weight:700;
    mso-number-format:"d\/m\/yyyy\ h\:mm";
}

.date_query{
    font-weight:700;
    mso-number-format:"d\/m\/yy\ h\:mm";
}

.time_style{
    font-weight:700;
    mso-number-format:"h\:mm:\ss";
}

.noborder, .date_query{
    mso-style-parent:style0;
    font-family:Arial, sans-serif;
    mso-font-charset:0;
    text-align:center;
    vertical-align:middle;
    mso-protection:unlocked visible;
    white-space:normal;
    font-weight:700;
}

.highlight, .weight_bold{
    background:#FFFFB3;
    mso-pattern:auto none;
}

.number_format{
    mso-number-format:"0\.0 ";
}

.weight_bold, .common{
    font-weight:700;
}

.title_heading{
    font-size:12.0pt;
}

-->

</style>
</head>

<body link=blue vlink=purple>

<!-- HEADER TITLE -->
<table x:str cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:780pt'>

 <tr height=36 style='mso-height-source:userset;height:27.0pt'>    
    <td colspan=12 class=title_heading  style='width:780pt'>Traffic Alert Log</td>
 </tr>

</table>
<table x:str cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:780pt'>
 
 <tr height=36 style='mso-height-source:userset;height:27.0pt'>
   
    <td class=noborder  style='text-align:left;width:80pt'>Start Date/Time:</td>
    <td class="date_query"  style='text-align:left;width:250pt'><rw:field id="qStartDate" formatMask="dd/mm/yyyy hh24:mi" src="p_sdate"> &Field </rw:field></td>
	
    <td class=noborder  style='text-align:left;width:80pt'>End Date/Time:</td>
    <td class="date_query"  style='text-align:left;width:100pt'><rw:field id="qEndDate" formatMask="dd/mm/yyyy hh24:mi" src="p_edate"> &Field </rw:field></td>
 </tr>

</table>

<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:780pt'>
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  
  <td rowspan=2 class=weight_bold width=130 style='width:100pt'>Alert Source</td>
  <td rowspan=2 class=weight_bold width=95 style='width:150pt'>Date Time </td>
  <td rowspan=2 class=weight_bold width=95 style='width:150pt'>Ack Time</td>
  <td rowspan=2 class=weight_bold width=100 style='width:80pt'>Alert Code</td>
  <td rowspan=2 class=weight_bold width=100 style='width:150pt'>Qualification </td>
  <td rowspan=2 class=weight_bold width=100 style='width:150pt'>Alert Desc</td>  
 </tr>
 
  <tr height=36 style='mso-height-source:userset;height:27.0pt'>
    <td height=17 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 
    <rw:foreach id="g1_foreach" src="G_ALERT_SOURCE">

        <tr height=19 style='mso-height-source:userset;height:14.25pt'>
           
            <td class=common><rw:field id="FALERTSOURCE79" src="ALERT_SOURCE"> &Field </rw:field>&nbsp;</td>
            <td class=date_time_style><rw:field id="FDATETIME79" src="DATE_TIME"> &Field </rw:field>&nbsp;</td>
            <td class=date_time_style><rw:field id="FACKTIME79" src="ACK_TIME"> &Field </rw:field>&nbsp;</td>
            <td class=common x:num><rw:field id="FALERTCODE79" src="ALERT_CODE"> &Field </rw:field></td>
            <td class=common x:num><rw:field id="FQUALIFICATION79" src="QUALIFICATION"> &Field </rw:field></td>
            <td class=common x:num><rw:field id="FALERTDESC79" src="ALERT_DESC"> &Field </rw:field></td>            
        </tr>
    </rw:foreach>
</table>

</body>
</html> 
<!--
</rw:report>
-->





















