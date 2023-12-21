<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>

<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="TM5.2_zcha" DTDVersion="9.0.2.0.0"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="TM5.2_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="p_configdate" datatype="date" precision="10"
     initialValue="16/11/2003 11:51:22" inputMask="dd/mm/yyyy hh24:mi:ss"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_ds1" datatype="character" width="10" precision="10"
     initialValue="EMAS" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_ds2" datatype="character" width="10" precision="10"
     initialValue="EMAS" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_edate1" datatype="date" precision="10"
     initialValue="30/04/2004" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="p_sdate2" datatype="date" precision="10"
     initialValue="01/05/2004" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="p_d_unwanted" datatype="character" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_inv" datatype="number" width="2" precision="10"
     initialValue="30" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_d_selected" datatype="character" precision="10"
     initialValue="1111" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_sdate1" datatype="date" precision="10"
     initialValue="01/04/2004" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="p_edate2" datatype="date" precision="10"
     initialValue="30/05/2004" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_stime1" datatype="character" precision="10"
     initialValue="07:00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_stime2" datatype="character" precision="10"
     initialValue="07:00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_etime1" datatype="character" precision="10"
     initialValue="10:00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_etime2" datatype="character" precision="10"
     initialValue="12:00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_date" datatype="date" precision="10"
     initialValue="01/01/2004" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL TIME_PERIOD, RATE_MON1,
RATE_CHANGE_TXT, 
RATE_CURR RATE_MON2, GANTRY_LOC
FROM TM52_RATE
where rate_change_txt <>'No change'
order by TM52_RATE.gantry_loc,TM52_RATE.TIME_PERIOD
]]>
      </select>
      <displayInfo x="0.65601" y="0.14575" width="0.69995" height="0.19995"/>
      <group name="G_RATE_GANTRY">
        <displayInfo x="0.29077" y="0.85754" width="1.42297" height="0.60156"
        />
        <dataItem name="GANTRY_LOC" datatype="vchar2" columnOrder="27"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="GANTRY_LOC"
           descriptiveExpression="GANTRY_LOC" order="5" width="100"/>
        </dataItem>
      </group>
      <group name="G_RATE">
        <displayInfo x="0.15515" y="1.85376" width="1.67822" height="1.11426"
        />
        <dataItem name="TIME_PERIOD" datatype="vchar2" columnOrder="26"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="1" width="15"/>
        </dataItem>
        <dataItem name="RATE_CHANGE_TXT" datatype="vchar2" columnOrder="30"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="RATE_CHANGE_TXT"
           descriptiveExpression="RATE_CHANGE_TXT" order="3" width="20"/>
        </dataItem>
        <dataItem name="RATE_MON1" oracleDatatype="number" columnOrder="29"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="RATE_MON1"
           descriptiveExpression="RATE_MON1" order="2" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="rate_mon2" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <xmlSettings xmlTag="RATE_CURR"/>
          <dataDescriptor expression="RATE_CURR"
           descriptiveExpression="RATE_MON2" order="4" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select>
      <![CDATA[SELECT all SEQ_NO,TM52_SPEED.TIME_PERIOD, TM52_SPEED.ROUTE_DESC, 
TM52_SPEED.SP_MON1, TM52_SPEED.SP_MON2
FROM TM52_SPEED 
order by seq_no,time_period
]]>
      </select>
      <displayInfo x="2.42725" y="0.14575" width="1.55200" height="0.23975"/>
      <group name="G_SPEED_ROUTE">
        <displayInfo x="2.45715" y="0.72437" width="1.48547" height="0.60156"
        />
        <dataItem name="SEQ_NO1" oracleDatatype="number" columnOrder="35"
         width="22" defaultWidth="80000" defaultHeight="10000">
          <dataDescriptor expression="SEQ_NO" descriptiveExpression="SEQ_NO"
           order="1" width="22" precision="6"/>
        </dataItem>
        <dataItem name="ROUTE_DESC1" datatype="vchar2" columnOrder="32"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM52_SPEED.ROUTE_DESC"
           descriptiveExpression="ROUTE_DESC" order="3" width="100"/>
        </dataItem>
      </group>
      <group name="G_SPEED">
        <displayInfo x="2.44629" y="2.09424" width="1.45251" height="1.11426"
        />
        <dataItem name="TIME_PERIOD2" datatype="vchar2" columnOrder="31"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM52_SPEED.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="2" width="15"/>
        </dataItem>
        <dataItem name="SP_MON2" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM52_SPEED.SP_MON2"
           descriptiveExpression="SP_MON2" order="5" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="SP_MON1" oracleDatatype="number" columnOrder="33"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM52_SPEED.SP_MON1"
           descriptiveExpression="SP_MON1" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT ALL 
TM52_VOL.SEQ_NO,
TM52_VOL.REC_NO,
TM52_VOL.ROUTE_DESC,
TM52_VOL.TIME_PERIOD,  
TM52_VOL.GANTRY_LOC, 
TM52_VOL.VOL_MON1, 
TM52_VOL.VOL_MON2,
decode(tm52_vol.vol_mon1,0,null,(TM52_VOL.VOL_MON2 - TM52_VOL.VOL_MON1)/TM52_VOL.VOL_MON1) Per_change,
nvl(TM52_VOL.CLASS_NO,'xl25') class_no
FROM TM52_VOL 
order by seq_no,REC_NO]]>
      </select>
      <displayInfo x="4.68738" y="0.20837" width="0.97925" height="0.32983"/>
      <group name="G_vol_route">
        <displayInfo x="4.41541" y="0.91980" width="1.48547" height="0.77246"
        />
        <dataItem name="SEQ_NO" oracleDatatype="number" columnOrder="43"
         width="22" defaultWidth="80000" defaultHeight="10000">
          <dataDescriptor expression="TM52_VOL.SEQ_NO"
           descriptiveExpression="SEQ_NO" order="1" oracleDatatype="number"
           width="22" precision="6"/>
        </dataItem>
        <dataItem name="ROUTE_DESC" datatype="vchar2" columnOrder="36"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM52_VOL.ROUTE_DESC"
           descriptiveExpression="ROUTE_DESC" order="3" width="100"/>
        </dataItem>
        <dataItem name="GANTRY_LOC1" datatype="vchar2" columnOrder="38"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM52_VOL.GANTRY_LOC"
           descriptiveExpression="GANTRY_LOC" order="5" width="100"/>
        </dataItem>
      </group>
      <group name="G_vol">
        <displayInfo x="4.47791" y="1.85620" width="1.45251" height="1.11426"
        />
        <dataItem name="REC_NO" oracleDatatype="number" columnOrder="44"
         width="22" defaultWidth="80000" defaultHeight="10000">
          <dataDescriptor expression="TM52_VOL.REC_NO"
           descriptiveExpression="REC_NO" order="2" oracleDatatype="number"
           width="22" precision="6"/>
        </dataItem>
        <dataItem name="TIME_PERIOD1" datatype="vchar2" columnOrder="37"
         width="50" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM52_VOL.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="4" width="50"/>
        </dataItem>
        <dataItem name="VOL_MON1" oracleDatatype="number" columnOrder="39"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="TM52_VOL.VOL_MON1"
           descriptiveExpression="VOL_MON1" order="6" oracleDatatype="number"
           width="22" precision="5"/>
        </dataItem>
        <dataItem name="VOL_MON2" oracleDatatype="number" columnOrder="40"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="TM52_VOL.VOL_MON2"
           descriptiveExpression="VOL_MON2" order="7" oracleDatatype="number"
           width="22" precision="5"/>
        </dataItem>
        <dataItem name="Per_change" datatype="vchar2" columnOrder="41"
         width="40" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor
           expression="decode ( tm52_vol.vol_mon1 , 0 , null , ( TM52_VOL.VOL_MON2 - TM52_VOL.VOL_MON1 ) / TM52_VOL.VOL_MON1 )"
           descriptiveExpression="PER_CHANGE" order="8" width="40"/>
        </dataItem>
        <dataItem name="CLASS_NO" datatype="vchar2" columnOrder="42" width="4"
         defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor
           expression="nvl ( TM52_VOL.CLASS_NO , &apos;xl25&apos; )"
           descriptiveExpression="CLASS_NO" order="9" width="4"/>
        </dataItem>
      </group>
    </dataSource>
    <formula name="CF_mon1" source="cf_mon1formula" datatype="character"
     width="20" precision="10" breakOrder="none">
      <displayInfo x="0.71875" y="3.68750" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_mon2" source="cf_mon2formula" datatype="character"
     width="20" precision="10" breakOrder="none">
      <displayInfo x="2.55188" y="3.66663" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_eff_mon" source="cf_eff_monformula" datatype="character"
     width="20" precision="10" breakOrder="none">
      <displayInfo x="3.78113" y="3.65625" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_eff_mon_before" source="cf_eff_mon_beforeformula"
     datatype="character" width="20" precision="10" breakOrder="none">
      <displayInfo x="5.00000" y="3.65625" width="1.53125" height="0.19995"/>
    </formula>
    <link name="L_1" parentGroup="G_SPEED_ROUTE" parentColumn="ROUTE_DESC1"
     childQuery="Q_2" childColumn="ROUTE_DESC" condition="eq"
     sqlClause="where"/>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  erp.erp_rep_5_2(:p_configdate,:p_ds1,:p_ds2,:p_sdate1,:p_edate1,:p_sdate2,:p_edate2,
  :p_d_unwanted,:p_d_selected,:p_date,:p_stime1,:p_etime1,:p_stime2,:p_etime2,:p_inv);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="timefmtconv">
      <textSource>
      <![CDATA[FUNCTION timeFmtConv(time_period in varchar2) RETURN varchar2 IS
l_date1 date;
l_date2 date;
begin	
	select trunc(sysdate)+substr(time_period,1,2)/24+substr(time_period,4,2)/1440 
	into l_date1 from dual;

	select trunc(sysdate)+substr(time_period,7,2)/24+substr(time_period,10,2)/1440 
	into l_date2 from dual;
	 
  return(to_char(l_date1,'hh12:mipm')||'-'||to_char(l_date2,'hh12:mipm'));
  
end;
]]>
      </textSource>
    </function>
    <function name="cf_mon1formula" returnType="character">
      <textSource>
      <![CDATA[function CF_mon1Formula return Char is
begin
  return(to_char(:p_sdate1,'Month yyyy'));
end;]]>
      </textSource>
    </function>
    <function name="cf_mon2formula" returnType="character">
      <textSource>
      <![CDATA[function CF_mon2Formula return char is
begin
    return(to_char(:p_sdate2,'Month yyyy'));
end;]]>
      </textSource>
    </function>
    <function name="cf_eff_monformula" returnType="character">
      <textSource>
      <![CDATA[function CF_eff_monFormula return char is
begin
  return(to_char(:p_date,'Month yyyy')); 
end;]]>
      </textSource>
    </function>
    <function name="cf_eff_mon_beforeformula" returnType="character">
      <textSource>
      <![CDATA[function CF_eff_mon_beforeFormula return Char is
begin
  return(to_char(add_months(:p_date,-1),'Month yyyy'));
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
  <o:Author>LTA</o:Author>
  <o:LastAuthor>CET</o:LastAuthor>
  <o:LastPrinted>2003-08-28T06:57:34Z</o:LastPrinted>
  <o:Created>2003-08-14T08:36:52Z</o:Created>
  <o:LastSaved>2003-12-10T06:25:31Z</o:LastSaved>
  <o:Company>Land Transport Authority</o:Company>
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
	text-align:center-across;}

.xl25
	{mso-style-parent:style0;
	text-align:center;
	border:.5pt solid windowtext;}

.xl26
	{mso-style-parent:style0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}

.xl27
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;}

.xl28
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;}

.xl29
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border:.5pt solid windowtext;}

.xl30
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border:.5pt solid windowtext;
	white-space:normal;}

.xl31
	{mso-style-parent:style0;
	text-align:center;}
.xl32
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;}
.xl33
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	white-space:normal;}
.xl34
	{mso-style-parent:style0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}

.xl35
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;}

.xl36
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl37
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl38
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl39
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl40
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	white-space:normal;}

.xl41
	{mso-style-parent:style0;
	text-align:center;
	border:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl42
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl43
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl44
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border:.5pt solid windowtext;
	white-space:normal;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl45
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl46
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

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
     <x:TopRowVisible>2</x:TopRowVisible>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>16</x:ActiveRow>
       <x:ActiveCol>1</x:ActiveCol>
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
  <x:WindowHeight>8085</x:WindowHeight>
  <x:WindowWidth>15180</x:WindowWidth>
  <x:WindowTopX>120</x:WindowTopX>
  <x:WindowTopY>90</x:WindowTopY>
  <x:AcceptLabelsInFormulas/>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
 <x:ExcelName>
  <x:Name>HTML_CodePage</x:Name>
  <x:Hidden/>
  <x:Formula>=1252</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Control</x:Name>
  <x:Hidden/>
  <x:Formula>={&quot;'Sheet1'!$B$11:$E$14&quot;}</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Description</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Email</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Header</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_LastUpdate</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;28/08/2003&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_LineAfter</x:Name>
  <x:Hidden/>
  <x:Formula>=FALSE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_LineBefore</x:Name>
  <x:Hidden/>
  <x:Formula>=FALSE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Name</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;Land Transport Authority&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_OBDlg2</x:Name>
  <x:Hidden/>
  <x:Formula>=TRUE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_OBDlg4</x:Name>
  <x:Hidden/>
  <x:Formula>=TRUE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_OS</x:Name>
  <x:Hidden/>
  <x:Formula>=0</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_PathFile</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;Z:\Shirleen\excel\TM5.2.htm&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Title</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;TM5&quot;</x:Formula>
 </x:ExcelName>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=735 style='border-collapse:
 collapse;table-layout:fixed;width:553pt'>
 <col width=58 style='mso-width-source:userset;mso-width-alt:2121;width:44pt'>
 <col width=216 style='mso-width-source:userset;mso-width-alt:7899;width:162pt'>
 <col width=142 style='mso-width-source:userset;mso-width-alt:5193;width:107pt'>
 <col width=80 style='mso-width-source:userset;mso-width-alt:2925;width:60pt'>
 <col width=69 style='mso-width-source:userset;mso-width-alt:2523;width:52pt'>
 <col width=170 style='mso-width-source:userset;mso-width-alt:6217;width:128pt'>
 <tr height=17 style='height:12.75pt'>
  <td height=17 width=58 style='height:12.75pt;width:44pt'></td>
  <td width=216 style='width:162pt'></td>
  <td colspan=3 class=xl27 align=center width=291 style='mso-ignore:colspan;
  width:219pt'>ERP REPORT</td>
  <td width=170 style='width:128pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td class=xl24></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=6 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl32>Summary of Rate Changes in <rw:field id="cf_eff_mon" src="cf_eff_mon"> &Field </rw:field></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=5 class=xl24 style='height:12.75pt;mso-ignore:colspan'></td>
  <td></td>
 </tr>
 <tr height=35 style='mso-height-source:userset;height:26.25pt'>
  <td height=35 style='height:26.25pt'></td>
  <td class=xl43>Time Period</td>
  <td class=xl44 width=142 style='border-left:none;width:107pt'><rw:field id="cf_eff_mon_before" src="cf_eff_mon_before"> &Field </rw:field> ERP Rates</td>
  <td colspan=2 class=xl45 width=149 style='border-right:.5pt solid black;
  width:112pt'>Recommended Change in Rates</td>
  <td class=xl44 width=170 style='border-left:none;width:128pt'>Recommended
  ERP Rates w.e.f. <rw:field id="p_date" src="p_date"> &Field </rw:field></td>
 </tr>

<rw:foreach id="g_rate_gantry" src="g_rate_gantry">

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl35 style='border-right:.5pt solid black'><rw:field id="gantry_loc_id0" src="gantry_loc"> &Field </rw:field></td>
 </tr>

<rw:foreach id="g_rate" src="g_rate">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl25 style='border-top:none'><rw:field id="time_period" src="time_period"> &Field </rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none;mso-number-format:"$0\.00"' x:num><rw:field id="rate_mon1" src="rate_mon1"> &Field </rw:field></td>
  <td colspan=2 class=xl34 style='border-right:.5pt solid black;border-left:
  none'><rw:field id="rate_change_txt" src="rate_change_txt"> &Field </rw:field></td>
  <td class=xl26 style='border-top:none;mso-number-format:"$0\.00"' x:num><rw:field id="rate_mon2" src="rate_mon2"> &Field </rw:field></td>
 </tr>
</rw:foreach>
</rw:foreach>

<rw:foreach id="g_speed_route" src="g_speed_route">

 <tr height=17 style='height:14.75pt'>
  <td height=17 style='height:14.75pt'></td>
  <td colspan=5 class=xl31 style='mso-ignore:colspan'></td>
 </tr>
 
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl40><rw:field id="route_desc1" src="route_desc1"> &Field </rw:field></td>
  <td height=17 style='height:14.75pt'></td>
 </tr>
 
 <tr height=17 style='height:14.75pt'>
  <td height=17 style='height:14.75pt'></td>
  <td colspan=5 class=xl31 style='mso-ignore:colspan'></td>
 </tr>
 
<rw:foreach id="g_vol_route" src="g_vol_route">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl32>Traffic Volumes at <rw:field id="gantry_loc_id3" src="gantry_loc1"> &Field </rw:field> </td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl24 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl42>Time Period</td>
  <td class=xl42 style='border-left:none'><rw:field id="cf_mon1" src="cf_mon1"> &Field </rw:field></td>
  <td colspan=2 class=xl46 style='border-right:.5pt solid black;border-left:
  none'><rw:field id="cf_mon2" src="cf_mon2"> &Field </rw:field></td>
  <td class=xl42 style='border-left:none'>Percentage Change</td>
 </tr>

<rw:foreach id="g_vol" src="g_vol">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=<rw:field id="class_no" src="class_no"> &Field </rw:field>> <rw:field id="time_period1" src="time_period1"> &Field </rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="vol_mon1" src="vol_mon1"> &Field </rw:field></td>
  <td colspan=2 class=xl34 style='border-right:.5pt solid black;border-left:none'><rw:field id="vol_mon2" src="vol_mon2"> &Field </rw:field></td>
  <td class=xl25 style='mso-number-format:"0\.0%"' x:num><rw:field id="per_change" src="per_change"> &Field </rw:field></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 class=xl24 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 
<tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl32>Average Speeds along
  <rw:field id="route_desc1_1" src="route_desc1"> &Field </rw:field></td>
 </tr>

<tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 class=xl24 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl42>Time Period</td>
  <td colspan=2 class=xl42 style='border-left:none'><rw:field id="cf_mon1_1" src="cf_mon1"> &Field </rw:field></td>
  <td colspan=2 class=xl42 style='border-left:none'><rw:field id="cf_mon2_1" src="cf_mon2"> &Field </rw:field></td>
 </tr>

 <rw:foreach id="g_speed" src="g_speed">

 <tr height=17 style='height:14.75pt'>
  <td height=17 style='height:14.75pt'></td>
  <td class=xl25 style='border-top:none'><rw:field id="time_period2" src="time_period2"> &Field </rw:field></td>
  <td colspan=2 class=xl25 style='border-left:none'><rw:field id="sp_mon1" src="sp_mon1"> &Field </rw:field></td>
  <td colspan=2 class=xl25 style='border-left:none'><rw:field id="sp_mon2" src="sp_mon2"> &Field </rw:field></td>
 </tr>

</rw:foreach>
</rw:foreach>

 <tr height=17 style='height:14.75pt'>
  <td height=17 style='height:14.75pt'></td>
  <td colspan=5 class=xl31 style='mso-ignore:colspan'></td>
 </tr>

 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=58 style='width:44pt'></td>
  <td width=216 style='width:162pt'></td>
  <td width=142 style='width:107pt'></td>
  <td width=80 style='width:60pt'></td>
  <td width=69 style='width:52pt'></td>
  <td width=170 style='width:128pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>












