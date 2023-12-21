<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel;" %>

<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="WSV_RAW_RPT" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="WSV_RAW_RPT" xmlPrologType="text">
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
    <userParameter name="ENDTIME" datatype="character" width="40"
     initialValue="1800" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="TYPE" datatype="character" width="3" precision="10"
     initialValue="ONE" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="INTERVAL" datatype="number" width="2" precision="10"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="EQUIPID" datatype="character" width="50"
     precision="50" initialValue="DET_566002" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="LOCDESC" datatype="character" width="200"
     precision="250" initialValue=" " defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_LANE" datatype="character" precision="10"
     initialValue="ALL" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="XML_HTTPS" datatype="character"
     pluginClass="oracle.reports.plugin.datasource.xmlpds.XMLDataSourceFactory"
     width="255" defaultWidth="0" defaultHeight="0" display="no"/>
    <dataSource name="Q_1">
      <select canParse="no">
      <![CDATA[SELECT decode(:p_lane,'ALL','ALL',lane_id) as lane_id,  trunc(date_time) cal_date, 
               (case when (floor(to_char(date_time, 'MI')/:INTERVAL + 1)*:INTERVAL) = 60 then  
substr(to_char(date_time, 'HH24')||':'||(floor(to_char(date_time, 'MI')/:INTERVAL)*:INTERVAL)||'0',1,5)
               ||'-'||substr(to_char(date_time + (1/24), 'HH24')||':00',1,5) 
               else 
substr(to_char(date_time, 'HH24')||':'||decode((floor(to_char(date_time, 'MI')/:INTERVAL)*:INTERVAL),'5','0'||(floor(to_char(date_time, 'MI')/:INTERVAL)*:INTERVAL),(floor(to_char(date_time, 'MI')/:INTERVAL)*:INTERVAL)||'0'),1,5)
               ||'-'||substr(to_char(date_time, 'HH24')||':'||decode((floor(to_char(date_time, 'MI')/:INTERVAL + 1)*:INTERVAL),'5','0'||(floor(to_char(date_time, 'MI')/:INTERVAL + 1)*:INTERVAL),(floor(to_char(date_time, 'MI')/:INTERVAL + 1)*:INTERVAL)||'0'),1,5)                        
               end) cal_time,
               (case when :TYPE = 'S' then round(AVG(speed),2) 
               when :TYPE = 'O' then round(AVG(occupancy),2) 
               when :TYPE = 'H' then round(AVG(headway),2) 
               when :TYPE = 'V' then round((AVG(volume) * (:INTERVAL/60)))     
               end) val    
        FROM HIST_ST_TRAFFIC_MEASURE a, (select link_id from st_equip_mapping where equip_id=:EQUIPID) b  
        WHERE   a.link_id = b.link_id 
                and (date_time >= :STARTDATE and date_time < (:ENDDATE + 1))       
                and TO_CHAR(date_time,'hh24mi') >= :STARTTIME and TO_CHAR(date_time,'hh24mi') < :ENDTIME   
                and ((:p_lane = 'ALL' and lane_id = -99) or 
                (:p_lane = 'ONE' and lane_id <> -99))    
        GROUP BY decode(:p_lane,'ALL','ALL',lane_id) , trunc(date_time),(case when (floor(to_char(date_time, 'MI')/:INTERVAL + 1)*:INTERVAL) = 60 then  
substr(to_char(date_time, 'HH24')||':'||(floor(to_char(date_time, 'MI')/:INTERVAL)*:INTERVAL)||'0',1,5)
               ||'-'||substr(to_char(date_time + (1/24), 'HH24')||':00',1,5) 
               else 
substr(to_char(date_time, 'HH24')||':'||decode((floor(to_char(date_time, 'MI')/:INTERVAL)*:INTERVAL),'5','0'||(floor(to_char(date_time, 'MI')/:INTERVAL)*:INTERVAL),(floor(to_char(date_time, 'MI')/:INTERVAL)*:INTERVAL)||'0'),1,5)
               ||'-'||substr(to_char(date_time, 'HH24')||':'||decode((floor(to_char(date_time, 'MI')/:INTERVAL + 1)*:INTERVAL),'5','0'||(floor(to_char(date_time, 'MI')/:INTERVAL + 1)*:INTERVAL),(floor(to_char(date_time, 'MI')/:INTERVAL + 1)*:INTERVAL)||'0'),1,5)                         
               end)   ]]>
      </select>
      <displayInfo x="0.98962" y="0.63538" width="0.69995" height="0.19995"/>
      <group name="G_3">
        <displayInfo x="0.81470" y="1.16870" width="1.09998" height="0.60156"
        />
        <dataItem name="LANE_ID" datatype="vchar2" columnOrder="24" width="40"
         defaultWidth="100000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Lane Id">
          <dataDescriptor expression="LANE_ID" descriptiveExpression="LANE_ID"
           order="1" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_lanedesc" source="cf_lanedescformula"
         datatype="character" width="20" precision="10" defaultWidth="0"
         defaultHeight="0" columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
      <group name="G_2">
        <displayInfo x="0.89856" y="2.77625" width="1.16089" height="0.43066"
        />
        <dataItem name="CAL_TIME" datatype="vchar2" columnOrder="22"
         width="11" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Cal Time">
          <dataDescriptor expression="CAL_TIME"
           descriptiveExpression="CAL_TIME" order="3" width="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_1">
        <displayInfo x="0.88306" y="3.56116" width="1.21301" height="0.43066"
        />
        <dataItem name="CAL_DATE" datatype="date" oracleDatatype="date"
         columnOrder="21" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Cal Date">
          <dataDescriptor expression="CAL_DATE"
           descriptiveExpression="CAL_DATE" order="2" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_CAL_DATE">
        <displayInfo x="0.88757" y="4.49182" width="1.09998" height="0.43066"
        />
        <dataItem name="VAL" oracleDatatype="number" columnOrder="23"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="0"
         defaultLabel="Val" breakOrder="none">
          <dataDescriptor expression="VAL" descriptiveExpression="VAL"
           order="4" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <crossProduct name="G_4">
      <displayInfo x="0.58313" y="2.08057" width="1.81287" height="2.13965"/>
      <dimension>
        <group name="G_2"/>
      </dimension>
      <dimension>
        <group name="G_1"/>
      </dimension>
      <summary name="SumVAL" source="VAL" function="sum" width="22"
       precision="38" reset="G_1" compute="report" defaultWidth="90000"
       defaultHeight="10000" columnFlags="552" defaultLabel="Sumval"
       productOrder="G_2 G_1">
        <displayInfo x="0.00000" y="0.00000" width="0.00000" height="0.00000"
        />
      </summary>
    </crossProduct>
    <formula name="TITLE_STARTDATE" source="title_startdateformula"
     datatype="character" width="40" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="0.02087" y="0.29163" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_ENDDATE" source="title_enddateformula"
     datatype="character" width="40" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="0.85413" y="0.29175" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_STARTTIME" source="title_starttimeformula"
     datatype="character" width="30" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="1.65625" y="0.29163" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_ENDTIME" source="title_endtimeformula"
     datatype="character" width="30" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="2.46875" y="0.29163" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_INTERVAL" source="title_intervalformula"
     datatype="character" width="30" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="3.27087" y="0.28125" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_EQT" source="title_eqtformula" datatype="character"
     width="250" precision="250" defaultWidth="100000" defaultHeight="10000"
     columnFlags="48" breakOrder="none">
      <displayInfo x="4.08337" y="0.28125" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_TYP" source="title_typeformula" datatype="character"
     width="30" precision="250" defaultWidth="100000" defaultHeight="10000"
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
begin
  return 'End Time: '||substr(:endtime,1,2)||':'||substr(:endtime,3,4);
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
  return 'Equipment: '||:EQUIPID||' - '||:locdesc;
end;]]>
      </textSource>
    </function>
    <function name="title_typeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_TYPEFormula return Char is
begin
  if :type = 'S' then
		return '- Speed Report';   
  	elsif :type = 'O' then 
  		return '- Occupancy Report'; 
  	elsif :type = 'V' then
  		return '- Volume Report'; 
  	elsif :type = 'H' then
  		return '- Headway Report'; 
  else
  	return ' ';
  end if;		  		
end;]]>
      </textSource>
    </function>
    <function name="cf_lanedescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_lanedescFormula return Char is
lanedesc char(20);
begin
	lanedesc:='';
	if (:lane_id = 'ALL') then 
		lanedesc := '';
	else
		lanedesc := 'Lane '||:lane_id;
	end if;
  return(lanedesc);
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
<link rel=File-List href="./WSV_RAW_DATA_files/filelist.xml">
<link rel=Edit-Time-Data href="./WSV_RAW_DATA_files/editdata.mso">
<link rel=OLE-Object-Data href="./WSV_RAW_DATA_fiels/oledata.mso">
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
	mso-protection:unlocked visible;}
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
<h3>WSV Raw Data <rw:field id="F_TITLE_REPORT" src="TITLE_TYP" nullValue="&nbsp;"> &Field </rw:field></h3>
<table>
<tr>
 <th>  <rw:field id="F_TITLE_STARTDATE" src="TITLE_STARTDATE" nullValue="&nbsp;"> &Field </rw:field></th>
 <th>  <rw:field id="F_TITLE_ENDDATE" src="TITLE_ENDDATE" nullValue="&nbsp;"> &Field </rw:field></th>
</tr>
<tr> 
 <th>  <rw:field id="F_TITLE_STARTTIME" src="TITLE_STARTTIME" nullValue="&nbsp;"> &Field </rw:field></th>
 <th>  <rw:field id="F_TITLE_ENDTIME" src="TITLE_ENDTIME" nullValue="&nbsp;"> &Field </rw:field></th>
</tr> 
<tr> 
 <th>  <rw:field id="F_TITLE_INTERVAL" src="TITLE_INTERVAL" nullValue="&nbsp;"> &Field </rw:field></th>
</tr>
<tr> 
 <th>  <rw:field id="F_TITLE_EQT" src="TITLE_EQT" nullValue="&nbsp;"> &Field </rw:field></th>
</tr>
</table>

<br>
<rw:foreach id="RG3lane" src="G_3">
<thead>
<th>
<rw:field id="F_lanedesc" src="CF_lanedesc"> &Field </rw:field> 
</th>
</thead>
<table border="1">
 <tr>
  <td class=x125 x:str> Time (hrs) </td>
  <rw:foreach id="RG11311" src="G_1">
   <td class=x134 x:str><rw:field id="FCALDATE131" src="CAL_DATE" breakLevel="RG11311" breakValue="&nbsp;"> &Field </rw:field></td>
  </rw:foreach>
 </tr>
 <!-- Body -->
 <rw:foreach id="RG21313" src="G_2">
  <tr>
   <td class=x125 x:str <rw:id id="HFCALTIME131" breakLevel="RG21313" asArray="yes"/>>
   <rw:field id="FCALTIME131" src="CAL_TIME" breakLevel="RG21313" breakValue="&nbsp;"> &Field </rw:field></td>
   <rw:foreach id="RG11314" src="G_1">
    <td valign="top">
     <table border="1">
	 <%int cnt=0;%>
      <rw:foreach id="RGUSERNAME11314" src="G_CAL_DATE">
		<%cnt=1;%>
       <tr>
        <td class=x440 x:num><rw:field id="FVAL131" src="VAL" nullValue="&nbsp;"> &Field </rw:field></td>
       </tr>
      </rw:foreach>
	  <%if(cnt==0){%>
		<td class=x125 >&nbsp;</td>
	  <%}%>	
     </table>
    </td>
   </rw:foreach>
  </tr>
 </rw:foreach>
</table>
</rw:foreach>

</body>
</html>

</rw:report> 

