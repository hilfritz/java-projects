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
<report name="emas24_DailyVol" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EMAS24_PEAKHRSVOL" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SDATE" datatype="date" precision="10"
     inputMask="DD/MM/RRRR" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_CAMERA1" datatype="character" width="40"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_EXWAY" datatype="character" width="40"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_EDATE" datatype="date" precision="10"
     inputMask="DD/MM/RRRR" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_VOL1" datatype="number" width="10" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_CAMERA2" datatype="character" width="40"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_DIR1" datatype="character" width="40"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_DIR2" datatype="character" width="40"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_VOL2" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_VOL3" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <formula name="CF_EQTDESC" source="cf_eqtdescformula" datatype="character"
     width="100" precision="100" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="0.28125" y="1.15625" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_EQTDESC2" source="cf_eqtdesc2formula"
     datatype="character" width="100" precision="100" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="0.68127" y="1.15625" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_SDATE" source="cf_dateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="1.96875" y="0.16675" width="0.79993" height="0.35425"/>
    </formula>
    <formula name="CF_EDATE" source="cf_edateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="2.00000" y="0.78113" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_roadname" source="cf_roadnameformula"
     datatype="character" width="100" precision="10" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="3.33337" y="3.13538" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is

a number;
b number;
begin

 	Sp_STM_Emas_Daily_Vol(:P_EXWAY, :p_camera1,:p_camera2, :p_sdate, :p_edate,a,b) ;
  :p_vol1:=a; --east/north bound
  :p_vol2:=b; --west/south bound
  :p_vol3:=nvl(a,0)+nvl(b,0);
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
    <function name="cf_roadnameformula" returnType="character">
      <textSource>
      <![CDATA[function CF_roadnameFormula return Char is
begin
		if :P_EXWAY = 'TUN' then 
			return('CTE TUNNEL');
		else 
			return(:P_EXWAY);
		end if;   
end;]]>
      </textSource>
    </function>
    <function name="cf_eqtdescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_EQTDESCFormula return Char is 
EQTDESC CHARACTER(100);
begin 
  if :P_CAMERA1 IS NULL OR :P_CAMERA1 = '' then  
		RETURN('');
  else 
  if :P_EXWAY in ('WVT','FCT') then  
		SELECT LOC_DESC INTO EQTDESC FROM GIS_ST_CAMERA WHERE EQT_ID = :P_CAMERA1; 
		RETURN EQTDESC;
  elsif :P_EXWAY = 'KPE' then  
		SELECT LOC_DESC INTO EQTDESC FROM gis_kpe_open_aidc WHERE EQT_ID = :P_CAMERA1;
		RETURN EQTDESC;
  elsif :P_EXWAY = 'MCE' then  
		SELECT LOC_DESC INTO EQTDESC FROM gis_kpe_open_aidc WHERE EQT_ID = :P_CAMERA1;
		RETURN EQTDESC;
  else   
		SELECT LOC_DESC INTO EQTDESC FROM GIS_FELS_TRAFFIC_ATTR WHERE EQT_ID = :P_CAMERA1;
		RETURN EQTDESC;
  end if;
  end if;
  EXCEPTION 
	WHEN OTHERS THEN
			RETURN('');
end;]]>
      </textSource>
    </function>
    <function name="cf_eqtdesc2formula" returnType="character">
      <textSource>
      <![CDATA[function CF_EQTDESC2Formula return Char is 
EQTDESC CHARACTER(100);
begin 
  if :P_CAMERA2 IS NULL OR :P_CAMERA2 = '' then  
		RETURN('');
  else 
  if :P_EXWAY in ('WVT','FCT') then  
		SELECT LOC_DESC INTO EQTDESC FROM GIS_ST_CAMERA WHERE EQT_ID = :P_CAMERA2; 
		RETURN EQTDESC;
  elsif :P_EXWAY = 'KPE' then  
		SELECT LOC_DESC INTO EQTDESC FROM gis_kpe_open_aidc WHERE EQT_ID = :P_CAMERA2;
		RETURN EQTDESC;
  elsif :P_EXWAY = 'MCE' then  
		SELECT LOC_DESC INTO EQTDESC FROM gis_kpe_open_aidc WHERE EQT_ID = :P_CAMERA2;
		RETURN EQTDESC;
  else   
		SELECT LOC_DESC INTO EQTDESC FROM GIS_FELS_TRAFFIC_ATTR WHERE EQT_ID = :P_CAMERA2;
		RETURN EQTDESC;
  end if;
  end if;
  EXCEPTION 
	WHEN OTHERS THEN
			RETURN('');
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
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	border:none;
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
	vertical-align:bottom;
	border:none;
	mso-background-source:auto;
	mso-pattern:auto;
	mso-protection:locked visible;
	white-space:nowrap;
	mso-rotate:0;}
.xl24
	{mso-style-parent:style0;
	font-weight:700;}
.xl25
	{mso-style-parent:style0;
	font-size:14.0pt;
	font-weight:700;
	text-align:center;
	vertical-align:middle;}
.xl32
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;}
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
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:LeftColumnVisible>1</x:LeftColumnVisible>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>8</x:ActiveRow>
       <x:ActiveCol>9</x:ActiveCol>
      </x:Pane>
     </x:Panes>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>9030</x:WindowHeight>
  <x:WindowWidth>15180</x:WindowWidth>
  <x:WindowTopX>0</x:WindowTopX>
  <x:WindowTopY>1770</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=856 style='border-collapse:
 collapse;table-layout:fixed;width:642pt'>
 <col width=64 style='width:48pt'>
 <col width=182 style='mso-width-source:userset;mso-width-alt:6656;width:137pt'>
 <col width=100 style='mso-width-source:userset;mso-width-alt:3657;width:75pt'>
 <col width=95 style='mso-width-source:userset;mso-width-alt:3474;width:71pt'>
 <col width=64 style='width:48pt'>
 <col width=176 style='mso-width-source:userset;mso-width-alt:6436;width:132pt'>
 <col width=64 style='width:48pt'>
 <col width=111 style='mso-width-source:userset;mso-width-alt:4059;width:83pt'>
 <tr height=36 style='mso-height-source:userset;height:27.0pt'>
  <td height=36 width=64 style='height:27.0pt;width:48pt'></td>
  <td class=xl32 width=792 style='width:594pt'>Expressway Average Daily Volume
  Information</td>
  <td height=17 style='height:12.75pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>Expressway Name</td>
  <td ><rw:field id="eway_name" src="CF_roadname"> &Field </rw:field></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>From Date</td>
  <td ><rw:field id="sdate" src="CF_SDATE"> &Field </rw:field>&nbsp;</td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>To Date</td>
  <td ><rw:field id="edate" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>Direction</td>
  <td ><rw:field id="dir1" src="p_dir1"> &Field </rw:field></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>CameraID
  <td ><rw:field id="camera1" src="p_camera1"> &Field </rw:field> - 
  <rw:field id="CF_EQTDESC" src="CF_EQTDESC"> &Field </rw:field></td>
 </tr>

<tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>Average Daily Volume</td>
  <td ><rw:field id="dv1" src="P_VOL1"> &Field </rw:field>&nbsp;</td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 <% if(!request.getParameter("p_dir2").equals("")){%>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>Direction</td>
  <td ><rw:field id="dir2" src="p_dir2"> &Field </rw:field></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>CameraID
  <td ><rw:field id="camera2" src="p_camera2"> &Field </rw:field> - 
  <rw:field id="CF_EQTDESC2" src="CF_EQTDESC2"> &Field </rw:field></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>Average Daily Volume</td>
  <td ><rw:field id="dv2" src="P_VOL2"> &Field </rw:field>&nbsp;</td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
  <%}%>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>Total Daily Volume</td>
  <td ><rw:field id="dv3" src="P_VOL3"> &Field </rw:field>&nbsp;</td>
  <td></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
 <td height=17 style='height:12.75pt'></td>
  <td colspan=2 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=64 style='width:48pt'></td>
  <td width=182 style='width:137pt'></td>
  <td width=100 style='width:75pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>
