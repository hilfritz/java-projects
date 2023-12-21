<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel;charset=ISO-8859-1" %>
<!--
<rw:report id="report"> 
<rw:objects id="objects"> 
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EA_AVG_OCC" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EA_AVG_OCC" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <reportHtmlEscapes>
    <beforeReportHtmlEscape>
    <![CDATA[<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html dir=&Direction>
<head>
<meta http-equiv="Content-Type"  content="text/html; charset=&Encoding">
</head>
<body bgcolor="#ffffff">

]]>
    </beforeReportHtmlEscape>
    <afterPageHtmlEscape>
    <![CDATA[<hr size=5 noshade>
]]>
    </afterPageHtmlEscape>
    <beforeFormHtmlEscape>
    <![CDATA[<html dir=&Direction>
<body bgcolor="#ffffff">
<form method=post action="_action_">
<input name="hidden_run_parameters" type=hidden value="_hidden_">
<font color=red><!--error--></font>
<center>
<p><table border=0 cellspacing=0 cellpadding=0>
<tr>
<td><input type=submit></td>
<td width=15>
<td><input type=reset></td>
</tr>
</table>
<p><hr><p>
]]>
    </beforeFormHtmlEscape>
    <pageNavigationHtmlEscape>
    <![CDATA[<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html dir=&Direction>
<head>
<meta http-equiv="Content-Type"  content="text/html; charset=&Encoding">
<TITLE>Oracle HTML Navigator</TITLE>
<SCRIPT type="text/javascript" LANGUAGE = "JavaScript">

var jump_index = 1			// Jump to this page
var num_pages = &TotalPages			// Total number of pages
var basefilename = "&file_name"		// Base file name
var fileext = "&file_ext"		//File extension

/* jumps to "new_page" */
function new_page(form, new_page)
{
	form.reqpage.value = new_page;
	parent.frames[0].location = basefilename + "_" + new_page + "."+fileext;
}

/* go back one page */
function back(form)
{
	/* if we are not in first page */
	if (jump_index > 1)
	{
		jump_index--;
		new_page(form, jump_index);
	}
}

/* go forward one page */
function forward(form)
{
	/* if we are not in last page */
	if (jump_index < num_pages)
	{
		jump_index++;
		new_page(form, jump_index);
	}
}

/* go to first page */
function first(form)
{
	if(jump_index != 1)
	{
		jump_index = 1;
		new_page(form, jump_index);
	}
}

/* go to last page */
function last(form)
{
	if(jump_index != num_pages)
	{
		jump_index = num_pages;
		new_page(form, jump_index);
	}
}

/* go to the user specified page number */
function pagenum(form)
{
	/* sanity check */
	if (form.reqpage.value < 1)
	{
		form.reqpage.value = 1;
	}
	if (form.reqpage.value > num_pages)
	{
		form.reqpage.value = num_pages;
	}
	jump_index = form.reqpage.value;
	new_page(form, jump_index);
}
</SCRIPT>
</HEAD>

<BODY>
<FORM NAME="ThisForm" action="" onSubmit="pagenum(this); return false;">
<center><table><tr>
<td> <INPUT TYPE="button"  VALUE="<< " onClick="first(this.form)">
<td> <INPUT TYPE="button"  VALUE=" < " onClick="back(this.form)">
<td> <INPUT TYPE="button"  VALUE="Page:" onClick="pagenum(this.form)">
<td> <INPUT NAME="reqpage" VALUE="1" SIZE=2>
<td> <INPUT TYPE="button"  VALUE=" > " onClick="forward(this.form)">
<td> <INPUT TYPE="button"  VALUE=" >>" onClick="last(this.form)">
</table></center>
</FORM>
</body></html>]]>
    </pageNavigationHtmlEscape>
  </reportHtmlEscapes>
  <data>
    <userParameter name="USERNAME" datatype="character" width="40"
     initialValue="demo" defaultWidth="0" defaultHeight="0"/>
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
    <userParameter name="DAY" datatype="character" precision="10"
     initialValue="1111111" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="HOLIDAY" datatype="number" precision="10"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="EQUIPID" datatype="character" width="40"
     precision="10" initialValue="DET_566002" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="SHOWIR" datatype="number" width="1" precision="10"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_3">
      <select>
      <![CDATA[SELECT ALL TM_EA_MEASURE.USERNAME, 
TM_EA_MEASURE.CAL_TIME, TM_EA_MEASURE.LANE, TM_EA_MEASURE.VEH, ROUND(AVG(TM_EA_MEASURE.VAL)) DISPLAY_COL5, 
SUM(TM_EA_MEASURE.VAL) DISPLAY_COL6
FROM TM_EA_MEASURE
WHERE (TM_EA_MEASURE.USERNAME = :username
 AND TM_EA_MEASURE.CAL_DATE IS NOT NULL)
GROUP BY TM_EA_MEASURE.USERNAME, 
TM_EA_MEASURE.CAL_TIME, TM_EA_MEASURE.LANE, TM_EA_MEASURE.VEH
ORDER BY 1, 2, 3 ]]>
      </select>
      <displayInfo x="3.26184" y="1.17712" width="0.69995" height="0.19995"/>
      <group name="G_10">
        <displayInfo x="3.00183" y="2.12708" width="1.22339" height="0.43066"
        />
        <dataItem name="CAL_TIME2" datatype="vchar2" columnOrder="23"
         width="13" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Time (hrs)">
          <dataDescriptor expression="TM_EA_MEASURE.CAL_TIME"
           descriptiveExpression="CAL_TIME" order="2" width="13"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_9">
        <displayInfo x="3.06360" y="3.30774" width="1.09998" height="0.60156"
        />
        <formula name="lane4" source="lane4formula" datatype="character"
         precision="10" defaultWidth="100000" defaultHeight="10000"
         columnFlags="49" breakOrder="ascending">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
      <group name="G_USERNAME3">
        <displayInfo x="2.88733" y="4.48840" width="1.45251" height="0.94336"
        />
        <dataItem name="DISPLAY_COL1" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="90000" defaultHeight="10000"
         columnFlags="32" defaultLabel="Average" breakOrder="none">
          <dataDescriptor expression="ROUND ( AVG ( TM_EA_MEASURE.VAL ) )"
           descriptiveExpression="DISPLAY_COL5" order="5"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DISPLAY_COL2" oracleDatatype="number" columnOrder="27"
         width="22" defaultWidth="90000" defaultHeight="10000"
         columnFlags="32" defaultLabel="Total" breakOrder="none">
          <dataDescriptor expression="SUM ( TM_EA_MEASURE.VAL )"
           descriptiveExpression="DISPLAY_COL6" order="6"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="USERNAME3" datatype="vchar2" columnOrder="22"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="0" defaultLabel="Username3" breakOrder="none">
          <dataDescriptor expression="TM_EA_MEASURE.USERNAME"
           descriptiveExpression="USERNAME" order="1" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LANE3" datatype="vchar2" columnOrder="24" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Lane3">
          <dataDescriptor expression="TM_EA_MEASURE.LANE"
           descriptiveExpression="LANE" order="3" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VEH2" datatype="vchar2" columnOrder="25" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="0"
         defaultLabel="Veh2" breakOrder="none">
          <dataDescriptor expression="TM_EA_MEASURE.VEH"
           descriptiveExpression="VEH" order="4" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select>
      <![CDATA[SELECT ALL TO_DATE(HIST_IR.START_TIME, 'dd/mm/yyyy') DISPLAY_COL1, 
TO_CHAR(HIST_IR.START_TIME, 'hh24:mi') DISPLAY_COL2, TO_CHAR(HIST_IR.END_TIME, 'hh24:mi') DISPLAY_COL3, 
HIST_IR.IR_ID, HIST_IR.TYPE, HIST_IR.UP_POINT, 
HIST_IR.DN_POINT, HIST_IR.Q_END_POINT, HIST_IR.CONGT_STATUS
FROM HIST_IR
WHERE (HIST_IR.START_TIME BETWEEN :startdate AND (:enddate+1) 
 AND TO_CHAR(HIST_IR.START_TIME, 'hh24mi') BETWEEN :starttime AND :endtime)  
 AND :SHOWIR = 1   
ORDER BY 1, 2, 3 ]]>
      </select>
      <displayInfo x="5.44910" y="1.09375" width="0.69995" height="0.19995"/>
      <group name="G_DISPLAY_COL3">
        <displayInfo x="4.97937" y="1.79370" width="1.64709" height="3.33594"
        />
        <dataItem name="DISPLAY_COL3" datatype="date" oracleDatatype="date"
         columnOrder="29" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Date">
          <dataDescriptor
           expression="TO_DATE ( HIST_IR.START_TIME , &apos;dd/mm/yyyy&apos; )"
           descriptiveExpression="DISPLAY_COL1" order="1"
           oracleDatatype="date" width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DISPLAY_COL4" datatype="vchar2" columnOrder="30"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Start Time">
          <dataDescriptor
           expression="TO_CHAR ( HIST_IR.START_TIME , &apos;hh24:mi&apos; )"
           descriptiveExpression="DISPLAY_COL2" order="2" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DISPLAY_COL7" datatype="vchar2" columnOrder="31"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="End Time">
          <dataDescriptor
           expression="TO_CHAR ( HIST_IR.END_TIME , &apos;hh24:mi&apos; )"
           descriptiveExpression="DISPLAY_COL3" order="3" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="IR ID">
          <dataDescriptor expression="HIST_IR.IR_ID"
           descriptiveExpression="IR_ID" order="4" oracleDatatype="number"
           width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="UP_POINT" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Start Point">
          <dataDescriptor expression="HIST_IR.UP_POINT"
           descriptiveExpression="UP_POINT" order="6" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DN_POINT" oracleDatatype="number" columnOrder="35"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="End Point">
          <dataDescriptor expression="HIST_IR.DN_POINT"
           descriptiveExpression="DN_POINT" order="7" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TYPE1" oracleDatatype="number" columnOrder="33"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Type">
          <dataDescriptor expression="HIST_IR.TYPE"
           descriptiveExpression="TYPE" order="5" oracleDatatype="number"
           width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="Q_END_POINT" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Q Length">
          <dataDescriptor expression="HIST_IR.Q_END_POINT"
           descriptiveExpression="Q_END_POINT" order="8"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CONGT_STATUS" oracleDatatype="number" columnOrder="37"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Congt Status">
          <dataDescriptor expression="HIST_IR.CONGT_STATUS"
           descriptiveExpression="CONGT_STATUS" order="9"
           oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="IR_TYPE" source="ir_typeformula" datatype="character"
         width="30" precision="10" defaultWidth="100000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Ir Type" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="QUEUE" source="queueformula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Queue" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL TM_EA_MEASURE.USERNAME, TM_EA_MEASURE.CAL_DATE, 
TM_EA_MEASURE.CAL_TIME, TM_EA_MEASURE.LANE, TM_EA_MEASURE.VAL
FROM TM_EA_MEASURE
WHERE (TM_EA_MEASURE.USERNAME = :username
 AND TM_EA_MEASURE.CAL_DATE BETWEEN TO_DATE(:startdate, 'dd/mm/yyyy') AND TO_DATE(:enddate, 'dd/mm/yyyy')
 AND TM_EA_MEASURE.CAL_TIME BETWEEN :starttime AND :endtime)
ORDER BY TM_EA_MEASURE.CAL_DATE ASC, TM_EA_MEASURE.CAL_TIME ]]>
      </select>
      <displayInfo x="0.76978" y="1.14587" width="0.69995" height="0.19995"/>
      <group name="G_3">
        <displayInfo x="0.35120" y="1.84680" width="1.54626" height="0.77246"
        />
        <dataItem name="LANE" datatype="vchar2" columnOrder="43" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Lane">
          <dataDescriptor expression="TM_EA_MEASURE.LANE"
           descriptiveExpression="LANE" order="4" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="AvgVALPerLANE" source="VAL" function="average"
         width="22" scale="-127" reset="G_3" compute="report"
         defaultWidth="20000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumVALPerLANE" source="VAL" function="sum" width="22"
         scale="-127" reset="G_3" compute="report" defaultWidth="20000"
         defaultHeight="10000" columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_2">
        <displayInfo x="0.54382" y="3.36926" width="1.16089" height="0.43066"
        />
        <dataItem name="CAL_TIME" datatype="vchar2" columnOrder="42"
         width="13" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Time (hrs)">
          <dataDescriptor expression="TM_EA_MEASURE.CAL_TIME"
           descriptiveExpression="CAL_TIME" order="3" width="13"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_1">
        <displayInfo x="0.51782" y="4.54993" width="1.21301" height="0.43066"
        />
        <dataItem name="CAL_DATE" datatype="date" oracleDatatype="date"
         columnOrder="41" width="9" defaultWidth="100000"
         defaultHeight="10000" columnFlags="33" defaultLabel="Cal Date">
          <dataDescriptor expression="TM_EA_MEASURE.CAL_DATE"
           descriptiveExpression="CAL_DATE" order="2" width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_USERNAME1">
        <displayInfo x="0.47620" y="5.73059" width="1.29626" height="0.60156"
        />
        <dataItem name="VAL" oracleDatatype="number" columnOrder="44"
         width="22" defaultWidth="50000" defaultHeight="10000"
         columnFlags="32" defaultLabel="Val" breakOrder="none">
          <dataDescriptor expression="TM_EA_MEASURE.VAL"
           descriptiveExpression="VAL" order="5" width="22" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="USERNAME1" datatype="vchar2" columnOrder="40"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="0" defaultLabel="Username1" breakOrder="none">
          <dataDescriptor expression="TM_EA_MEASURE.USERNAME"
           descriptiveExpression="USERNAME" order="1" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <crossProduct name="G_12">
      <xmlSettings xmlTag="G_4" OuterXmlTag="LIST_G_4"/>
      <displayInfo x="2.70190" y="1.82715" width="1.82324" height="2.13965"/>
      <dimension>
        <group name="G_9"/>
      </dimension>
      <dimension>
        <group name="G_10"/>
      </dimension>
    </crossProduct>
    <crossProduct name="G_4">
      <xmlSettings xmlTag="G_2" OuterXmlTag="LIST_G_2"/>
      <displayInfo x="0.21790" y="3.06934" width="1.81287" height="2.13965"/>
      <dimension>
        <group name="G_1"/>
      </dimension>
      <dimension>
        <group name="G_2"/>
      </dimension>
      <summary name="AvgVALPerCAL_TIME" source="VAL" function="average"
       width="22" scale="-127" reset="G_2" compute="report"
       defaultWidth="50000" defaultHeight="10000" columnFlags="552"
       defaultLabel="Average" productOrder="G_2">
        <displayInfo x="0.00000" y="0.00000" width="0.00000" height="0.00000"
        />
      </summary>
      <summary name="SumVALPerCAL_TIME" source="VAL" function="sum" width="22"
       scale="-127" reset="G_2" compute="report" defaultWidth="50000"
       defaultHeight="10000" columnFlags="552" defaultLabel="Total"
       productOrder="G_2">
        <displayInfo x="0.00000" y="0.00000" width="0.00000" height="0.00000"
        />
      </summary>
      <summary name="AvgVALPerCAL_DATE" source="VAL" function="average"
       width="22" scale="-127" reset="G_1" compute="report"
       defaultWidth="20000" defaultHeight="10000" columnFlags="520"
       defaultLabel="Average:" productOrder="G_1">
        <displayInfo x="0.00000" y="0.00000" width="0.00000" height="0.00000"
        />
      </summary>
      <summary name="SumVALPerCAL_DATE" source="VAL" function="sum" width="22"
       scale="-127" reset="G_1" compute="report" defaultWidth="20000"
       defaultHeight="10000" columnFlags="520" defaultLabel="Total:"
       productOrder="G_1">
        <displayInfo x="0.00000" y="0.00000" width="0.00000" height="0.00000"
        />
      </summary>
    </crossProduct>
    <summary name="AvgVALPerReport" source="VAL" function="average" width="22"
     scale="-127" reset="report" compute="report" defaultWidth="20000"
     defaultHeight="10000" columnFlags="520" defaultLabel="Average:">
      <displayInfo x="0.00000" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumVALPerReport" source="VAL" function="sum" width="22"
     scale="-127" reset="report" compute="report" defaultWidth="20000"
     defaultHeight="10000" columnFlags="520" defaultLabel="Total:">
      <displayInfo x="0.79993" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="TITLE_ENDTIME" source="title_endtimeformula"
     datatype="character" width="30" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" defaultLabel="Title Endtime"
     breakOrder="none">
      <displayInfo x="3.44788" y="6.29163" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_STARTDATE" source="title_startdateformula"
     datatype="character" width="40" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" defaultLabel="Title Startdate"
     breakOrder="none">
      <displayInfo x="3.45837" y="5.89587" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_INTERVAL" source="title_intervalformula"
     datatype="character" width="20" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" defaultLabel="Title Interval"
     breakOrder="none">
      <displayInfo x="4.76038" y="6.33337" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_ENDDATE" source="title_enddateformula"
     datatype="character" width="40" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" defaultLabel="Title Enddate"
     breakOrder="none">
      <displayInfo x="4.77087" y="5.91663" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_STARTTIME" source="title_starttimeformula"
     datatype="character" width="30" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" defaultLabel="Title Starttime"
     breakOrder="none">
      <displayInfo x="5.96875" y="5.90625" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_EQT" source="title_eqtformula" datatype="character"
     width="20" precision="10" defaultWidth="100000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Title Eqt" breakOrder="none">
      <displayInfo x="5.98962" y="6.34375" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <layout>
  <section name="header" width="11.00000" height="8.50000">
    <body width="10.00000" height="6.50000"/>
  </section>
  <section name="trailer" width="11.00000" height="8.50000">
    <body width="10.00000" height="6.50000"/>
  </section>
  <section name="main" width="11.00000" height="8.50000">
    <body width="10.00000" height="6.25000">
      <location y="1.25000"/>
      <frame name="M_G_12_GRPFR">
        <geometryInfo x="0.00000" y="0.00000" width="2.56250" height="0.56250"
        />
        <generalLayout verticalElasticity="variable"
         horizontalElasticity="variable">
          <conditionalFormat>
            <formatException label="(:TYPE = &apos;ALL&apos;)">
              <font face="Courier New" size="12"/>
            <cond name="first" column="TYPE" exception="1" lowValue="ALL"
             conjunction="1"/>
            </formatException>
          </conditionalFormat>
        </generalLayout>
        <advancedLayout formatTrigger="m_g_12_grpfrformattrigger"/>
        <repeatingFrame name="R_G_10" source="G_10" printDirection="down"
         minWidowRecords="1" columnMode="no">
          <geometryInfo x="0.00000" y="0.37500" width="2.56250"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings linePattern="solid"/>
          <field name="F_CAL_TIME2" source="CAL_TIME2" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="0.00000" y="0.37500" width="1.12500"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <advancedLayout printObjectOnPage="allPage"
             basePrintingOn="enclosingObject"/>
            <visualSettings linePattern="solid"/>
          </field>
        </repeatingFrame>
        <frame name="M_G_10_HDR">
          <geometryInfo x="0.00000" y="0.18750" width="1.12500"
           height="0.18750"/>
          <advancedLayout printObjectOnPage="allPage"
           basePrintingOn="anchoringObject"/>
          <text name="B_CAL_TIME2" minWidowLines="1">
            <textSettings spacing="0"/>
            <geometryInfo x="0.00000" y="0.18750" width="1.12500"
             height="0.18750"/>
            <textSegment>
              <font face="Courier New" size="10"/>
              <string>
              <![CDATA[Time (hrs)]]>
              </string>
            </textSegment>
          </text>
        </frame>
        <repeatingFrame name="R_G_9" source="G_9" printDirection="across"
         minWidowRecords="1" columnMode="no">
          <geometryInfo x="1.12500" y="0.00000" width="1.43750"
           height="0.56250"/>
          <generalLayout verticalElasticity="expand"
           horizontalElasticity="expand"/>
          <visualSettings linePattern="solid"/>
          <field name="F_lane4" source="lane4" minWidowLines="1" spacing="0"
           alignment="center">
            <font face="Courier New" size="10" bold="yes"/>
            <geometryInfo x="1.12500" y="0.00000" width="1.43750"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings fillPattern="transparent"
             fillBackgroundColor="r100g75b50" linePattern="solid"/>
          </field>
          <frame name="M_G_USERNAME3_HDR">
            <geometryInfo x="1.12500" y="0.18750" width="1.43750"
             height="0.18750"/>
            <advancedLayout printObjectOnPage="allPage"
             basePrintingOn="anchoringObject"/>
            <text name="B_DISPLAY_COL1" minWidowLines="1">
              <textSettings justify="center" spacing="0"/>
              <geometryInfo x="1.12500" y="0.18750" width="0.75000"
               height="0.18750"/>
              <visualSettings fillPattern="transparent"
               fillBackgroundColor="r100g75b50" linePattern="solid"/>
              <textSegment>
                <font face="Courier New" size="10" bold="yes"/>
                <string>
                <![CDATA[Average]]>
                </string>
              </textSegment>
            </text>
            <text name="B_DISPLAY_COL2" minWidowLines="1">
              <textSettings justify="center" spacing="0"/>
              <geometryInfo x="1.87500" y="0.18750" width="0.68750"
               height="0.18750"/>
              <visualSettings fillPattern="transparent"
               fillBackgroundColor="r100g75b50" linePattern="solid"/>
              <textSegment>
                <font face="Courier New" size="10" bold="yes"/>
                <string>
                <![CDATA[Total]]>
                </string>
              </textSegment>
            </text>
          </frame>
          <repeatingFrame name="R_G_USERNAME3" source="G_USERNAME3"
           printDirection="down" minWidowRecords="1" columnMode="no">
            <geometryInfo x="1.12500" y="0.37500" width="1.43750"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
            <field name="F_DISPLAY_COL1" source="DISPLAY_COL1"
             minWidowLines="1" formatMask="NN0.00" spacing="0"
             alignment="center">
              <font face="Courier New" size="10"/>
              <geometryInfo x="1.12500" y="0.37500" width="0.75000"
               height="0.18750"/>
              <generalLayout verticalElasticity="expand"/>
              <visualSettings linePattern="solid"/>
            </field>
            <field name="F_DISPLAY_COL2" source="DISPLAY_COL2"
             minWidowLines="1" formatMask="NN0.00" spacing="0"
             alignment="center">
              <font face="Courier New" size="10"/>
              <geometryInfo x="1.87500" y="0.37500" width="0.68750"
               height="0.18750"/>
              <generalLayout verticalElasticity="expand"/>
              <visualSettings linePattern="solid"/>
            </field>
          </repeatingFrame>
        </repeatingFrame>
      </frame>
      <frame name="M_G_3_GRPFR">
        <geometryInfo x="0.00000" y="0.56250" width="3.00000" height="0.93750"
        />
        <generalLayout verticalElasticity="variable"
         horizontalElasticity="variable"/>
        <repeatingFrame name="R_G_3" source="G_3" printDirection="down"
         minWidowRecords="1" columnMode="no">
          <geometryInfo x="0.00000" y="0.56250" width="3.00000"
           height="0.93750"/>
          <generalLayout verticalElasticity="variable"
           horizontalElasticity="variable"/>
          <field name="F_LANE" source="LANE" minWidowLines="1" spacing="0"
           alignment="start">
            <font face="Courier New" size="10" bold="yes"/>
            <geometryInfo x="0.37500" y="0.56250" width="0.37500"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <advancedLayout printObjectOnPage="allPage"
             basePrintingOn="enclosingObject"/>
          </field>
          <frame name="M_G_4_GRPFR">
            <geometryInfo x="0.00000" y="0.75000" width="3.00000"
             height="0.75000"/>
            <generalLayout verticalElasticity="variable"
             horizontalElasticity="variable"/>
            <repeatingFrame name="R_G_2" source="G_2" printDirection="down"
             minWidowRecords="1" columnMode="no">
              <geometryInfo x="0.00000" y="1.12500" width="3.00000"
               height="0.37500"/>
              <generalLayout verticalElasticity="expand"/>
              <field name="F_CAL_TIME" source="CAL_TIME" minWidowLines="1"
               spacing="0" alignment="center">
                <font face="Courier New" size="10"/>
                <geometryInfo x="0.00000" y="1.12500" width="1.18750"
                 height="0.18750"/>
                <generalLayout verticalElasticity="expand"/>
                <advancedLayout printObjectOnPage="allPage"
                 basePrintingOn="enclosingObject"/>
                <visualSettings linePattern="solid"/>
              </field>
              <field name="F_SumVALPerCAL_TIME" source="SumVALPerCAL_TIME"
               minWidowLines="1" formatMask="NN0.00" spacing="0"
               alignment="center">
                <font face="Courier New" size="10" bold="yes"/>
                <geometryInfo x="2.18750" y="1.12500" width="0.75000"
                 height="0.18750"/>
                <generalLayout verticalElasticity="expand"/>
                <visualSettings linePattern="solid"/>
              </field>
              <field name="F_AvgVALPerCAL_TIME" source="AvgVALPerCAL_TIME"
               minWidowLines="1" formatMask="NN0.00" spacing="0"
               alignment="center">
                <font face="Courier New" size="10" bold="yes"/>
                <geometryInfo x="2.18750" y="1.31250" width="0.81250"
                 height="0.18750"/>
                <generalLayout verticalElasticity="expand"/>
                <visualSettings linePattern="solid"/>
              </field>
            </repeatingFrame>
            <frame name="M_G_2_HDR">
              <geometryInfo x="0.00000" y="0.93750" width="1.18750"
               height="0.18750"/>
              <advancedLayout printObjectOnPage="allPage"
               basePrintingOn="anchoringObject"/>
              <text name="B_CAL_TIME" minWidowLines="1">
                <textSettings spacing="0"/>
                <geometryInfo x="0.00000" y="0.93750" width="1.18750"
                 height="0.18750"/>
                <textSegment>
                  <font face="Courier New" size="10"/>
                  <string>
                  <![CDATA[Time (hrs)]]>
                  </string>
                </textSegment>
              </text>
            </frame>
            <repeatingFrame name="R_G_1" source="G_1" printDirection="across"
             minWidowRecords="1" columnMode="no">
              <geometryInfo x="1.18750" y="0.75000" width="1.00000"
               height="0.75000"/>
              <generalLayout verticalElasticity="expand"
               horizontalElasticity="expand"/>
              <field name="F_CAL_DATE" source="CAL_DATE" minWidowLines="1"
               spacing="0" alignment="center">
                <font face="Courier New" size="10" bold="yes"/>
                <geometryInfo x="1.18750" y="0.75000" width="1.00000"
                 height="0.18750"/>
                <generalLayout verticalElasticity="expand"/>
                <visualSettings fillPattern="transparent"
                 fillBackgroundColor="r100g75b50" linePattern="solid"/>
              </field>
              <repeatingFrame name="R_G_USERNAME1" source="G_USERNAME1"
               printDirection="down" minWidowRecords="1" columnMode="no">
                <geometryInfo x="1.18750" y="1.12500" width="1.00000"
                 height="0.18750"/>
                <generalLayout verticalElasticity="expand"/>
                <visualSettings linePattern="solid"/>
                <field name="F_VAL" source="VAL" minWidowLines="1"
                 formatMask="NN0.00" spacing="0" alignment="center">
                  <font face="Courier New" size="10"/>
                  <geometryInfo x="1.18750" y="1.12500" width="1.00000"
                   height="0.18750"/>
                  <generalLayout verticalElasticity="expand"/>
                  <visualSettings linePattern="solid"/>
                </field>
              </repeatingFrame>
            </repeatingFrame>
          </frame>
          <text name="B_LANE" minWidowLines="1">
            <textSettings spacing="0"/>
            <geometryInfo x="0.00000" y="0.56250" width="0.37500"
             height="0.18750"/>
            <advancedLayout printObjectOnPage="allPage"
             basePrintingOn="enclosingObject"/>
            <textSegment>
              <font face="Courier New" size="10" bold="yes"/>
              <string>
              <![CDATA[Lane]]>
              </string>
            </textSegment>
          </text>
        </repeatingFrame>
      </frame>
      <frame name="M_G_DISPLAY_COL3_GRPFR">
        <geometryInfo x="0.00000" y="1.50000" width="8.25000" height="0.37500"
        />
        <generalLayout verticalElasticity="variable">
          <conditionalFormat>
            <formatException label="(:SHOWIR != &apos;1&apos;)">
              <font face="Courier New" size="12"/>
            <cond name="first" column="SHOWIR" exception="2" lowValue="1"
             conjunction="1"/>
            </formatException>
          </conditionalFormat>
        </generalLayout>
        <advancedLayout formatTrigger="m_g_display_col3_grpfrformattr"/>
        <repeatingFrame name="R_G_DISPLAY_COL3" source="G_DISPLAY_COL3"
         printDirection="down" minWidowRecords="1" columnMode="no">
          <geometryInfo x="0.00000" y="1.68750" width="8.25000"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <field name="F_DISPLAY_COL3" source="DISPLAY_COL3" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="0.00000" y="1.68750" width="1.00000"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_DISPLAY_COL4" source="DISPLAY_COL4" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="1.00000" y="1.68750" width="1.00000"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_DISPLAY_COL7" source="DISPLAY_COL7" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="2.00000" y="1.68750" width="0.87500"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_IR_ID" source="IR_ID" minWidowLines="1" spacing="0"
           alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="2.87500" y="1.68750" width="0.75000"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_IR_TYPE" source="IR_TYPE" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="3.62500" y="1.68750" width="1.93750"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_UP_POINT" source="UP_POINT" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="5.56250" y="1.68750" width="1.00000"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_DN_POINT" source="DN_POINT" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="6.56250" y="1.68750" width="0.93750"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_QUEUE" source="QUEUE" minWidowLines="1" spacing="0"
           alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="7.50000" y="1.68750" width="0.75000"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
        </repeatingFrame>
        <frame name="M_G_DISPLAY_COL3_HDR">
          <geometryInfo x="0.00000" y="1.50000" width="8.25000"
           height="0.18750"/>
          <advancedLayout printObjectOnPage="allPage"
           basePrintingOn="anchoringObject"/>
          <text name="B_DISPLAY_COL3" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="0.00000" y="1.50000" width="1.00000"
             height="0.18750"/>
            <visualSettings fillPattern="transparent"
             fillBackgroundColor="r100g75b50" linePattern="solid"/>
            <textSegment>
              <font face="Courier New" size="10" bold="yes"/>
              <string>
              <![CDATA[Date]]>
              </string>
            </textSegment>
          </text>
          <text name="B_DISPLAY_COL4" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="1.00000" y="1.50000" width="1.00000"
             height="0.18750"/>
            <visualSettings fillPattern="transparent"
             fillBackgroundColor="r100g75b50" linePattern="solid"/>
            <textSegment>
              <font face="Courier New" size="10" bold="yes"/>
              <string>
              <![CDATA[Start Time]]>
              </string>
            </textSegment>
          </text>
          <text name="B_DISPLAY_COL7" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="2.00000" y="1.50000" width="0.87500"
             height="0.18750"/>
            <visualSettings fillPattern="transparent"
             fillBackgroundColor="r100g75b50" linePattern="solid"/>
            <textSegment>
              <font face="Courier New" size="10" bold="yes"/>
              <string>
              <![CDATA[End Time]]>
              </string>
            </textSegment>
          </text>
          <text name="B_IR_ID" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="2.87500" y="1.50000" width="0.75000"
             height="0.18750"/>
            <visualSettings fillPattern="transparent"
             fillBackgroundColor="r100g75b50" linePattern="solid"/>
            <textSegment>
              <font face="Courier New" size="10" bold="yes"/>
              <string>
              <![CDATA[IR ID]]>
              </string>
            </textSegment>
          </text>
          <text name="B_IR_TYPE" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="3.62500" y="1.50000" width="1.93750"
             height="0.18750"/>
            <visualSettings fillPattern="transparent"
             fillBackgroundColor="r100g75b50" linePattern="solid"/>
            <textSegment>
              <font face="Courier New" size="10" bold="yes"/>
              <string>
              <![CDATA[Ir Type]]>
              </string>
            </textSegment>
          </text>
          <text name="B_UP_POINT" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="5.56250" y="1.50000" width="1.00000"
             height="0.18750"/>
            <visualSettings fillPattern="transparent"
             fillBackgroundColor="r100g75b50" linePattern="solid"/>
            <textSegment>
              <font face="Courier New" size="10" bold="yes"/>
              <string>
              <![CDATA[Start Point]]>
              </string>
            </textSegment>
          </text>
          <text name="B_DN_POINT" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="6.56250" y="1.50000" width="0.93750"
             height="0.18750"/>
            <visualSettings fillPattern="transparent"
             fillBackgroundColor="r100g75b50" linePattern="solid"/>
            <textSegment>
              <font face="Courier New" size="10" bold="yes"/>
              <string>
              <![CDATA[End Point]]>
              </string>
            </textSegment>
          </text>
          <text name="B_QUEUE" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="7.50000" y="1.50000" width="0.75000"
             height="0.18750"/>
            <visualSettings fillPattern="transparent"
             fillBackgroundColor="r100g75b50" linePattern="solid"/>
            <textSegment>
              <font face="Courier New" size="10" bold="yes"/>
              <string>
              <![CDATA[Queue]]>
              </string>
            </textSegment>
          </text>
        </frame>
      </frame>
      <frame name="M_Courier_New_FTR">
        <geometryInfo x="0.00000" y="1.87500" width="9.75000" height="0.37500"
        />
        <field name="F_TITLE_ENDTIME" source="TITLE_ENDTIME" minWidowLines="1"
         spacing="0" alignment="start">
          <font face="Courier New" size="10"/>
          <geometryInfo x="1.12500" y="1.87500" width="0.87500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <text name="B_TITLE_ENDTIME" minWidowLines="1">
          <textSettings spacing="0"/>
          <geometryInfo x="0.00000" y="1.87500" width="1.12500"
           height="0.18750"/>
          <textSegment>
            <font face="Courier New" size="10"/>
            <string>
            <![CDATA[Title Endtime]]>
            </string>
          </textSegment>
        </text>
        <field name="F_TITLE_STARTDATE" source="TITLE_STARTDATE"
         minWidowLines="1" spacing="0" alignment="start">
          <font face="Courier New" size="10"/>
          <geometryInfo x="2.81250" y="1.87500" width="0.87500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <text name="B_TITLE_STARTDATE" minWidowLines="1">
          <textSettings spacing="0"/>
          <geometryInfo x="2.00000" y="1.87500" width="0.81250"
           height="0.37500"/>
          <textSegment>
            <font face="Courier New" size="10"/>
            <string>
            <![CDATA[Title
]]>
            </string>
          </textSegment>
          <textSegment>
            <font face="Courier New" size="10"/>
            <string>
            <![CDATA[Startdate]]>
            </string>
          </textSegment>
        </text>
        <field name="F_TITLE_INTERVAL" source="TITLE_INTERVAL"
         minWidowLines="1" spacing="0" alignment="start">
          <font face="Courier New" size="10"/>
          <geometryInfo x="4.37500" y="1.87500" width="0.87500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <text name="B_TITLE_INTERVAL" minWidowLines="1">
          <textSettings spacing="0"/>
          <geometryInfo x="3.68750" y="1.87500" width="0.68750"
           height="0.37500"/>
          <textSegment>
            <font face="Courier New" size="10"/>
            <string>
            <![CDATA[Title
]]>
            </string>
          </textSegment>
          <textSegment>
            <font face="Courier New" size="10"/>
            <string>
            <![CDATA[Interval]]>
            </string>
          </textSegment>
        </text>
        <field name="F_TITLE_ENDDATE" source="TITLE_ENDDATE" minWidowLines="1"
         spacing="0" alignment="start">
          <font face="Courier New" size="10"/>
          <geometryInfo x="5.87500" y="1.87500" width="0.87500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <text name="B_TITLE_ENDDATE" minWidowLines="1">
          <textSettings spacing="0"/>
          <geometryInfo x="5.25000" y="1.87500" width="0.62500"
           height="0.37500"/>
          <textSegment>
            <font face="Courier New" size="10"/>
            <string>
            <![CDATA[Title
]]>
            </string>
          </textSegment>
          <textSegment>
            <font face="Courier New" size="10"/>
            <string>
            <![CDATA[Enddate]]>
            </string>
          </textSegment>
        </text>
        <field name="F_TITLE_STARTTIME" source="TITLE_STARTTIME"
         minWidowLines="1" spacing="0" alignment="start">
          <font face="Courier New" size="10"/>
          <geometryInfo x="7.56250" y="1.87500" width="0.87500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <text name="B_TITLE_STARTTIME" minWidowLines="1">
          <textSettings spacing="0"/>
          <geometryInfo x="6.75000" y="1.87500" width="0.81250"
           height="0.37500"/>
          <textSegment>
            <font face="Courier New" size="10"/>
            <string>
            <![CDATA[Title
]]>
            </string>
          </textSegment>
          <textSegment>
            <font face="Courier New" size="10"/>
            <string>
            <![CDATA[Starttime]]>
            </string>
          </textSegment>
        </text>
        <field name="F_TITLE_EQT" source="TITLE_EQT" minWidowLines="1"
         spacing="0" alignment="start">
          <font face="Courier New" size="10"/>
          <geometryInfo x="8.87500" y="1.87500" width="0.87500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <text name="B_TITLE_EQT" minWidowLines="1">
          <textSettings spacing="0"/>
          <geometryInfo x="8.43750" y="1.87500" width="0.43750"
           height="0.37500"/>
          <textSegment>
            <font face="Courier New" size="10"/>
            <string>
            <![CDATA[Title
]]>
            </string>
          </textSegment>
          <textSegment>
            <font face="Courier New" size="10"/>
            <string>
            <![CDATA[Eqt]]>
            </string>
          </textSegment>
        </text>
      </frame>
      <matrix name="X_G_12" horizontalFrame="R_G_10" verticalFrame="R_G_9"
       xProductGroup="G_12">
        <geometryInfo x="1.12500" y="0.37500" width="1.43750" height="0.18750"
        />
      </matrix>
      <matrix name="X_G_4" horizontalFrame="R_G_2" verticalFrame="R_G_1"
       xProductGroup="G_4">
        <geometryInfo x="1.18750" y="1.12500" width="1.00000" height="0.37500"
        />
      </matrix>
    </body>
    <margin>
      <text name="B_OR$BODY_SECTION" minWidowLines="1">
        <textSettings justify="center" spacing="0"/>
        <geometryInfo x="0.00000" y="0.06250" width="11.00000"
         height="0.31250"/>
        <textSegment>
          <font face="Courier New" size="16" bold="yes" underline="yes"/>
          <string>
          <![CDATA[EA VAverage Occupancy Report]]>
          </string>
        </textSegment>
      </text>
      <text name="B_11" minWidowLines="1">
        <textSettings spacing="single"/>
        <geometryInfo x="0.50000" y="0.56250" width="1.06250" height="0.18750"
        />
        <textSegment>
          <font face="Courier New" size="10"/>
          <string>
          <![CDATA[Start Date:]]>
          </string>
        </textSegment>
      </text>
      <text name="B_12" minWidowLines="1">
        <textSettings spacing="single"/>
        <geometryInfo x="3.18750" y="0.56250" width="1.04163" height="0.18750"
        />
        <textSegment>
          <font face="Courier New" size="10"/>
          <string>
          <![CDATA[End Date:]]>
          </string>
        </textSegment>
      </text>
      <text name="B_13" minWidowLines="1">
        <textSettings spacing="single"/>
        <geometryInfo x="0.50000" y="0.75000" width="1.06250" height="0.18750"
        />
        <textSegment>
          <font face="Courier New" size="10"/>
          <string>
          <![CDATA[Start Time:]]>
          </string>
        </textSegment>
      </text>
      <text name="B_14" minWidowLines="1">
        <textSettings spacing="single"/>
        <geometryInfo x="3.18750" y="0.75000" width="0.93750" height="0.18750"
        />
        <textSegment>
          <font face="Courier New" size="10"/>
          <string>
          <![CDATA[End Time:]]>
          </string>
        </textSegment>
      </text>
      <text name="B_15" minWidowLines="1">
        <textSettings spacing="single"/>
        <geometryInfo x="0.50000" y="0.93750" width="1.04163" height="0.18750"
        />
        <textSegment>
          <font face="Courier New" size="10"/>
          <string>
          <![CDATA[Equipment:]]>
          </string>
        </textSegment>
      </text>
      <field name="F_1" source="STARTDATE" minWidowLines="1" spacing="0"
       alignment="start">
        <font face="Courier New" size="10" bold="yes"/>
        <geometryInfo x="1.68750" y="0.56250" width="1.25000" height="0.18750"
        />
      </field>
      <field name="F_2" source="STARTTIME" minWidowLines="1" spacing="0"
       alignment="start">
        <font face="Courier New" size="10" bold="yes"/>
        <geometryInfo x="1.68750" y="0.75000" width="1.25000" height="0.18750"
        />
      </field>
      <field name="F_3" source="EQUIPID" minWidowLines="1" spacing="single"
       alignment="start">
        <font face="Courier New" size="10" bold="yes"/>
        <geometryInfo x="1.68750" y="0.93750" width="1.25000" height="0.18750"
        />
      </field>
      <field name="F_4" source="ENDDATE" minWidowLines="1" spacing="single"
       alignment="start">
        <font face="Courier New" size="10" bold="yes"/>
        <geometryInfo x="4.18750" y="0.56250" width="1.25000" height="0.18750"
        />
      </field>
      <field name="F_5" source="ENDTIME" minWidowLines="1" spacing="0"
       alignment="start">
        <font face="Courier New" size="10" bold="yes"/>
        <geometryInfo x="4.18750" y="0.75000" width="1.25000" height="0.18750"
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
  sp_ea_avg_occ(:username,:equipid,:startdate,:enddate,:starttime,:endtime,:day,:holiday,:interval,:type);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="m_g_12_grpfrformattrigger">
      <textSource>
      <![CDATA[function M_G_12_GRPFRFormatTrigger return boolean is
begin

  -- Automatically Generated from Reports Builder.
  if (:TYPE = 'ALL')
  then
    return (FALSE);
  end if;

  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="lane4formula" returnType="character">
      <textSource>
      <![CDATA[function lane4Formula return Char is
begin
  return 'Lane '||:lane3;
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
      <![CDATA[function QUEUEFormula return Number is
begin
  if :congt_status=0 then
  	return 0;
  else
  	return abs(:q_end_point-:dn_point);
  end if;
end;]]>
      </textSource>
    </function>
    <function name="m_g_display_col3_grpfrformattr">
      <textSource>
      <![CDATA[function M_G_DISPLAY_COL3_GRPFRFormatTr return boolean is
begin

  -- Automatically Generated from Reports Builder.
  if (:SHOWIR != '1')
  then
    return (FALSE);
  end if;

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
  return 'Equipment: '||:EQUIPID;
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
-->

<html>

<head>
<meta name="GENERATOR" content="Oracle 9i Reports Developer"/>
<title> Your Title </title>



</head>


<body>
<h3> EMAS Arterial Average Occupancy Report </h3>
<table summary="">
<tr>
 <th><rw:field id="F_TITLE_STARTDATE" src="TITLE_STARTDATE" nullValue="&nbsp;"> F_TITLE_STARTDATE </rw:field></th>
 <th><rw:field id="F_TITLE_ENDDATE" src="TITLE_ENDDATE" nullValue="&nbsp;"> F_TITLE_ENDDATE </rw:field></th>
</tr>
<tr>
 <th><rw:field id="F_TITLE_STARTTIME" src="TITLE_STARTTIME" nullValue="&nbsp;"> F_TITLE_STARTTIME </rw:field></th>
 <th><rw:field id="F_TITLE_ENDTIME" src="TITLE_ENDTIME" nullValue="&nbsp;"> F_TITLE_ENDTIME </rw:field></th>
</tr>
<tr>
 <th><rw:field id="F_TITLE_INTERVAL" src="TITLE_INTERVAL" nullValue="&nbsp;"> F_TITLE_INTERVAL </rw:field></th>
</tr>
<tr>
 <th><rw:field id="F_TITLE_EQT" src="TITLE_EQT" nullValue="&nbsp;"> F_TITLE_EQT </rw:field></th>
</tr>
</table>

<rw:dataArea id="MG3GRPFR248">
<rw:foreach id="RG32481" src="G_3">
<!-- Start GetGroupHeader/n --> <table border="1">
<% if(request.getParameter("type").equals("ONE")){%>
 <caption>  <br>Lane <rw:field id="F_LANE" src="LANE" breakLevel="RG32481" breakValue="&nbsp;"> F_LANE </rw:field><br>
 </caption>
<%}%>
<br> 
<!-- End GetGroupHeader/n --> <!-- Header -->
 <tr>
  <th <rw:id id="HCALDATE248" asArray="no"/>>  </th>
  <rw:foreach id="RG12481" src="G_1">
   <th <rw:headers id="HFCALDATE248" src="HCALDATE248"/>><rw:field id="FCALDATE248" src="CAL_DATE" breakLevel="RG12481" breakValue="&nbsp;"> F_CAL_DATE </rw:field></th>
  </rw:foreach>
 </tr>
 <tr>
  <th <rw:id id="HBCALTIME248" asArray="no"/>> Time (hrs) </th>
  <rw:foreach id="RG12482" src="G_1">
   <th <rw:id id="HVAL248" asArray="no"/>>  </th>
  </rw:foreach>
  <th <rw:id id="HBFAvgVALPerCALTIME248" asArray="no"/>> Average </th>
  <th <rw:id id="HBFSumVALPerCALTIME248" asArray="no"/>> Total </th>
 </tr>
 <!-- Body -->
 <rw:foreach id="RG22483" src="G_2">
  <tr>
   <th <rw:id id="HFCALTIME248" breakLevel="RG22483" asArray="yes"/>><rw:field id="FCALTIME248" src="CAL_TIME" breakLevel="RG22483" breakValue="&nbsp;"> F_CAL_TIME </rw:field></th>
   <rw:foreach id="RG12484" src="G_1">
    <td valign="top">
     <table border="1">
      <rw:foreach id="RGUSERNAME12484" src="G_USERNAME1">
       <tr>
        <td <rw:headers id="HFVAL248" src="HVAL248"/>><rw:field id="FVAL248" src="VAL" nullValue="&nbsp;"> F_VAL </rw:field></td>
       </tr>
      </rw:foreach>
     </table>
    </td>
   </rw:foreach>
   <td <rw:headers id="HFAvgVALPerCALTIME248" src="HFCALTIME248 FCALTIME248"/>><rw:field id="FAvgVALPerCALTIME248" src="AvgVALPerCAL_TIME" nullValue="&nbsp;"> F_AvgVALPerCAL_TIME </rw:field></td>
   <td <rw:headers id="HFSumVALPerCALTIME248" src="HFCALTIME248 FCALTIME248"/>><rw:field id="FSumVALPerCALTIME248" src="SumVALPerCAL_TIME" nullValue="&nbsp;"> F_SumVALPerCAL_TIME </rw:field></td>
  </tr>
 </rw:foreach>
 <tr>
  <td> &nbsp; </td>
  <rw:foreach id="RG12485" src="G_1">
   <td> &nbsp; </td>
  </rw:foreach>
 </tr>
</table>
</rw:foreach>
</rw:dataArea> <!-- id="MG3GRPFR248" -->
<!-- End of Data Area Generated by Reports Developer -->
<!-- Data Area Generated by Reports Developer -->

<!-- Data Area Generated by Reports Developer -->
<br><br>
<% if(request.getParameter("type").equals("ONE")){%>
<rw:dataArea id="MG12GRPFR248">
	<table border="1">
		<tr>
			<td>
				<table border="1">
					<tr>
						<th <rw:id id="HBCALTIME2248" asArray="no"/>> Time (hrs) </th>
					</tr>
					 <rw:foreach id="RG102483" src="G_10">
						<tr>
							<th <rw:id id="HFCALTIME2248" breakLevel="RG102483" asArray="yes"/>><rw:field id="FCALTIME2248" src="CAL_TIME2" breakLevel="RG102483" breakValue="&nbsp;"> F_CAL_TIME2 </rw:field></th>
						</tr>
					</rw:foreach>
				</table>
			</td>
			<td>
				<table border="1">
					<tr>
						<rw:foreach id="RG92481" src="G_9">
							<th colspan=2 <rw:headers id="HFlane4248" src="Hlane4248"/>><rw:field id="Flane4248" src="lane4" breakLevel="RG92481" breakValue="&nbsp;"> F_lane4 </rw:field></th>
						</rw:foreach>
					</tr>
					<tr>
						<rw:foreach id="RG92482" src="G_9">
							<td <rw:id id="HBDISPLAYCOL1248" asArray="no"/>> Average </td>
							<td <rw:id id="HBDISPLAYCOL2248" asArray="no"/>> Total </td>
						</rw:foreach>
					</tr>
					<rw:foreach id="RG102484" src="G_10">
					<tr>
						<rw:foreach id="RG92483" src="G_9">
						<rw:foreach id="RGUSERNAME32484" src="G_USERNAME3">
							<td <rw:headers id="HFDISPLAYCOL1248" src="HBDISPLAYCOL1248"/>><rw:field id="FDISPLAYCOL1248" src="DISPLAY_COL1" nullValue="&nbsp;"> F_DISPLAY_COL1 </rw:field></td>
							<td <rw:headers id="HFDISPLAYCOL2248" src="HBDISPLAYCOL2248"/>><rw:field id="FDISPLAYCOL2248" src="DISPLAY_COL2" nullValue="&nbsp;"> F_DISPLAY_COL2 </rw:field></td>
						</rw:foreach>
						</rw:foreach>
					</tr>
					</rw:foreach>
				</table>
			</td>
		</tr>
	</table>
</rw:dataArea>
<%}%>
<!-- id="MG12GRPFR248" -->
<!-- End of Data Area Generated by Reports Developer -->
<!-- Data Area Generated by Reports Developer -->

<% if(request.getParameter("showir").equals("1")){%>
<br><br>
<rw:dataArea id="MGDISPLAYCOL3GRPFR248">
<table border="1" summary="">
<caption> IR Summary </caption>
 <!-- Header -->
 <thead>
  <tr>
   <th <rw:id id="HBDISPLAYCOL3248" asArray="no"/>> Date </th>
   <th <rw:id id="HBDISPLAYCOL4248" asArray="no"/>> Start Time </th>
   <th <rw:id id="HBDISPLAYCOL7248" asArray="no"/>> End Time </th>
   <th <rw:id id="HBIRID248" asArray="no"/>> IR ID </th>
   <th <rw:id id="HBIRTYPE248" asArray="no"/>> Ir Type </th>
   <th <rw:id id="HBUPPOINT248" asArray="no"/>> Start Point </th>
   <th <rw:id id="HBDNPOINT248" asArray="no"/>> End Point </th>
   <th <rw:id id="HBQUEUE248" asArray="no"/>> Queue </th>
  </tr>
 </thead>
 <!-- Body -->
 <tbody>
  <rw:foreach id="RGDISPLAYCOL32481" src="G_DISPLAY_COL3">
   <tr>
    <td <rw:headers id="HFDISPLAYCOL3248" src="HBDISPLAYCOL3248"/>><rw:field id="FDISPLAYCOL3248" src="DISPLAY_COL3" nullValue="&nbsp;"> F_DISPLAY_COL3 </rw:field></td>
    <td <rw:headers id="HFDISPLAYCOL4248" src="HBDISPLAYCOL4248"/>><rw:field id="FDISPLAYCOL4248" src="DISPLAY_COL4" nullValue="&nbsp;"> F_DISPLAY_COL4 </rw:field></td>
    <td <rw:headers id="HFDISPLAYCOL7248" src="HBDISPLAYCOL7248"/>><rw:field id="FDISPLAYCOL7248" src="DISPLAY_COL7" nullValue="&nbsp;"> F_DISPLAY_COL7 </rw:field></td>
    <td <rw:headers id="HFIRID248" src="HBIRID248"/>><rw:field id="FIRID248" src="IR_ID" nullValue="&nbsp;"> F_IR_ID </rw:field></td>
    <td <rw:headers id="HFIRTYPE248" src="HBIRTYPE248"/>><rw:field id="FIRTYPE248" src="IR_TYPE" nullValue="&nbsp;"> F_IR_TYPE </rw:field></td>
    <td <rw:headers id="HFUPPOINT248" src="HBUPPOINT248"/>><rw:field id="FUPPOINT248" src="UP_POINT" nullValue="&nbsp;"> F_UP_POINT </rw:field></td>
    <td <rw:headers id="HFDNPOINT248" src="HBDNPOINT248"/>><rw:field id="FDNPOINT248" src="DN_POINT" nullValue="&nbsp;"> F_DN_POINT </rw:field></td>
    <td <rw:headers id="HFQUEUE248" src="HBQUEUE248"/>><rw:field id="FQUEUE248" src="QUEUE" nullValue="&nbsp;"> F_QUEUE </rw:field></td>
   </tr>
  </rw:foreach>
 </tbody>
 <tr>
 </tr>
</table>  
</rw:dataArea> <!-- id="MGDISPLAYCOL3GRPFR248" -->  
<% } %>   
<!-- End of Data Area Generated by Reports Developer -->




</body>
</html>

<!--
</rw:report> 
-->
