<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EA_SPEED_REPORT" DTDVersion="9.0.2.0.10" 
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EA_SPEED_REPORT" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="STARTDATE" datatype="date" width="10" 
     initialValue="11/02/2011" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="STARTTIME" datatype="character" width="5"   
     initialValue="0600" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="DAY" datatype="character" width="7"  
     initialValue="1111111" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="HOLIDAY" datatype="number"  width="1"  
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ENDTIME" datatype="character" width="5"  
     initialValue="1800" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ENDDATE" datatype="date"  width="10"   
     initialValue="28/02/2011" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="EQUIPID" datatype="character" width="50"   
     initialValue="DET_566002"   
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="INTERVAL" datatype="number" precision="2" width="2"  
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="TYPE" datatype="character" width="3"  
     initialValue="ALL" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="FUSSION" datatype="character"  width="3"  
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="SHOWIR" datatype="number" width="1" precision="1"
     initialValue="0" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="XML_HTTPS" datatype="character"
     pluginClass="oracle.reports.plugin.datasource.xmlpds.XMLDataSourceFactory"
     width="255" defaultWidth="0" defaultHeight="0" display="no"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL TM_EA_MEASURE_SPEED.CAL_DATE, 
 TM_EA_MEASURE_SPEED.CAL_TIME, TM_EA_MEASURE_SPEED.LANE, TM_EA_MEASURE_SPEED.VAL
 FROM TM_EA_MEASURE_SPEED  
 ORDER BY TM_EA_MEASURE_SPEED.CAL_DATE asc, TM_EA_MEASURE_SPEED.CAL_TIME]]>
      </select>
      <displayInfo x="0.80212" y="0.98962" width="0.69995" height="0.19995"/>
      <group name="G_3">
        <displayInfo x="1.45007" y="1.93958" width="1.09998" height="0.43066"
        />
        <dataItem name="LANE" datatype="vchar2" columnOrder="27" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Lane">
          <dataDescriptor expression="TM_EA_MEASURE_SPEED.LANE"
           descriptiveExpression="LANE" order="4" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_2">
        <displayInfo x="1.41956" y="3.12024" width="1.16089" height="0.43066"
        />
        <dataItem name="CAL_TIME" datatype="vchar2" columnOrder="26"
         width="13" defaultWidth="140000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Time (hrs)">
          <dataDescriptor expression="TM_EA_MEASURE_SPEED.CAL_TIME"
           descriptiveExpression="CAL_TIME" order="3" width="13"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_1">
        <displayInfo x="1.39355" y="4.30090" width="1.21301" height="0.60156"
        />
        <formula name="CAL_DATE1" source="cal_date1formula"
         datatype="character" width="40" precision="10" defaultWidth="250000"
         defaultHeight="10000" columnFlags="49" breakOrder="ascending">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
      <group name="G_USERNAME1">
        <displayInfo x="1.35193" y="5.48157" width="1.29626" height="0.77246"
        />
        <dataItem name="VAL" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="250000" defaultHeight="10000"
         columnFlags="32" defaultLabel="Val" breakOrder="none">
          <dataDescriptor expression="TM_EA_MEASURE_SPEED.VAL"
           descriptiveExpression="VAL" order="5" oracleDatatype="number"
           width="22" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CAL_DATE" datatype="date" oracleDatatype="date"
         columnOrder="25" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="0" defaultLabel="Cal Date" breakOrder="none">
          <dataDescriptor expression="TM_EA_MEASURE_SPEED.CAL_DATE"
           descriptiveExpression="CAL_DATE" order="2" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select>
      <![CDATA[SELECT ALL TO_DATE(HIST_IR.START_TIME, 'dd/mm/yyyy') DISPLAY_COL1, 
TO_CHAR(HIST_IR.START_TIME, 'hh24:mi') DISPLAY_COL2, TO_CHAR(HIST_IR.END_TIME, 'hh24:mi') DISPLAY_COL3, 
HIST_IR.IR_ID, HIST_IR.TYPE, HIST_IR.UP_POINT, 
HIST_IR.DN_POINT, HIST_IR.Q_END_POINT, HIST_IR.CONGT_STATUS
FROM HIST_IR
WHERE (HIST_IR.START_TIME BETWEEN :startdate AND (:enddate+1)
 AND TO_CHAR(HIST_IR.START_TIME, 'hh24mi') BETWEEN :starttime AND :endtime
 AND :showir = 1)
ORDER BY 1, 2, 3 ]]>
      </select>
      <displayInfo x="6.63538" y="1.03125" width="0.69995" height="0.19995"/>
      <group name="G_DISPLAY_COL1">
        <displayInfo x="6.16553" y="1.66870" width="1.45251" height="1.62695"
        />
        <dataItem name="DISPLAY_COL1" datatype="date" oracleDatatype="date"
         columnOrder="30" width="9" defaultWidth="120000"
         defaultHeight="10000" columnFlags="33" defaultLabel="Date">
          <dataDescriptor
           expression="TO_DATE ( HIST_IR.START_TIME , &apos;dd/mm/yyyy&apos; )"
           descriptiveExpression="DISPLAY_COL1" order="1"
           oracleDatatype="date" width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DISPLAY_COL2" datatype="vchar2" columnOrder="31"
         width="5" defaultWidth="120000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Start Time">
          <dataDescriptor
           expression="TO_CHAR ( HIST_IR.START_TIME , &apos;hh24:mi&apos; )"
           descriptiveExpression="DISPLAY_COL2" order="2" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DISPLAY_COL3" datatype="vchar2" columnOrder="32"
         width="5" defaultWidth="120000" defaultHeight="10000"
         columnFlags="33" defaultLabel="End Time">
          <dataDescriptor
           expression="TO_CHAR ( HIST_IR.END_TIME , &apos;hh24:mi&apos; )"
           descriptiveExpression="DISPLAY_COL3" order="3" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="33"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="IR ID">
          <dataDescriptor expression="HIST_IR.IR_ID"
           descriptiveExpression="IR_ID" order="4" oracleDatatype="number"
           width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="UP_POINT" oracleDatatype="number" columnOrder="35"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Start Point">
          <dataDescriptor expression="HIST_IR.UP_POINT"
           descriptiveExpression="UP_POINT" order="6" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DN_POINT" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="End Point">
          <dataDescriptor expression="HIST_IR.DN_POINT"
           descriptiveExpression="DN_POINT" order="7" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TYPE1" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Type1">
          <dataDescriptor expression="HIST_IR.TYPE"
           descriptiveExpression="TYPE" order="5" oracleDatatype="number"
           width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="Q_END_POINT" oracleDatatype="number" columnOrder="37"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Q End Point">
          <dataDescriptor expression="HIST_IR.Q_END_POINT"
           descriptiveExpression="Q_END_POINT" order="8"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="congt_status" oracleDatatype="number" columnOrder="38"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Congt Status">
          <dataDescriptor expression="HIST_IR.CONGT_STATUS"
           descriptiveExpression="CONGT_STATUS" order="9"
           oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="IR_TYPE" source="ir_typeformula" datatype="character"
         width="20" precision="10" defaultWidth="200000" defaultHeight="10000"
         columnFlags="48" defaultLabel="Type" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="Queue" source="queueformula" datatype="number"
         width="20" precision="10" defaultWidth="150000" defaultHeight="10000"
         columnFlags="48" defaultLabel="Queue Length" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT ALL TM_EA_MEASURE_SPEED.CAL_TIME, TM_EA_MEASURE_SPEED.LANE, TM_EA_MEASURE_SPEED.VAL
FROM TM_EA_MEASURE_SPEED
WHERE (TM_EA_MEASURE_SPEED.CAL_DATE IS NULL 
 AND :type = 'ONE')
ORDER BY TM_EA_MEASURE_SPEED.CAL_TIME ]]>
      </select>
      <displayInfo x="3.68750" y="1.04175" width="0.69995" height="0.19995"/>
      <group name="G_6">
        <displayInfo x="3.92920" y="1.83545" width="1.09998" height="0.43066"
        />
        <dataItem name="CAL_TIME1" datatype="vchar2" columnOrder="41"
         width="13" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Time (hrs)">
          <dataDescriptor expression="TM_EA_MEASURE_SPEED.CAL_TIME"
           descriptiveExpression="CAL_TIME" order="1" width="13"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_5">
        <displayInfo x="3.87781" y="2.67236" width="1.22339" height="0.60156"
        />
        <formula name="Lane2" source="lane2formula" datatype="character"
         width="50" precision="10" defaultWidth="100000" defaultHeight="10000"
         columnFlags="17" defaultLabel="Lane " breakOrder="ascending">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
      <group name="G_USERNAME2">
        <displayInfo x="3.76257" y="3.98840" width="1.09998" height="0.60156"
        />
        <dataItem name="VAL1" oracleDatatype="number" columnOrder="43"
         width="22" defaultWidth="20000" defaultHeight="10000"
         columnFlags="32" defaultLabel="Val1" breakOrder="none">
          <dataDescriptor expression="TM_EA_MEASURE_SPEED.VAL"
           descriptiveExpression="VAL" order="3" oracleDatatype="number"
           width="22" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LANE1" datatype="vchar2" columnOrder="42" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Lane">
          <dataDescriptor expression="TM_EA_MEASURE_SPEED.LANE"
           descriptiveExpression="LANE" order="2" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <crossProduct name="G_4">
      <displayInfo x="1.09363" y="2.82031" width="1.81287" height="2.13965"/>
      <dimension>
        <group name="G_2"/>
      </dimension>
      <dimension>
        <group name="G_1"/>
      </dimension>
    </crossProduct>
    <crossProduct name="G_8">
      <xmlSettings xmlTag="G_7" OuterXmlTag="LIST_G_7"/>
      <displayInfo x="3.56750" y="1.53552" width="1.82324" height="2.13965"/>
      <dimension>
        <group name="G_5"/>
      </dimension>
      <dimension>
        <group name="G_6"/>
      </dimension>
    </crossProduct>
    <formula name="TITLE_INTERVAL" source="cf_1formula" datatype="character"
     width="40" precision="40" defaultWidth="90000" defaultHeight="10000"
     columnFlags="48" breakOrder="none">
      <displayInfo x="5.17712" y="4.79163" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_STARTTIME" source="title_timeformula"
     datatype="character" width="40" precision="100" defaultWidth="90000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="5.19788" y="5.21875" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_DET" source="cf_1formula0018" datatype="character"
     width="250" precision="250" defaultWidth="90000" defaultHeight="10000"
     columnFlags="48" breakOrder="none">
      <displayInfo x="6.23962" y="4.78125" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_ENDDATE" source="title_enddateformula"
     datatype="character" width="40" precision="40" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="6.31250" y="5.21875" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_STARTDATE" source="title_rangeformula"
     datatype="character" width="40" precision="100" defaultWidth="90000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="7.42712" y="4.76038" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_ENDTIME" source="title_endtimeformula"
     datatype="character" width="42" precision="40" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="7.45837" y="5.22913" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  sp_ea_speed(:equipid,:startdate,:enddate,:starttime,:endtime,:day,:holiday,:interval,:type,:fussion);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cal_date1formula" returnType="character">
      <textSource>
      <![CDATA[function CAL_DATE1Formula return Char is
begin
  if :cal_date is null then
  	if :fussion='AVG' then
  		return 'Average';
  	elsif :fussion='15' then
  		return '15th Percentile';
  	elsif :fussion='85' then
  		return '85th Percentile';
  	end if;
  else
  	return ' '||to_char(:cal_date);
  end if;		  		
end;]]>
      </textSource>
    </function>
    <function name="ir_typeformula" returnType="character">
      <textSource>
      <![CDATA[function IR_TYPEFormula return Char is
begin
  if :type1=0 then
  	return 'Accident';
  elsif :type1=1 then
  	return 'Road Works';
  elsif :type1=3 then
  	return 'Vehicle Breakdown';
  elsif :type1=5 then
  	return 'Obstacles';
  elsif :type1=8 then
  	return 'Heavy Traffic';
  elsif :type1=14 then
  	return 'Unattended Vehicle';
  else
  	return 'Unknown';
  end if;
end;]]>
      </textSource>
    </function>
    <function name="queueformula" returnType="number">
      <textSource>
      <![CDATA[function QueueFormula return Number is
begin
  if :congt_status=0 then
  	return 0;
  else
  	return abs(:q_end_point-:dn_point);
  end if;
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula" returnType="character">
      <textSource>
      <![CDATA[function CF_1Formula return char is
begin		
  	return ('Interval:'||to_char(:interval)||' mins');
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula0018" returnType="character">
      <textSource>
      <![CDATA[function CF_1FORMULA0018 return char is
begin
  return 'Equipment: '||:equipid;
end;]]>
      </textSource>
    </function>
    <function name="title_rangeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_RANGEFormula return char is
begin
  return 'Start Date: '||to_char(:startdate,'DD/MM/YYYY');
end;]]>
      </textSource>
    </function>
    <function name="title_timeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_TIMEFormula return char is
begin
  return 'Start Time: '||substr(:starttime,1,2)||':'||substr(:starttime,3,4);
end;]]>
      </textSource>
    </function>
    <function name="title_enddateformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_ENDDATEFormula return Char is
begin
  return 'End Date: '||to_char(:enddate,'DD/MM/YYYY');
end;]]>
      </textSource>
    </function>
    <function name="title_endtimeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_ENDTIMEFormula return Char is
begin
  return 'End Time: '||substr(:endtime,1,2)||':'||substr(:endtime,3,4);
end;]]>
      </textSource>
    </function>
    <function name="lane2formula" returnType="character">
      <textSource>
      <![CDATA[function Lane2Formula return Char is
begin
  return 'Lane '||:lane1;
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate versionFlags2="0"
   templateName="" />
  <reportWebSettings>
  <![CDATA[]]>
  </reportWebSettings>
</report>
</rw:objects>

<html xmlns:o="urn:schemas-microsoft-com:office:office" 
xmlns:x="urn:schemas-microsoft-com:office:excel" 
xmlns="http://www.w3.org/TR/REC-html40">

<head >
<meta http-equiv=Content-Type content="text/html; charset=windows-1252">
<meta name=ProgId content=Excel.Sheet>
<meta name=GENERATOR content="Microsoft Excel 9">
<!--
<link rel=File-List href="./EA_Speed_files/filelist.xml">
<link rel=Edit-Time-Data href="./EA_Speed_files/editdata.mso">
<link rel=OLE-Object-Data href="./EA_Speed_files/oledata.mso">
-->
<style>
<!--  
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

.x124
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-protection:unlocked visible;}

.x125
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-pattern:auto none;
	white-space:normal;
	mso-protection:unlocked visible;}

.x128
	{mso-style-parent:style0;
	mso-number-format:"0\#\#00";
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}

.x134
	{mso-style-parent:style0;
    mso-number-format:"d\\-mmm\\-yy";
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-pattern:auto none;
	white-space:normal;
	mso-protection:unlocked visible;}

.x440
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
    mso-number-format:"0\.00_ ";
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

<body>
<h3><center>EMAS Arterial Speed Report</center></h3>




</body>
</html>


</rw:report> 

