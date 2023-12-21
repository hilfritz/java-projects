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
<report name="Traffic_Data_Col_SPEED" DTDVersion="9.0.2.0.0">
  <xmlSettings xmlTag="Traffic_Data_Col_SPEED" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SELECTEDSITE" datatype="character" width="40"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_SELECTEDLOC" datatype="character" width="50"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_SELECTEDSTARTREC" datatype="character" width="40"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="XML_HTTPS" datatype="character"
     pluginClass="oracle.reports.plugin.datasource.xmlpds.XMLDataSourceFactory"
     width="255" defaultWidth="0" defaultHeight="0" display="no"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT distinct TM_SURVEY_SPEED.SP1 SPDB1, 
TM_SURVEY_SPEED.SP2 SPDB2, 
TM_SURVEY_SPEED.SP3 SPDB3, TM_SURVEY_SPEED.SP5 SPDB5, TM_SURVEY_SPEED.SP4 SPDB4, TM_SURVEY_SPEED.SP6 SPDB6, 
TM_SURVEY_SPEED.SP7 SPDB7, TM_SURVEY_SPEED.SP8 SPDB8, TM_SURVEY_SPEED.SP9 SPDB9   
FROM TM_SURVEY_SPEED 
Where Channel =0
and site_id = :p_selectedsite
----and location = :p_selectedloc
and startrec = :p_selectedstartrec]]>
      </select>
      <displayInfo x="1.54163" y="1.06250" width="0.69995" height="0.19995"/>
      <group name="G_SPDB1">
        <displayInfo x="1.34167" y="1.76245" width="1.09998" height="1.62695"
        />
        <dataItem name="SPDB1" oracleDatatype="number" columnOrder="14"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP1"
           descriptiveExpression="SPDB1" order="1" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="SPDB2" oracleDatatype="number" columnOrder="15"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP2"
           descriptiveExpression="SPDB2" order="2" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="SPDB3" oracleDatatype="number" columnOrder="16"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP3"
           descriptiveExpression="SPDB3" order="3" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="SPDB5" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP5"
           descriptiveExpression="SPDB5" order="4" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="SPDB4" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP4"
           descriptiveExpression="SPDB4" order="5" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="SPDB6" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP6"
           descriptiveExpression="SPDB6" order="6" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="SPDB7" oracleDatatype="number" columnOrder="20"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP7"
           descriptiveExpression="SPDB7" order="7" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="SPDB8" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP8"
           descriptiveExpression="SPDB8" order="8" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="SPDB9" oracleDatatype="number" columnOrder="22"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP9"
           descriptiveExpression="SPDB9" order="9" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT ALL TM_SURVEY_SPEED.SP1, 
TM_SURVEY_SPEED.SP2, TM_SURVEY_SPEED.SP3, TM_SURVEY_SPEED.SP4, TM_SURVEY_SPEED.SP5, 
TM_SURVEY_SPEED.SP6, TM_SURVEY_SPEED.SP7, TM_SURVEY_SPEED.SP8, 
TM_SURVEY_SPEED.SP9, 
ROWNUM, TM_SURVEY_SPEED.HHMM, TM_SURVEY_SPEED.CHANNEL, TM_SURVEY_SPEED.LOCATION    
FROM TM_SURVEY_SPEED 
where channel <> 0
and site_id = :p_selectedsite
--and trim(location) = :p_selectedloc
and startrec = :p_selectedstartrec
order by TM_SURVEY_SPEED.HEADER, TM_SURVEY_SPEED.HHMM, TM_SURVEY_SPEED.CHANNEL]]>
      </select>
      <displayInfo x="3.34375" y="1.15625" width="0.69995" height="0.19995"/>
      <group name="G_SP1">
        <displayInfo x="3.14380" y="1.85620" width="1.52283" height="1.96875"
        />
        <dataItem name="ROWNUM" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="10" oracleDatatype="number" width="22" precision="38"/>
        </dataItem>
        <dataItem name="SP9" oracleDatatype="number" columnOrder="9"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP9"
           descriptiveExpression="SP9" order="9" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="CHANNEL" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="30000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.CHANNEL"
           descriptiveExpression="CHANNEL" order="12" oracleDatatype="number"
           width="22" precision="1"/>
        </dataItem>
        <dataItem name="SP1" oracleDatatype="number" columnOrder="1"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP1"
           descriptiveExpression="SP1" order="1" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="SP2" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP2"
           descriptiveExpression="SP2" order="2" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="SP3" oracleDatatype="number" columnOrder="25"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP3"
           descriptiveExpression="SP3" order="3" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="SP4" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP4"
           descriptiveExpression="SP4" order="4" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="SP5" oracleDatatype="number" columnOrder="27"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP5"
           descriptiveExpression="SP5" order="5" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="SP6" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP6"
           descriptiveExpression="SP6" order="6" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="SP7" oracleDatatype="number" columnOrder="29"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP7"
           descriptiveExpression="SP7" order="7" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="SP8" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.SP8"
           descriptiveExpression="SP8" order="8" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="HHMM" datatype="vchar2" columnOrder="31" width="4"
         defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.HHMM"
           descriptiveExpression="HHMM" order="11" width="4"/>
        </dataItem>
        <dataItem name="LOCATION" datatype="vchar2" columnOrder="35"
         width="250" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM_SURVEY_SPEED.LOCATION"
           descriptiveExpression="LOCATION" order="13" width="250" />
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
<link rel=File-List href="./TM510_SPEED_files/filelist.xml">
<link rel=Edit-Time-Data href="./TM510_SPEED_files/editdata.mso">
<link rel=OLE-Object-Data href="./TM510_SPEED_files/oledata.mso">
<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author>Zhang ChunHua</o:Author>
  <o:LastAuthor>Zhang ChunHua</o:LastAuthor>
  <o:Created>2003-10-29T05:36:41Z</o:Created>
  <o:LastSaved>2003-10-29T05:42:41Z</o:LastSaved>
  <o:Company>CET</o:Company>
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
	font-family:Arial;
	mso-generic-font-family:auto;
	mso-font-charset:0;
	border:.5pt solid windowtext;
	background:#99CCFF;
	mso-pattern:auto none;}
.xl27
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
.xl28
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;}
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
       <x:ActiveRow>1</x:ActiveRow>
       <x:ActiveCol>5</x:ActiveCol>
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

<table x:str border=0 cellpadding=0 cellspacing=0 width=830 style='border-collapse:
 collapse;table-layout:fixed;width:623pt'>
 <col width=88 style='mso-width-source:userset;mso-width-alt:3218;width:66pt'>
 <col width=98 style='mso-width-source:userset;mso-width-alt:3584;width:74pt'>
 <col width=68 style='mso-width-source:userset;mso-width-alt:2486;width:51pt'>
 <col width=64 span=9 style='width:48pt'>
 <tr height=17 style='height:12.75pt'>
  <td height=17 width=88 style='height:12.75pt;width:66pt'></td>
  <td width=98 style='width:74pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=12 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl26 style='height:12.75pt'>SERIAL_NO</td>
  <td class=xl27>SURVEY_TIME</td>
  <td class=xl27>CHANNEL</td>
  <td class=xl27>SPEED_1</td>
  <td class=xl27>SPEED_2</td>
  <td class=xl27>SPEED_3</td>
  <td class=xl27>SPEED_4</td>
  <td class=xl27>SPEED_5</td>
  <td class=xl27>SPEED_6</td>
  <td class=xl27>SPEED_7</td>
  <td class=xl27>SPEED_8</td>
  <td class=xl27>SPEED_9</td>
 </tr>

<rw:foreach id="foreach" src="G_SPDB1">

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 align=right style='height:12.75pt' x:num></td>
  <td class=xl25></td>
  <td class=xl25></td>
  <td class=xl25 x:num>0-<rw:field id="field1" src="SPDB1"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field22" src="SPDB1"> &Field </rw:field>-<rw:field id="field2" src="SPDB2"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field23" src="SPDB2"> &Field </rw:field>-<rw:field id="field3" src="SPDB3"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field24" src="SPDB3"> &Field </rw:field>-<rw:field id="field4" src="SPDB4"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field25" src="SPDB4"> &Field </rw:field>-<rw:field id="field5" src="SPDB5"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field26" src="SPDB5"> &Field </rw:field>-<rw:field id="field6" src="SPDB6"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field27" src="SPDB6"> &Field </rw:field>-<rw:field id="field7" src="SPDB7"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field28" src="SPDB7"> &Field </rw:field>-<rw:field id="field8" src="SPDB8"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="field29" src="SPDB8"> &Field </rw:field>-<rw:field id="field9" src="SPDB9"> &Field </rw:field></td>
 </tr>
</rw:foreach>

<% int i=1;{
%>
<rw:foreach id="foreach1" src="G_SP1">
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 align=right style='height:12.75pt' x:num><%=i%></td>
  <td class=xl25 > <rw:field id="field11" src="HHMM"> &Field </rw:field></td>
  <td class=xl25 > <rw:field id="field12" src="channel"> &Field </rw:field></td>
  <td class=xl25 align=right x:num><rw:field id="field13" src="sp1"> &Field </rw:field></td>
  <td class=xl25 align=right x:num><rw:field id="field14" src="sp2"> &Field </rw:field></td>
  <td class=xl25 align=right x:num><rw:field id="field15" src="sp3"> &Field </rw:field></td>
  <td class=xl25 align=right x:num><rw:field id="field16" src="sp4"> &Field </rw:field></td>
  <td class=xl25 align=right x:num><rw:field id="field17" src="sp5"> &Field </rw:field></td>
  <td class=xl25 align=right x:num><rw:field id="field18" src="sp6"> &Field </rw:field></td>
  <td class=xl25 align=right x:num><rw:field id="field19" src="sp7"> &Field </rw:field></td>
  <td class=xl25 align=right x:num><rw:field id="field20" src="sp8"> &Field </rw:field></td>
  <td class=xl25 align=right x:num><rw:field id="field21" src="sp9"> &Field </rw:field></td>
 </tr>
<%i=i+1; %>
</rw:foreach>
<%}%>

 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=88 style='width:66pt'></td>
  <td width=98 style='width:74pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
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

</rw:report>
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     