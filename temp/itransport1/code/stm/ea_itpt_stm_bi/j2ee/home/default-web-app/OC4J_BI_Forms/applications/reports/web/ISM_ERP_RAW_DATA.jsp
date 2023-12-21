<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel;" %>
<%
String token = (request.getParameter("token") == null) ? "00001" : request.getParameter("token");
javax.servlet.http.Cookie cookie = new javax.servlet.http.Cookie("fileDownloadToken", token);
cookie.setPath("/");
response.addCookie(cookie);
%>
<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="ERP_RAW_RPT" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="ERP_RAW_RPT" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="STARTDATE" datatype="date" width="40"
     initialValue="01/02/2011" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="ENDDATE" datatype="date" width="40"
     initialValue="28/02/2011" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="STARTTIME" datatype="character" width="5"
     initialValue="0600" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ENDTIME" datatype="character" width="5"
     initialValue="1800" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="typespeed" datatype="character" width="1"
     precision="1" initialValue="S" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="typeocc" datatype="character" width="1" precision="1"
     initialValue="O" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="typevol" datatype="character" width="1" precision="1"
     initialValue="V" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="INTERVAL" datatype="number" width="2" precision="10"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="EQUIPID" datatype="number" width="50" precision="20"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="LOCDESC" datatype="character" width="250"
     precision="250" initialValue=" " defaultWidth="0" defaultHeight="0"/>
    <userParameter name="XML_HTTPS" datatype="character"
     pluginClass="oracle.reports.plugin.datasource.xmlpds.XMLDataSourceFactory"
     width="255" defaultWidth="0" defaultHeight="0" display="no"/>
    <dataSource name="Q_1">
      <select canParse="no">
      <![CDATA[  SELECT cal_date, (case when substr(cal_time,9,5)='00:00' then substr(cal_time,1,8)||'24:00' else cal_time end) cal_time,   
               (case when :typespeed = 'S' then round(AVG(speed),2) else null end) valspeed, 
               (case when :typeocc = 'O' then round(AVG(occ),2) else null end) valocc, 
               (case when :typevol = 'V' then round((AVG(vol)/60)*:INTERVAL) else null end) valvol     	   
				FROM (SELECT (case when to_char(date_time,'hh24mi') ='0000' then trunc(date_time-1/1440) else trunc(date_time) end) cal_date, 
	(case when to_char(date_time,'mi') ='00' then   
	substr(to_char(date_time-1/1440, 'HH24')||':'||decode((floor(to_char(date_time-1/1440, 'MI')/:INTERVAL)*:INTERVAL),'5','0'||(floor(to_char(date_time-1/1440, 'MI')/:INTERVAL)*:INTERVAL),(floor(to_char(date_time-1/1440, 'MI')/:INTERVAL)*:INTERVAL)||'0'),1,5)
				   ||' - '||to_char(date_time, 'HH24')||':00'                          
				   else 
	substr(to_char(date_time, 'HH24')||':'||decode((floor(to_char(date_time-1/1440, 'MI')/:INTERVAL)*:INTERVAL),'5','0'||(floor(to_char(date_time-1/1440, 'MI')/:INTERVAL)*:INTERVAL),(floor(to_char(date_time-1/1440, 'MI')/:INTERVAL)*:INTERVAL)||'0'),1,5)
				   ||' - '||substr(to_char(date_time+(:INTERVAL-1)/1440, 'HH24')||':'||decode((floor(to_char(date_time+(:INTERVAL-1)/1440, 'MI')/:INTERVAL)*:INTERVAL),'5','0'||(floor(to_char(date_time+(:INTERVAL-1)/1440, 'MI')/:INTERVAL)*:INTERVAL),(floor(to_char(date_time+(:INTERVAL-1)/1440, 'MI')/:INTERVAL)*:INTERVAL)||'0'),1,5)                         
				   end) cal_time,speed,occ,vol     
        FROM HIST_ERP_TRAFFIC_MEASURE a, (select link_id from erp_link_mapping where os_id=:EQUIPID) b   
        WHERE   a.link_id = b.link_id 
                and (date_time > :STARTDATE and date_time <= (:ENDDATE + 1))        				
                and ((substr(:ENDTIME,1,4)='2400' and (TO_CHAR(date_time,'hh24mi')='0000' or TO_CHAR(date_time,'hh24mi') > :STARTTIME)) or  
				(substr(:ENDTIME,1,4)<>'2400' and TO_CHAR(date_time,'hh24mi') > :STARTTIME)) 
				and TO_CHAR(date_time,'hh24mi') <= :ENDTIME  								
				) A  GROUP BY A.cal_date, A.cal_time ORDER BY 1, 2   ]]>
      </select>
      <displayInfo x="0.76978" y="1.14587" width="0.69995" height="0.19995"/>
      <group name="G_2">
        <displayInfo x="0.56458" y="2.59839" width="1.16089" height="0.43066"
        />
        <dataItem name="CAL_TIME" datatype="vchar2" columnOrder="23"
         width="13" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Time (hrs)">
          <dataDescriptor expression="CAL_TIME"
           descriptiveExpression="CAL_TIME" order="2" width="13"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_1">
        <displayInfo x="0.51782" y="3.17493" width="1.21301" height="0.43066"
        />
        <dataItem name="CAL_DATE" datatype="date" oracleDatatype="date"
         columnOrder="22" width="9" defaultWidth="100000"
         defaultHeight="10000" columnFlags="33" defaultLabel="Cal Date">
          <dataDescriptor expression="CAL_DATE"
           descriptiveExpression="CAL_DATE" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_USERNAME1">
        <displayInfo x="0.48669" y="4.11609" width="1.29626" height="0.77246"
        />
        <dataItem name="valspeed" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="50000" defaultHeight="10000"
         columnFlags="32" defaultLabel="valspeed" breakOrder="none">
          <dataDescriptor expression="VALSPEED"
           descriptiveExpression="VALSPEED" order="3" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="valocc" oracleDatatype="number" columnOrder="25"
         width="22" defaultWidth="50000" defaultHeight="10000"
         columnFlags="32" defaultLabel="valocc" breakOrder="none">
          <dataDescriptor expression="VALOCC" descriptiveExpression="VALOCC"
           order="4" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="valvol" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="50000" defaultHeight="10000"
         columnFlags="32" defaultLabel="valvol" breakOrder="none">
          <dataDescriptor expression="VALVOL" descriptiveExpression="VALVOL"
           order="5" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <crossProduct name="G_4">
      <xmlSettings xmlTag="G_2" OuterXmlTag="LIST_G_2"/>
      <displayInfo x="0.21790" y="1.69434" width="1.81287" height="2.13965"/>
      <dimension>
        <group name="G_1"/>
      </dimension>
      <dimension>
        <group name="G_2"/>
      </dimension>
      <summary name="AvgVALPerCAL_TIME" source="valspeed" function="average"
       width="22" scale="-127" reset="G_2" compute="report"
       defaultWidth="50000" defaultHeight="10000" columnFlags="552"
       defaultLabel="Average" productOrder="G_2">
        <displayInfo x="0.00000" y="0.00000" width="0.00000" height="0.00000"
        />
      </summary>
      <summary name="SumVALPerCAL_TIME" source="valspeed" function="sum"
       width="22" scale="-127" reset="G_2" compute="report"
       defaultWidth="50000" defaultHeight="10000" columnFlags="552"
       defaultLabel="Total" productOrder="G_2">
        <displayInfo x="0.00000" y="0.00000" width="0.00000" height="0.00000"
        />
      </summary>
      <summary name="AvgVALPerCAL_DATE" source="valspeed" function="average"
       width="22" scale="-127" reset="G_1" compute="report"
       defaultWidth="20000" defaultHeight="10000" columnFlags="520"
       defaultLabel="Average:" productOrder="G_1">
        <displayInfo x="0.00000" y="0.00000" width="0.00000" height="0.00000"
        />
      </summary>
      <summary name="SumVALPerCAL_DATE" source="valspeed" function="sum"
       width="22" scale="-127" reset="G_1" compute="report"
       defaultWidth="20000" defaultHeight="10000" columnFlags="520"
       defaultLabel="Total:" productOrder="G_1">
        <displayInfo x="0.00000" y="0.00000" width="0.00000" height="0.00000"
        />
      </summary>
    </crossProduct>
    <formula name="TITLE_STARTDATE" source="title_startdateformula"
     datatype="character" width="40" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="0.02087" y="0.29163" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="AvgVALPerReport" source="valspeed" function="average"
     width="22" scale="-127" reset="report" compute="report"
     defaultWidth="20000" defaultHeight="10000" columnFlags="520"
     defaultLabel="Average:">
      <displayInfo x="0.06250" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="TITLE_ENDDATE" source="title_enddateformula"
     datatype="character" width="40" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="0.85413" y="0.29175" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="SumVALPerReport" source="valspeed" function="sum"
     width="22" scale="-127" reset="report" compute="report"
     defaultWidth="20000" defaultHeight="10000" columnFlags="520"
     defaultLabel="Total:">
      <displayInfo x="0.93542" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="TITLE_STARTTIME" source="title_starttimeformula"
     datatype="character" width="30" precision="30" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="1.65625" y="0.29163" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_ENDTIME" source="title_endtimeformula"
     datatype="character" width="30" precision="30" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="2.46875" y="0.29163" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_INTERVAL" source="title_intervalformula"
     datatype="character" width="30" precision="30" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="3.27087" y="0.28125" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_EQT" source="title_eqtformula" datatype="character"
     width="250" precision="250" defaultWidth="100000" defaultHeight="10000"
     columnFlags="48" breakOrder="none">
      <displayInfo x="4.08337" y="0.28125" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_TYP" source="title_typeformula" datatype="character"
     width="250" precision="250" defaultWidth="100000" defaultHeight="10000"
     columnFlags="48" breakOrder="none">
      <displayInfo x="4.08337" y="0.28125" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  --sp_WSV_avg_occ(:username,:equipid,:startdate,:enddate,:starttime,:endtime,:day,:holiday,:interval,:type);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="title_startdateformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_STARTDATEFormula return Char is
begin
  return 'Start Date: '||to_char(:startdate,'DD/MM/YYYY');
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
    <function name="title_starttimeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_STARTTIMEFormula return Char is
begin
  return 'Start Time: '||substr(:starttime,1,2)||':'||substr(:starttime,3,4);
end;]]>
      </textSource>
    </function>
    <function name="title_endtimeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_ENDTIMEFormula return Char is
	  endt char(30);
begin 
	select 'End Time: '||decode(:endtime,'2360','24:00',substr(:endtime,1,2)||':'||substr(:endtime,3,4)) into endt from dual;
  return endt;
end;]]>
      </textSource>
    </function>
    <function name="title_intervalformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_INTERVALFormula return Char is
begin
  return 'Interval: '||:interval||' mins';
end;]]>
      </textSource>
    </function>
    <function name="title_eqtformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_EQTFormula return Char is
begin
  return 'Gantry ID: '||:EQUIPID||' - '||:locdesc;
end;]]>
      </textSource>
    </function>
    <function name="title_typeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_TYPEFormula return Char is 
	  typedesc char(250);
begin
	typedesc := '';
	select decode(:typespeed,'S','Speed,','')||decode(:typeocc,'O','Occupancy,','')
	||decode(:typevol,'V','Volume,','') into typedesc from dual; 
	select 'Types: '||substr(typedesc,1,length(trim(typedesc))-1) into typedesc from dual;
  return typedesc; 	  		
end;]]>
      </textSource>
    </function>
  </programUnits>
  <colorPalette>
    <color index="190" displayName="TextColor" value="#336699"/>
    <color index="191" displayName="TableHeading" value="#cccc99"/>
    <color index="192" displayName="TableCell" value="#f7f7e7"/>
    <color index="193" displayName="Totals" value="#ffffcc"/>
  </colorPalette>
  <reportPrivate defaultReportType="matrixBreak" versionFlags2="0"
   templateName=""/>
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
<meta name=GENERATOR content="Microsoft Excel 9"/>
<!--
<link rel=File-List href="./ERP_RAW_DATA_files/filelist.xml">
<link rel=Edit-Time-Data href="./ERP_RAW_DATA_files/editdata.mso">
<link rel=OLE-Object-Data href="./ERP_RAW_DATA_fiels/oledata.mso">
-->
<style>
<!--  table  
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

.xl24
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
    mso-number-format:"dd\\-mmm\\-yy";
	font-family:Arial, sans-serif;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;   
	mso-protection:unlocked visible;
        background:#FFFFB3;
        mso-pattern:auto none;}
.x440
	{mso-style-parent:style0;
	mso-number-format:"0\.00_ ";
	font-family:Arial, sans-serif;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;   
	mso-protection:unlocked visible;}
.x441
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
     <x:DefaultRowHeight>204</x:DefaultRowHeight>
     <x:Print>
      <x:ValidPrinterInfo/>
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>9</x:ActiveRow>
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
     <x:DefaultRowHeight>264</x:DefaultRowHeight>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
   <x:ExcelWorksheet>
    <x:Name>Sheet3</x:Name>
    <x:WorksheetOptions>
     <x:DefaultRowHeight>264</x:DefaultRowHeight>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>7512</x:WindowHeight>
  <x:WindowWidth>11328</x:WindowWidth>
  <x:WindowTopX>480</x:WindowTopX>
  <x:WindowTopY>72</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>

</xml><![endif]-->

</head>
<body>
<table><tr><td class="xl24"><b>ERP Raw Traffic Data Report</b></td></tr></table>
<table><tr><td>&nbsp;</td></tr></table>
<table>
<tr>
 <td>  <rw:field id="F_TITLE_STARTDATE" src="TITLE_STARTDATE" nullValue="&nbsp;"> &Field </rw:field></td>
 <td>  <rw:field id="F_TITLE_ENDDATE" src="TITLE_ENDDATE" nullValue="&nbsp;"> &Field </rw:field></td>
</tr>
<tr> 
 <td>  <rw:field id="F_TITLE_STARTTIME" src="TITLE_STARTTIME" nullValue="&nbsp;"> &Field </rw:field></td>
 <td>  <rw:field id="F_TITLE_ENDTIME" src="TITLE_ENDTIME" nullValue="&nbsp;"> &Field </rw:field></td>
</tr> 
<tr> 
 <td>  <rw:field id="F_TITLE_INTERVAL" src="TITLE_INTERVAL" nullValue="&nbsp;"> &Field </rw:field></td>
</tr>
<tr> 
 <td>  <rw:field id="F_TITLE_EQT" src="TITLE_EQT" nullValue="&nbsp;"> &Field </rw:field></td>
</tr>
<tr> 
 <td>  <rw:field id="F_TITLE_REPORT" src="TITLE_TYP" nullValue="&nbsp;"> &Field </rw:field></td>
</tr>
</table>


<table><tr><td>&nbsp;</td></tr></table>

<table border="1">

    <rw:foreach id="RG11311" src="G_1">

        <tr>

            <td rowspan="2" class="x125" x:str>
                <b> Time (hrs) </b>
            </td>

            <td colspan="3" class="x134" x:str> 
                <b><rw:field id="FCALDATE131" src="CAL_DATE" breakLevel="RG11311" breakValue="&nbsp;"> &Field </rw:field></b>
            </td>

        </tr>

        <tr>
            <% if(request.getParameter("typespeed").equals("S")){%>
                <td class="x125" x:str><b> Speed </b></td>
            <%} if(request.getParameter("typeocc").equals("O")){%>
                <td class="x125" x:str><b> Occupancy </b></td>
            <%} if(request.getParameter("typevol").equals("V")){%>
                <td class="x125" x:str><b> Total Vehicle Count </b></td>
            <%}%>
        </tr>

        <rw:foreach id="RG21313" src="G_2">
            <tr>
                <td class="x125" x:str  
                    <rw:id id="HFCALTIME131" breakLevel="RG21313" asArray="yes"/>>
                    <rw:field id="FCALTIME131" src="CAL_TIME" breakLevel="RG21313" breakValue="&nbsp;"> &Field </rw:field>
                </td>

                <%int cnt=0;%>

                <rw:foreach id="RGUSERNAME11314" src="G_USERNAME1">
                    <%cnt=1;%>

                        <% if (request.getParameter("typespeed").equals("S")){%>
                            <td class="x440" x:num> 
                                <rw:field id="valspeed" src="valspeed" nullValue="&nbsp;"> &Field </rw:field> 
                            </td>
                        <%} if (request.getParameter("typeocc").equals("O")){%>
                            <td class="x440" x:num> 
                                <rw:field id="valocc" src="valocc" nullValue="&nbsp;"> &Field </rw:field> 
                            </td>
                        <%} if (request.getParameter("typevol").equals("V")){%>
                            <td class="x441" x:num> 
                                <rw:field id="valvol" src="valvol" nullValue="&nbsp;"> &Field </rw:field> 
                            </td>
                        <%}%>

                </rw:foreach>

                    <%if(cnt==0){%>

                        <%if(request.getParameter("typespeed").equals("S")){%>
                            <td class="x125" >&nbsp;</td>
                        <%} if(request.getParameter("typeocc").equals("O")){%>
                            <td class="x125" >&nbsp;</td>
                        <%} if(request.getParameter("typevol").equals("V")){%>
                            <td class="x125" >&nbsp;</td>
                        <%}%>

                    <%}%>	

            </tr>

        </rw:foreach>

        <tr><td></td></tr>

    </rw:foreach>

</table>

</body>
</html>

</rw:report> 

                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     