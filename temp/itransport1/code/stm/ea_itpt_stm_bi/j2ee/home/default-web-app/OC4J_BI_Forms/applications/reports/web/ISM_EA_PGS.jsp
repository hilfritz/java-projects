<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<%
String token = (request.getParameter("token") == null) ? "00001" : request.getParameter("token");
javax.servlet.http.Cookie cookie = new javax.servlet.http.Cookie("fileDownloadToken", token);
cookie.setPath("/");
response.addCookie(cookie);
%>
<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EA_PGS_REPORT" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EA_PGS" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="ENDDATE" datatype="date" width="40"
     initialValue="08/01/2012" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="STARTDATE" datatype="date" width="40"
     initialValue="06/01/2012" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="EQUIPCODE" datatype="character" width="40"
     initialValue="CMS_002" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="INTERVAL" datatype="number" precision="10"
     initialValue="5" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="CALCULATION" datatype="character" precision="10"
     initialValue="occ" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="AREA" datatype="character" precision="50"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="LOCATION" datatype="character" width="100"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_JDBCPDS" datatype="character"
     pluginClass="oracle.reports.plugin.datasource.jdbcpds.JDBCDataSourceFactory"
     width="255" defaultWidth="0" defaultHeight="0" display="no"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL PGS_DATA_BUFFER.CAL_DATE, PGS_DATA_BUFFER.PERIOD, PGS_DATA_BUFFER.VALOCC, PGS_DATA_BUFFER.VALAVA       
FROM PGS_DATA_BUFFER  
WHERE (PGS_DATA_BUFFER.EQT_CODE = :EQUIPCODE   
 AND PGS_DATA_BUFFER.CAL_DATE BETWEEN :STARTDATE  AND :ENDDATE)      
ORDER BY PGS_DATA_BUFFER.PERIOD ]]>
      </select>
      <displayInfo x="1.44788" y="0.80212" width="0.98962" height="0.26038"/>
      <group name="G_CAL_DATE">
        <displayInfo x="1.33618" y="1.31250" width="1.18469" height="0.60156"
        />
        <dataItem name="CAL_DATE" datatype="date" oracleDatatype="date"
         columnOrder="19" width="9" defaultWidth="100000"
         defaultHeight="10000" columnFlags="33" defaultLabel="Date">
          <dataDescriptor expression="PGS_DATA_BUFFER.CAL_DATE"
           descriptiveExpression="CAL_DATE" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_PERIOD">
        <displayInfo x="1.25293" y="2.16162" width="1.42908" height="0.77246"
        />
        <dataItem name="PERIOD" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="20" width="11"
         defaultWidth="100000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Time">
          <dataDescriptor expression="PGS_DATA_BUFFER.PERIOD"
           descriptiveExpression="PERIOD" order="2"
           oracleDatatype="aFixedChar" width="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VALOCC" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Valocc">
          <dataDescriptor expression="PGS_DATA_BUFFER.VALOCC"
           descriptiveExpression="VALOCC" order="3" oracleDatatype="number"
           width="22" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VALAVA" oracleDatatype="number" columnOrder="22"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Valava">
          <dataDescriptor expression="PGS_DATA_BUFFER.VALAVA"
           descriptiveExpression="VALAVA" order="4" oracleDatatype="number"
           width="22" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="Date1" source="cf_1formula0028" datatype="date"
         width="20" precision="10" defaultWidth="90000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Date1" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <formula name="Rep" source="cf_1formula" datatype="character" width="50"
     precision="10" defaultWidth="100000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Rep" breakOrder="none">
      <displayInfo x="3.52087" y="1.40625" width="1.30200" height="0.29163"/>
    </formula>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  Sp_Ea_Pgs(:equipcode,:startdate,:enddate,:interval,:calculation);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula" returnType="character">
      <textSource>
      <![CDATA[function CF_1Formula return Char is
begin
  if :calculation='occ' then
  	return 'Occupancy (%)';
  elsif :calculation='ava' then 
  	return 'Lots Availability (%)';
  else 
	return 'Occupancy (%) vs Lots Availability (%)';
  end if;
end;]]>
      </textSource>
    </function>
    <function name="g_cal_dategroupfilter">
      <textSource>
      <![CDATA[function G_CAL_DATEGroupFilter return boolean is
begin
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula0028" returnType="date">
      <textSource>
      <![CDATA[function CF_1FORMULA0028 return Date is
begin
  return :CAL_DATE;
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate defaultReportType="masterDetail" versionFlags2="0"
   minFontPoints="0" templateName="" sectionTitle="EMAS Arterial PGS Report"/>
  <reportWebSettings>
  <![CDATA[]]>
  </reportWebSettings>
</report>
</rw:objects>

<html xmlns:o="urn:schemas-microsoft-com:office:office" 
xmlns:x="urn:schemas-microsoft-com:office:excel" 
xmlns="http://www.w3.org/TR/REC-html40">

<head >
<meta http-equiv=Content-Type content="text/html; charset=windows-1252">
<meta name=ProgId content=Excel.Sheet>
<meta name=GENERATOR content="Microsoft Excel 9">

<title> </title>
<style>
<!--  
	{mso-displayed-decimal-separator:"\.";
	mso-displayed-thousand-separator:"\,";}
@page
	{margin:1.0in .75in 1.0in .75in;
	mso-header-margin:.5in;
	mso-footer-margin:.5in;}
tr
	{mso-height-source:auto;}
col
	{mso-width-source:auto;}
br
	{mso-data-placement:same-cell;}

.style0
	{mso-number-format:General;
	text-align:general;
	vertical-align:bottom;
	white-space:nowrap;
	mso-rotate:0;
	mso-background-source:auto;
	mso-pattern:auto;
	color:windowtext;
	font-size:10.0pt;
	font-weight:400;
	font-style:normal;
	text-decoration:none;
	font-family:Arial;
	mso-generic-font-family:auto;
	mso-font-charset:0;
	border:none;
	mso-style-name:Normal;
    mso-protection:unlocked visible;
	mso-style-id:0;}

td
	{mso-style-parent:style0;
	padding-top:1px;
	padding-right:1px;
	padding-left:1px;
	mso-ignore:padding;
	color:windowtext;
	font-size:10.0pt;
	font-weight:400;
	font-style:normal;
	text-decoration:none;
	font-family:Arial;
	mso-generic-font-family:auto;
	mso-font-charset:0;
	mso-number-format:General;
	text-align:general;
	vertical-align:bottom;
	border:none;
	mso-background-source:auto;
	mso-pattern:auto;
	mso-protection:unlocked visible;
	white-space:nowrap;
	mso-rotate:0;}

.x124
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-protection:unlocked visible;}

.x125
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-pattern:auto none;
	white-space:normal;}

.x128
	{mso-style-parent:style0;
	mso-number-format:"0\#\#00";
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl32
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;}
.x134
	{mso-style-parent:style0;
    mso-number-format:"d\\-mmm\\-yy";
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:none;
	border-left:none;
	mso-pattern:auto none;
	white-space:normal;
	mso-protection:unlocked visible;}

.x440
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
    mso-number-format:"0\.00_ ";
	mso-protection:unlocked visible;}
.x441
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
    mso-number-format:"0\_ ";
	mso-protection:unlocked visible;}
-->
</style>

<!--[if gte mso 9]><xml>
 <x:ExcelWorkbook>
  <x:ExcelWorksheets>
   <x:ExcelWorksheet>
    <x:Name>Sheet1</x:Name>
    <x:WorksheetOptions>
     <x:Print>
      <x:ValidPrinterInfo/>
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>18</x:ActiveRow>
       <x:ActiveCol>6</x:ActiveCol>
      </x:Pane>
     </x:Panes>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>9210</x:WindowHeight>
  <x:WindowWidth>11355</x:WindowWidth>
  <x:WindowTopX>480</x:WindowTopX>
  <x:WindowTopY>30</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->

</head>

<body>
<table x:str border=0 cellpadding=0 cellspacing=0 style='border-collapse:
 collapse;table-layout:fixed;'>
 <col width=95 style='mso-width-alt:3473;'>
 <col width=65 style='mso-width-source:userset;mso-width-alt:2377;width:49pt'>
 <col width=75 span=12 style='mso-width-source:userset;mso-width-alt:2742;
 width:56pt'>
<tr><td width=65>&nbsp;</td>
<td width=95 class=xl32 style='height:15.75pt;mso-width-alt:3473;'>EMAS Arterial PGS Report</td></tr>
</table>
<table><tr><td width=75 colspan=2 style='height:12.75pt;mso-ignore:colspan'></td></table>
<table >
<tr>
 <td width=75>&nbsp;</td>
 <td width=95><b>Area:</b></td>
 <td > <rw:field id="F_TITLE_AREA" src="AREA" nullValue="&nbsp;"> &Field </rw:field></td>
</tr>
<tr>
 <td width=75>&nbsp;</td>
 <td width=95><b>Location:</b></td>
 <td> <rw:field id="F_TITLE_LOC" src="EQUIPCODE" nullValue="&nbsp;"> &Field </rw:field></td>
</tr>
<tr>
 <td width=75>&nbsp;</td>
 <td width=95><b>Start Date:</b></td>
 <td class=x134 x:str> <rw:field id="F_TITLE_SRANGE" src="STARTDATE" nullValue="&nbsp;"> &Field </rw:field></td>
</tr>
<tr>
 <td width=75>&nbsp;</td>
 <td width=95><b>End Date:</b></td>
 <td class=x134 x:str> <rw:field id="F_TITLE_ERANGE" src="ENDDATE" nullValue="&nbsp;"> &Field </rw:field></td>
</tr>
</table>

<rw:foreach id="RGCALDATE2181" src="G_CAL_DATE">
<!-- Start GetGroupHeader/n --> 
	<table><tr><td>&nbsp;</td><t/tr>
	<tr> <td width=75>&nbsp;</td>
	<td class=x134 x:str width=95><b><rw:field id="F_CAL_DATE" src="CAL_DATE" > &Field </rw:field></b></td>
	</tr></table>
	
    <table x:str border=0 cellpadding=0 cellspacing=0 style='border-collapse:
 collapse;table-layout:fixed;'>
     <!-- Header -->
      <tr>
	   <td width=75>&nbsp;</td>
       <td class=x125 x:str width=95><b> Time </b></td>
	   <% if(request.getParameter("calculation").equals("all")||request.getParameter("calculation").equals("occ")){%>
       <td class=x125 x:str><b> Occupancy % </b></td>
	   <%}%>
	    <% if(request.getParameter("calculation").equals("all")||request.getParameter("calculation").equals("ava")){%>
       <td class=x125 x:str><b> Lots Availability </b></td>
	   <%}%>
      </tr>
     <!-- Body -->
      <rw:foreach id="RGPERIOD2181" src="G_PERIOD">
       <tr>
	    <td width=75>&nbsp;</td>
        <td width=95 class=x125 x:str  > <rw:field id="FPERIOD218" src="PERIOD" nullValue="&nbsp;"> &Field </rw:field></td>
		<% if(request.getParameter("calculation").equals("all")||request.getParameter("calculation").equals("occ")){%>
        <td class=x440 x:num> <rw:field id="FVALOCC218" src="VALOCC" nullValue="&nbsp;"> &Field </rw:field></td>
		<%}%>
		<% if(request.getParameter("calculation").equals("all")||request.getParameter("calculation").equals("ava")){%>
        <td class=x441 x:num> <rw:field id="FVALAVA218" src="VALAVA" nullValue="&nbsp;"> &Field </rw:field></td>
		<%}%>
       </tr>
      </rw:foreach>
    </table>

</rw:foreach>

</body>
</html>

</rw:report> 

