<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="TECH_READING_ALARM" DTDVersion="9.0.2.0.10">
  <xmlSettings xmlTag="TECH_READING_ALARM" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SELECTEDDATE" datatype="date" width="40"
     inputMask="dd/mm/yyyy" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT A.EQUIP_ID,  A.alarm_type,
TO_CHAR(TRUNC(A.DATE_TIME,'MI'),'DD-MON-YYYY HH24:MI') register_time, 
TO_CHAR(TRUNC(A.END_TIME,'MI'),'DD-MON-YYYY HH24:MI') rectify_time,
Lpad(trunc(ROUND((TRUNC(A.END_TIME,'MI')-TRUNC(A.DATE_TIME,'MI'))*1440)/60),2,0)||':'||
Lpad(ROUND((TRUNC(A.END_TIME,'MI')-TRUNC(A.DATE_TIME,'MI'))*1440)-
trunc(ROUND((TRUNC(A.END_TIME,'MI')-TRUNC(A.DATE_TIME,'MI'))*1440)/60)*60,2,0)
Duration
FROM HIST_EMAS_TECHNICAL_ALARM A
WHERE TRUNC(A.DATE_TIME)=:p_selecteddate
and end_time>'01-jan-71'
and upper(substr(equip_id,3,3)) in ('PTZ','VMS','LUS','DET') or upper(substr(equip_id,1,2))='AX' ]]>
      </select>
      <displayInfo x="1.53125" y="0.14575" width="0.69995" height="0.19995"/>
      <group name="G_1">
        <displayInfo x="0.41028" y="0.58533" width="2.83972" height="1.28516"
        />
        <dataItem name="alarm_type" datatype="vchar2" columnOrder="16"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Alarm Type">
          <dataDescriptor expression="A.alarm_type"
           descriptiveExpression="ALARM_TYPE" order="2" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_ID" datatype="vchar2" columnOrder="12"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Equip Id">
          <dataDescriptor expression="A.EQUIP_ID"
           descriptiveExpression="EQUIP_ID" order="1" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="register_time" datatype="vchar2" columnOrder="13"
         width="17" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Register Time">
          <dataDescriptor
           expression="TO_CHAR ( TRUNC ( A.DATE_TIME , &apos;MI&apos; ) , &apos;DD-MON-YYYY HH24:MI&apos; )"
           descriptiveExpression="REGISTER_TIME" order="3" width="17"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="rectify_time" datatype="vchar2" columnOrder="14"
         width="17" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Rectify Time">
          <dataDescriptor
           expression="TO_CHAR ( TRUNC ( A.END_TIME , &apos;MI&apos; ) , &apos;DD-MON-YYYY HH24:MI&apos; )"
           descriptiveExpression="RECTIFY_TIME" order="4" width="17"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="Duration" datatype="vchar2" columnOrder="15" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Duration">
          <xmlSettings xmlTag="DOWNTIME"/>
          <dataDescriptor
           expression="Lpad ( trunc ( ROUND ( ( TRUNC ( A.END_TIME , &apos;MI&apos; ) - TRUNC ( A.DATE_TIME , &apos;MI&apos; ) ) * 1440 ) / 60 ) , 2 , 0 ) || &apos;:&apos; || Lpad ( ROUND ( ( TRUNC ( A.END_TIME , &apos;MI&apos; ) - TRUNC ( A.DATE_TIME , &apos;MI&apos; ) ) * 1440 ) - trunc ( ROUND ( ( TRUNC ( A.END_TIME , &apos;MI&apos; ) - TRUNC ( A.DATE_TIME , &apos;MI&apos; ) ) * 1440 ) / 60 ) * 60 , 2 , 0 )"
           descriptiveExpression="DURATION" order="5" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="severity" source="severityformula" datatype="character"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="Fault_type" source="fault_typeformula"
         datatype="character" width="20" precision="10" defaultWidth="0"
         defaultHeight="0" columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT A.EQUIP_ID,  A.alarm_type fault_type,
TO_CHAR(TRUNC(A.DATE_TIME,'MI'),'DD-MON-YYYY HH24:MI') register_time, 
TO_CHAR(TRUNC(A.END_TIME,'MI'),'DD-MON-YYYY HH24:MI') rectify_time,
LPAD(TRUNC(ROUND((TRUNC(A.END_TIME,'MI')-TRUNC(A.DATE_TIME,'MI'))*1440)/60),2,0)||':'||
LPAD(ROUND((TRUNC(A.END_TIME,'MI')-TRUNC(A.DATE_TIME,'MI'))*1440)-
TRUNC(ROUND((TRUNC(A.END_TIME,'MI')-TRUNC(A.DATE_TIME,'MI'))*1440)/60)*60,2,0) Duration,
NULL severity
FROM HIST_EMAS_TECHNICAL_ALARM A
WHERE TRUNC(A.date_time)=:p_selecteddate
and A.end_time>'01-jan-71'
AND (UPPER(SUBSTR(equip_id,3,3)) IN ('PTZ','VMS','LUS','DET') OR UPPER(SUBSTR(equip_id,1,2))='AX' )
UNION ALL	 
SELECT 'Emas Connection' equip_id, 'Down' fault_type,
TO_CHAR(down_time,'DD-MON-YYYY HH24:MI') register_time, 
TO_CHAR(up_time,'DD-MON-YYYY HH24:MI') rectify_time,
LPAD(TRUNC(ROUND((TRUNC(up_time,'MI')-TRUNC(Down_time,'MI'))*1440)/60),2,0)||':'||
LPAD(ROUND((TRUNC(up_time,'MI')-TRUNC(down_time,'MI'))*1440)-
TRUNC(ROUND((TRUNC(up_time,'MI')-TRUNC(down_time,'MI'))*1440)/60)*60,2,0) Duration,
NULL severity
FROM HIST_HEALTH_STATUS
WHERE TRUNC(up_time)=:p_selecteddate
AND sys_id='emasi'
ORDER BY equip_id,register_time]]>
      </select>
      <displayInfo x="2.35413" y="2.14587" width="0.69995" height="0.19995"/>
      <group name="G_Emas_Connection">
        <displayInfo x="1.93103" y="2.84583" width="2.19397" height="1.62695"
        />
        <dataItem name="fault_type1" datatype="vchar2" columnOrder="24"
         width="5" defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Fault Type1">
          <dataDescriptor expression="A.alarm_type"
           descriptiveExpression="FAULT_TYPE" order="2" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="severity1" datatype="vchar2" columnOrder="23"
         width="0" defaultWidth="10000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Severity1">
          <dataDescriptor expression="NULL" descriptiveExpression="SEVERITY"
           order="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="equip_id1" datatype="vchar2" columnOrder="19"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Equip Id1">
          <xmlSettings xmlTag="EMAS_CONNECTION"/>
          <dataDescriptor expression="A.EQUIP_ID"
           descriptiveExpression="EQUIP_ID" order="1" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="register_time1" datatype="vchar2" columnOrder="20"
         width="17" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Register Time1">
          <dataDescriptor
           expression="TO_CHAR ( TRUNC ( A.DATE_TIME , &apos;MI&apos; ) , &apos;DD-MON-YYYY HH24:MI&apos; )"
           descriptiveExpression="REGISTER_TIME" order="3" width="17"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="rectify_time1" datatype="vchar2" columnOrder="21"
         width="17" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Rectify Time1">
          <dataDescriptor
           expression="TO_CHAR ( TRUNC ( A.END_TIME , &apos;MI&apos; ) , &apos;DD-MON-YYYY HH24:MI&apos; )"
           descriptiveExpression="RECTIFY_TIME" order="4" width="17"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="Duration1" datatype="vchar2" columnOrder="22"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Duration1">
          <dataDescriptor
           expression="LPAD ( TRUNC ( ROUND ( ( TRUNC ( A.END_TIME , &apos;MI&apos; ) - TRUNC ( A.DATE_TIME , &apos;MI&apos; ) ) * 1440 ) / 60 ) , 2 , 0 ) || &apos;:&apos; || LPAD ( ROUND ( ( TRUNC ( A.END_TIME , &apos;MI&apos; ) - TRUNC ( A.DATE_TIME , &apos;MI&apos; ) ) * 1440 ) - TRUNC ( ROUND ( ( TRUNC ( A.END_TIME , &apos;MI&apos; ) - TRUNC ( A.DATE_TIME , &apos;MI&apos; ) ) * 1440 ) / 60 ) * 60 , 2 , 0 )"
           descriptiveExpression="DURATION" order="5" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_fault_type" source="cf_fault_typeformula"
         datatype="character" width="100" precision="10" defaultWidth="0"
         defaultHeight="0" columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <formula name="CF_date" source="cf_dateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="3.57288" y="0.36462" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="cf_dateformula" returnType="character">
      <textSource>
      <![CDATA[function CF_dateFormula return char is
begin
  return(to_char(:p_selecteddate,'dd-Mon-yyyy'));
end;]]>
      </textSource>
    </function>
    <function name="severityformula" returnType="character">
      <textSource>
      <![CDATA[function severityFormula return Char is
begin
  return('Minor');
end;]]>
      </textSource>
    </function>
    <function name="fault_typeformula" returnType="character">
      <textSource>
      <![CDATA[function Fault_typeFormula return Char is
fault_type varchar2(100);
begin
  select alarm_desc into fault_type
  from	EMAS_TECH_ALARM_DESC B
  where alarm_code=:alarm_type
  and		eqt_type=substr(:equip_id,3,3);

	return(fault_type);
	 
  exception
	when others then
	return(null);

end;]]>
      </textSource>
    </function>
    <function name="cf_fault_typeformula" returnType="character">
      <textSource>
      <![CDATA[function CF_fault_typeFormula return Char is
l_fault_type varchar2(100);
begin
	if :fault_type1='Down' then
  	return('Down');
	else	
		begin
		  select 	alarm_desc
		  into		l_fault_type
		  from 		emas_tech_alarm_desc 
		  where 	alarm_code=:fault_type1
		  and			eqt_type=substr(:equip_id1,3,3);
		  return(l_fault_type);
			exception
			when others then
			return('Not defined');
		end;
	end if;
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
<meta name=Generator content="Microsoft Excel 9">
<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author>CET</o:Author>
  <o:LastAuthor>CET</o:LastAuthor>
  <o:Created>2004-02-05T02:05:28Z</o:Created>
  <o:LastSaved>2004-03-19T02:58:36Z</o:LastSaved>
  <o:Company>CET Technologies</o:Company>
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
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl25
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
	white-space:normal;}
.xl26
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border:.5pt solid windowtext;
	white-space:normal;}
.xl27
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;}
.xl28
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;}
.xl29
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:none;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl30
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border-top:none;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl31
	{mso-style-parent:style0;
	font-size:11.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;}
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
       <x:ActiveRow>18</x:ActiveRow>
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
  <x:WindowHeight>9345</x:WindowHeight>
  <x:WindowWidth>15180</x:WindowWidth>
  <x:WindowTopX>120</x:WindowTopX>
  <x:WindowTopY>60</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=800 style='border-collapse:
 collapse;table-layout:fixed;width:580pt'>
 <col width=150 style='mso-width-source:userset;mso-width-alt:5350;width:120pt'>
 <col width=150 style='mso-width-source:userset;mso-width-alt:5350;width:120pt'>
 <col width=150 style='mso-width-source:userset;mso-width-alt:5350;width:120pt'>
 <col width=150 style='mso-width-source:userset;mso-width-alt:5350;width:120pt'>
 <col width=150 style='mso-width-source:userset;mso-width-alt:5350;width:120pt'>
 <col width=150 style='mso-width-source:userset;mso-width-alt:5350;width:120pt'>
 
<tr height=17 style='height:12.75pt'>
  <td height=17 width=102 style='height:12.75pt;width:77pt'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td colspan=6 height=20 class=xl31 style='height:15.0pt'
  x:str="Maintenance Report For the Equipment and Connection of EMAS">Maintenance
  Report For the Equipment and Connection of EMAS </td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=6 height=17 class=xl28 style='height:12.75pt'>(Date: <rw:field id="cf_date" src="cf_date"> &Field </rw:field> )</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=2 height=17 class=xl27 style='height:12.75pt'></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl28 style='height:12.75pt'></td>
  <td class=xl27></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=34 style='height:25.5pt'>
  <td height=34 class=xl24 width=150 x:str="Equipment ID ">Equipment </td>
  <td class=xl24 width=150 style='border-left:none'>Fault Type</td>
  <td class=xl24 width=150 style='border-left:none'>Time Fault
  Registered</td>
  <td class=xl24 width=150 style='border-left:none'>Time Fault
  Rectified</td>
  <td class=xl24 width=150 style='border-left:none'>Downtime</td>
  <td class=xl24 width=150 style='border-left:none'>Severity</td>
 
 </tr>

<rw:foreach id="g_emas_connection" src="g_emas_connection">

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl25 width=150 style='height:12.75pt;border-top:none'><rw:field id="equip_id1" src="equip_id1"> &Field </rw:field></td>
  <td class=xl26 width=150 style='border-top:none;border-left:none'><rw:field id="cf_fault_type" src="cf_fault_type"> &Field </rw:field></td>
  <td class=xl25 width=150 style='border-top:none;border-left:none'><rw:field id="register_time1" src="register_time1"> &Field </rw:field></td>
  <td class=xl25 width=150 style='border-top:none;border-left:none'><rw:field id="rectify_time1" src="rectify_time1"> &Field </rw:field></td>
  <td class=xl25 width=150 style='border-top:none;border-left:none'><rw:field id="duration1" src="duration1"> &Field </rw:field></td>
  <td class=xl25 width=150 style='border-top:none;border-left:none'><rw:field id="severity1" src="severity1"> &Field </rw:field></td>
 </tr>
</rw:foreach>

</table>

</body>

</html>

</rw:report>
