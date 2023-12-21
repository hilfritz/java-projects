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
<report name="rdseu7.2_rddet_zcha" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="RDSEU7.2_RDDET_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SDATE" datatype="date" precision="10"
     initialValue="22/10/2005" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_SITE_ID" datatype="number" precision="10"
     initialValue="9403" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT DISTINCT DET_ID, 
trunc(date_time) AS dt,
decode(to_char(DATE_TIME, 'HH24mi'), '0000', '2400', to_char(DATE_TIME, 'HH24mi')) AS time, 
VOL
FROM ROAD_SAFETY_DATA_DETECTOR
ORDER BY DET_ID,dt,time

]]>
      </select>
      <displayInfo x="0.69800" y="0.32300" width="0.73950" height="0.21875"/>
      <group name="G_1">
        <displayInfo x="0.30493" y="1.03125" width="1.61926" height="0.60156"
        />
        <dataItem name="DET_ID" oracleDatatype="number" columnOrder="14"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Det Id">
          <dataDescriptor expression="DET_ID" descriptiveExpression="DET_ID"
           order="1" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="SumVOLPerDET_ID" source="VOL" function="sum" width="22"
         precision="5" reset="G_1" compute="report" defaultWidth="120000"
         defaultHeight="10000" columnFlags="8" defaultLabel="Sumvolperdet Id">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_VOL">
        <displayInfo x="0.42712" y="1.94800" width="1.46667" height="1.11426"
        />
        <dataItem name="time" datatype="vchar2" columnOrder="16" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Time">
          <dataDescriptor
           expression="decode ( to_char ( DATE_TIME , &apos;HH24mi&apos; ) , &apos;0000&apos; , &apos;2400&apos; , to_char ( DATE_TIME , &apos;HH24mi&apos; ) )"
           descriptiveExpression="TIME" order="3" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="dt" datatype="date" oracleDatatype="date"
         columnOrder="15" width="9" defaultWidth="100000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Dt">
          <dataDescriptor expression="trunc ( date_time )"
           descriptiveExpression="DT" order="2" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VOL" oracleDatatype="number" columnOrder="13"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Vol">
          <dataDescriptor expression="VOL" descriptiveExpression="VOL"
           order="4" oracleDatatype="number" width="22" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT 
c.loc_desc  from
GIS_GLIDE_SITE B, GIS_INTERSECTION C 
where ((b.site_id = :p_site_id) and (b.node_id =c.node_id))]]>
      </select>
      <displayInfo x="3.28125" y="0.34375" width="0.76038" height="0.23962"/>
      <group name="G_loc_desc1">
        <displayInfo x="3.19165" y="1.05225" width="1.17126" height="0.43066"
        />
        <dataItem name="loc_desc1" datatype="vchar2" columnOrder="18"
         width="254" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Loc Desc1">
          <dataDescriptor expression="c.loc_desc"
           descriptiveExpression="LOC_DESC" order="1" width="254"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <summary name="SumVOLPerReport" source="VOL" function="sum" width="22"
     precision="5" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Sumvolperreport">
      <displayInfo x="0.61462" y="3.47913" width="1.16663" height="0.19995"/>
    </summary>
    <formula name="CF_DATE" source="cf_dateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="3.38538" y="1.94788" width="0.87500" height="0.25000"/>
    </formula>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  SP_RD_SFTY_RD_DET(:p_site_id,:p_sdate);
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
    <function name="g_loc_desc1groupfilter">
      <textSource>
      <![CDATA[function G_loc_desc1GroupFilter return boolean is
begin
  
  return (TRUE);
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
<meta name=Generator content="Microsoft Excel 9">
<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author>Sush</o:Author>
  <o:LastAuthor>Sush</o:LastAuthor>
  <o:Created>2005-12-19T02:23:19Z</o:Created>
  <o:LastSaved>2005-12-22T06:42:19Z</o:LastSaved>
  <o:Company>-</o:Company>
  <o:Version>10.4219</o:Version>
 </o:DocumentProperties>
 <o:OfficeDocumentSettings>
  <o:DownloadComponents/>
  <o:LocationOfComponents HRef="file:///C:\Documents%20and%20Settings\sush\Desktop\MS%20Office%20Back%20Up\"/>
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
	border-top:1.0pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:1.0pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl26
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:1.0pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl27
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:1.0pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl28
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:1.0pt solid windowtext;}
.xl29
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl30
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl31
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl32
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;}
.xl33
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:1.0pt solid windowtext;
	border-left:1.0pt solid windowtext;}
.xl34
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid black;
	border-bottom:1.0pt solid windowtext;
	border-left:none;}
.xl35
	{mso-style-parent:style0;
	font-size:16.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;}
.xl36
	{mso-style-parent:style0;
	font-size:16.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;}

.xl37
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl38
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;}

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
       <x:ActiveRow>23</x:ActiveRow>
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

<table x:str border=0 cellpadding=0 cellspacing=0 width=856 style='border-collapse:
 collapse;table-layout:fixed;width:642pt'>
 <col width=64 style='width:48pt'>
 <col width=123 style='mso-width-source:userset;mso-width-alt:4498;width:92pt'>
 <col width=100 style='mso-width-source:userset;mso-width-alt:3657;width:75pt'>
 <col width=121 style='mso-width-source:userset;mso-width-alt:4425;width:91pt'>
 <col width=64 span=7 style='width:48pt'>
 <tr height=32 style='mso-height-source:userset;height:24.0pt'>
  <td height=32 width=64 style='height:24.0pt;width:48pt'></td>
  <td colspan=4 class=xl36 width=408 style='width:306pt'>Road Detector
  Information</td>
  <td class=xl35 width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=11 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>Junction ID</td>
  <td><rw:field id="p_site_id" src="p_site_id"> &Field </rw:field></td>
  <td class=xl24>Junction Name</td>
   <rw:foreach id="foreach2" src="g_loc_desc1">
  <td colspan=7><rw:field id="loc_desc1" src="loc_desc1"> &Field </rw:field></td>
  </rw:foreach>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 style='height:12.75pt'></td>
  <td class=xl24>From:</td>
  <td><rw:field id="from" src="cf_date"> &Field </rw:field>&nbsp;00:00</td>
  <td class=xl24>To:</td>
  <td colspan=7 style='mso-ignore:colspan'><rw:field id="to" src="cf_date" />&nbsp;23:59
</td>

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 style='height:12.75pt'></td>
  <td class=xl24>*Note: Data source is GLIDE</td>
</td>

<rw:foreach id="foreach1" src="g_1">

 </tr>
 <tr height=18 style='height:13.5pt'>
  <td height=18 colspan=11 style='height:13.5pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=35 style='height:26.25pt'>
  <td height=35 style='height:26.25pt'></td>
  <td class=xl25>Detector ID</td>
  <td class=xl26 width=100 style='width:75pt'>Survey Date (DD/MM/YY)</td>
  <td class=xl26 width=121 style='width:91pt'>Time of Day (Hour Ending)</td>
  <td class=xl27 width=64 style='width:48pt'>Volume</td>
  <td colspan=6 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="foreach" src="g_vol">

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl28><rw:field id="field1" src="det_id"> &Field </rw:field>&nbsp;</td>
  <td class=xl29><rw:field id="field2" src="dt"> &Field </rw:field>&nbsp;</td>
  <td class=xl29><rw:field id="field3" src="time"> &Field </rw:field>&nbsp;</td>
  <td class=xl30 x:num><rw:field id="field4" src="vol"> &Field </rw:field></td>
  <td colspan=6 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=35 style='height:26.25pt'>
  <td height=35 style='height:26.25pt'></td>
  <td colspan=2 class=xl33 style='border-right:.5pt solid black'>&nbsp;</td>
  <td class=xl31 width=121 style='width:91pt'>Total Daily Volume</td>
  <td class=xl32 x:num><rw:field id="field5" src="sumvolperdet_id"> &Field </rw:field></td>
  <td colspan=6 style='mso-ignore:colspan'></td>
 </tr>

</rw:foreach>

 <tr height=35 style='height:26.25pt'>
  <td height=35 style='height:26.25pt'></td>
 </tr>

<tr height=35 style='height:26.25pt'>
  <td height=35 style='height:26.25pt'></td>
  <td colspan=2 class=xl25>Detector ID</td>
  <td colspan=2 class=xl27>Daily Volume</td>
  <td colspan=6 style='mso-ignore:colspan'></td>
</tr>

<rw:foreach id="foreach3" src="g_1">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl28><rw:field id="field11" src="det_id"> &Field </rw:field>&nbsp;</td>
  <td colspan=2 class=xl30 x:num><rw:field id="field13" src="sumvolperdet_id"> &Field </rw:field></td>
  <td colspan=6 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>
 
<tr height=35 style='height:26.25pt'>
  <td height=35 style='height:26.25pt'></td>
  <td colspan=2 class=xl28>Total Volume for all Detectors</td>
  <td colspan=2 class=xl30 x:num><rw:field id="sumfield" src="sumvolperreport"> &Field </rw:field></td>
  <td colspan=6 style='mso-ignore:colspan'></td>
</tr>

 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=64 style='width:48pt'></td>
  <td width=123 style='width:92pt'></td>
  <td width=100 style='width:75pt'></td>
  <td width=121 style='width:91pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                