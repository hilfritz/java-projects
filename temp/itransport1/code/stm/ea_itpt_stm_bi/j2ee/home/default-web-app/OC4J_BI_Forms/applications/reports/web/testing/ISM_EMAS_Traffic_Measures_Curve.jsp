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
<report name="EMAS_TRAFFIC_MEASURE" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EMAS219_ZCHA_TEST" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_inv" datatype="number" precision="10"
     initialValue="60" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_sdate" datatype="date" precision="10"
     initialValue="03/06/2011" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_mcode" datatype="character" width="30"
     precision="10" initialValue="11111111111" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_equip_id" datatype="character" precision="10"
     initialValue="DET_01_21612" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_EDATE" datatype="date" precision="10"
     initialValue="03/06/2011" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_ROAD" datatype="character" width="50"
     precision="50" initialValue="WVT" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_dir_id" datatype="number" precision="2"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="REQUESTOR" datatype="character" width="50"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[/*SELECT DISTINCT DECODE(MCODE,1,'All vehicles flow',2,'Average speed',3,'Occupancy rate',
4,'Average headway',5,'Average vehicle length',6,'Average delay',7,'Vehicle class 1 flow',8,'Vehicle class 2 flow',
9,'Vehicle class 3 flow',10,'Vehicle class 4 flow', 11,'Vehicle class 5 flow','Others') Mcode
FROM EMAS219
ORDER BY mcode
*/

SELECT DISTINCT Mcode mcode_num,  DECODE(MCODE,1,'All vehicles flow',2,'Occupancy rate',3,'Average speed',
4,'Average headway',5,'Average delay',6,'Average vehicle length',7,'Vehicle class 1 flow',8,'Vehicle class 2 flow',
9,'Vehicle class 3 flow',10,'Vehicle class 4 flow', 11,'Vehicle class 5 flow','Others') Mcode
FROM EMAS_TRAFFIC_MEASURE_CURVE
ORDER BY mcode_num]]>
      </select>
      <displayInfo x="0.80200" y="0.72900" width="0.69995" height="0.19995"/>
      <group name="G_Mcode">
        <displayInfo x="0.57092" y="1.49158" width="1.09998" height="0.60156"
        />
        <dataItem name="mcode_num" oracleDatatype="number" columnOrder="20"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Mcode Num">
          <dataDescriptor expression="Mcode" descriptiveExpression="MCODE_NUM"
           order="1" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="Mcode" datatype="vchar2" columnOrder="19" width="22"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Mcode">
          <dataDescriptor
           expression="DECODE ( MCODE , 1 , &apos;All vehicles flow&apos; , 2 , &apos;Occupancy rate&apos; , 3 , &apos;Average speed&apos; , 4 , &apos;Average headway&apos; , 5 , &apos;Average delay&apos; , 6 , &apos;Average vehicle length&apos; , 7 , &apos;Vehicle class 1 flow&apos; , 8 , &apos;Vehicle class 2 flow&apos; , 9 , &apos;Vehicle class 3 flow&apos; , 10 , &apos;Vehicle class 4 flow&apos; , 11 , &apos;Vehicle class 5 flow&apos; , &apos;Others&apos; )"
           descriptiveExpression="MCODE" order="2" width="22"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT ALL  to_char(to_date(mdate,'dd-mm-yyyy')) as dt, to_char(mdate,'hh24:mi') as mtime, VALUE,  
DECODE(MCODE,1,'All vehicles flow',2,'Occupancy rate',3,'Average speed',
4,'Average headway',5,'Average delay',6,'Average vehicle length',7,'Vehicle class 1 flow',8,'Vehicle class 2 flow',
9,'Vehicle class 3 flow',10,'Vehicle class 4 flow', 11,'Vehicle class 5 flow','Others')  McodeDesc  

FROM EMAS_TRAFFIC_MEASURE_CURVE
order by mdate, mcode ]]>
      </select>
      <displayInfo x="5.36462" y="0.20825" width="0.75208" height="0.19995"/>
      <group name="G_3">
        <displayInfo x="5.26257" y="0.88489" width="1.09998" height="0.77246"
        />
        <dataItem name="dt" datatype="vchar2" columnOrder="24" width="9"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dt">
          <dataDescriptor
           expression="to_char ( to_date ( mdate , &apos;dd-mm-yyyy&apos; ) )"
           descriptiveExpression="DT" order="1" width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="mtime" datatype="vchar2" columnOrder="21" width="5"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Mdate">
          <xmlSettings xmlTag="MDATE"/>
          <dataDescriptor expression="to_char ( mdate , &apos;hh24:mi&apos; )"
           descriptiveExpression="MTIME" order="2" width="5"/>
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
        <displayInfo x="5.22095" y="1.89563" width="1.09998" height="0.77246"
        />
        <dataItem name="McodeDesc" datatype="vchar2" columnOrder="23"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Mcode1">
          <xmlSettings xmlTag="MCODE1" containXmlTags="yes"/>
          <dataDescriptor
           expression="DECODE ( MCODE , 1 , &apos;All vehicles flow&apos; , 2 , &apos;Occupancy rate&apos; , 3 , &apos;Average speed&apos; , 4 , &apos;Average headway&apos; , 5 , &apos;Average delay&apos; , 6 , &apos;Average vehicle length&apos; , 7 , &apos;Vehicle class 1 flow&apos; , 8 , &apos;Vehicle class 2 flow&apos; , 9 , &apos;Vehicle class 3 flow&apos; , 10 , &apos;Vehicle class 4 flow&apos; , 11 , &apos;Vehicle class 5 flow&apos; , &apos;Others&apos; )"
           descriptiveExpression="MCODEDESC" order="4" width="22"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VALUE" oracleDatatype="number" columnOrder="22"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="32" defaultLabel="Value" breakOrder="none">
          <dataDescriptor expression="VALUE" descriptiveExpression="VALUE"
           order="3" oracleDatatype="number" width="22" scale="2"
           precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <formula name="CF_EQTDESC" source="cf_eqtdescformula" datatype="character"
     width="100" precision="100" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="0.28125" y="1.15625" width="0.79993" height="0.19995"/>
    </formula>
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
begin
  SP_EMAS_TRAFFIC_MEASURE_CURVE(:p_road,:p_equip_id,:p_sdate,:p_edate,:p_mcode,:p_inv,:requestor);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_roadnameformula" returnType="character">
      <textSource>
      <![CDATA[function CF_roadnameFormula return Char is
begin
		if :P_ROAD = 'TUN' then 
			return('CTE TUNNEL');
		else 
			return(:P_ROAD);
		end if;   
end;]]>
      </textSource>
    </function>
    <function name="cf_eqtdescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_EQTDESCFormula return Char is 
EQTDESC CHARACTER(100);
begin  
  if :P_EQUIP_ID IS NULL OR :P_EQUIP_ID = '' then  
		RETURN('');
  else 
  IF :P_ROAD in ('WVT','FCT') THEN 
		SELECT LOC_DESC INTO EQTDESC FROM GIS_ST_CAMERA WHERE EQT_ID = :P_EQUIP_ID;
		RETURN EQTDESC;
  ELSIF :P_ROAD = 'KPE' THEN 
		SELECT LOC_DESC INTO EQTDESC FROM gis_kpe_open_aidc WHERE EQT_ID = :P_EQUIP_ID;
		RETURN EQTDESC;
  ELSE  
		SELECT LOC_DESC INTO EQTDESC FROM GIS_FELS_TRAFFIC_ATTR WHERE EQT_ID = :P_EQUIP_ID;
		RETURN EQTDESC;
  END IF;
  end if;
  EXCEPTION 
	WHEN OTHERS THEN
			RETURN('');	
end;
]]>
      </textSource>
    </function>
    <function name="cf_dirdescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_DIRDESCFormula return Char is 
DIRDESC CHARACTER(100);
begin  
  if :P_EQUIP_ID IS NULL OR :P_EQUIP_ID = '' then  
		RETURN('');
  else 
		SELECT DIR_DESC INTO DIRDESC FROM IR_DIR WHERE DIR_ID = :P_DIR_ID AND EWAY_NAME = :P_ROAD;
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
	mso-pattern:auto none;
        vertical-align: middle;}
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
	text-align: center;
        vertical-align: middle;
        }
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
 
<table x:str border=0 cellpadding=0 cellspacing=0 width=1029 style='border-collapse:
 collapse;table-layout:fixed;width:769pt'>
 <col width=95 style='mso-width-alt:3473;'>
 <col width=65 style='mso-width-source:userset;mso-width-alt:2377;width:49pt'>
 <col width=75 span=12 style='mso-width-source:userset;mso-width-alt:2742;
 width:56pt'>
 <tr height=21 style='height:15.75pt'>
  <td colspan="13" class=xl32 width=95 style='height:15.75pt;mso-width-alt:3473;'>Expressway Traffic Measures Curves</td>
  <td height=21 width=75 style='height:15.75pt;width:56pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 width=95 colspan=14 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td class=xl24 width=95 style='mso-width-alt:3473;' x:str="Expressway: ">Expressway: </td>
  <td class=xl24 width=75 style='width:56pt'><rw:field id="p_road" src="P_ROAD"> &Field </rw:field></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
  <td  class=xl24 width=95 style='mso-width-alt:3473;'>Start Date:</td>
  <td  class=xl33 width=75 style='width:56pt'><rw:field id="p_sdate" src="p_sdate"> &Field </rw:field></td>
  <td colspan=12 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td class=xl24 width=95 style='mso-width-alt:3473;' x:str>Direction: </td>
  <td class=xl24 width=75 style='width:56pt'><rw:field id="p_dirdesc" src="CF_DIRDESC"> &Field </rw:field></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
  <td  class=xl24 width=95 style='mso-width-alt:3473;'>End Date:</td>
  <td  class=xl33 width=75 style='width:56pt'><rw:field id="p_edate" src="p_edate"> &Field </rw:field></td>
  <td colspan=12 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 width=95 style='mso-width-alt:3473;' x:str="Equipment ID: ">Equipment ID: </td>
  <td class=xl24 width=75 style='width:56pt'>
  <rw:field id="p_equip_id" src="p_equip_id"> &Field </rw:field> - <rw:field id="CF_EQTDESC" src="CF_EQTDESC"> &Field </rw:field></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
  <td  class=xl24 width=95 style='mso-width-alt:3473;'>Interval:</td>
  <td class=xl24 width=75 style='width:56pt'><rw:field id="P_inv" src="P_inv"> &Field </rw:field> mins</td>
  <td colspan=12 style='mso-ignore:colspan'></td>
 </tr>
 
 <tr height=17 style='height:12.75pt'>
  <td height=17 width=95 colspan=14 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=51 style='height:38.25pt'>
  <td class=xl26 width=95 style='mso-width-alt:3473;'>Date</td>
  <td class=xl26 width=75 style='width:56pt'>Time</td>
  <rw:foreach id="g_mcode" src="g_mcode">
    <td class=xl27 width=75 style='width:56pt'><rw:field id="mcode" src="mcode"> &Field </rw:field></td>
  </rw:foreach>

 </tr>


<rw:foreach id="g_mdate" src="g_3">
 <tr>

  <td class=xl34 width=95 style='mso-width-source:userset;mso-width-alt:3473;'><rw:field id="date" src="dt"> &Field </rw:field></td>
  <td class=xl28 ><rw:field id="mtime" src="mtime"> &Field </rw:field></td>

  <rw:foreach id="g_value" src="g_value">
  <td class=xl29 x:num><rw:field id="value" src="value"> &Field </rw:field></td>
  </rw:foreach>

 </tr>

</rw:foreach>

</table>

</body>

</html>

</rw:report>                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   