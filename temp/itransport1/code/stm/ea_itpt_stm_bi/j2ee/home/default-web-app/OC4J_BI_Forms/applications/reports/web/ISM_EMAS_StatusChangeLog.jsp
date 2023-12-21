<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="text/html;charset=ISO-8859-1" %>
<!--
<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="STATUS CHANGE LOG" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="STATUS CHANGE LOG" xmlPrologType="text">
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
    <![CDATA[<html>
<TITLE>Oracle html Navigator</TITLE>
<HEAD>
<script LANGUAGE = "JavaScript">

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
</script>
</head>

<body>
<FORM NAME="ThisForm" onSubmit="pagenum(this); return false;">
<center><table><tr>
<td> <INPUT TYPE="button"  VALUE="<< " onClick="first(this.form)">
<td> <INPUT TYPE="button"  VALUE=" < " onClick="back(this.form)">
<td> <INPUT TYPE="button"  VALUE="Page:" onClick="pagenum(this.form)">
<td> <INPUT NAME="reqpage" VALUE="1" SIZE=2>
<td> <INPUT TYPE="button"  VALUE=" > " onClick="forward(this.form)">
<td> <INPUT TYPE="button"  VALUE=" >>" onClick="last(this.form)">
</table></center>
</FORM></body>
</html>
]]>
    </pageNavigationHtmlEscape>
  </reportHtmlEscapes>
  <data>
    <userParameter name="time1" datatype="date" precision="10"
     inputMask="DD/MM/RRRR HH24MI" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="time2" datatype="date" precision="10"
     inputMask="DD/MM/RRRR HH24MI" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[select distinct date_time,change_code,equip_id,command,msg  from EMAS_STATUS_CHANGE_LOG]]>
      </select>
      <displayInfo x="2.06445" y="0.35266" width="1.13330" height="0.27637"/>
      <group name="G_DATE_TIME">
        <displayInfo x="1.88342" y="1.12903" width="1.48047" height="1.79785"
        />
        <dataItem name="DATE_TIME" datatype="date" oracleDatatype="date"
         columnOrder="13" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Date Time">
          <dataDescriptor expression="date_time"
           descriptiveExpression="DATE_TIME" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CHANGE_CODE" datatype="vchar2" columnOrder="14"
         width="3" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Change Code">
          <dataDescriptor expression="change_code"
           descriptiveExpression="CHANGE_CODE" order="2" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_ID" datatype="vchar2" columnOrder="15"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Equip Id">
          <dataDescriptor expression="equip_id"
           descriptiveExpression="EQUIP_ID" order="3" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="COMMAND" datatype="vchar2" columnOrder="16" width="3"
         defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Command">
          <dataDescriptor expression="command" descriptiveExpression="COMMAND"
           order="4" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="MSG" datatype="vchar2" columnOrder="17" width="256"
         defaultWidth="200000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Msg">
          <dataDescriptor expression="msg" descriptiveExpression="MSG"
           order="5" width="256"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_loc" source="cf_locformula" datatype="character"
         width="200" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Loc"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
  </data>
  <layout>
  <section name="main">
    <body>
      <frame name="M_G_DATE_TIME_GRPFR">
        <geometryInfo x="0.06250" y="0.68750" width="7.31250" height="0.81250"
        />
        <generalLayout verticalElasticity="expand"/>
        <visualSettings fillPattern="transparent"/>
        <repeatingFrame name="R_G_DATE_TIME" source="G_DATE_TIME"
         printDirection="down" minWidowRecords="1" columnMode="no">
          <geometryInfo x="0.06250" y="1.18750" width="7.31250"
           height="0.31250"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings fillPattern="transparent"
           fillBackgroundColor="TableCell" linePattern="solid"/>
          <field name="F_DATE_TIME" source="DATE_TIME" minWidowLines="1"
           formatMask="DD/MM/RR HH24:MI" spacing="0" alignment="center">
            <font face="Arial" size="10"/>
            <geometryInfo x="0.06250" y="1.18750" width="1.06250"
             height="0.31250"/>
            <generalLayout verticalElasticity="expand"/>
          </field>
          <field name="F_CHANGE_CODE" source="CHANGE_CODE" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Arial" size="10"/>
            <geometryInfo x="1.12500" y="1.18750" width="0.68750"
             height="0.31250"/>
            <generalLayout verticalElasticity="expand"/>
          </field>
          <field name="F_EQUIP_ID" source="EQUIP_ID" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Arial" size="10"/>
            <geometryInfo x="1.81250" y="1.18750" width="1.00000"
             height="0.31250"/>
            <generalLayout verticalElasticity="expand"/>
          </field>
          <field name="F_LOCATION" source="CF_loc" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Arial" size="9"/>
            <geometryInfo x="2.81250" y="1.18750" width="2.18750"
             height="0.31250"/>
            <generalLayout verticalElasticity="expand"/>
          </field>
          <field name="F_COMMAND" source="COMMAND" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Arial" size="10"/>
            <geometryInfo x="5.18750" y="1.18750" width="0.81250"
             height="0.31250"/>
            <generalLayout verticalElasticity="expand"/>
          </field>
          <field name="F_MSG" source="MSG" minWidowLines="1" spacing="0"
           alignment="center">
            <font face="Arial" size="9"/>
            <geometryInfo x="6.00000" y="1.18750" width="1.25000"
             height="0.31250"/>
            <generalLayout verticalElasticity="expand"/>
          </field>
          <line name="B_9" arrow="none" stretchWithFrame="R_G_DATE_TIME">
            <geometryInfo x="1.12500" y="1.18750" width="0.00000"
             height="0.31250"/>
            <visualSettings fillBackgroundColor="r25g50b75"
             linePattern="solid"/>
            <points>
              <point x="1.12500" y="1.18750"/>
              <point x="1.12500" y="1.50000"/>
            </points>
          </line>
          <line name="B_10" arrow="none" stretchWithFrame="R_G_DATE_TIME">
            <geometryInfo x="1.81250" y="1.18750" width="0.00000"
             height="0.31250"/>
            <visualSettings fillBackgroundColor="r25g50b75"
             linePattern="solid"/>
            <points>
              <point x="1.81250" y="1.18750"/>
              <point x="1.81250" y="1.50000"/>
            </points>
          </line>
          <line name="B_11" arrow="none" stretchWithFrame="R_G_DATE_TIME">
            <geometryInfo x="2.81250" y="1.18750" width="0.00000"
             height="0.31250"/>
            <visualSettings fillBackgroundColor="r25g50b75"
             linePattern="solid"/>
            <points>
              <point x="2.81250" y="1.18750"/>
              <point x="2.81250" y="1.50000"/>
            </points>
          </line>
          <line name="B_13" arrow="none" stretchWithFrame="R_G_DATE_TIME">
            <geometryInfo x="6.00000" y="1.18750" width="0.00000"
             height="0.31250"/>
            <visualSettings fillBackgroundColor="r25g50b75"
             linePattern="solid"/>
            <points>
              <point x="6.00000" y="1.18750"/>
              <point x="6.00000" y="1.50000"/>
            </points>
          </line>
          <line name="B_12" arrow="none" stretchWithFrame="R_G_DATE_TIME">
            <geometryInfo x="5.18750" y="1.18762" width="0.00000"
             height="0.31238"/>
            <visualSettings fillBackgroundColor="r25g50b75"
             linePattern="solid"/>
            <points>
              <point x="5.18750" y="1.18762"/>
              <point x="5.18750" y="1.50000"/>
            </points>
          </line>
        </repeatingFrame>
        <frame name="M_G_DATE_TIME_HDR">
          <geometryInfo x="0.06250" y="0.68750" width="7.31250"
           height="0.50000"/>
          <advancedLayout printObjectOnPage="allPage"
           basePrintingOn="enclosingObject"/>
          <visualSettings fillPattern="transparent"
           fillBackgroundColor="TableHeading"/>
          <text name="B_DATE_TIME" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="0.31250" y="0.81250" width="0.75000"
             height="0.25000"/>
            <visualSettings fillBackgroundColor="TableHeading"/>
            <textSegment>
              <font face="Arial" size="10" bold="yes" textColor="TextColor"/>
              <string>
              <![CDATA[Date Time]]>
              </string>
            </textSegment>
          </text>
          <text name="B_CHANGE_CODE" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="1.12500" y="0.68750" width="0.68750"
             height="0.50000"/>
            <visualSettings fillBackgroundColor="TableHeading"/>
            <textSegment>
              <font face="Arial" size="10" bold="yes" textColor="TextColor"/>
              <string>
              <![CDATA[Status
]]>
              </string>
            </textSegment>
            <textSegment>
              <font face="Arial" size="10" bold="yes" textColor="TextColor"/>
              <string>
              <![CDATA[Change
]]>
              </string>
            </textSegment>
            <textSegment>
              <font face="Arial" size="10" bold="yes" textColor="TextColor"/>
              <string>
              <![CDATA[Code]]>
              </string>
            </textSegment>
          </text>
          <text name="B_EQUIP_ID" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="1.81250" y="0.93750" width="1.00000"
             height="0.25000"/>
            <visualSettings fillBackgroundColor="r25g50b75"/>
            <textSegment>
              <font face="Arial" size="10" bold="yes" textColor="TextColor"/>
              <string>
              <![CDATA[Equipment No]]>
              </string>
            </textSegment>
          </text>
          <text name="B_LOCATION" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="3.43750" y="0.93750" width="1.00000"
             height="0.25000"/>
            <visualSettings fillBackgroundColor="r25g50b75"/>
            <textSegment>
              <font face="Arial" size="10" bold="yes" textColor="TextColor"/>
              <string>
              <![CDATA[Location]]>
              </string>
            </textSegment>
          </text>
          <text name="B_COMMAND" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="5.18750" y="0.93750" width="0.81250"
             height="0.25000"/>
            <visualSettings fillBackgroundColor="r25g50b75"/>
            <textSegment>
              <font face="Arial" size="10" bold="yes" textColor="TextColor"/>
              <string>
              <![CDATA[Command]]>
              </string>
            </textSegment>
          </text>
          <text name="B_MSG" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="6.00000" y="0.93750" width="1.31250"
             height="0.25000"/>
            <visualSettings fillBackgroundColor="r25g50b75"/>
            <textSegment>
              <font face="Arial" size="10" bold="yes" textColor="TextColor"/>
              <string>
              <![CDATA[Message]]>
              </string>
            </textSegment>
          </text>
          <line name="B_2" arrow="none">
            <geometryInfo x="1.12500" y="0.68750" width="0.00000"
             height="0.50000"/>
            <visualSettings linePattern="solid"/>
            <points>
              <point x="1.12500" y="1.18750"/>
              <point x="1.12500" y="0.68750"/>
            </points>
          </line>
          <line name="B_3" arrow="none">
            <geometryInfo x="1.81250" y="0.68750" width="0.00000"
             height="0.50000"/>
            <visualSettings linePattern="solid"/>
            <points>
              <point x="1.81250" y="1.18750"/>
              <point x="1.81250" y="0.68750"/>
            </points>
          </line>
          <line name="B_4" arrow="none">
            <geometryInfo x="2.81250" y="0.93750" width="0.00000"
             height="0.25000"/>
            <visualSettings linePattern="solid"/>
            <points>
              <point x="2.81250" y="1.18750"/>
              <point x="2.81250" y="0.93750"/>
            </points>
          </line>
          <line name="B_6" arrow="none">
            <geometryInfo x="6.00000" y="0.93750" width="0.00000"
             height="0.25000"/>
            <visualSettings linePattern="solid"/>
            <points>
              <point x="6.00000" y="1.18750"/>
              <point x="6.00000" y="0.93750"/>
            </points>
          </line>
          <line name="B_7" arrow="none">
            <geometryInfo x="1.81250" y="0.93750" width="5.56250"
             height="0.00000"/>
            <visualSettings linePattern="solid"/>
            <points>
              <point x="1.81250" y="0.93750"/>
              <point x="7.37500" y="0.93750"/>
            </points>
          </line>
          <text name="B_8" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="3.37500" y="0.68750" width="1.41333"
             height="0.22363"/>
            <textSegment>
              <font face="Arial" size="10" bold="yes" textColor="TextColor"/>
              <string>
              <![CDATA[Description]]>
              </string>
            </textSegment>
          </text>
          <line name="B_5" arrow="none">
            <geometryInfo x="5.18750" y="0.93750" width="0.00000"
             height="0.25000"/>
            <visualSettings fillBackgroundColor="r25g50b75"
             linePattern="solid"/>
            <points>
              <point x="5.18750" y="0.93750"/>
              <point x="5.18750" y="1.18750"/>
            </points>
          </line>
          <rectangle name="B_14">
            <geometryInfo x="0.06250" y="0.68750" width="7.31250"
             height="0.50000"/>
            <visualSettings fillBackgroundColor="r25g50b75"
             linePattern="solid"/>
            <points>
              <point x="0.06250" y="0.68750"/>
              <point x="7.31250" y="0.50000"/>
            </points>
          </rectangle>
        </frame>
      </frame>
      <text name="B_tbp" minWidowLines="1">
        <textSettings justify="center" spacing="0"/>
        <geometryInfo x="0.18750" y="0.00000" width="7.00000" height="0.31250"
        />
        <textSegment>
          <font face="Arial" size="12" bold="yes"/>
          <string>
          <![CDATA[STATUS CHANGE LOG
]]>
          </string>
        </textSegment>
      </text>
      <text name="B_15" minWidowLines="1">
        <textSettings justify="center" spacing="0"/>
        <geometryInfo x="0.43750" y="0.43750" width="1.09338" height="0.17102"
        />
        <visualSettings fillBackgroundColor="r25g50b75"/>
        <textSegment>
          <font face="Arial" size="10"/>
          <string>
          <![CDATA[Start Date/Time:]]>
          </string>
        </textSegment>
      </text>
      <text name="B_16" minWidowLines="1">
        <textSettings justify="center" spacing="0"/>
        <geometryInfo x="4.31250" y="0.43750" width="1.02661" height="0.17102"
        />
        <visualSettings fillBackgroundColor="r25g50b75"/>
        <textSegment>
          <font face="Arial" size="10"/>
          <string>
          <![CDATA[End Date/Time:]]>
          </string>
        </textSegment>
      </text>
      <field name="F_1" source="time1" minWidowLines="1"
       formatMask="DD/MM/RR HH24:MI" spacing="0" alignment="start">
        <font face="Arial" size="10"/>
        <geometryInfo x="1.56250" y="0.43750" width="1.75000" height="0.25000"
        />
        <visualSettings fillBackgroundColor="r25g50b75"/>
      </field>
      <field name="F_2" source="time2" minWidowLines="1"
       formatMask="DD/MM/RR HH24:MI" spacing="0" alignment="start">
        <font face="Arial" size="10"/>
        <geometryInfo x="5.37500" y="0.43750" width="1.75000" height="0.25000"
        />
        <visualSettings fillBackgroundColor="r25g50b75"/>
      </field>
    </body>
  </section>
  </layout>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
SP_EMAS_STATUS_CHANGE_LOG(:time1,:time2);
return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="sp_emas29123">
      <textSource>
      <![CDATA[PROCEDURE sp_emas29123(time1 in date, time2 in date) IS

BEGIN
  
for c1 in (
select distinct a.date_time,a.equip_id, a.attribute_type, a.attribute, c.remote_cmd_type
from dbo.hist_attribute a, hist_attribute_cmd c
where a.attribute_type = c.attribute_type and a.date_time between :time1 and :time2) loop

insert into emas29(date_time,change_code,equip_id,location,command,msg)
values(c1.date_time,c1.attribute_type,c1.equip_id,null,c1.remote_cmd_type,c1.attribute);

end loop;

UPDATE EMAS29 A
SET msg= 
		 	  (SELECT code_desc FROM EMAS_CODE_MAPPING B 
			  WHERE A.msg = B.code AND A.command = B.ctrl_type AND SUBSTR(A.equip_id,3,3)  IN (SUBSTR(B.class_id,1,3),SUBSTR(B.class_id,5,3),SUBSTR(B.class_id,9,3)))
WHERE LENGTH(A.MSG) < 3 ;

--commit;

END;]]>
      </textSource>
    </function>
    <function name="cf_locformula" returnType="character">
      <textSource>
      <![CDATA[function CF_locFormula return Char is

/*
begin
l_loc varchar2(200);
	l_loc:=sf_emas29_loc(:equip_id);
	return(l_loc);
end;
*/


L_EQUIP_TYPE		VARCHAR2(3);		

L_TABLE_NAME		VARCHAR2(50);
L_LOC_DESC			VARCHAR2(200);

--TYPE CUR IS REF CURSOR RETURN GISDBO.GIS_VMS_ATTR.LOC_DESC%TYPE;
--GISDBO.GIS_VMS_ATTR%LOC_DESC;
--L_CUR CUR;
L_CONNID	EXEC_SQL.CONNTYPE;
L_CURSOR	EXEC_SQL.CURSTYPE;
L_RET			PLS_INTEGER;
begin

	IF UPPER(SUBSTR(:EQUIP_ID,1,2))='AX' THEN
			RETURN('TUNNEL');
	END IF;
	
	L_EQUIP_TYPE:=UPPER(SUBSTR(:EQUIP_ID,3,3));

	CASE L_EQUIP_TYPE 
		
		WHEN	'TTD'		THEN 
			IF UPPER(SUBSTR(:EQUIP_ID,1,8))='AATTD-V1' then
					L_TABLE_NAME := 'GIS_TUN_VMS_ATTR';
			ELSE
					L_TABLE_NAME := 'GIS_VMS_ATTR';
			END IF;					
		
		WHEN	'TSD'   THEN L_TABLE_NAME := 'GIS_VMS_ATTR';
		WHEN	'TID'		THEN L_TABLE_NAME := 'GIS_VMS_ATTR';
		WHEN	'VMS'		THEN L_TABLE_NAME := 'GIS_VMS_ATTR';
		WHEN	'ASI'		THEN L_TABLE_NAME := 'GIS_VMS_ATTR';

		WHEN	'TMD'		THEN L_TABLE_NAME := 'GIS_TUN_VMS_ATTR';
		WHEN	'TED'		THEN L_TABLE_NAME := 'GIS_TUN_VMS_ATTR';
		
	  WHEN	'SOS'		THEN L_TABLE_NAME := 'GIS_SOS_ATTR';
		WHEN	'LUS'		THEN L_TABLE_NAME := 'GIS_TUN_LUS_ATTR';
		WHEN	'VTR'		THEN L_TABLE_NAME := 'GIS_FELS_TRAFFIC_ATTR';
		WHEN	'DET'		THEN L_TABLE_NAME := 'GIS_FELS_TRAFFIC_ATTR';
		WHEN	'WCS'		THEN L_TABLE_NAME := 'GIS_FELS_TRAFFIC_ATTR';
		WHEN	'PTZ'		THEN L_TABLE_NAME := 'GIS_PTZ_ATTR';
		WHEN	'JFA'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_FAN';
		WHEN	'TBF'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_LEVEL';
		WHEN	'TSF'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_SECTION';

		WHEN	'ANE'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_AIRQUALITY';
		WHEN	'COE'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_AIRQUALITY';
		WHEN	'COT'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_AIRQUALITY';
		WHEN	'VIS'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_AIRQUALITY';

		WHEN	'FPP'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_FANPANELPOWER';
		WHEN	'FPE'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_FANPANELEMGCY';
		WHEN	'AIR'		THEN L_TABLE_NAME := 'GIS_PMCS_AIRCON_FAN';
		WHEN	'RTP'		THEN L_TABLE_NAME := 'GIS_PMCS_AIRCON_TEMP';
		WHEN	'PHO'		THEN L_TABLE_NAME := 'GIS_PMCS_LIGHTING_CONTROL';
		WHEN	'BSW'		THEN L_TABLE_NAME := 'GIS_PMCS_LIGHTING_SWITCHING';
		WHEN	'BLG'		THEN L_TABLE_NAME := 'GIS_PMCS_LIGHTING_SWITCHUNIT';
		WHEN	'LPA'		THEN L_TABLE_NAME := 'GIS_PMCS_LIGHTING_PANEL';
		WHEN	'LLN'		THEN L_TABLE_NAME := 'GIS_PMCS_LIGHTING_LINEBAR';
		WHEN	'LLS'		THEN L_TABLE_NAME := 'GIS_PMCS_LIGHTING_LINEBAR';
		WHEN	'LSW'		THEN L_TABLE_NAME := 'GIS_PMCS_LIGHTING_LINEDIMLVL';
		WHEN	'TMP'		THEN L_TABLE_NAME := 'GIS_PMCS_DRAINAGE_PUMP';
		WHEN	'TMS'		THEN L_TABLE_NAME := 'GIS_PMCS_DRAINAGE_SUMP';
		WHEN	'DWP'		THEN L_TABLE_NAME := 'GIS_PMCS_DRAINAGE_PUMP';
		WHEN	'DWS'		THEN L_TABLE_NAME := 'GIS_PMCS_DRAINAGE_SUMP';
		WHEN	'CLP'		THEN L_TABLE_NAME := 'GIS_PMCS_DRAINAGE_PUMP';
		WHEN	'CLS'		THEN L_TABLE_NAME := 'GIS_PMCS_DRAINAGE_SUMP';
		WHEN	'VDO'		THEN L_TABLE_NAME := 'GIS_PMCS_FIRE_DOOR_STAIRCASE';
		WHEN	'PDO'		THEN L_TABLE_NAME := 'GIS_PMCS_FIRE_DOOR_STAIRCASE';
		WHEN	'BRE'		THEN L_TABLE_NAME := 'GIS_PMCS_FIRE_DOOR_STAIRCASE';
		WHEN	'STA'		THEN L_TABLE_NAME := 'GIS_PMCS_FIRE_DOOR_STAIRCASE';
		WHEN	'PFA'		THEN L_TABLE_NAME := 'GIS_PMCS_FIRE_STAIRCASE_FAN';
		WHEN	'NFA'		THEN L_TABLE_NAME := 'GIS_PMCS_FIRE_STAIRCASE_FAN';

		WHEN	'HIV'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HIC'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HIP'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HVB'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HVO'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HIO'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HVF'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HVM'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HVP'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'LMI'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'LMO'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'UVR'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
 		WHEN	'DCP'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'GEN'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'ATS'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'MTS'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'EPO'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'UPS'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';

		WHEN	'UNB'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'UMB'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'UPV'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'ANN'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'EPU'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'BCP'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'STG'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'FIR'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'COM'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'MON'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'UPS'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
 
		ELSE L_TABLE_NAME := NULL; RETURN(NULL);

	END CASE;

	BEGIN	
		L_CONNID:=EXEC_SQL.DEFAULT_CONNECTION;
		L_CURSOR:=EXEC_SQL.OPEN_CURSOR(L_CONNID);
	--	EXEC_SQL.PARSE(L_CONNID,L_CURSOR,'SELECT LOC_DESC FROM GISDBO.GIS_VMS_ATTR'||
	--								' WHERE EQT_ID='''||:EQUIP_ID||''''); 
			EXEC_SQL.PARSE(L_CONNID,L_CURSOR,'SELECT LOC_DESC FROM '||L_TABLE_NAME||
									' WHERE EQT_ID='''||:EQUIP_ID||'''');																						
																							
	
	  EXEC_SQL.DEFINE_COLUMN(L_CONNID,L_CURSOR,1,L_LOC_DESC,100);
	  L_RET:=EXEC_SQL.EXECUTE(L_CONNID,L_CURSOR);
	  
	  IF EXEC_SQL.FETCH_ROWS(L_CONNID,L_CURSOR)=1 THEN
	  		EXEC_SQL.COLUMN_VALUE(L_CONNID,L_CURSOR,1,L_LOC_DESC);
	  ELSE
	  		L_LOC_DESC:=NULL;
	  END IF;
		 
   	EXEC_SQL.CLOSE_CURSOR(L_CONNID,L_CURSOR);
		RETURN(L_LOC_DESC);
		
	  EXCEPTION
	  WHEN NO_DATA_FOUND THEN
	  RETURN(NULL);
	  WHEN OTHERS THEN
	  RETURN('No location found');
	  	
	END;
	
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
  <reportPrivate defaultReportType="tabular" versionFlags2="0"
   minFontPoints="0" templateName="rwbeige" sectionTitle="STATUS CHANGE LOG"/>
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
