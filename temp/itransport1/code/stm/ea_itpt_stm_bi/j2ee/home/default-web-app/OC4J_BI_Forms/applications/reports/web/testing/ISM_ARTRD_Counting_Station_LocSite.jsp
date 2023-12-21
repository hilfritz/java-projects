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
<report name="ARTRD_Counting_Station_LocSite" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="ARTRD_Counting_Station_LocSite" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="p_site" datatype="character" width="40"
     precision="10" initialValue="33" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_startrec" datatype="character" width="40"
     precision="10" initialValue="00:00 08/08/03"
     inputMask="HH24:MI DD/MM/YYYY" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_startdate" datatype="date" precision="10"
     initialValue="08/08/2003" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_enddate" datatype="date" precision="10"
     initialValue="09/08/2003" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL SITE_ID , channel, 
to_char(getDate,'dd/mm/rr') dt, 
gettime as time,
decode(mc,null,0,mc) as mc,  
decode(light,null,0,light)  as light, 
decode(heavy,null,0,heavy) as heavy, 
((decode(mc,null,0,mc))+(decode(light,null,0,light) )+(decode(heavy,null,0,heavy))) total
FROM ROAD_SAFETY_DATA_ARTRD
order by channel,gettime]]>
      </select>
      <displayInfo x="0.19788" y="0.08325" width="0.92712" height="0.26038"/>
      <group name="G_Channel">
        <displayInfo x="0.99170" y="0.71875" width="1.89368" height="1.28516"
        />
        <dataItem name="SITE_ID" datatype="vchar2" columnOrder="20"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Site Id">
          <xmlSettings xmlTag="CHANNEL"/>
          <dataDescriptor expression="SITE_ID" descriptiveExpression="SITE_ID"
           order="1" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="channel" oracleDatatype="number" columnOrder="22"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Channel">
          <dataDescriptor expression="channel" descriptiveExpression="CHANNEL"
           order="2" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="AvglightPerChannel" source="CS_light"
         function="average" width="22" precision="10" reset="G_Channel"
         compute="report" defaultWidth="120000" defaultHeight="10000"
         columnFlags="8" defaultLabel="Avglightperchannel">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgheavyPerChannel" source="CS_heavy"
         function="average" width="22" precision="10" reset="G_Channel"
         compute="report" defaultWidth="120000" defaultHeight="10000"
         columnFlags="8" defaultLabel="Avgheavyperchannel">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgtotalPerChannel" source="CS_total"
         function="average" width="22" precision="38" reset="G_Channel"
         compute="report" defaultWidth="120000" defaultHeight="10000"
         columnFlags="8" defaultLabel="Avgtotalperchannel">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgMCPerChannel" source="CS_mc" function="average"
         width="22" precision="10" reset="G_Channel" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="8"
         defaultLabel="Avgmcperchannel">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_date">
        <displayInfo x="1.37708" y="2.31250" width="1.13293" height="1.28516"
        />
        <dataItem name="dt" datatype="vchar2" columnOrder="21" width="8"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dt">
          <dataDescriptor
           expression="to_char ( getDate , &apos;dd/mm/rr&apos; )"
           descriptiveExpression="DT" order="3" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="CS_light" source="light" function="sum" width="20"
         precision="10" reset="G_date" compute="report" defaultWidth="120000"
         defaultHeight="10000" columnFlags="40" defaultLabel="Cs Light">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_mc" source="MC" function="sum" width="20"
         precision="10" reset="G_date" compute="report" defaultWidth="120000"
         defaultHeight="10000" columnFlags="40" defaultLabel="Cs Mc">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_heavy" source="heavy" function="sum" width="20"
         precision="10" reset="G_date" compute="report" defaultWidth="120000"
         defaultHeight="10000" columnFlags="40" defaultLabel="Cs Heavy">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_total" source="total" function="sum" width="20"
         precision="10" reset="G_date" compute="report" defaultWidth="120000"
         defaultHeight="10000" columnFlags="40" defaultLabel="Cs Total">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_detail">
        <displayInfo x="1.39795" y="3.87500" width="1.09998" height="1.11426"
        />
        <dataItem name="time" datatype="vchar2" columnOrder="19" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Time">
          <dataDescriptor expression="gettime" descriptiveExpression="TIME"
           order="4" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="MC" oracleDatatype="number" columnOrder="15"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Mc">
          <dataDescriptor expression="decode ( mc , null , 0 , mc )"
           descriptiveExpression="MC" order="5" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="light" oracleDatatype="number" columnOrder="16"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Light">
          <dataDescriptor expression="decode ( light , null , 0 , light )"
           descriptiveExpression="LIGHT" order="6" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="heavy" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Heavy">
          <dataDescriptor expression="decode ( heavy , null , 0 , heavy )"
           descriptiveExpression="HEAVY" order="7" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="total" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Total">
          <dataDescriptor
           expression="( ( decode ( mc , null , 0 , mc ) ) + ( decode ( light , null , 0 , light ) ) + ( decode ( heavy , null , 0 , heavy ) ) )"
           descriptiveExpression="TOTAL" order="8" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT distinct LOCATION
FROM TM_SURVEY_CLASS 
where site_id = :p_site 
AND startrec=:p_startrec
]]>
      </select>
      <displayInfo x="3.28125" y="0.23950" width="0.76038" height="0.22913"/>
      <group name="G_LOCATION1">
        <displayInfo x="3.99341" y="1.14600" width="1.25464" height="0.43066"
        />
        <dataItem name="LOCATION1" datatype="vchar2" columnOrder="31"
         width="200" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Location1">
          <dataDescriptor expression="LOCATION"
           descriptiveExpression="LOCATION" order="1" width="200"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <summary name="SumMCPerReport" source="MC" function="sum" width="22"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Summcperreport">
      <displayInfo x="3.96863" y="2.72913" width="1.16675" height="0.19995"/>
    </summary>
    <summary name="SumtotalPerReport" source="total" function="sum" width="22"
     precision="38" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Sumtotalperreport">
      <displayInfo x="3.97913" y="2.42700" width="1.15625" height="0.19995"/>
    </summary>
    <summary name="SumlightPerReport" source="light" function="sum" width="22"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Sumlightperreport">
      <displayInfo x="3.98950" y="1.83325" width="1.14368" height="0.19995"/>
    </summary>
    <summary name="SumheavyPerReport" source="heavy" function="sum" width="22"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Sumheavyperreport">
      <displayInfo x="3.98950" y="2.11462" width="1.14148" height="0.19995"/>
    </summary>
    <formula name="CF_EDATE" source="cf_edateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="4.15613" y="3.50000" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_SDATE" source="cf_sdateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="4.15637" y="3.22925" width="0.79993" height="0.21875"/>
    </formula>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
   SP_RD_SFTY_ARTRD(:p_site,:p_startrec,:p_startdate,:p_enddate);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_sdateformula" returnType="character">
      <textSource>
      <![CDATA[function CF_SDATEFormula return Char is
begin
	if :p_startdate is null then
  	return to_char(to_date(:p_startrec,'hh24:mi dd/mm/yy'),'dd/mm/yy');
	ELSE
  	return to_char(:p_startdate,'dd/mm/yy');
	END IF;		
end;]]>
      </textSource>
    </function>
    <function name="cf_edateformula" returnType="character">
      <textSource>
      <![CDATA[function CF_EDATEFormula return char is
begin
  if :p_startdate is null then
  	return to_char(to_date(:p_startrec,'hh24:mi dd/mm/yy'),'dd/mm/yy');
	ELSE
  	return to_char(:p_enddate,'dd/mm/yy');
	END IF;	
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate versionFlags2="0" templateName="rwbeige"/>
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
<link rel=File-List href="shush1_files/filelist.xml">
<link rel=Edit-Time-Data href="shush1_files/editdata.mso">
<link rel=OLE-Object-Data href="shush1_files/oledata.mso">
<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author>Sush</o:Author>
  <o:LastAuthor>khin su</o:LastAuthor>
  <o:Created>2005-12-19T06:14:50Z</o:Created>
  <o:LastSaved>2005-12-22T06:53:14Z</o:LastSaved>
  <o:Company>-</o:Company>
  <o:Version>10.4219</o:Version>
 </o:DocumentProperties>
 <o:OfficeDocumentSettings>
  <o:DownloadComponents/>
  <o:LocationOfComponents/>
 </o:OfficeDocumentSettings>
</xml><![endif]-->
<style>
<!--table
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
	mso-protection:locked visible;
	mso-style-name:Normal;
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
	mso-protection:locked visible;
	white-space:nowrap;
	mso-rotate:0;}
.xl24
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;}
.xl25
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl26
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl27
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl28
	{mso-style-parent:style0;
	mso-number-format:"0\#\#00";
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl29
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl30
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
    mso-number-format:"0_ ";}
.xl31
	{mso-style-parent:style0;
	font-size:14.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;}
.xl32
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl33
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid black;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl34
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl35
	{mso-style-parent:style0;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl36
	{mso-style-parent:style0;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid black;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl37
	{mso-style-parent:style0;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl38
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl39
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid black;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;}
.x441
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
    font-size:8.0pt; 
	text-align:left;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;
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
   <x:ExcelWorksheet>
    <x:Name>Sheet2</x:Name>
    <x:WorksheetOptions>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
   <x:ExcelWorksheet>
    <x:Name>Sheet3</x:Name>
    <x:WorksheetOptions>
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

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:fixed;width:519pt'>
 <col width=64 style='width:48pt'>
 <col width=130 style='mso-width-source:userset;mso-width-alt:4754;width:98pt'>
 <col width=100 style='mso-width-source:userset;mso-width-alt:3657;width:75pt'>
 <col width=95 style='mso-width-source:userset;mso-width-alt:3474;width:71pt'>
 <col width=64 span=3 style='width:48pt'>
 <col width=111 style='mso-width-source:userset;mso-width-alt:4059;width:83pt'>
 <tr height=36 style='mso-height-source:userset;height:27.0pt'>
  <td height=36 width=64 style='height:27.0pt;width:48pt'></td>
  <td colspan=7 class=xl31 width=628 style='width:471pt'>Counting Station
  Information</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>


 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>Road Name</td>
<rw:foreach id="g_location1" src="g_location1">
  <td colspan=2><rw:field id="location" src="location1"> &Field </rw:field></td>
</rw:foreach>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>From </td>
  <td colspan=2><rw:field id="startdt" src="cf_sdate"> &Field </rw:field> &nbsp;00:00 </td>
  <td></td>
  <td class=xl24>To </td>
  <td colspan=2><rw:field id="enddt" src="cf_edate"> &Field </rw:field> &nbsp;23:59 </td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>Data Source</td>
  <td><span style='mso-spacerun:yes'>TM</td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td rowspan=2 class=xl32 width=130 style='border-bottom:.5pt solid black;
  width:98pt'> Station ID(TM)</td>
  <td rowspan=2 class=xl32 width=100 style='border-bottom:.5pt solid black;
  width:75pt'>Survey Date (DD/MM/YY)</td>
  <td rowspan=2 class=xl32 width=95 style='border-bottom:.5pt solid black;
  width:71pt'>Time of Day (Hour Starting)</td>
  <td rowspan=2 class=xl32 width=95 style='border-bottom:.5pt solid black;
  width:71pt'>Channel</td>
  <td colspan=4 class=xl34 width=303 style='border-right:.5pt solid black;
  border-left:none;width:227pt'>Vehicle Category</td>
 </tr>
 <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td class=xl25 width=64 style='width:48pt'>M/C</td>
  <td class=xl25 width=64 style='width:48pt'>Light</td>
  <td class=xl25 width=64 style='width:48pt'>Heavy</td>
  <td class=xl25 width=111 style='width:83pt'>All Vehicles</td>
</tr>

<rw:foreach id="g_channel" src="g_channel">

<rw:foreach id="g_date" src="g_date">

<rw:foreach id="g_detail" src="g_detail">
 <tr height=19 style='mso-height-source:userset;height:14.25pt'>
  <td height=19 style='height:14.25pt'></td>
  <td class=xl26><rw:field id="site_id" src="site_id"> &Field </rw:field>&nbsp;</td>
  <td class=xl27><rw:field id="dt" src="dt"> &Field </rw:field>&nbsp;</td>
  <td class=xl28><rw:field id="time" src="time"> &Field </rw:field>&nbsp;</td>
  <td class=xl28><rw:field id="channel" src="channel"> &Field </rw:field>&nbsp;</td>

  <td class=xl27 x:num><rw:field id="mc" src="mc"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="light" src="light"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="heavy" src="heavy"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="total" src="total"> &Field </rw:field></td>
 </tr>
</rw:foreach>

<tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
  <td class=xl29>Daily Channel Volume</td>

  <td class=xl29><rw:field id="channel_sum" src="channel"> &Field </rw:field>&nbsp;</td>
  <td class=xl30 x:num><rw:field id="cs_mc" src="cs_mc"> &Field </rw:field></td>
  <td class=xl30 x:num><rw:field id="cs_light" src="cs_light"> &Field </rw:field></td>
  <td class=xl30 x:num><rw:field id="cs_heavy" src="cs_heavy"> &Field </rw:field></td>
  <td class=xl30 x:num><rw:field id="cs_total" src="cs_total"> &Field </rw:field></td>
 </tr>

</rw:foreach>

</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=8 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
 </tr>


<tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=8 class=xl30>Average Daily Channel Volume</td>
 </tr>

<tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl32>Station ID&nbsp;</td>
  <td colspan=2 class=xl32>Date&nbsp;</td>
  <td class=xl32>Channel&nbsp;</td>
  <td class=xl32>M/C&nbsp;</td>
  <td class=xl32>Light&nbsp;</td>
  <td class=xl32>Heavy&nbsp;</td>
  <td class=xl32>All Vehicles&nbsp;</td>
 </tr>

<rw:foreach id="g_channel_avg" src="g_channel">

 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl30><rw:field id="site_id_avg" src="site_id"> &Field </rw:field>&nbsp;</td>
  <td colspan=2 class=xl30><rw:field id="date_avg" src="cf_sdate"> &Field </rw:field>&nbsp;</td>
  <td class=xl30><rw:field id="channel_avg" src="channel"> &Field </rw:field>&nbsp;</td>
  <td class=xl30 x:num><rw:field id="avgmc" src="avgmcperchannel"> &Field </rw:field></td>
  <td class=xl30 x:num><rw:field id="avglight" src="avglightperchannel"> &Field </rw:field></td>
  <td class=xl30 x:num><rw:field id="avgheavy" src="avgheavyperchannel"> &Field </rw:field></td>
  <td class=xl30 x:num><rw:field id="avgtotal" src="avgtotalperchannel"> &Field </rw:field></td>
 </tr>


</rw:foreach>


 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>


 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=64 style='width:48pt'></td>
  <td width=130 style='width:98pt'></td>
  <td width=100 style='width:75pt'></td>
  <td width=95 style='width:71pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=111 style='width:83pt'></td>
 </tr>
 <![endif]>
</table>

<table><tr><td>&nbsp;</td></tr></table>

<table border=0 cellpadding=0 cellspacing=0 width=564 style='border-collapse:
 collapse;table-layout:auto;width:564pt'>
<tr>
<td height=36 width=64 style='height:27.0pt;width:48pt'></td>
<td width=100 class=x441>FHWA class 1:</td>
<td width=400 class=x441 colspan=4>Motorcycles</td>
</tr>

<tr>
<td height=36 width=64 style='height:27.0pt;width:48pt'></td>
<td width=100 class=x441>FHWA class 2-3:</td>
<td width=400 class=x441 colspan=4>Light Vehicles (Passenger Cars; 2 Axles, 4-Tire Single Units; Pickup/Van - with 1 or 2 Axle Trailers)</td>
</tr>

<tr>
<td height=36 width=64 style='height:27.0pt;width:48pt'></td> 
<td width=100 class=x441>FHWA class 4-13:</td> 
<td width=400 class=x441 colspan=4>Heavy Vehicles (Bus or other Heavy Goods Vehicles)</td>
</tr>
</table>

</body>

</html>

</rw:report>
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    