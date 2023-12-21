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
<report name="gldie36_q_zcha" DTDVersion="9.0.2.0.0">
  <xmlSettings xmlTag="GLDIE36_Q_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SELECTEDQUARTER" datatype="character" width="7"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[/*
SELECT ALL SITE_INVENTORY.CTRL_BOX_NO, SITE_INVENTORY.TELE_LINE_NO, 
REGION.REGION_NAME, sum(SITE_DETECTOR_CONFIG.DETECTOR_NO) no_of_detector, GIS_INTERSECTION.LOC_DESC, 
SITE_INVENTORY.CTRL_TYPE, SITE_INVENTORY.SITE_ID
FROM REGION, SITE_DETECTOR_CONFIG, GISDBO.GIS_INTERSECTION, GISDBO.GIS_GLIDE_SITE, SITE_INVENTORY
WHERE ((GIS_GLIDE_SITE.NODE_ID = GIS_INTERSECTION.NODE_ID)
 AND (REGION.SITE_ID = GIS_GLIDE_SITE.SITE_ID)
 AND (REGION.SITE_ID = SITE_INVENTORY.SITE_ID)
 AND (REGION.SITE_ID = SITE_DETECTOR_CONFIG.SITE_ID))
group by  SITE_INVENTORY.CTRL_BOX_NO, SITE_INVENTORY.TELE_LINE_NO, 
REGION.REGION_NAME,  GIS_INTERSECTION.LOC_DESC, 
SITE_INVENTORY.CTRL_TYPE, SITE_INVENTORY.SITE_ID
ORDER BY SITE_INVENTORY.SITE_ID, SITE_INVENTORY.CTRL_BOX_NO
*/


SELECT ALL GLIDE36.QUARTER, GLIDE36.RC_NO, GLIDE36.INT_NO, GLIDE36.BOX_NO, GLIDE36.LOC_DESC, 
GLIDE36.NO_OF_DET, GLIDE36.TELE_LINE_NO, GLIDE36.CTRL_TYPE
FROM GLIDE36 
WHERE GLIDE36.QUARTER = :p_selectedquarter
ORDER BY RC_NO, INT_NO,BOX_NO]]>
      </select>
      <displayInfo x="2.20837" y="1.00000" width="0.69995" height="0.19995"/>
      <group name="G_CTRL_BOX_NO">
        <displayInfo x="1.26440" y="1.85620" width="2.60876" height="2.31055"
        />
        <dataItem name="QUARTER" datatype="vchar2" columnOrder="15" width="6"
         defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="GLIDE36.QUARTER"
           descriptiveExpression="QUARTER" order="1" width="6"/>
        </dataItem>
        <dataItem name="RC_NO" datatype="vchar2" columnOrder="16" width="6"
         defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="GLIDE36.RC_NO"
           descriptiveExpression="RC_NO" order="2" width="6"/>
        </dataItem>
        <dataItem name="INT_NO" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="GLIDE36.INT_NO"
           descriptiveExpression="INT_NO" order="3" oracleDatatype="number"
           width="22" precision="11"/>
        </dataItem>
        <dataItem name="BOX_NO" datatype="vchar2" columnOrder="18" width="20"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="GLIDE36.BOX_NO"
           descriptiveExpression="BOX_NO" order="4" width="20"/>
        </dataItem>
        <dataItem name="NO_OF_DET" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="GLIDE36.NO_OF_DET"
           descriptiveExpression="NO_OF_DET" order="6" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="TELE_LINE_NO" datatype="vchar2" columnOrder="12"
         width="25" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="GLIDE36.TELE_LINE_NO"
           descriptiveExpression="TELE_LINE_NO" order="7" width="25"/>
        </dataItem>
        <dataItem name="LOC_DESC" datatype="vchar2" columnOrder="13"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="GLIDE36.LOC_DESC"
           descriptiveExpression="LOC_DESC" order="5" width="100"/>
        </dataItem>
        <dataItem name="CTRL_TYPE" datatype="vchar2" columnOrder="14"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="GLIDE36.CTRL_TYPE"
           descriptiveExpression="CTRL_TYPE" order="8" width="10"/>
        </dataItem>
      </group>
    </dataSource>
    <summary name="CS_total" source="NO_OF_DET" function="count" width="20"
     precision="10" reset="report" compute="report">
      <displayInfo x="4.75000" y="2.71887" width="0.79993" height="0.19995"/>
    </summary>
  </data>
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
<link rel=File-List href="./gldie36_zcha_files/filelist.xml">
<link rel=Edit-Time-Data href="./gldie36_zcha_files/editdata.mso">
<link rel=OLE-Object-Data href="./gldie36_zcha_files/oledata.mso">
<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author>Zhang ChunHua</o:Author>
  <o:LastAuthor>Zhang ChunHua</o:LastAuthor>
  <o:Created>2003-12-20T08:28:19Z</o:Created>
  <o:LastSaved>2003-12-20T08:36:00Z</o:LastSaved>
  <o:Company>CET</o:Company>
  <o:Version>9.2720</o:Version>
 </o:DocumentProperties>
 <o:OfficeDocumentSettings>
  <o:DownloadComponents/>
  <o:LocationOfComponents HRef="file:\\Printer%20server\BACKUP\Tools\Office2000_Disk\msowc.cab"/>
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
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;}
.xl25
	{mso-style-parent:style0;
	text-align:center;
	border:.5pt solid windowtext;}
.xl26
	{mso-style-parent:style0;
	text-align:center;}
.xl27
	{mso-style-parent:style0;
	font-size:11.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;}
.xl28
	{mso-style-parent:style0;
	font-size:11.0pt;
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
	border:.5pt solid windowtext;}
.xl30
	{mso-style-parent:style0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl31
	{mso-style-parent:style0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl32
	{mso-style-parent:style0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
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
      <x:PaperSizeIndex>9</x:PaperSizeIndex>
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>8</x:ActiveRow>
       <x:ActiveCol>10</x:ActiveCol>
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
  <x:WindowHeight>12915</x:WindowHeight>
  <x:WindowWidth>19020</x:WindowWidth>
  <x:WindowTopX>120</x:WindowTopX>
  <x:WindowTopY>15</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=600 style='border-collapse:
 collapse;table-layout:fixed;width:451pt'>
 <col width=57 style='mso-width-source:userset;mso-width-alt:2084;width:43pt'>
 <col width=53 style='mso-width-source:userset;mso-width-alt:1938;width:40pt'>
 <col width=63 style='mso-width-source:userset;mso-width-alt:2304;width:47pt'>
 <col width=68 style='mso-width-source:userset;mso-width-alt:2486;width:51pt'>
 <col width=105 style='mso-width-source:userset;mso-width-alt:3840;width:79pt'>
 <col width=140 style='mso-width-source:userset;mso-width-alt:5120;width:105pt'>
 <col width=114 style='mso-width-source:userset;mso-width-alt:4169;width:86pt'>
 <tr height=21 style='height:15.75pt'>
  <td height=21 width=57 style='height:15.75pt;width:43pt'></td>
  <td width=53 style='width:40pt'></td>
  <td colspan=4 class=xl24 width=376 style='width:282pt'>GLIDE Intersection
  Inventory Quarterly Report</td>
  <td width=114 style='width:86pt'></td>
 </tr>
<tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

<tr>
<td  colspan=7 style='width:214pt'>Quarter:<rw:field id="field8" src="p_selectedquarter"> &Field </rw:field></td> 
</tr>

 <tr class=xl28 height=20 style='height:15.0pt'>
  <td height=20 class=xl27 style='height:15.0pt'>RC No.</td>
  <td class=xl27 style='border-left:none'>Int No.</td>
  <td class=xl27 style='border-left:none'>Box No.</td>
  <td class=xl27 style='border-left:none'>Location</td>
  <td class=xl27 style='border-left:none'>No. of detector</td>
  <td class=xl27 style='border-left:none'>Telephone line ref</td>
  <td class=xl27 style='border-left:none'>Controller type</td>
 </tr>

<rw:foreach id="foreach" src="G_CTRL_BOX_NO">


 <tr class=xl26 height=17 style='height:12.75pt'>
  <td height=17 class=xl25 style='height:12.75pt;border-top:none'><rw:field id="field1" src="RC_NO"> &Field </rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="field" src="INT_NO"> &Field </rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="field2" src="box_no"> &Field </rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="field3" src="loc_desc"> &Field </rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="field4" src="no_of_det"> &Field </rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="field5" src="tele_line_no"> &Field </rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="field6" src="ctrl_type"> &Field </rw:field></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td colspan=4 height=17 class=xl29 style='height:12.75pt'>Total</td>
  <td colspan=3 class=xl30 style='border-right:.5pt solid black;border-left:
  none'><rw:field id="field7" src="CS_total"> &Field </rw:field></td>
 </tr>


 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=57 style='width:43pt'></td>
  <td width=53 style='width:40pt'></td>
  <td width=63 style='width:47pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=105 style='width:79pt'></td>
  <td width=140 style='width:105pt'></td>
  <td width=114 style='width:86pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>
