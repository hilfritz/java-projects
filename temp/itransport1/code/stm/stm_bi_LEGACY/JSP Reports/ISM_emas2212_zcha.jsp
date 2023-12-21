<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="emas2212_zcha" DTDVersion="9.0.2.0.0">
  <xmlSettings xmlTag="EMAS2212_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SELECTEDDATE" datatype="date" width="40"
     inputMask="dd/mm/yyyy" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[/*
SELECT SUBSTR(b.message,1,INSTR(b.message,'Down')-1) nodename, b.event_time DOWN_TIME,
MIN(a.event_time) UP_TIME, 
LPAD(TRUNC(min(a.event_timestamp - b.event_timestamp)/3600),2,0)||':'||LPAD(MOD(TRUNC(min(a.event_timestamp - b.event_timestamp)/60),60),2,0)||':'||LPAD(MOD(min(a.event_timestamp - b.event_timestamp),60),2,0) DURATION
FROM NNM_EVENT_DETAIL a, NNM_EVENT_DETAIL b
WHERE SUBSTR(a.message,1,INSTR(a.message,'Up')-1) = SUBSTR(b.message,1,INSTR(b.message,'Down')-1) 
AND a.trap_name LIKE 'OV%Up'
AND b.trap_name LIKE 'OV%Down'
AND a.event_time>b.event_time
AND TRUNC(TO_DATE(b.event_time,'RRRR-MM-DD HH24:MI:SS'))=:p_selecteddate
--AND b.event_uuid='01027d05-6b46-71d8-171c-ac1001010000'
GROUP BY b.event_uuid,SUBSTR(b.message,1,INSTR(b.message,'Down')-1), b.event_time
ORDER BY b.event_time

SELECT SUBSTR(b.message,instr(b.message,to_char(to_date(b.event_time,'RRRR-MM-DD HH24:MI:SS'),
'Mon DD HH24:MI:SS RRRR'))+22,INSTR(b.message,'Down')-
instr(b.message,to_char(to_date(b.event_time,'RRRR-MM-DD HH24:MI:SS'),'Mon DD HH24:MI:SS RRRR'))-23) nodename, b.event_time DOWN_TIME,
MIN(a.event_time) UP_TIME, 
LPAD(TRUNC(min(a.event_timestamp - b.event_timestamp)/3600),2,0)||':'||LPAD(MOD(TRUNC(min(a.event_timestamp - b.event_timestamp)/60),60),2,0)||':'||LPAD(MOD(min(a.event_timestamp - b.event_timestamp),60),2,0) DURATION
FROM NNM_EVENT_DETAIL a, NNM_EVENT_DETAIL b
WHERE SUBSTR(a.message,instr(a.message,to_char(to_date(a.event_time,'RRRR-MM-DD HH24:MI:SS'),'Mon DD HH24:MI:SS RRRR'))+22,INSTR(a.message,'Up')-instr(a.message,to_char(to_date(a.event_time,'RRRR-MM-DD HH24:MI:SS'),'Mon DD HH24:MI:SS RRRR'))-23) = SUBSTR(b.message,instr(b.message,to_char(to_date(b.event_time,'RRRR-MM-DD HH24:MI:SS'),'Mon DD HH24:MI:SS RRRR'))+22,INSTR(b.message,'Down')-instr(b.message,to_char(to_date(b.event_time,'RRRR-MM-DD HH24:MI:SS'),'Mon DD HH24:MI:SS RRRR'))-23) 
AND a.event_time>b.event_time
AND TRUNC(TO_DATE(b.event_time,'RRRR-MM-DD HH24:MI:SS'))=:p_selecteddate
GROUP BY SUBSTR(b.message,instr(b.message,to_char(to_date(b.event_time,'RRRR-MM-DD HH24:MI:SS'),
'Mon DD HH24:MI:SS RRRR'))+22,INSTR(b.message,'Down')-
instr(b.message,to_char(to_date(b.event_time,'RRRR-MM-DD HH24:MI:SS'),'Mon DD HH24:MI:SS RRRR'))-23), b.event_time
ORDER BY b.event_time
*/
SELECT nodename, down_time, up_time, duration
from (select a.nodename, b.event_time DOWN_TIME,
MIN(a.event_time) UP_TIME, 
LPAD(TRUNC(min(a.event_timestamp - b.event_timestamp)/3600),2,0)||':'||LPAD(MOD(TRUNC(min(a.event_timestamp - b.event_timestamp)/60),60),2,0)||':'||LPAD(MOD(min(a.event_timestamp - b.event_timestamp),60),2,0) DURATION
FROM NNM_EVENT_DETAIL a, NNM_EVENT_DETAIL b
WHERE a.nodename=b.nodename
AND a.event_time>b.event_time
AND TRUNC(TO_DATE(b.event_time,'RRRR-MM-DD HH24:MI:SS'))=:p_selecteddate
and a.trap_name like 'OV%Up'
and b.trap_name like 'OV%Down'
GROUP BY a.nodename, b.event_time)
where duration>='00:01:00'
ORDER BY down_time
]]>
      </select>
      <displayInfo x="1.45837" y="1.43750" width="0.69995" height="0.19995"/>
      <group name="G_1">
        <displayInfo x="0.50403" y="2.13745" width="2.60876" height="0.94336"
        />
        <dataItem name="DOWN_TIME" datatype="vchar2" columnOrder="13"
         width="19" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="down_time"
           descriptiveExpression="DOWN_TIME" order="2" width="19"/>
        </dataItem>
        <dataItem name="UP_TIME" datatype="vchar2" columnOrder="14" width="19"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="up_time" descriptiveExpression="UP_TIME"
           order="3" width="19"/>
        </dataItem>
        <dataItem name="NodeName" datatype="vchar2" columnOrder="12"
         width="256" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="SUBSTR_B_MESSAGE_1_INSTR_B_MES"/>
          <dataDescriptor expression="nodename"
           descriptiveExpression="NODENAME" order="1" width="256"/>
        </dataItem>
        <dataItem name="DURATION" datatype="vchar2" columnOrder="15" width="8"
         defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="duration"
           descriptiveExpression="DURATION" order="4" width="8"/>
        </dataItem>
      </group>
    </dataSource>
    <formula name="CF_date" source="cf_dateformula" datatype="character"
     width="20" precision="10" breakOrder="none">
      <displayInfo x="3.35413" y="1.63550" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="cf_dateformula" returnType="character">
      <textSource>
      <![CDATA[function CF_dateFormula return char is
begin
  return(to_char(:p_selecteddate,'dd-Mon-yyyy'));
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate templateName="rwbeige"/>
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
  <o:Author>CET</o:Author>
  <o:LastAuthor>CET</o:LastAuthor>
  <o:Created>2004-02-05T02:05:28Z</o:Created>
  <o:LastSaved>2004-03-19T02:58:36Z</o:LastSaved>
  <o:Company>CET Technologies</o:Company>
  <o:Version>9.2720</o:Version>
 </o:DocumentProperties>
 <o:OfficeDocumentSettings>
  <o:DownloadComponents/>
  <o:LocationOfComponents HRef="file:F:\msowc.cab"/>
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
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl25
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
	white-space:normal;}
.xl26
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border:.5pt solid windowtext;
	white-space:normal;}
.xl27
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;}
.xl28
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;}
.xl29
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:none;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl30
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border-top:none;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl31
	{mso-style-parent:style0;
	font-size:11.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;}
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
       <x:ActiveRow>18</x:ActiveRow>
       <x:ActiveCol>4</x:ActiveCol>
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
  <x:WindowHeight>9345</x:WindowHeight>
  <x:WindowWidth>15180</x:WindowWidth>
  <x:WindowTopX>120</x:WindowTopX>
  <x:WindowTopY>60</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=900 style='border-collapse:
 collapse;table-layout:fixed;width:900pt'>
 <col width=300 style='mso-width-source:userset;mso-width-alt:10700;width:240pt'>
 <col width=150 style='mso-width-source:userset;mso-width-alt:5350;width:120pt'>
 <col width=150 style='mso-width-source:userset;mso-width-alt:5350;width:120pt'>
 <col width=150 style='mso-width-source:userset;mso-width-alt:5350;width:120pt'>
 <col width=150 style='mso-width-source:userset;mso-width-alt:5350;width:120pt'>
 
<tr height=17 style='height:12.75pt'>
  <td height=17 width=102 style='height:12.75pt;width:77pt'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td colspan=6 height=20 class=xl31 style='height:15.0pt'
  x:str="Maintenance Report For the Equipments of I-Transport ">Maintenance
  Report For the Equipment and Connection of I-Transport </td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=6 height=17 class=xl28 style='height:12.75pt'>(Date: <rw:field id="cf_date" src="cf_date"> &Field </rw:field> )</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=2 height=17 class=xl27 style='height:12.75pt'></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl28 style='height:12.75pt'></td>
  <td class=xl27></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=34 style='height:25.5pt'>
  <td height=34 class=xl24 width=300 x:str="Equipment ID ">Equipment </td>
  <td class=xl24 width=150 style='border-left:none'>Fault Type</td>
  <td class=xl24 width=150 style='border-left:none'>Time Fault
  Registered</td>
  <td class=xl24 width=150 style='border-left:none'>Time Fault
  Rectified</td>
  <td class=xl24 width=150 style='border-left:none'>Downtime (hr:min:ss)</td>
 
 </tr>

<rw:foreach id="g_1" src="g_1">

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl25 width=300 style='height:12.75pt;border-top:none'><rw:field id="nodename" src="nodename"> &Field </rw:field></td>
  <td class=xl26 width=150 style='border-top:none;border-left:none'>Down</td>
  <td class=xl25 width=150 style='border-top:none;border-left:none'><rw:field id="Down_time" src="down_time"> &Field </rw:field></td>
  <td class=xl25 width=150 style='border-top:none;border-left:none'><rw:field id="up_time" src="up_time"> &Field </rw:field></td>
  <td class=xl25 width=150 style='border-top:none;border-left:none'><rw:field id="duration" src="duration"> &Field </rw:field></td>
 </tr>
</rw:foreach>

</table>

</body>

</html>

</rw:report>
