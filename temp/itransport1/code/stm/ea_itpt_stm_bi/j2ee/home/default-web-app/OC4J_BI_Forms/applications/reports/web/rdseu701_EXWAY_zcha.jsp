<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="rdseu7.1.1_Exway_zcha" DTDVersion="9.0.2.0.0"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="RDSEU7.1.1_EXWAY_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SDATE" datatype="date" precision="10"
     inputMask="DD/MM/RRRR" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_DET_ID" datatype="character" width="40"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_SROAD_ID" datatype="number" width="40"
     initialValue="52" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_EDATE" datatype="date" precision="10"
     inputMask="DD/MM/RRRR" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[/*
SELECT ALL CAMERA_ID, 
to_char(DATE_TIME, 'DD/MM/YY') as dt,
to_char(DATE_TIME, 'HH24mi') as time, FLOW1 mc, FLOW2 light, FLOW3 heavy, (flow1+flow2+flow3) total
FROM RDSEU701_EXWAY order by camera_id
*/

SELECT A.EQUIP_ID CAMERA_ID, to_char(trunc(C.date_time),'DD/MM/RR') dt, 
to_char(trunc(C.DATE_TIME,'hh24'),'HH24MI') time, 
trunc(SUM(C.FLOW1)/12) mc, 
trunc(SUM(C.FLOW2+C.FLOW3)/12) light, 
trunc(SUM(C.FLOW4+C.FLOW5)/12) heavy, 
trunc(SUM(C.FLOW1+C.FLOW2+C.FLOW3+C.FLOW4+C.FLOW5)/12) total
	FROM EMAS_EQUIP_MAPPING A, HIST_EMAS_TRAFFIC_MEASURE C
	WHERE C.DATE_TIME >= :p_sdate
	AND C.DATE_TIME <  :p_edate+1
	AND C.LINK_ID = A.LINK_ID
	AND A.EQUIP_ID =:p_det_id
	GROUP BY a.EQUIP_ID,
                to_char(trunc(C.date_time),'DD/MM/RR'),
                to_char(trunc(C.DATE_TIME,'hh24'),'HH24MI')]]>
      </select>
      <displayInfo x="0.72925" y="0.00000" width="1.36462" height="0.27087"/>
      <group name="G_Avg">
        <displayInfo x="0.29480" y="0.41663" width="2.17578" height="1.62695"
        />
        <dataItem name="CAMERA_ID" datatype="vchar2" columnOrder="15"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="EQUIP_ID"/>
          <dataDescriptor expression="A.EQUIP_ID"
           descriptiveExpression="CAMERA_ID" order="1" width="20"/>
        </dataItem>
        <summary name="avg_mc" source="SummcPerCAMERA_ID" function="average"
         width="20" precision="10" reset="G_Avg" compute="report">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="avg_light" source="SumlightPerCAMERA_ID"
         function="average" width="20" precision="10" reset="G_Avg"
         compute="report">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="avg_heavy" source="SumheavyPerCAMERA_ID"
         function="average" width="20" precision="10" reset="G_Avg"
         compute="report">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="avg_total" source="SumtotalPerCAMERA_ID"
         function="average" width="20" precision="10" reset="G_Avg"
         compute="report">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <formula name="CF_mc" source="cf_mcformula" datatype="number"
         width="20" precision="10" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_light" source="cf_lightformula" datatype="number"
         width="20" precision="10" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_heavy" source="cf_heavyformula" datatype="number"
         width="20" precision="10" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_total" source="cf_totalformula" datatype="number"
         width="20" precision="10" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
      <group name="G_1">
        <displayInfo x="0.29468" y="2.21875" width="2.14282" height="1.28516"
        />
        <dataItem name="dt" datatype="vchar2" columnOrder="19" width="8"
         defaultWidth="80000" defaultHeight="10000">
          <dataDescriptor
           expression="to_char ( trunc ( C.date_time ) , &apos;DD/MM/RR&apos; )"
           descriptiveExpression="DT" order="2" width="8"/>
        </dataItem>
        <summary name="SumtotalPerCAMERA_ID" source="total" function="sum"
         width="22" precision="38" reset="G_1" compute="report">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SummcPerCAMERA_ID" source="mc" function="sum"
         width="22" precision="5" reset="G_1" compute="report">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumlightPerCAMERA_ID" source="light" function="sum"
         width="22" precision="5" reset="G_1" compute="report">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumheavyPerCAMERA_ID" source="heavy" function="sum"
         width="22" precision="5" reset="G_1" compute="report">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_CAMERA_ID">
        <displayInfo x="0.85718" y="3.76038" width="1.22339" height="1.62695"
        />
        <dataItem name="time" datatype="vchar2" columnOrder="20" width="4"
         defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor
           expression="to_char ( trunc ( C.DATE_TIME , &apos;hh24&apos; ) , &apos;HH24MI&apos; )"
           descriptiveExpression="TIME" order="3" width="4"/>
        </dataItem>
        <dataItem name="total" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor
           expression="trunc ( SUM ( C.FLOW1 + C.FLOW2 + C.FLOW3 + C.FLOW4 + C.FLOW5 ) / 12 )"
           descriptiveExpression="TOTAL" order="7" oracleDatatype="number"
           width="22" precision="38"/>
        </dataItem>
        <dataItem name="mc" oracleDatatype="number" columnOrder="16"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <xmlSettings xmlTag="SUM_C_FLOW1_12"/>
          <dataDescriptor expression="trunc ( SUM ( C.FLOW1 ) / 12 )"
           descriptiveExpression="MC" order="4" oracleDatatype="number"
           width="22" precision="38"/>
        </dataItem>
        <dataItem name="light" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <xmlSettings xmlTag="SUM_C_FLOW2_C_FLOW3_12"/>
          <dataDescriptor
           expression="trunc ( SUM ( C.FLOW2 + C.FLOW3 ) / 12 )"
           descriptiveExpression="LIGHT" order="5" oracleDatatype="number"
           width="22" precision="38"/>
        </dataItem>
        <dataItem name="heavy" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <xmlSettings xmlTag="SUM_C_FLOW4_C_FLOW5_12"/>
          <dataDescriptor
           expression="trunc ( SUM ( C.FLOW4 + C.FLOW5 ) / 12 )"
           descriptiveExpression="HEAVY" order="6" oracleDatatype="number"
           width="22" precision="38"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT EWAY_NAME, DIR_DESC FROM
IR_DIR 
WHERE EWAY_CODE || DIR_ID = :p_sroad_id]]>
      </select>
      <displayInfo x="2.89587" y="0.76038" width="0.98950" height="0.23962"/>
      <group name="G_EWAY_NAME">
        <displayInfo x="2.73730" y="1.37512" width="1.34839" height="0.60156"
        />
        <dataItem name="EWAY_NAME" datatype="vchar2" columnOrder="34"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="1" width="20"/>
        </dataItem>
        <dataItem name="DIR_DESC" datatype="vchar2" columnOrder="35"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="DIR_DESC"
           descriptiveExpression="DIR_DESC" order="2" width="20"/>
        </dataItem>
      </group>
    </dataSource>
    <summary name="SumtotalPerReport" source="total" function="sum" width="22"
     precision="38" reset="report" compute="report">
      <displayInfo x="2.74353" y="2.18750" width="1.21484" height="0.19995"/>
    </summary>
    <summary name="SummcPerReport" source="mc" function="sum" width="22"
     precision="5" reset="report" compute="report">
      <displayInfo x="2.76221" y="2.49988" width="1.19617" height="0.19995"/>
    </summary>
    <summary name="SumheavyPerReport" source="heavy" function="sum" width="22"
     precision="5" reset="report" compute="report">
      <displayInfo x="2.78906" y="3.17700" width="1.15881" height="0.19995"/>
    </summary>
    <summary name="SumlightPerReport" source="light" function="sum" width="22"
     precision="5" reset="report" compute="report">
      <displayInfo x="2.79138" y="2.83350" width="1.15649" height="0.19995"/>
    </summary>
    <summary name="AvgtotalPerReport" source="SumtotalPerCAMERA_ID"
     function="average" width="20" precision="10" reset="report"
     compute="report">
      <displayInfo x="4.69800" y="2.18750" width="1.16663" height="0.19995"/>
    </summary>
    <summary name="AvgmcPerReport" source="SummcPerCAMERA_ID"
     function="average" width="20" precision="10" reset="report"
     compute="report">
      <displayInfo x="4.70837" y="2.50000" width="1.17700" height="0.19995"/>
    </summary>
    <summary name="AvglightPerReport" source="SumlightPerCAMERA_ID"
     function="average" width="20" precision="10" reset="report"
     compute="report">
      <displayInfo x="4.70837" y="2.84375" width="1.17700" height="0.19995"/>
    </summary>
    <summary name="AvgheavyPerReport" source="SumheavyPerCAMERA_ID"
     function="average" width="20" precision="10" reset="report"
     compute="report">
      <displayInfo x="4.70837" y="3.17712" width="1.20825" height="0.19995"/>
    </summary>
    <formula name="CF_EDATE" source="cf_edateformula" datatype="character"
     width="20" precision="10" breakOrder="none">
      <displayInfo x="4.71875" y="1.44788" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_SDATE" source="cf_dateformula" datatype="character"
     width="20" precision="10" breakOrder="none">
      <displayInfo x="4.73962" y="0.73962" width="0.79993" height="0.35425"/>
    </formula>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
   --sp_rdseu701_exway(:p_sroad_id,:p_det_id,:p_sdate,:p_edate);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_dateformula" returnType="character">
      <textSource>
      <![CDATA[function CF_DATEFormula return Char is
begin
  return to_char(:p_sdate,'dd/mm/yy');
end;]]>
      </textSource>
    </function>
    <function name="cf_edateformula" returnType="character">
      <textSource>
      <![CDATA[function CF_EDATEFormula return Char is
begin
  return to_char(:p_edate,'dd/mm/yy');
end;]]>
      </textSource>
    </function>
    <function name="cf_totalformula" returnType="number">
      <textSource>
      <![CDATA[function CF_totalFormula return Number is
begin
  return round(:avg_total,1);
end;]]>
      </textSource>
    </function>
    <function name="cf_heavyformula" returnType="number">
      <textSource>
      <![CDATA[function CF_heavyFormula return Number is
begin
    return round(:avg_heavy,1);
end;]]>
      </textSource>
    </function>
    <function name="cf_lightformula" returnType="number">
      <textSource>
      <![CDATA[function CF_lightFormula return Number is
begin
    return round(:avg_light,1);
end;]]>
      </textSource>
    </function>
    <function name="cf_mcformula" returnType="number">
      <textSource>
      <![CDATA[function CF_mcFormula return Number is
begin
    return round(:avg_mc,1);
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
<meta name=Generator content="Microsoft Excel 10">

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

.xl25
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
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;
	mso-protection:unlocked visible;}

.xl26
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl27
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl28
	{mso-style-parent:style0;
	mso-number-format:"0\#\#00";
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl29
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
	white-space:normal;
	mso-protection:unlocked visible;}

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
    mso-number-format:"0\.0_ ";
	mso-protection:unlocked visible;}
.xl31
	{mso-style-parent:style0;
	font-size:14.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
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
	mso-pattern:auto;
	white-space:normal;
	mso-protection:unlocked visible;}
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
	white-space:normal;
	mso-protection:unlocked visible;}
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
	white-space:normal;
	mso-protection:unlocked visible;}
.xl35
	{mso-style-parent:style0;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl36
	{mso-style-parent:style0;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid black;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl37
	{mso-style-parent:style0;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl38
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;
	mso-protection:unlocked visible;}
.xl39
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid black;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;
	mso-protection:unlocked visible;}

.x440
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
    mso-number-format:"0\.0 ";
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

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>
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
<rw:foreach id="foreach1" src="g_eway_name">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>Road Name</td>
  <td colspan=2><rw:field id="eway_name" src="eway_name"> &Field </rw:field></td>
  <td></td>
  <td class=xl24>Direction</td>
  <td colspan=2><rw:field id="dir_desc" src="dir_desc"> &Field </rw:field></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>From Date</td>
  <td colspan=2><rw:field id="sdate" src="CF_SDATE"> &Field </rw:field>&nbsp;00:00</td>
  <td></td>
  <td class=xl24>To Date</td>
  <td colspan=2><rw:field id="edate" src="CF_EDATE"> &Field </rw:field>&nbsp;23:59</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>Data Source</td>
  <td><span style='mso-spacerun:yes'> </span>EMAS</td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td rowspan=2 class=xl32 width=130 style='border-bottom:.5pt solid black;
  width:98pt'>Camera ID(EMAS)</td>
  <td rowspan=2 class=xl32 width=100 style='border-bottom:.5pt solid black;
  width:75pt'>Survey Date (DD/MM/YY)</td>
  <td rowspan=2 class=xl32 width=95 style='border-bottom:.5pt solid black;
  width:71pt'>Time of Day (Hour Starting)</td>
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

<rw:foreach id="foreach2" src="g_1">

<rw:foreach id="foreach" src="g_camera_id">

 <tr height=19 style='mso-height-source:userset;height:14.25pt'>
  <td height=19 style='height:14.25pt'></td>
  <td class=xl26><rw:field id="equip_id" src="camera_id"> &Field </rw:field>&nbsp;</td>
  <td class=xl27><rw:field id="dt" src="dt"> &Field </rw:field>&nbsp;</td>
  <td class=xl28><rw:field id="time" src="time"> &Field </rw:field>&nbsp;</td>
  <td class=xl27 x:num><rw:field id="mc" src="mc"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="light" src="light"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="heavy" src="heavy"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="total" src="total"> &Field </rw:field></td>
 </tr>

</rw:foreach>

 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
  <td class=xl29>Daily Total Volume</td>
  <td class=xl27 x:num><rw:field id="summc" src="summcpercamera_id"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="sumlight" src="sumlightpercamera_id"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="sumheavy" src="sumheavypercamera_id"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="sumtotal" src="sumtotalpercamera_id"> &Field </rw:field></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=7 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
 </tr>

</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=7>&nbsp;</td>
 </tr>

<tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl25>Date&nbsp;</td>
  <td class=xl25>Total Volume</td>
  <td class=xl25>M/C&nbsp;</td>
  <td class=xl25>Light&nbsp;</td>
  <td class=xl25>Heavy&nbsp;</td>
  <td class=xl25>All Vehicles&nbsp;</td>
</tr>

<tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30><rw:field id="sdate1" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
  <td class=xl29></td>
  <td class=xl27 x:num><rw:field id="totmc" src="summcperreport"> &Field </rw:field> </td>
  <td class=xl27 x:num><rw:field id="totlight" src="sumlightperreport"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="totheavy" src="sumheavyperreport"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="tottotal" src="sumtotalperreport"> &Field </rw:field></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=7>&nbsp;</td>
 </tr>

<tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl25>Date&nbsp;</td>
  <td class=xl25>Average Daily Volume</td>
  <td class=xl25>M/C&nbsp;</td>
  <td class=xl25>Light&nbsp;</td>
  <td class=xl25>Heavy&nbsp;</td>
  <td class=xl25>All Vehicles&nbsp;</td>
 </tr>

<rw:foreach id="foravg" src="g_avg">

<tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30><rw:field id="sdate2" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate2" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
  <td class=xl30></td>
  <td class=x440 x:num><rw:field id="avgmc" src="cf_mc"> &Field </rw:field> </td>
  <td class=x440 x:num><rw:field id="avglight" src="cf_light"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="avgheavy" src="cf_heavy"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="avgtotal" src="cf_total"> &Field </rw:field></td>
 </tr>
</rw:foreach>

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

</body>

</html>

</rw:report>