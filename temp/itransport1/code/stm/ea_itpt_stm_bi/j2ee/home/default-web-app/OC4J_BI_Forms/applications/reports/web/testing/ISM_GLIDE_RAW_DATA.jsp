<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel;" %>
<%
String token = (request.getParameter("token") == null) ? "00001" : request.getParameter("token");
javax.servlet.http.Cookie cookie = new javax.servlet.http.Cookie("fileDownloadToken", token);
cookie.setPath("/");
response.addCookie(cookie);
%>
<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="GLIDE_RAW_RPT" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="GLIDE_RAW_RPT" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="STARTDATE" datatype="date" width="40"
     initialValue="24/10/2011" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="ENDDATE" datatype="date" width="40"
     initialValue="24/10/2011" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="STARTTIME" datatype="character" width="5"
     initialValue="0600" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ENDTIME" datatype="character" width="40"
     initialValue="1800" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="EQUIPID" datatype="number" width="50" precision="50"
     initialValue="831" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="XML_HTTPS" datatype="character"
     pluginClass="oracle.reports.plugin.datasource.xmlpds.XMLDataSourceFactory"
     width="255" defaultWidth="0" defaultHeight="0" display="no"/>
    <userParameter name="LOCDESC" datatype="character" width="200"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT trunc(date_time) cal_date, 
               to_char(date_time,'hh24:mi:ss') cal_time, det_id, 
               vol val   
        FROM (SELECT * FROM HIST_GLIDE_DET_DATA WHERE date_time >= :STARTDATE AND date_time < (:ENDDATE + 1) AND SITE_ID = :EQUIPID) a
        WHERE   TO_CHAR(date_time,'hh24mi') >= :STARTTIME  
				and TO_CHAR(date_time,'hh24mi') <= :ENDTIME   
				and vol not in (2046,2047)
order by date_time, det_id  ]]>
      </select>
      <displayInfo x="0.76978" y="1.14587" width="0.69995" height="0.19995"/>
      <group name="G_USERNAME1">
        <displayInfo x="0.57007" y="1.68896" width="1.27368" height="1.62695"
        />
        <dataItem name="CAL_DATE" datatype="date" oracleDatatype="date"
         columnOrder="18" width="9" defaultWidth="100000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Cal Date">
          <dataDescriptor expression="trunc ( date_time )"
           descriptiveExpression="CAL_DATE" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CAL_TIME" datatype="vchar2" columnOrder="19" width="8"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Time (hrs)">
          <dataDescriptor
           expression="to_char ( date_time , &apos;hh24:mi:ss&apos; )"
           descriptiveExpression="CAL_TIME" order="2" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="det_id" oracleDatatype="number" columnOrder="20"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Det Id">
          <dataDescriptor expression="det_id" descriptiveExpression="DET_ID"
           order="3" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VAL" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="50000" defaultHeight="10000" columnFlags="0"
         defaultLabel="Val" breakOrder="none">
          <dataDescriptor expression="vol" descriptiveExpression="VAL"
           order="4" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <formula name="TITLE_STARTDATE" source="title_startdateformula"
     datatype="character" width="40" precision="40" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="0.02087" y="0.29163" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_ENDDATE" source="title_enddateformula"
     datatype="character" width="40" precision="40" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="0.85413" y="0.29175" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_STARTTIME" source="title_starttimeformula"
     datatype="character" width="30" precision="30" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="1.65625" y="0.29163" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_ENDTIME" source="title_endtimeformula"
     datatype="character" width="30" precision="30" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="2.46875" y="0.29163" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_EQT" source="title_eqtformula" datatype="character"
     width="50" precision="50" defaultWidth="100000" defaultHeight="10000"
     columnFlags="48" breakOrder="none">
      <displayInfo x="4.08337" y="0.28125" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  --sp_WSV_avg_occ(:username,:equipid,:startdate,:enddate,:starttime,:endtime,:day,:holiday,:interval,:type);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="title_startdateformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_STARTDATEFormula return Char is
begin
  return 'Start Date: '||to_char(:startdate,'DD/MM/YYYY');
end;]]>
      </textSource>
    </function>
    <function name="title_enddateformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_ENDDATEFormula return Char is
begin
  return 'End Date: '||to_char(:enddate,'DD/MM/YYYY');
end;]]>
      </textSource>
    </function>
    <function name="title_starttimeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_STARTTIMEFormula return Char is
begin
  return 'Start Time: '||substr(:starttime,1,2)||':'||substr(:starttime,3,4);
end;]]>
      </textSource>
    </function>
    <function name="title_endtimeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_ENDTIMEFormula return Char is
	  endt char(30);
begin 
	select 'End Time: '||decode(:endtime,'2360','24:00',substr(:endtime,1,2)||':'||substr(:endtime,3,4)) into endt from dual;
  return endt;
end;]]>
      </textSource>
    </function>
    <function name="title_eqtformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_EQTFormula return Char is
begin
  return 'Site ID: '||:EQUIPID;
end;]]>
      </textSource>
    </function>
  </programUnits>
  <colorPalette>
    <color index="190" displayName="TextColor" value="#336699"/>
    <color index="191" displayName="TableHeading" value="#cccc99"/>
    <color index="192" displayName="TableCell" value="#f7f7e7"/>
    <color index="193" displayName="Totals" value="#ffffcc"/>
  </colorPalette>
  <reportPrivate defaultReportType="matrixBreak" versionFlags2="0"
   templateName=""/>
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
<meta name=GENERATOR content="Microsoft Excel 9"/>
<!--
<link rel=File-List href="./GLIDE_RAW_DATA_files/filelist.xml">
<link rel=Edit-Time-Data href="./GLIDE_RAW_DATA_files/editdata.mso">
<link rel=OLE-Object-Data href="./GLIDE_RAW_DATA_fiels/oledata.mso">
-->
<style>
<!--  table  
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

.xl24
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
	white-space:normal;
	mso-protection:unlocked visible;}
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
.x134
	{mso-style-parent:style0;
    mso-number-format:"dd\\-mmm\\-yy";
	font-family:Arial, sans-serif;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;   
	mso-protection:unlocked visible;}
.x440
	{mso-style-parent:style0;
	mso-number-format:"0\.00_ ";
	font-family:Arial, sans-serif;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;   
	mso-protection:unlocked visible;}
.x441
	{mso-style-parent:style0;
	mso-number-format:"0\_ ";
	font-family:Arial, sans-serif;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;   
	mso-protection:unlocked visible;}
-->
</style>
<!--[if gte mso 9]><xml>
 <x:ExcelWorkbook>
  <x:ExcelWorksheets>
   <x:ExcelWorksheet>
    <x:Name>Sheet1</x:Name>
    <x:WorksheetOptions>
     <x:DefaultRowHeight>204</x:DefaultRowHeight>
     <x:Print>
      <x:ValidPrinterInfo/>
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>9</x:ActiveRow>
       <x:ActiveCol>3</x:ActiveCol>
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
     <x:DefaultRowHeight>264</x:DefaultRowHeight>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
   <x:ExcelWorksheet>
    <x:Name>Sheet3</x:Name>
    <x:WorksheetOptions>
     <x:DefaultRowHeight>264</x:DefaultRowHeight>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>7512</x:WindowHeight>
  <x:WindowWidth>11328</x:WindowWidth>
  <x:WindowTopX>480</x:WindowTopX>
  <x:WindowTopY>72</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>

</xml><![endif]-->

</head>
<body>
<table><tr><td class="xl24"><b>Glide Raw Data Report</b></td></tr></table>
<table><tr><td>&nbsp;</td></tr></table>
<table>
<tr>
 <td>  <rw:field id="F_TITLE_STARTDATE" src="TITLE_STARTDATE" nullValue="&nbsp;"> &Field </rw:field></td>
 <td>  <rw:field id="F_TITLE_ENDDATE" src="TITLE_ENDDATE" nullValue="&nbsp;"> &Field </rw:field></td>
</tr>
<tr> 
 <td>  <rw:field id="F_TITLE_STARTTIME" src="TITLE_STARTTIME" nullValue="&nbsp;"> &Field </rw:field></td>
 <td>  <rw:field id="F_TITLE_ENDTIME" src="TITLE_ENDTIME" nullValue="&nbsp;"> &Field </rw:field></td>
</tr> 
<tr> 
 <td>  <rw:field id="F_TITLE_EQT" src="TITLE_EQT" nullValue="&nbsp;"> &Field </rw:field></td>
<td>  <rw:field id="F_TITLE_LOCDESC" src="LOCDESC" nullValue="&nbsp;"> &Field </rw:field></td>
</tr>
</table>
<table><tr><td>&nbsp;</td></tr></table>
<table >
      <tr>
       <td class="x125" x:str><b> Date </b></td>
       <td class="x125" x:str><b> Time </b></td>
       <td class="x125" x:str><b> Detector Id </b></td>
       <td class="x125" x:str><b> Volume </b></td>
      </tr>
      <rw:foreach id="RGUSERNAME" src="G_USERNAME1">
       <tr>
        <td class="x134" x:str style='mso-width-source:userset;mso-width-alt:2377;width:49pt'><rw:field id="FCALDATE" src="CAL_DATE" > &Field </rw:field></td>
        <td class="x125" x:str><rw:field id="FCALTIME" src="CAL_TIME" > &Field </rw:field></td>
        <td class="x125" x:num><rw:field id="FDETID" src="det_id" > &Field </rw:field></td>
        <td class="x125" x:num><rw:field id="FVAL" src="VAL" nullValue="&nbsp;"> &Field </rw:field></td>
       </tr>
      </rw:foreach>
</table>

</body>
</html>

</rw:report> 

