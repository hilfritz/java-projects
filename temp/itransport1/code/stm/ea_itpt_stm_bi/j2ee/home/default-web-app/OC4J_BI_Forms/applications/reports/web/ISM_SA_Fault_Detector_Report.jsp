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
<report name="SA Fault Detector Report" DTDVersion="9.0.2.0.10">
  <xmlSettings xmlTag="SA FAULT DETECTOR REPORT" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_INTERVAL" datatype="number" width="8"
     initialValue="8" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_COM" datatype="character" width="40"
     initialValue="N" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select canParse="no">
      <![CDATA[select rownum, region_name, site_id, sa_no
from(
select distinct a.region_name, b.site_id, a.sa_no
from (
SELECT region_name, sa_no
FROM hist_glide_sa_data
WHERE date_time BETWEEN (SYSDATE -:p_interval/24) AND SYSDATE
AND sa_no > 0 
and :p_com = 'N'
GROUP BY region_name, sa_no
HAVING SUM(sa_v) = 0
Union
(
SELECT region_name, sa_no 
FROM hist_glide_sa_data
WHERE date_time BETWEEN (SYSDATE -:p_interval/24) AND SYSDATE
AND sa_no > 0 
and :p_com = 'Y'
GROUP BY region_name, sa_no
HAVING SUM(sa_v) = 0
minus
SELECT region_name, sa_no
FROM hist_glide_sa_data
WHERE date_time BETWEEN (SYSDATE -:p_interval/24-1) AND SYSDATE
AND sa_no > 0 
and :p_com = 'Y'
GROUP BY region_name, sa_no
HAVING SUM(sa_v) = 0
)
) a, sasi_det_mapping b
where a.region_name = b.region_name
and a.sa_no = b.sa_no
ORDER BY substr(a.region_name,1,2)||lpad(substr(a.region_name,3),decode(length(substr(a.region_name,3)),1,length(substr(a.region_name,3))+1,length(substr(a.region_name,3))),0) , b.site_id, a.sa_no
)


]]>
      </select>
      <displayInfo x="2.37500" y="1.02087" width="0.69995" height="0.19995"/>
      <group name="G_ROWNUM">
        <displayInfo x="2.01953" y="1.72083" width="1.41089" height="0.77246"
        />
        <dataItem name="ROWNUM" oracleDatatype="number" columnOrder="13"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rownum">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="REGION_NAME" datatype="vchar2" columnOrder="14"
         width="6" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Region Name">
          <dataDescriptor expression="REGION_NAME"
           descriptiveExpression="REGION_NAME" order="2" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="site_id" oracleDatatype="number" columnOrder="16"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Site Id">
          <dataDescriptor expression="SITE_ID" descriptiveExpression="SITE_ID"
           order="3" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SA_NO" oracleDatatype="number" columnOrder="15"
         width="22" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Sa No">
          <dataDescriptor expression="SA_NO" descriptiveExpression="SA_NO"
           order="4" oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
  </data>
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
<meta http-equiv=Content-Type content="text/html; charset=gb2312">
<meta name=ProgId content=Excel.Sheet>
<meta name=Generator content="Microsoft Excel 11">
<link rel=File-List href="glide37_zcha_files/filelist.xml">
<link rel=Edit-Time-Data href="glide37_zcha_files/editdata.mso">
<link rel=OLE-Object-Data href="glide37_zcha_files/oledata.mso">
<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author>Zhang ChunHua</o:Author>
  <o:LastAuthor>Zhang ChunHua</o:LastAuthor>
  <o:Created>2004-11-01T02:32:35Z</o:Created>
  <o:LastSaved>2004-11-01T03:52:04Z</o:LastSaved>
  <o:Company>CET</o:Company>
  <o:Version>11.5606</o:Version>
 </o:DocumentProperties>
 <o:OfficeDocumentSettings>
  <o:DownloadComponents/>
  <o:LocationOfComponents HRef="file:///D:\"/>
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
	{mso-height-source:auto;
	mso-ruby-visibility:none;}
col
	{mso-width-source:auto;
	mso-ruby-visibility:none;}
br
	{mso-data-placement:same-cell;}
.style0
	{mso-number-format:General;
	text-align:general;
	vertical-align:middle;
	white-space:nowrap;
	mso-rotate:0;
	mso-background-source:auto;
	mso-pattern:auto;
	color:windowtext;
	font-size:10.0pt;
	font-weight:400;
	font-style:normal;
	text-decoration:none;
	font-family:Arial, sans-serif;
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
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:General;
	text-align:general;
	vertical-align:middle;
	border:none;
	mso-background-source:auto;
	mso-pattern:auto;
	mso-protection:locked visible;
	white-space:nowrap;
	mso-rotate:0;}
.xl24
	{mso-style-parent:style0;
	text-align:center;}
.xl25
	{mso-style-parent:style0;
	font-weight:700;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl26
	{mso-style-parent:style0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl27
	{mso-style-parent:style0;
	font-weight:700;
	text-align:center;
	border:.5pt solid windowtext;}
.xl28
	{mso-style-parent:style0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl29
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	text-align:center;}
ruby
	{ruby-align:left;}
rt
	{color:windowtext;
	font-size:9.0pt;
	font-weight:400;
	font-style:normal;
	text-decoration:none;
	font-family:NSimSun, monospace;
	mso-font-charset:134;
	mso-char-type:none;
	display:none;}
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
       <x:ActiveRow>10</x:ActiveRow>
       <x:ActiveCol>7</x:ActiveCol>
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
  <x:WindowHeight>10350</x:WindowHeight>
  <x:WindowWidth>13260</x:WindowWidth>
  <x:WindowTopX>480</x:WindowTopX>
  <x:WindowTopY>90</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=312 style='border-collapse:
 collapse;table-layout:fixed;width:234pt'>
 <col class=xl24 width=87 style='mso-width-source:userset;mso-width-alt:3181;
 width:65pt'>
 <col class=xl24 width=130 style='mso-width-source:userset;mso-width-alt:4754;
 width:98pt'>
 <col class=xl24 width=95 style='mso-width-source:userset;mso-width-alt:3474;
 width:71pt'>
 <col class=xl24 width=95 style='mso-width-source:userset;mso-width-alt:3474;
 width:71pt'>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 width=87 style='height:12.75pt;width:65pt'></td>
  <td class=xl24 width=130 style='width:98pt'></td>
  <td class=xl24 width=95 style='width:71pt'></td>
  <td class=xl24 width=95 style='width:71pt'></td>
 </tr>
 <tr height=21 style='height:15.75pt'>
  <td colspan=3 height=21 class=xl29 style='height:15.75pt'>SA Fault Detector
  Report</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=3 height=17 class=xl24 style='height:12.75pt'>Report Date:
  <rw:field id="CurrentDate" src="CurrentDate" />
</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 class=xl24 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl27 style='height:12.75pt'>S/No</td>
  <td class=xl25>Region Name</td>
  <td class=xl25>Site ID</td>
  <td class=xl25>SA No</td>
 </tr>
<rw:foreach id="foreach" src="g_rownum">
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl28 style='height:12.75pt' x:num><rw:field id="field1" src="rownum"> &Field </rw:field></td>
  <td class=xl26><rw:field id="field2" src="region_name"> &Field </rw:field></td>
  <td class=xl26><rw:field id="field3" src="site_id"> &Field </rw:field></td>
  <td class=xl26><rw:field id="field4" src="sa_no"> &Field </rw:field></td>
 </tr>
</rw:foreach>
 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=87 style='width:65pt'></td>
  <td width=130 style='width:98pt'></td>
  <td width=95 style='width:71pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>
