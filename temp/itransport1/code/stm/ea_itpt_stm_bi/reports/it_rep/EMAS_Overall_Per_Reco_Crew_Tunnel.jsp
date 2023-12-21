<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<!--
<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EMAS_Overall_Per_Reco_Crew" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EMAS_OVERALL_PER_RECO_CREW" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <reportHtmlEscapes>
    <beforeReportHtmlEscape>
    <![CDATA[<html>
<head>
<meta http-equiv="Content-Type"  content="text/html; charset=&Encoding">
</head>
<body dir=&Direction bgcolor="#ffffff">
]]>
    </beforeReportHtmlEscape>
    <afterPageHtmlEscape>
    <![CDATA[<hr size=5 noshade>
]]>
    </afterPageHtmlEscape>
    <beforeFormHtmlEscape>
    <![CDATA[<html>
<head>
<meta http-equiv="Content-Type"  content="text/html; charset=&Encoding">
</head>
<body dir=&Direction bgcolor="#ffffff">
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
    <![CDATA[<HTML>
<TITLE>Oracle HTML Navigator</TITLE>
<HEAD>
<SCRIPT LANGUAGE = "JavaScript">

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
<FORM NAME="ThisForm" onSubmit="pagenum(this); return false;">
<center><table><tr>
<td> <INPUT TYPE="button"  VALUE="<< " onClick="first(this.form)">
<td> <INPUT TYPE="button"  VALUE=" < " onClick="back(this.form)">
<td> <INPUT TYPE="button"  VALUE="Page:" onClick="pagenum(this.form)">
<td> <INPUT NAME="reqpage" VALUE="1" SIZE=2>
<td> <INPUT TYPE="button"  VALUE=" > " onClick="forward(this.form)">
<td> <INPUT TYPE="button"  VALUE=" >>" onClick="last(this.form)">
</table></center>
</FORM></BODY>
</HTML>
]]>
    </pageNavigationHtmlEscape>
  </reportHtmlEscapes>
  <data>
    <userParameter name="P_SELECTEDYEAR" datatype="character" width="40"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_RESPONSE" datatype="number" precision="10"
     initialValue="12" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_CLEARANCE" datatype="number" precision="10"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_CLEARANCE1" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_RESPONSE1" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_2">
      <select canParse="no">
      <![CDATA[SELECT ALL to_char(to_date(EMAS2734.YYYYMM,'YYYYMM'),'Mon-YY') MMMYY,  EMAS2734.YYYYMM,   

decode(sum(EMAS2734.NO_CASE_RESP), 0, 0,(sum(rspclr.NO_RESP)/sum(EMAS2734.NO_CASE_RESP))*100)  RESP_PERCENT, 

decode(sum(EMAS2734.NO_CASE_CLEARED), 0, 0,(sum(rspclr.NO_CLEARED)/sum(EMAS2734.NO_CASE_CLEARED))*100) CLEAR_PERCENT  


FROM EMAS2734    

left outer join 

(select YYYYMM, eway_name,  
count(case when response <= :P_CLEARANCE1 then 1 else null end)  as NO_RESP,  
count(case when clearance <= :P_RESPONSE1  then 1 else null end)  as NO_CLEARED      
from EMAS2734 where 
YYYYMM >= TO_CHAR(ADD_MONTHS(TO_DATE( :P_SELECTEDYEAR, 'yyyymm') ,-12),'YYYYMM') and YYYYMM <= :P_SELECTEDYEAR   
AND  detail_flag is not null and detail_flag = 'Y'   
AND response <=  :P_CLEARANCE1 OR clearance <=  :P_RESPONSE1    
group by YYYYMM, eway_name   
)  rspclr on EMAS2734.YYYYMM = rspclr.YYYYMM and EMAS2734.eway_name = rspclr.eway_name    

WHERE EMAS2734.YYYYMM >= TO_CHAR(ADD_MONTHS(TO_DATE( :P_SELECTEDYEAR, 'yyyymm') ,-12),'YYYYMM') and EMAS2734.YYYYMM <= :P_SELECTEDYEAR  
AND EMAS2734.detail_flag is null or EMAS2734.detail_flag <> 'Y'      

GROUP BY EMAS2734.YYYYMM  

ORDER  BY EMAS2734.YYYYMM  
]]>
      </select>
      <displayInfo x="3.87500" y="1.09363" width="0.69995" height="0.19995"/>
      <group name="G_MMMYY1">
        <displayInfo x="3.46753" y="1.75208" width="1.59839" height="1.28516"
        />
        <dataItem name="MMMYY1" datatype="vchar2" columnOrder="16" width="6"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Mmmyy1">
          <dataDescriptor expression="MMMYY" descriptiveExpression="MMMYY"
           order="1" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="YYYYMM1" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="17" width="6"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm1">
          <dataDescriptor expression="YYYYMM" descriptiveExpression="YYYYMM"
           order="2" oracleDatatype="aFixedChar" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT1" oracleDatatype="number"
         columnOrder="18" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent1">
          <dataDescriptor expression="RESP_PERCENT"
           descriptiveExpression="RESP_PERCENT" order="3"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT1" oracleDatatype="number"
         columnOrder="19" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent1">
          <dataDescriptor expression="CLEAR_PERCENT"
           descriptiveExpression="CLEAR_PERCENT" order="4"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
  </data>
  <layout>
  <section name="header" width="9.50000">
    <body width="8.50000" height="10.99976">
      <location y="0.00012"/>
    </body>
  </section>
  <section name="trailer" width="9.50000">
    <body width="8.50000" height="10.99976">
      <location y="0.00012"/>
    </body>
  </section>
  <section name="main" width="11.00000" height="12.00000">
    <body width="10.00000" height="10.00000">
      <location y="0.43750"/>
      <frame name="M_3">
        <geometryInfo x="0.06250" y="0.00000" width="9.87500" height="5.87500"
        />
        <advancedLayout printObjectOnPage="firstPage"
         basePrintingOn="enclosingObject"/>
        <text name="B_16" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="0.37500" y="0.12500" width="8.00000"
           height="0.26038"/>
          <advancedLayout printObjectOnPage="firstPage"
           basePrintingOn="anchoringObject"/>
          <textSegment>
            <font face="Arial" size="16" bold="yes"/>
            <string>
            <![CDATA[OVERALL PERFORMANCE OF RECOVERY CREW (TUNNELS)]]>
            </string>
          </textSegment>
        </text>
        <text name="B_15" minWidowLines="1">
          <textSettings spacing="0"/>
          <geometryInfo x="0.31250" y="5.56250" width="1.97913"
           height="0.18750"/>
          <advancedLayout printObjectOnPage="firstPage"
           basePrintingOn="enclosingObject"/>
          <textSegment>
            <font face="Courier New" size="12" bold="yes"/>
            <string>
            <![CDATA[Response threshold:]]>
            </string>
          </textSegment>
        </text>
        <field name="F_10" source="P_RESPONSE1" minWidowLines="1" spacing="0"
         alignment="center">
          <font face="Courier New" size="12" bold="yes"/>
          <geometryInfo x="2.31250" y="5.56250" width="0.31250"
           height="0.18750"/>
          <advancedLayout printObjectOnPage="firstPage"
           basePrintingOn="enclosingObject"/>
        </field>
        <text name="B_14" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="2.62500" y="5.56250" width="0.52087"
           height="0.18750"/>
          <advancedLayout printObjectOnPage="firstPage"
           basePrintingOn="enclosingObject"/>
          <textSegment>
            <font face="Courier New" size="12" bold="yes"/>
            <string>
            <![CDATA[mins]]>
            </string>
          </textSegment>
        </text>
        <text name="B_13" minWidowLines="1">
          <textSettings spacing="0"/>
          <geometryInfo x="4.12500" y="5.56250" width="2.12500"
           height="0.25000"/>
          <advancedLayout printObjectOnPage="firstPage"
           basePrintingOn="enclosingObject"/>
          <textSegment>
            <font face="Courier New" size="12" bold="yes"/>
            <string>
            <![CDATA[Clearance threshold:]]>
            </string>
          </textSegment>
        </text>
        <field name="F_9" source="P_CLEARANCE1" minWidowLines="1" spacing="0"
         alignment="center">
          <font face="Courier New" size="12" bold="yes"/>
          <geometryInfo x="6.25000" y="5.56250" width="0.37500"
           height="0.18750"/>
          <advancedLayout printObjectOnPage="firstPage"
           basePrintingOn="enclosingObject"/>
        </field>
        <text name="B_12" minWidowLines="1">
          <textSettings spacing="0"/>
          <geometryInfo x="6.68750" y="5.56250" width="0.50000"
           height="0.18750"/>
          <advancedLayout printObjectOnPage="firstPage"
           basePrintingOn="enclosingObject"/>
          <textSegment>
            <font face="Courier New" size="12" bold="yes"/>
            <string>
            <![CDATA[mins]]>
            </string>
          </textSegment>
        </text>
        <graph name="CT_2">
          <geometryInfo x="0.12500" y="0.56250" width="9.81250"
           height="4.62500"/>
          <graphDefinition>
          <![CDATA[<rw:graph id="CT_2" src="G_MMMYY1" groups="MMMYY1" dataValues="RESP_PERCENT1,CLEAR_PERCENT1">
<!--
<?xml version="1.0" ?>
<Graph version="3.2.0.22" markerDisplayed="true" markerShapeInLegend="true" graphType="LINE_VERT_ABS">
<SeriesItems defaultMarkerShape="MS_AUTOMATIC" defaultFitlineType="FT_NONE"/>
<Y1Axis axisMinAutoScaled="false" axisMinValue="0.0" axisMaxAutoScaled="false" axisMaxValue="120.0" majorTickStepAutomatic="false" majorTickStep="20.0"/>
</Graph>

-->
</rw:graph>]]>
          </graphDefinition>
        </graph>
      </frame>
      <frame name="M_2">
        <geometryInfo x="0.06250" y="6.00000" width="9.87500" height="0.68750"
        />
        <generalLayout verticalElasticity="variable"/>
        <advancedLayout printObjectOnPage="firstPage"
         basePrintingOn="enclosingObject" formatTrigger="m_2formattrigger"/>
        <text name="B_11" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="0.06250" y="6.00000" width="1.75000"
           height="0.18750"/>
          <advancedLayout printObjectOnPage="firstPage"
           basePrintingOn="enclosingObject"/>
          <visualSettings linePattern="solid"/>
          <textSegment>
            <font face="Courier New" size="10" bold="yes"/>
            <string>
            <![CDATA[Month]]>
            </string>
          </textSegment>
        </text>
        <text name="B_10" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="0.06250" y="6.18750" width="1.75000"
           height="0.18750"/>
          <advancedLayout printObjectOnPage="firstPage"
           basePrintingOn="enclosingObject"/>
          <visualSettings linePattern="solid"/>
          <textSegment>
            <font face="Courier New" size="10" bold="yes"/>
            <string>
            <![CDATA[Response ]]>
            </string>
          </textSegment>
          <textSegment>
            <font face="Arial" size="9"/>
            <string>
            <![CDATA[within threshold]]>
            </string>
          </textSegment>
        </text>
        <text name="B_9" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="0.06250" y="6.37500" width="1.75000"
           height="0.18750"/>
          <advancedLayout printObjectOnPage="firstPage"
           basePrintingOn="enclosingObject"/>
          <visualSettings linePattern="solid"/>
          <textSegment>
            <font face="Courier New" size="10" bold="yes"/>
            <string>
            <![CDATA[Clearance ]]>
            </string>
          </textSegment>
          <textSegment>
            <font face="Arial" size="9"/>
            <string>
            <![CDATA[within threshold]]>
            </string>
          </textSegment>
        </text>
        <repeatingFrame name="R_2" source="G_MMMYY1"
         printDirection="acrossDown" minWidowRecords="1" columnMode="no">
          <geometryInfo x="1.81250" y="6.00000" width="0.62500"
           height="0.56250"/>
          <generalLayout horizontalElasticity="variable"/>
          <advancedLayout printObjectOnPage="firstPage"
           basePrintingOn="enclosingObject"/>
          <field name="F_8" source="MMMYY1" minWidowLines="1" spacing="0"
           alignment="center">
            <font face="Courier New" size="10" bold="yes"/>
            <geometryInfo x="1.81250" y="6.00000" width="0.62500"
             height="0.18750"/>
            <advancedLayout printObjectOnPage="firstPage"
             basePrintingOn="enclosingObject"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_7" source="RESP_PERCENT1" minWidowLines="1"
           formatMask="NN0.0" spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="1.81250" y="6.18750" width="0.62500"
             height="0.18750"/>
            <advancedLayout printObjectOnPage="firstPage"
             basePrintingOn="enclosingObject"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_6" source="CLEAR_PERCENT1" minWidowLines="1"
           formatMask="NN0.0" spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="1.81250" y="6.37500" width="0.62500"
             height="0.18750"/>
            <advancedLayout printObjectOnPage="firstPage"
             basePrintingOn="enclosingObject"/>
            <visualSettings linePattern="solid"/>
          </field>
        </repeatingFrame>
      </frame>
    </body>
  </section>
  </layout>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  --SP_EA_OVR_PER_RECO_CRW(:P_SELECTEDYEAR,:P_RESPONSE,:P_CLEARANCE);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="m_2formattrigger">
      <textSource>
      <![CDATA[function M_2FormatTrigger return boolean is
begin
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate defaultReportType="matrix" versionFlags2="0" templateName=""
  />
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

<rw:style id="yourStyle">
   <!-- Report Wizard inserts style link clause here -->
</rw:style>

</head>


<body>

<rw:dataArea id="yourDataArea">
   <!-- Report Wizard inserts the default jsp here -->
</rw:dataArea>



</body>
</html>

<!--
</rw:report> 
-->
