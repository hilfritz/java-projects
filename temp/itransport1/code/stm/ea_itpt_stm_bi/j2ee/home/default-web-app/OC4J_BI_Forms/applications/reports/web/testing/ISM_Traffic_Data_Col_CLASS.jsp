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
<report name="Traffic_Data_Col_CLASS" DTDVersion="9.0.2.0.0">
  <xmlSettings xmlTag="Traffic_Data_Col_CLASS" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SELECTEDSITE" datatype="character" width="40"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_SELECTEDSTARTREC" datatype="character" width="40"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="XML_HTTPS" datatype="character"
     pluginClass="oracle.reports.plugin.datasource.xmlpds.XMLDataSourceFactory"
     width="255" defaultWidth="0" defaultHeight="0" display="no"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL ROWNUM,TM_SURVEY_CLASS.CHANNEL, 
TM_SURVEY_CLASS.CL1, TM_SURVEY_CLASS.CL2, TM_SURVEY_CLASS.CL3, TM_SURVEY_CLASS.CL4, 
TM_SURVEY_CLASS.CL5, TM_SURVEY_CLASS.CL6, TM_SURVEY_CLASS.CL7, TM_SURVEY_CLASS.CL8, 
TM_SURVEY_CLASS.CL9, TM_SURVEY_CLASS.CL10, TM_SURVEY_CLASS.CL11, 
TM_SURVEY_CLASS.CL12, TM_SURVEY_CLASS.CL13, TM_SURVEY_CLASS.HHMM, TM_SURVEY_CLASS.LOCATION        
FROM TM_SURVEY_CLASS 
where site_id = :p_selectedsite
and startrec = :p_selectedstartrec
order by TM_SURVEY_CLASS.HEADER,
TM_SURVEY_CLASS.HHMM, TM_SURVEY_CLASS.CHANNEL]]>
      </select>
      <displayInfo x="2.10413" y="1.04163" width="0.69995" height="0.19995"/>
      <group name="G_ROWNUM">
        <displayInfo x="1.87891" y="1.74158" width="1.88147" height="2.82324"
        />
        <dataItem name="ROWNUM" oracleDatatype="number" columnOrder="1"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
        </dataItem>
        <dataItem name="CHANNEL" oracleDatatype="number" columnOrder="2"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.CHANNEL"
           descriptiveExpression="CHANNEL" order="2" oracleDatatype="number"
           width="22" precision="2"/>
        </dataItem>
        <dataItem name="CL1" oracleDatatype="number" columnOrder="3"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.CL1"
           descriptiveExpression="CL1" order="3" oracleDatatype="number"
           width="22" precision="2"/>
        </dataItem>
        <dataItem name="CL2" oracleDatatype="number" columnOrder="4"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.CL2"
           descriptiveExpression="CL2" order="4" oracleDatatype="number"
           width="22" precision="2"/>
        </dataItem>
        <dataItem name="CL3" oracleDatatype="number" columnOrder="5"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.CL3"
           descriptiveExpression="CL3" order="5" oracleDatatype="number"
           width="22" precision="2"/>
        </dataItem>
        <dataItem name="CL4" oracleDatatype="number" columnOrder="6"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.CL4"
           descriptiveExpression="CL4" order="6" oracleDatatype="number"
           width="22" precision="2"/>
        </dataItem>
        <dataItem name="CL5" oracleDatatype="number" columnOrder="7"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.CL5"
           descriptiveExpression="CL5" order="7" oracleDatatype="number"
           width="22" precision="2"/>
        </dataItem>
        <dataItem name="CL6" oracleDatatype="number" columnOrder="8"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.CL6"
           descriptiveExpression="CL6" order="8" oracleDatatype="number"
           width="22" precision="2"/>
        </dataItem>
        <dataItem name="CL7" oracleDatatype="number" columnOrder="9"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.CL7"
           descriptiveExpression="CL7" order="9" oracleDatatype="number"
           width="22" precision="2"/>
        </dataItem>
        <dataItem name="CL8" oracleDatatype="number" columnOrder="10"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.CL8"
           descriptiveExpression="CL8" order="10" oracleDatatype="number"
           width="22" precision="2"/>
        </dataItem>
        <dataItem name="CL9" oracleDatatype="number" columnOrder="11"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.CL9"
           descriptiveExpression="CL9" order="11" oracleDatatype="number"
           width="22" precision="2"/>
        </dataItem>
        <dataItem name="CL10" oracleDatatype="number" columnOrder="12"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.CL10"
           descriptiveExpression="CL10" order="12" oracleDatatype="number"
           width="22" precision="2"/>
        </dataItem>
        <dataItem name="CL11" oracleDatatype="number" columnOrder="13"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.CL11"
           descriptiveExpression="CL11" order="13" oracleDatatype="number"
           width="22" precision="2"/>
        </dataItem>
        <dataItem name="CL12" oracleDatatype="number" columnOrder="14"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.CL12"
           descriptiveExpression="CL12" order="14" oracleDatatype="number"
           width="22" precision="2"/>
        </dataItem>
        <dataItem name="CL13" oracleDatatype="number" columnOrder="15"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.CL13"
           descriptiveExpression="CL13" order="15" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="HHMM" datatype="vchar2" columnOrder="16" width="4"
         defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.HHMM"
           descriptiveExpression="HHMM" order="16" width="4"/>
        </dataItem>
        <dataItem name="LOCATION" datatype="vchar2" columnOrder="17"
         width="250" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_CLASS.LOCATION"
           descriptiveExpression="LOCATION" order="17" width="250" />
        </dataItem>
      </group>
    </dataSource>
    <summary name="First_LOCATIONperReport" source="LOCATION"
     function="first" width="250" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Location:">
      <displayInfo x="8.52881" y="0.89783" width="0.79993" height="0.19995"/>
    </summary>
  </data>
  <reportPrivate templateName="rwbeige"/>
</report>
</rw:objects>

<html xmlns:o="urn:schemas-microsoft-com:office:office"
xmlns:x="urn:schemas-microsoft-com:office:excel"
xmlns="http://www.w3.org/TR/REC-html40">

<head>
<meta http-equiv=Content-Type content="text/html; charset=GB2312">
<meta name=ProgId content=Excel.Sheet>
<meta name=Generator content="Microsoft Excel 9">
<link rel=File-List href="./TM510_CLASS_files/filelist.xml">
<link rel=Edit-Time-Data href="./TM510_CLASS_files/editdata.mso">
<link rel=OLE-Object-Data href="./TM510_CLASS_files/oledata.mso">
<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author>Zhang ChunHua</o:Author>
  <o:LastAuthor>Khin Khin Su</o:LastAuthor>
  <o:Created>2003-10-29T05:34:03Z</o:Created>
  <o:LastSaved>2011-10-10</o:LastSaved>
  <o:Company>Steria</o:Company>
  <o:Version>9.2720</o:Version>
 </o:DocumentProperties>
 <o:OfficeDocumentSettings>
  <o:DownloadComponents/>
  <o:LocationOfComponents HRef="file:///\\Printer%20server\BACKUP\Tools\Office2000_Disk\msowc.cab"/>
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
	mso-font-charset:134;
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
	mso-font-charset:134;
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
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl25
	{mso-style-parent:style0;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
    text-align:right;}
.xl26
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;}
.xl27
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial;
	mso-generic-font-family:auto;
	mso-font-charset:0;
	border:.5pt solid windowtext;
	background:#99CCFF;
	mso-pattern:auto none;}
.xl28
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial;
	mso-generic-font-family:auto;
	mso-font-charset:0;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:#99CCFF;
	mso-pattern:auto none;}
-->
</style>
<!--[if gte mso 9]><xml>
 <x:ExcelWorkbook>
  <x:ExcelWorksheets>
   <x:ExcelWorksheet>
    <x:Name>Sheet1</x:Name>
    <x:WorksheetOptions>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>12</x:ActiveRow>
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
  <x:WindowHeight>13170</x:WindowHeight>
  <x:WindowWidth>19020</x:WindowWidth>
  <x:WindowTopX>120</x:WindowTopX>
  <x:WindowTopY>75</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>
<table border=0 cellpadding=0 cellspacing=0 width=1127 style='border-collapse:
 collapse;table-layout:fixed;width:848pt'>
 <col width=88 style='mso-width-source:userset;mso-width-alt:3218;width:66pt'>
 <col width=98 style='mso-width-source:userset;mso-width-alt:3584;width:74pt'>
 <col width=68 style='mso-width-source:userset;mso-width-alt:2486;width:51pt'>
 <col width=65 span=9 style='mso-width-source:userset;mso-width-alt:2377;
 width:49pt'>
 <col width=72 span=4 style='mso-width-source:userset;mso-width-alt:2633;
 width:54pt'>
<tr>
<td colspan="2"><b>Start record time:</b></td>
<td colspan="2" x:str><rw:field id="StartRec" src="P_SELECTEDSTARTREC"> &Field </rw:field></td>
<td><b>Site ID:</b></td>
<td x:str><rw:field id="SiteID" src="P_SELECTEDSITE"> &Field </rw:field></td>
<td colspan="2"><b>Survey Location:</b></td>
<td colspan="7" x:str><rw:field id="location" src="First_LOCATIONperReport"> &Field </rw:field></td>
</tr>
</table>

<table x:str border=0 cellpadding=0 cellspacing=0 width=1127 style='border-collapse:
 collapse;table-layout:fixed;width:848pt'>
 <col width=88 style='mso-width-source:userset;mso-width-alt:3218;width:66pt'>
 <col width=98 style='mso-width-source:userset;mso-width-alt:3584;width:74pt'>
 <col width=68 style='mso-width-source:userset;mso-width-alt:2486;width:51pt'>
 <col width=65 span=9 style='mso-width-source:userset;mso-width-alt:2377;
 width:49pt'>
 <col width=72 span=4 style='mso-width-source:userset;mso-width-alt:2633;
 width:54pt'>
 <tr height=17 style='height:12.75pt'>
  <td height=17 width=88 style='height:12.75pt;width:66pt'></td>
  <td width=98 style='width:74pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=72 style='width:54pt'></td>
  <td width=72 style='width:54pt'></td>
  <td width=72 style='width:54pt'></td>
  <td width=72 style='width:54pt'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=16 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl27 style='height:12.75pt'>SERIAL_NO</td>
  <td class=xl28>SURVEY_TIME</td>
  <td class=xl28>CHANNEL</td>
  <td class=xl28>CLASS_1</td>
  <td class=xl28>CLASS_2</td>
  <td class=xl28>CLASS_3</td>
  <td class=xl28>CLASS_4</td>
  <td class=xl28>CLASS_5</td>
  <td class=xl28>CLASS_6</td>
  <td class=xl28>CLASS_7</td>
  <td class=xl28>CLASS_8</td>
  <td class=xl28>CLASS_9</td>
  <td class=xl28>CLASS_10</td>
  <td class=xl28>CLASS_11</td>
  <td class=xl28>CLASS_12</td>
  <td class=xl28>CLASS_13</td>
 </tr>

<% int i=1;{
%>
<rw:foreach id="foreach" src="G_ROWNUM">

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 align=right style='height:12.75pt' x:num><%=i%></td>
  <td class=xl25 > <rw:field id="field2" src="HHMM"> &Field </rw:field></td>
  <td class=xl25 > <rw:field id="field3" src="channel"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field4" src="cl1"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field5" src="cl2"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field6" src="cl3"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field7" src="cl4"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field8" src="cl5"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field9" src="cl6"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field10" src="cl7"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field11" src="cl8"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field12" src="cl9"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field13" src="cl10"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field14" src="cl11"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field15" src="cl12"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field16" src="cl13"> &Field </rw:field></td>
 </tr>
<%i=i+1; %>
</rw:foreach>
<%}%>

 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=88 style='width:66pt'></td>
  <td width=98 style='width:74pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=65 style='width:49pt'></td>
  <td width=72 style='width:54pt'></td>
  <td width=72 style='width:54pt'></td>
  <td width=72 style='width:54pt'></td>
  <td width=72 style='width:54pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           