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
<report name="EA_Operator_Cmd_Log_Eqt" DTDVersion="9.0.2.0.10">
  <xmlSettings xmlTag="EA_OPERATOR_CMD_LOG_EQT" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  
  <data>
    <userParameter name="time2" datatype="date" width="40"
     initialValue="07/07/2011 2359" inputMask="DD/MM/RRRR HH24MISS"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="time1" datatype="date" width="40"
     initialValue="07/07/2011 0000 " inputMask="DD/MM/RRRR HH24MISS"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL TO_CHAR(a.DATE_TIME, 'dd/mm/yyyy') c_date, to_char(a.date_time, 'hh24:mi:ss') c_time, a.user_id, a.iw_id, 
a.USER_PROF, a.EQUIP_SITE_ID, a.PARA, a.CTRL_TYPE, c. eqpt_typ as EQUIP_TYPE, c.location_description as loc_desc   --, b.CTRL_TYPE_DESC     

FROM HIST_EQP_CMD_LOG a,  eac_equipment c  --gis_ea_vms c   

WHERE (UPPER(a.SYS_ID) = 'EA'   
AND upper(a.equip_site_id) = upper(c.eqpt_code(+))   
 AND a.DATE_TIME BETWEEN :time1 AND :time2   )  

ORDER BY a.DATE_TIME ASC ]]>
      </select>
      <displayInfo x="2.60413" y="1.02087" width="0.69995" height="0.19995"/>
      <group name="G_date1">
        <displayInfo x="2.25916" y="1.72083" width="1.39001" height="2.48145"
        />
        <dataItem name="c_time" datatype="vchar2" columnOrder="24" width="8"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="C Time">
          <dataDescriptor
           expression="to_char ( a.date_time , &apos;hh24:mi:ss&apos; )"
           descriptiveExpression="C_TIME" order="2" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="user_id" datatype="vchar2" columnOrder="22"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="User Id">
          <dataDescriptor expression="a.user_id"
           descriptiveExpression="USER_ID" order="3" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="iw_id" datatype="vchar2" columnOrder="23" width="3"
         defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Iw Id">
          <dataDescriptor expression="a.iw_id" descriptiveExpression="IW_ID"
           order="4" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="loc_desc" datatype="vchar2" columnOrder="21"
         width="80" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Loc Desc">
          <dataDescriptor expression="c.location_description"
           descriptiveExpression="LOC_DESC" order="10" width="80"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_TYPE" datatype="vchar2" columnOrder="20"
         width="30" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Equip Type">
          <dataDescriptor expression="c.eqpt_typ"
           descriptiveExpression="EQUIP_TYPE" order="9" width="30"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="c_date" datatype="vchar2" columnOrder="11"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Time1">
          <xmlSettings xmlTag="TIME1"/>
          <dataDescriptor
           expression="TO_CHAR ( a.DATE_TIME , &apos;dd/mm/yyyy&apos; )"
           descriptiveExpression="C_DATE" order="1" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="PARA" datatype="vchar2" columnOrder="14" width="100"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Para">
          <dataDescriptor expression="a.PARA" descriptiveExpression="PARA"
           order="7" width="100"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="USER_PROF" datatype="vchar2" columnOrder="12"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="User Prof">
          <dataDescriptor expression="a.USER_PROF"
           descriptiveExpression="USER_PROF" order="5" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_SITE_ID" datatype="vchar2" columnOrder="13"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Equip Site Id">
          <dataDescriptor expression="a.EQUIP_SITE_ID"
           descriptiveExpression="EQUIP_SITE_ID" order="6" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CTRL_TYPE" datatype="vchar2" columnOrder="15"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ctrl Type">
          <dataDescriptor expression="a.CTRL_TYPE"
           descriptiveExpression="CTRL_TYPE" order="8" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_CTRL_TYPE" source="cf_1formula" datatype="character"
         width="100" precision="10" defaultWidth="100000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Ctrl Type"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PARA" source="cf_2formula" datatype="character"
         width="100" precision="10" defaultWidth="100000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Para"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
  </data>
  
  <programUnits>
    <function name="cf_1formula" returnType="character">
      <textSource>
      <![CDATA[function CF_1Formula return Char is
l_ctrl_type_desc	varchar2(100);

begin

if 	:EQUIP_TYPE IN('CVMS','RVMS','VMS1','VMS2') then
	l_ctrl_type_desc := 'message display';
else
	/*
	SELECT distinct ctrl_type_desc into l_ctrl_type_desc
	FROM emas_code_mapping 
	WHERE class_id = substr(:equip_site_id,2,3) AND ctrl_type = :ctrl_type;
	*/
		l_ctrl_type_desc :=:EQUIP_TYPE;
end if;
return(l_ctrl_type_desc);

EXCEPTION
	WHEN NO_DATA_FOUND THEN	
		RETURN NULL;
	WHEN OTHERS THEN
	  RETURN :ctrl_type||'-'||'ERROR';	
  
end;]]>
      </textSource>
    </function>
    <function name="cf_2formula" returnType="character">
      <textSource>
      <![CDATA[function CF_2Formula return Char is
l_code_desc	varchar2	(100);
l_flashing_mode	varchar2	(100);
l_para			varchar2(100);
begin
 /* 
  
  if substr(:equip_site_id,2,3) in ('vms','tmd','asi') and :ctrl_type = 'cdd' then
  	
  	if INSTR(:para,',',1) <> 0 then
			select code_desc into l_code_desc
			from emas_code_mapping
			where class_id = 'vms,tmd,asi'
			and code = substr(:para,1,INSTR(:para,',',1)-1);
			
			if INSTR(:para,',',1,2) <> 0 then
				select decode(substr(:para,INSTR(:para,',',1)+1,INSTR(:para,',',1,2)-INSTR(:para,',',1)-1),
				0,'text not flashing and pictogram not flashing',
				1,'text flashing and pictogram not flashing',
				2,'text not flashing and pictogram flashing',
				3,'text flashing and pictogram flashing','Wrong flashing code') ||','||substr(:para,INSTR(:para,',',1,2)+1) 
				into l_flashing_mode from dual;
			else
				select decode(substr(:para,INSTR(:para,',',1)+1),
				0,'text not flashing and pictogram not flashing',
				1,'text flashing and pictogram not flashing',
				2,'text not flashing and pictogram flashing',
				3,'text flashing and pictogram flashing','Wrong flashing code')
				into l_flashing_mode from dual;
			end if;	
			--l_para := l_code_desc||','||l_flashing_mode;
	 	else 
  		select code_desc into l_code_desc
			from emas_code_mapping
			where class_id = 'vms,tmd,asi'
			and code = trim(:para);
		--	l_para := l_code_desc;
  	end if;	
    l_para := l_code_desc||','||l_flashing_mode;
     	
  else
		if substr(:equip_site_id,2,3) = 'ted' and :ctrl_type = 'cdd' then
			l_para := :para;
			else if substr(:equip_site_id,3,3) = 'lsw' and :ctrl_type = 'cdl' then
					l_para := 'set dimming level in '||:para||'%';
					else	if INSTR(:para,',',1) <> 0 then 
									select code_desc into l_code_desc
								  from emas_code_mapping
								  where class_id = substr(:equip_site_id,3,3)
								  and ctrl_type = :ctrl_type
								  and code = substr(:para,1,INSTR(:para,',',1)-1);	
								else 
								  select code_desc into l_code_desc
									from emas_code_mapping
									where class_id = substr(:equip_site_id,3,3)
									and ctrl_type = :ctrl_type
									and code = :para;  
								end if;	
								l_para := l_code_desc;	
					end if;	
		end if;			
end if;
  
  return (l_para);
  
exception
	when NO_DATA_FOUND THEN
		RETURN (NULL);
	WHEN OTHERS THEN
		RETURN 'ERROR';	
*/
l_para := '';
  return (l_para);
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
   templateName="rwbeige"/>
</report>
</rw:objects>
-->

<html xmlns:o="urn:schemas-microsoft-com:office:office"
xmlns:x="urn:schemas-microsoft-com:office:excel"
xmlns="http://www.w3.org/TR/REC-html40">

<head>
    
    <meta http-equiv=Content-Type content="text/html; charset=windows-1252">
    <meta name=ProgId content=Excel.Sheet>
    <meta name=Generator content="Microsoft Excel 10">

    <style>
    <!--table
                {mso-displayed-decimal-separator:"\.";
                mso-displayed-thousand-separator:"\,";}
        @page
                {margin:1.0in .75in 1.0in .75in;
                mso-header-margin:.5in;
                mso-footer-margin:.5in;}
        tr, col
                {mso-height-source:auto;}
        br
                {mso-data-placement:same-cell;}

        td{
            mso-rotate:0;
            mso-pattern:auto;
            mso-ignore:padding;
            mso-style-name:Normal;
            mso-number-format:General;
            mso-background-source:auto;
            mso-protection:unlocked visible;

            font-family:Arial, sans-serif;
            mso-font-charset:0;
            text-align:center;
            vertical-align:middle;

            padding-top:1px;
            padding-right:1px;
            padding-left:1px;
        }

        .cell_border{
            border-top:.5pt solid windowtext;
            border-right:.5pt solid windowtext;
            border-bottom:.5pt solid windowtext;
            border-left:.5pt solid windowtext;
            mso-style-id:0;
            font-weight:700;
        }

        .cell_title{
            white-space:normal;
            font-size:14.0pt;
            font-weight:700;
        }

        .cell_highlight_results{
            border-top:.5pt solid windowtext;
            border-right:.5pt solid windowtext;
            border-bottom:.5pt solid windowtext;
            border-left:.5pt solid windowtext;
            mso-style-id:0;
            background:#FFFFB3; /* Yellow color */
            mso-pattern:auto none;
        }


        .cell_number_format{
            mso-number-format:"0\.0 ";
        }

        .cell_weight_bold{
            font-weight:700;
        }

        .cell_blank{
            height:27.0pt;
            width:48pt;
        }
    -->
    </style>
    
</head>


<body link=blue vlink=purple>

<!-- HEADER TITLE -->
<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>

 <tr>
  <td class="cell_blank"></td>
  <td colspan="10" class="cell_title">EQUIPMENT COMMAND AND REPORT</td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
 </tr>
 
  <tr>
  <td class="cell_blank"></td>
  <td colspan="3" rowspan="1" class="cell_weight_bold">Start Date / Time:&nbsp;<rw:field formatMask="DD/MM/RRRR HH24MI" id="TIME1" src="TIME1"> &Field </rw:field></td>
  <td colspan="4" rowspan="1" class="cell_weight_bold"></td>
  <td colspan="3" rowspan="1" class="cell_weight_bold">End Date / Time:&nbsp;<rw:field formatMask="DD/MM/RRRR HH24MI" id="TIME2" src="TIME2"> &Field </rw:field></td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
  <td colspan="1" rowspan="2" class="cell_border">Date</td>
  <td colspan="1" rowspan="2" class="cell_border">Time</td>
  <td colspan="1" rowspan="2" class="cell_border">Type</td>
  <td colspan="1" rowspan="2" class="cell_border">Origin</td>
  <td colspan="1" rowspan="2" class="cell_border">Profile</td>
  <td colspan="1" rowspan="2" class="cell_border">Name of User</td>
  <td colspan="4" rowspan="1" class="cell_border">Description</td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
  <td colspan="1" class="cell_border">Equipment No.</td>
  <td colspan="1" class="cell_border">Location</td>
  <td colspan="1" class="cell_border">Command</td>
  <td colspan="1" class="cell_border">Message</td>
 </tr>
 
 <rw:foreach id="g1_foreach" src="G_date1">
    <tr>
        <td class="cell_blank"></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="c_date" src="c_date"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="c_time" src="c_time"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="EQUIP_TYPE" src="EQUIP_TYPE"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="IW_ID" src="IW_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="USER_PROF" src="USER_PROF"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="USER_ID" src="USER_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="EQUIP_SITE_ID" src="EQUIP_SITE_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="loc_desc" src="loc_desc"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="CTRL_TYPE" src="CTRL_TYPE"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="PARA" src="PARA"> &Field </rw:field></td>
    </tr>   
 </rw:foreach>

</table>

</body>

</html>

<!--
</rw:report> 
-->
