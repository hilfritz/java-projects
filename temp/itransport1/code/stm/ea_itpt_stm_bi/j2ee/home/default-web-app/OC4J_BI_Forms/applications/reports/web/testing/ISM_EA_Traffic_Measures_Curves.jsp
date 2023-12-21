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
<report name="EA_TRAFFIC_MEASURE" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EMAS219_ZCHA_TEST" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_inv" datatype="number" precision="10"
     initialValue="60" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_sdate" datatype="date" precision="10"
     initialValue="29/11/2010" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_mcode" datatype="character" width="9" precision="9"
     initialValue="111111111" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_equip_id" datatype="character" precision="10"
     initialValue="test01" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_EDATE" datatype="date" precision="10"
     initialValue="30/11/2010" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_ROAD" datatype="character" width="250"
     precision="250" initialValue="AYE" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_LANE_SEL" datatype="number" precision="1"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_MTYPE" datatype="number" width="2" precision="2"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_dir_id" datatype="number" precision="2"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT DISTINCT Mcode mcode_num,  DECODE(MCODE,1,'All vehicles flow',2,'Occupancy rate',3,'Average speed',
4,'Average headway',5,'Vehicle class 1 flow',6,'Vehicle class 2 flow',
7,'Vehicle class 3 flow',8,'Vehicle class 4 flow', 9,'Vehicle class 5 flow','Others') Mcodedsc   
FROM EA_HIST_MEASR_CURV
ORDER BY mcode_num]]>
      </select>
      <displayInfo x="0.80200" y="0.72900" width="0.69995" height="0.19995"/>
      <group name="G_Mcode">
        <displayInfo x="0.57092" y="1.49158" width="1.09998" height="0.60156"
        />
        <dataItem name="mcode_num" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Mcode Num">
          <dataDescriptor expression="Mcode" descriptiveExpression="MCODE_NUM"
           order="1" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="Mcodedsc" datatype="vchar2" columnOrder="20"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Mcode">
          <xmlSettings xmlTag="MCODE"/>
          <dataDescriptor
           expression="DECODE ( MCODE , 1 , &apos;All vehicles flow&apos; , 2 , &apos;Occupancy rate&apos; , 3 , &apos;Average speed&apos; , 4 , &apos;Average headway&apos; , 5 , &apos;Average delay&apos; , 6 , &apos;Average vehicle length&apos; , 7 , &apos;Vehicle class 1 flow&apos; , 8 , &apos;Vehicle class 2 flow&apos; , 9 , &apos;Vehicle class 3 flow&apos; , 10 , &apos;Vehicle class 4 flow&apos; , 11 , &apos;Vehicle class 5 flow&apos; , &apos;Others&apos; )"
           descriptiveExpression="MCODEDSC" order="2" width="22"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT ALL  lane, to_char(trunc(mdate)) as dt, to_char(mdate,'hh24:mi') as mtime, VALUE,  
DECODE(MCODE,1,'All vehicles flow',2,'Occupancy rate',3,'Average speed',
4,'Average headway',5,'Vehicle class 1 flow',6,'Vehicle class 2 flow',
7,'Vehicle class 3 flow',8,'Vehicle class 4 flow', 9,'Vehicle class 5 flow','Others')  McodeDesc  

FROM EA_HIST_MEASR_CURV        
order by lane, mdate, mcode ]]>
      </select>
      <displayInfo x="3.51050" y="0.20813" width="0.75208" height="0.19995"/>
      <group name="G_1">
        <displayInfo x="3.19568" y="1.15820" width="1.60876" height="0.60156"
        />
        <dataItem name="lane" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Lane">
          <dataDescriptor expression="lane" descriptiveExpression="LANE"
           order="1" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_lanedesc1" source="cf_lanedesc1formula"
         datatype="character" width="200" precision="10" defaultWidth="100000"
         defaultHeight="10000" columnFlags="49" defaultLabel="Cf Lanedesc1"
         breakOrder="ascending">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <summary name="SumVALUEPerlane" source="VALUE" function="sum"
         width="22" precision="9" scale="2" reset="G_1" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_3">
        <displayInfo x="3.14880" y="2.50977" width="1.70251" height="0.77246"
        />
        <dataItem name="dt" datatype="vchar2" columnOrder="25" width="9"
         defaultWidth="90000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Dt">
          <dataDescriptor expression="to_char ( trunc ( mdate ) )"
           descriptiveExpression="DT" order="2" width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="mtime" datatype="vchar2" columnOrder="22" width="5"
         defaultWidth="90000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Mdate">
          <xmlSettings xmlTag="MDATE"/>
          <dataDescriptor expression="to_char ( mdate , &apos;hh24:mi&apos; )"
           descriptiveExpression="MTIME" order="3" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="SumVALUEPermdate" source="VALUE" function="sum"
         width="22" precision="9" scale="2" reset="G_3" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_value">
        <displayInfo x="3.37793" y="4.03223" width="1.24426" height="0.60156"
        />
        <dataItem name="McodeDesc" datatype="vchar2" columnOrder="24"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Mcode1">
          <xmlSettings xmlTag="MCODE1" containXmlTags="yes"/>
          <dataDescriptor
           expression="DECODE ( MCODE , 1 , &apos;All vehicles flow&apos; , 2 , &apos;Occupancy rate&apos; , 3 , &apos;Average speed&apos; , 4 , &apos;Average headway&apos; , 5 , &apos;Average delay&apos; , 6 , &apos;Average vehicle length&apos; , 7 , &apos;Vehicle class 1 flow&apos; , 8 , &apos;Vehicle class 2 flow&apos; , 9 , &apos;Vehicle class 3 flow&apos; , 10 , &apos;Vehicle class 4 flow&apos; , 11 , &apos;Vehicle class 5 flow&apos; , &apos;Others&apos; )"
           descriptiveExpression="MCODEDESC" order="5" width="22"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VALUE" oracleDatatype="number" columnOrder="23"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="32" defaultLabel="Value" breakOrder="none">
          <dataDescriptor expression="VALUE" descriptiveExpression="VALUE"
           order="4" oracleDatatype="number" width="22" scale="2"
           precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <formula name="CF_DIRDESC" source="cf_dirdescformula" datatype="character"
     width="100" precision="100" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="0.48120" y="1.15625" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="SumVALUEPerReport" source="VALUE" function="sum" width="22"
     precision="9" scale="2" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="0.79993" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_locdesc" source="cf_locdescformula" datatype="character"
     width="200" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="1.40625" y="0.32300" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <layout>
  <section name="main" width="11.00000" height="8.50000">
    <body width="10.00000" height="6.50000">
      <location x="0.06250" y="1.31250"/>
      <repeatingFrame name="R_1" source="G_value" printDirection="down"
       minWidowRecords="1" columnMode="no">
        <geometryInfo x="0.25000" y="0.43750" width="1.75000" height="0.56250"
        />
        <visualSettings linePattern="solid"/>
        <field name="F_3" source="VALUE" minWidowLines="1" spacing="single"
         alignment="start">
          <font face="Courier New" size="10"/>
          <geometryInfo x="0.37500" y="0.56250" width="1.50000"
           height="0.25000"/>
          <visualSettings linePattern="solid"/>
        </field>
      </repeatingFrame>
    </body>
    <margin>
      <text name="B_OR$BODY_SECTION" minWidowLines="1">
        <textSettings spacing="0"/>
        <geometryInfo x="0.06250" y="0.12500" width="4.29224" height="0.29175"
        />
        <textSegment>
          <font face="Arial" size="14" bold="yes"/>
          <string>
          <![CDATA[Traffic Measures Curves-FELS]]>
          </string>
        </textSegment>
      </text>
      <text name="B_3" minWidowLines="1">
        <textSettings spacing="0"/>
        <geometryInfo x="0.07288" y="1.00000" width="0.80212" height="0.18750"
        />
        <textSegment>
          <font face="Arial" size="10" bold="yes"/>
          <string>
          <![CDATA[Date: ]]>
          </string>
        </textSegment>
      </text>
      <field name="F_1" source="P_sdate" minWidowLines="1"
       formatMask="dd/mm/yyyy" spacing="single" alignment="start">
        <font face="Arial" size="10" bold="yes"/>
        <geometryInfo x="1.26038" y="1.00000" width="1.36462" height="0.18750"
        />
      </field>
      <text name="B_4" minWidowLines="1">
        <textSettings spacing="0"/>
        <geometryInfo x="0.06250" y="0.75000" width="1.18750" height="0.16663"
        />
        <textSegment>
          <font face="Arial" size="10" bold="yes"/>
          <string>
          <![CDATA[Equipment ID:]]>
          </string>
        </textSegment>
      </text>
      <field name="F_2" source="P_equip_id" minWidowLines="1" spacing="single"
       alignment="start">
        <font face="Arial" size="10" bold="yes"/>
        <geometryInfo x="1.25000" y="0.75000" width="1.68750" height="0.18750"
        />
      </field>
    </margin>
  </section>
  </layout>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  SP_EA_HIST_MEASR_CURV(:p_equip_id,:p_sdate,:p_edate,:p_mcode,:p_inv,:p_lane_sel,:P_MTYPE);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_lanedesc1formula" returnType="character">
      <textSource>
      <![CDATA[function CF_lanedesc1Formula return Char is
begin 
	if :P_LANE_SEL = 1 then 
		return 'Lane '||:lane; 
	else 
		return ''; 
	end if;
end;]]>
      </textSource>
    </function>
    <function name="cf_locdescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_locdescFormula return Char is
l_desc char(200);
begin
   --select loc_desc into l_desc from gis_ea_fels_attr where eqt_id = :p_equip_id;
   select max(location_description) into l_desc from eac_equipment where eqpt_code = :p_equip_id;
	 return l_desc;
end;]]>
      </textSource>
    </function>
    <function name="cf_dirdescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_DIRDESCFormula return Char is 
DIRDESC CHARACTER(100);
begin  
  if :P_DIR_ID IS NULL OR :P_DIR_ID = '' then  
		RETURN('');
  else 
		SELECT DIR_DESC INTO DIRDESC FROM EAC_DIR WHERE DIR_ID = :P_DIR_ID AND LOWER(EAC_DESC) = LOWER(:P_ROAD);
		RETURN DIRDESC;
  end if;
  EXCEPTION 
	WHEN OTHERS THEN
			RETURN('');	
end;
]]>
      </textSource>
    </function>
  </programUnits>
  <colorPalette>
    <color index="190" displayName="TextColor" value="#ff0000"/>
    <color index="191" displayName="TableHeading" value="#999999"/>
    <color index="192" displayName="TableCell" value="#eaeaea"/>
    <color index="193" displayName="Totals" value="#d6d6d6"/>
  </colorPalette>
  <reportPrivate defaultReportType="matrix" versionFlags2="0"
   templateName="rwgray" sectionTitle="Traffic Measures Curves-FELS"/>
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
  <o:LocationOfComponents />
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
	text-align:left;}
.xl25
	{mso-style-parent:style0;
	text-align:left;}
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
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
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
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;}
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
.x440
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
<table x:str border=0 cellpadding=0 cellspacing=0 width=1029 style='border-collapse:
 collapse;table-layout:fixed;width:769pt'>
 <col width=95 style='mso-width-alt:3473;'>
 <col width=65 style='mso-width-source:userset;mso-width-alt:2377;width:49pt'>
 <col width=75 span=12 style='mso-width-source:userset;mso-width-alt:2742;
 width:56pt'>
 <tr height=21 style='height:15.75pt'>
  <td class=xl32 width=95 style='height:15.75pt;mso-width-alt:3473;'>EA Traffic Measures Curves</td>
  <td height=21 width=75 style='height:15.75pt;width:56pt'></td>
  <td width=75 style='width:56pt'></td>
  <td width=75 style='width:56pt'></td>
  <td width=75 style='width:56pt'></td>
  <td width=75 style='width:56pt'></td>
  <td width=75 style='width:56pt'></td>
  <td width=75 style='width:56pt'></td>
  <td width=75 style='width:56pt'></td>
  <td width=75 style='width:56pt' colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 width=95 colspan=14 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td class=xl24 width=95 style='mso-width-alt:3473;' x:str>Corridor: </td>
  <td class=xl24 width=75 style='width:56pt'><rw:field id="p_road" src="p_road"> &Field </rw:field></td>
  <td colspan=12 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td class=xl24 width=95 style='mso-width-alt:3473;' x:str>Direction: </td>
  <td class=xl24 width=75 style='width:56pt'><rw:field id="p_dirdesc" src="CF_DIRDESC"> &Field </rw:field></td>
  <td colspan=12 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 width=95 style='mso-width-alt:3473;' x:str="Equipment ID: ">Equipment ID: </td>
  <td class=xl24 width=75 style='width:56pt'>
  <rw:field id="p_equip_id" src="p_equip_id"> &Field </rw:field> - <rw:field id="CF_locdesc" src="CF_locdesc"> &Field </rw:field></td>
  <td colspan=12 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td  class=xl24 width=95 style='mso-width-alt:3473;'>Start Date:</td>
  <td  class=xl33 width=75 style='width:56pt'><rw:field id="p_sdate" src="p_sdate"> &Field </rw:field></td>
  <td colspan=12 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td  class=xl24 width=95 style='mso-width-alt:3473;'>End Date:</td>
  <td  class=xl33 width=75 style='width:56pt'><rw:field id="p_edate" src="p_edate"> &Field </rw:field></td>
  <td colspan=12 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td  class=xl24 width=95 style='mso-width-alt:3473;'>Interval:</td>
  <td class=xl24 width=75 style='width:56pt'><rw:field id="P_inv" src="P_inv"> &Field </rw:field> mins</td>
  <td colspan=12 style='mso-ignore:colspan'></td>
 </tr>
 
<rw:foreach id="g_lane" src="g_1">

 <tr height=17 style='height:12.75pt'>
  <td width=95 colspan=14 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 <tr>
  <td width=95 style='mso-width-alt:3473;'><b><rw:field id="lane" src="CF_lanedesc1"> &Field </rw:field></b></td>
  <td width=75 colspan=13 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr> 

 <tr height=51 style='height:38.25pt'>
  <td class=xl26 width=95 style='mso-width-alt:3473;'>Date</td>
  <td class=xl26 width=75>Time</td>
  <rw:foreach id="g_mcode2" src="g_mcode">
    <td class=xl27 width=75 style='width:56pt'><rw:field id="mcode" src="mcodedsc"> &Field </rw:field></td>
  </rw:foreach>

 </tr>

 <rw:foreach id="g_mdate" src="g_3">
 <tr>
  
  <td class=xl34 width=95 style='mso-width-source:userset;mso-width-alt:3473;' x:str><rw:field id="date" src="dt"> &Field </rw:field></td>
  <td class=xl28 width=75 x:str style='width:56pt'><rw:field id="mtime" src="mtime"> &Field </rw:field></td>
  

  <rw:foreach id="g_value" src="g_value">
  <td class=xl29 x:num width=75 style='width:56pt'><rw:field id="value" src="value"> &Field </rw:field></td>
  </rw:foreach>

 </tr>
 </rw:foreach>

</rw:foreach>


</table>

</body>

</html>

</rw:report>                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       