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
<report name="EA_LTM_PFM" DTDVersion="9.0.2.0.10">
  <xmlSettings xmlTag="EA_LTM_PFM" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="CorridorName" datatype="character" width="250"
     initialValue="AYE" validationTrigger="corridornamevalidtrigger"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ENDDATE" datatype="date" width="40"
     initialValue="30/12/2009" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="STARTDATE" datatype="date" width="40"
     initialValue="01/12/2009" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT 

ROAD_NAME,  
IR_ID,
DECODE(CALLED,NULL,'-',TO_CHAR(CALLED,'DD/MM/YYYY HH24:MI'))  CALLED,
DECODE(ARRIVED,NULL,'-',TO_CHAR(ARRIVED,'DD/MM/YYYY HH24:MI'))  ARRIVED,
DECODE(CLEARED,NULL,'-',TO_CHAR(CLEARED,'DD/MM/YYYY HH24:MI'))  CLEARED,
DIRECTION DIR,
KM,
IR_TYPE_DESC NATURE,
LTM_ID,
REMARKS, 
PARTNER_TYPE, 
VEH_NUM    

FROM  EA_LTM_RESP             
 WHERE  
 (UPPER(CORRIDOR) = UPPER(:CorridorName)  OR UPPER(:CorridorName) = 'ALL')  AND      
DATE_TIME >= :STARTDATE AND DATE_TIME < :ENDDATE + 1   
 order by ir_id  
]]>
      </select>
      <displayInfo x="0.65637" y="0.07288" width="0.69995" height="0.19995"/>
      <group name="G_DATE_TIME">
        <displayInfo x="0.33215" y="0.58533" width="1.34839" height="2.65234"
        />
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="14"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Ir Id">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="2" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CALLED" datatype="vchar2" columnOrder="15" width="16"
         defaultWidth="90000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Called">
          <dataDescriptor
           expression="DECODE ( CALLED , NULL , &apos;-&apos; , TO_CHAR ( CALLED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="CALLED" order="3" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ARRIVED" datatype="vchar2" columnOrder="16" width="16"
         defaultWidth="90000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Arrived">
          <dataDescriptor
           expression="DECODE ( ARRIVED , NULL , &apos;-&apos; , TO_CHAR ( ARRIVED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="ARRIVED" order="4" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEARED" datatype="vchar2" columnOrder="17" width="16"
         defaultWidth="90000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Cleared">
          <dataDescriptor
           expression="DECODE ( CLEARED , NULL , &apos;-&apos; , TO_CHAR ( CLEARED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="CLEARED" order="5" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="KM" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="60000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Km">
          <dataDescriptor expression="KM" descriptiveExpression="KM" order="7"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LTM_ID" datatype="vchar2" columnOrder="19" width="50"
         defaultWidth="100000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Ltm Id">
          <dataDescriptor expression="LTM_ID" descriptiveExpression="LTM_ID"
           order="9" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="REMARKS" datatype="vchar2" columnOrder="20"
         width="2000" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Remarks">
          <dataDescriptor expression="REMARKS" descriptiveExpression="REMARKS"
           order="10" width="2000"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR" datatype="vchar2" columnOrder="21" width="250"
         defaultWidth="100000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Dir">
          <dataDescriptor expression="DIRECTION" descriptiveExpression="DIR"
           order="6" width="250"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NATURE" datatype="vchar2" columnOrder="22" width="50"
         defaultWidth="40000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Ir Type">
          <xmlSettings xmlTag="IR_TYPE"/>
          <dataDescriptor expression="IR_TYPE_DESC"
           descriptiveExpression="NATURE" order="8" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="PARTNER_TYPE" datatype="vchar2" columnOrder="23"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Partner Type">
          <dataDescriptor expression="PARTNER_TYPE"
           descriptiveExpression="PARTNER_TYPE" order="11" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VEH_NUM" datatype="vchar2" columnOrder="24" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Veh Num">
          <dataDescriptor expression="VEH_NUM" descriptiveExpression="VEH_NUM"
           order="12" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ROAD_NAME" datatype="vchar2" columnOrder="25"
         width="250" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Road Name">
          <dataDescriptor expression="ROAD_NAME"
           descriptiveExpression="ROAD_NAME" order="1" width="250"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
  </data>
  <programUnits>
    <function name="corridornamevalidtrigger">
      <textSource>
      <![CDATA[function CorridorNameValidTrigger return boolean is
begin
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate defaultReportType="tabular" versionFlags2="0"
   minFontPoints="0" templateName=""/>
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
<meta name=Generator content="Microsoft Excel 9">
<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author></o:Author>
  <o:LastAuthor></o:LastAuthor>
  <o:Created></o:Created>
  <o:LastSaved></o:LastSaved>
  <o:Company></o:Company>
  <o:Version></o:Version>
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
.xl23
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
}
.xl24
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
}
.xl25
	{mso-style-parent:style0;
	text-align:center;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
        vertical-align:middle;
        white-space:normal;
        mso-pattern:auto none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	}
.xl26
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl27
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl28
	{mso-style-parent:style0;
	mso-number-format:"h\:mm\:ss";
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl29
	{mso-style-parent:style0;
	text-align:left;
        vertical-align:middle;
        white-space:normal;
        mso-pattern:auto none;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	}
.xl30
	{mso-style-parent:style0;
	color:red;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl31
	{mso-style-parent:style0;
	color:red;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl32
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
        text-align:center;
        vertical-align:middle;
	font-family:Arial, sans-serif;
	mso-font-charset:0;}
.xl33
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:"d\\-mmm\\-yyyy";
	text-align:left;}
.xl34
	{mso-style-parent:style0;
	mso-number-format:"d\\-mmm\\-yyyy";
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}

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
      <x:PaperSizeIndex>9</x:PaperSizeIndex>
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>11</x:ActiveRow>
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
  <x:WindowHeight>8580</x:WindowHeight>
  <x:WindowWidth>15180</x:WindowWidth>
  <x:WindowTopX>-15</x:WindowTopX>
  <x:WindowTopY>-30</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>
 
<table x:str border=0 cellpadding=0 cellspacing=0  style='border-collapse:
 collapse;table-layout:fixed;'>
 <col width=120 style='mso-width-alt:4387;width:90pt;mso-width-source:userset;'>
 <col width=150 style='mso-width-source:userset;mso-width-alt:5484;width:112pt;'>
 <col width=150 style='mso-width-source:userset;mso-width-alt:5484;width:112pt;'>
 <col width=150 style='mso-width-source:userset;mso-width-alt:5484;width:112pt;'>
 <col width=150 style='mso-width-source:userset;mso-width-alt:5484;width:112pt;'>
 <col width=120 style='mso-width-alt:4387;width:90pt;mso-width-source:userset;'>
 <col width=75 style='mso-width-source:userset;mso-width-alt:2742;
width:56pt'>
 <col width=150 style='mso-width-source:userset;mso-width-alt:5484;width:112pt;'>
 <col width=120 style='mso-width-alt:4387;width:90pt;mso-width-source:userset;'>
 <col width=120 style='mso-width-alt:4387;width:90pt;mso-width-source:userset;'>
 <col width=120 style='mso-width-alt:4387;width:90pt;mso-width-source:userset;'>
 <col width=300 style='mso-width-source:userset;mso-width-alt:10968;width:224pt;'>

<!--
 <col width=75 span=7 style='mso-width-source:userset;mso-width-alt:2742;
width:56pt'>
 <col width=95 style='mso-width-alt:3473;'>
 <col width=65 style='mso-width-source:userset;mso-width-alt:2377;width:49pt'>
 -->
 <tr height=21 style='height:15.75pt'>
  <td colspan=12 class=xl32 width=120 style='height:15.75pt;mso-width-alt:4387;width:90pt;'>LTM Overall EMAS Arterial Performance Report</td>
  <td height=21 width=150 style='height:15.75pt;width:112pt'></td>
  <td width=150 style='width:112pt'></td>
  <td width=150 style='width:112pt'></td>
  <td width=150 style='width:112pt'></td>
  <td width=120 style='width:90pt'></td>
  <td width=75 style='width:56pt'></td>
  <td width=150 style='width:112pt'></td>
  <td width=120 style='width:90pt'></td>
  <td width=120 style='width:90pt'></td>
  <td width=120 style='width:90pt'></td>
  <td width=300 style='width:224pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=12 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 
 <tr height=17 style='height:12.75pt'>
  <td class=xl23 width=120 style='mso-width-alt:4387;width:90pt;' x:str>Road Name: </td>
  <td class=xl23 width=150 style='width:112pt'><rw:field id="CorridorName" src="CorridorName"> &Field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
  <td class=xl23 width=120 style='mso-width-alt:4387;width:90pt;' x:str>Start Date: </td>
  <td class=xl23 width=150 style='width:112pt'><rw:field id="Startdate" src="STARTDATE"> &Field </rw:field></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=7 style='mso-ignore:colspan'></td>
  <td class=xl23 width=120 style='mso-width-alt:4387;width:90pt;' x:str>End Date: </td>
  <td class=xl23 width=150 style='width:112pt'><rw:field id="Enddate" src="ENDDATE"> &Field </rw:field></td>
 </tr>
 
 
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=12 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
  <tr>
   <td class=xl24 width=120 style='mso-width-alt:4387;width:90pt;' x:str > IR </td>
   <td class=xl24 width=150 style='width:112pt' x:str> Notification Date/Time </td>
   <td class=xl24 width=150 style='width:112pt' x:str> Arrival Date/Time </td>
   <td class=xl24 width=150 style='width:112pt' x:str> Depart Date/Time </td>
   <td class=xl24 width=150 style='width:112pt' x:str> Road Name </td>
   <td class=xl24 width=120 style='width:90pt' x:str> Direction </td>
   <td class=xl24 width=75 style='width:56pt' x:str> KM Mark</td>
   <td class=xl24 width=150 style='width:112pt' x:str> Officer Name </td>
   <td class=xl24 width=120 style='width:90pt' x:str> Vehicle Number </td>
   <td class=xl24 width=120 style='width:90pt' x:str> Partner Type </td>
   <td class=xl24 width=120 style='width:90pt' x:str> Nature </td>
   <td class=xl24 width=300 style='width:224pt' x:str> Comments </td>
   
  </tr>
  <rw:foreach id="RGDATETIME2081" src="G_DATE_TIME">
   <tr>
    <td class=xl25 width=120 style='mso-width-alt:4387;width:90pt;' x:num><rw:field id="FIRID208" src="IR_ID" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=xl25 width=150 style='width:112pt'><rw:field id="FCALLED208" src="CALLED" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=xl25 width=150 style='width:112pt'><rw:field id="FARRIVED208" src="ARRIVED" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=xl25 width=150 style='width:112pt'><rw:field id="FCLEARED208" src="CLEARED" nullValue="&nbsp;"> &Field </rw:field></td>
	<td class=xl25 width=150 style='width:112pt'><rw:field id="FROADNAME208" src="ROAD_NAME" nullValue="&nbsp;"> &Field </rw:field></td>
	<td class=xl25 width=120 style='width:90pt'><rw:field id="FDIR208" src="DIR" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=xl25 width=75 style='width:56pt' x:num><rw:field id="FKM208" src="KM" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=xl25 width=150 style='width:112pt'><rw:field id="FLTMID208" src="LTM_ID" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=xl25 width=120 style='width:90pt'><rw:field id="FVEHNUM208" src="VEH_NUM" nullValue="&nbsp;"> &Field </rw:field></td>
   <td class=xl25 width=120 style='width:90pt'><rw:field id="FPARTNERTYPE208" src="PARTNER_TYPE" nullValue="&nbsp;"> &Field </rw:field></td>
     <td class=xl25 width=120 style='width:90pt'><rw:field id="FNATURE208" src="NATURE" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=xl29 width=300 style='width:224pt;' x:str><rw:field id="FREMARKS208" src="REMARKS" nullValue="&nbsp;"> &Field </rw:field></td>
   </tr>
  </rw:foreach>

</table>

</body>
</html>

</rw:report> 

                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          