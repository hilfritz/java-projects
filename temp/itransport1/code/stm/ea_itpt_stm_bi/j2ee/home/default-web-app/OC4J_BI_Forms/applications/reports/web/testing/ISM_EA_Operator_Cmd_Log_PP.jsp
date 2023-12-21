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
<report name="EA_Operator_Cmd_Log_PP" DTDVersion="9.0.2.0.10">
  <xmlSettings xmlTag="EMAS2155_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  
  <data>
    <userParameter name="time1" datatype="date" width="40"
     initialValue="30/11/2011 0000" inputMask="DD/MM/RRRR HH24MISS"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="time2" datatype="date" width="40"
     initialValue="30/11/2011 2359" inputMask="DD/MM/RRRR HH24MISS"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select canParse="no">
      <![CDATA[SELECT ALL to_char(DATE_TIME,'dd/mm/yyyy') c_date, 
to_char(DATE_TIME,'HH24:MI:ss') c_time, USER_ID, USER_PROF, IW_ID, 
CMD_TYPE, PP_ID, PP_TYPE, 
CMD_NO, SYS_ID, decode(EQUIP_SITE_ID, 'DL','Delay',EQUIP_SITE_ID) EQUIP_SITE_ID,
a.CTRL_TYPE, a.PARA,  c.eqpt_typ as EQUIP_TYPE, c.location_description as loc_desc     
FROM  
(
   SELECT t1.date_time, t1.user_id, t1.iw_id, t1.user_prof, t1.cmd_type,
          t1.pp_id, t1.pp_type, t2.cmd_no, t2.sys_id, t2.equip_site_id,
          t2.ctrl_type, t2.para
     FROM dbo.hist_pp_cmd_log t1, TABLE (t1.pp_list) t2   
 where  upper(t2.sys_id) = 'EA'   
 AND  t1.date_time between :time1 and :time2    
) a ,  eac_equipment c     --gis_ea_vms c     
WHERE upper(a.equip_site_id) = upper(c.eqpt_code(+))       

ORDER BY DATE_TIME ASC]]>
      </select>
      <displayInfo x="2.21875" y="1.15625" width="0.69995" height="0.19995"/>
      <group name="G_date1">
        <displayInfo x="1.87378" y="1.85620" width="1.39001" height="2.99414"
        />
        <dataItem name="loc_desc" datatype="vchar2" columnOrder="28"
         width="80" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Loc Desc">
          <dataDescriptor expression="LOC_DESC"
           descriptiveExpression="LOC_DESC" order="15" width="80"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_TYPE" datatype="vchar2" columnOrder="27"
         width="30" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Equip Type">
          <dataDescriptor expression="EQUIP_TYPE"
           descriptiveExpression="EQUIP_TYPE" order="14" width="30"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="c_date" datatype="vchar2" columnOrder="13"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Date1">
          <xmlSettings xmlTag="DATE1"/>
          <dataDescriptor expression="C_DATE" descriptiveExpression="C_DATE"
           order="1" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="c_time" datatype="vchar2" columnOrder="14" width="8"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Time1">
          <xmlSettings xmlTag="TIME1"/>
          <dataDescriptor expression="C_TIME" descriptiveExpression="C_TIME"
           order="2" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="USER_ID" datatype="vchar2" columnOrder="15"
         defaultWidth="100000" defaultHeight="10000" columnFlags="0"
         defaultLabel="User Id" breakOrder="none">
          <dataDescriptor expression="USER_ID" descriptiveExpression="USER_ID"
           order="3" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="USER_PROF" datatype="vchar2" columnOrder="16"
         defaultWidth="100000" defaultHeight="10000" columnFlags="0"
         defaultLabel="User Prof" breakOrder="none">
          <dataDescriptor expression="USER_PROF"
           descriptiveExpression="USER_PROF" order="4" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IW_ID" datatype="vchar2" columnOrder="17" width="3"
         defaultWidth="30000" defaultHeight="10000" columnFlags="0"
         defaultLabel="Iw Id" breakOrder="none">
          <dataDescriptor expression="IW_ID" descriptiveExpression="IW_ID"
           order="5" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CMD_TYPE" datatype="vchar2" columnOrder="18"
         width="20" defaultWidth="80000" defaultHeight="10000" columnFlags="0"
         defaultLabel="Cmd Type" breakOrder="none">
          <dataDescriptor expression="CMD_TYPE"
           descriptiveExpression="CMD_TYPE" order="6" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="PP_ID" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Pp Id">
          <dataDescriptor expression="PP_ID" descriptiveExpression="PP_ID"
           order="7" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="PP_TYPE" oracleDatatype="number" columnOrder="20"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="0"
         defaultLabel="Pp Type" breakOrder="none">
          <dataDescriptor expression="PP_TYPE" descriptiveExpression="PP_TYPE"
           order="8" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CMD_NO" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="50000" defaultHeight="10000" columnFlags="0"
         defaultLabel="Cmd No" breakOrder="none">
          <dataDescriptor expression="CMD_NO" descriptiveExpression="CMD_NO"
           order="9" oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SYS_ID" datatype="vchar2" columnOrder="22" width="2"
         defaultWidth="20000" defaultHeight="10000" columnFlags="0"
         defaultLabel="Sys Id" breakOrder="none">
          <dataDescriptor expression="SYS_ID" descriptiveExpression="SYS_ID"
           order="10" width="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_SITE_ID" datatype="vchar2" columnOrder="23"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="0" defaultLabel="Equip Site Id" breakOrder="none">
          <dataDescriptor expression="EQUIP_SITE_ID"
           descriptiveExpression="EQUIP_SITE_ID" order="11" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CTRL_TYPE" datatype="vchar2" columnOrder="24"
         width="200" defaultWidth="100000" defaultHeight="10000"
         columnFlags="0" defaultLabel="Ctrl Type" breakOrder="none">
          <dataDescriptor expression="CTRL_TYPE"
           descriptiveExpression="CTRL_TYPE" order="12" width="200"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="PARA" datatype="vchar2" columnOrder="25" width="500"
         defaultWidth="100000" defaultHeight="10000" columnFlags="0"
         defaultLabel="Para" breakOrder="none">
          <dataDescriptor expression="PARA" descriptiveExpression="PARA"
           order="13" width="500"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_PARA" source="cf_paraformula" datatype="character"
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
    <function name="cf_paraformula" returnType="character">
      <textSource>
      <![CDATA[function CF_PARAFormula return Char is

l_code_desc	varchar2	(100);
l_flashing_mode	varchar2	(100);
l_para			varchar2(100);
begin
 /* 
  
  if substr(:equip_site_id,3,3) in ('vms','tmd','asi') and :ctrl_type = 'cdd' then --1
  	
  	if INSTR(:para,',',1) <> 0 then --2
			select code_desc into l_code_desc
			from emas_code_mapping
			where class_id = 'vms,tmd,asi'
			and code = substr(:para,1,INSTR(:para,',',1)-1);
			
			if INSTR(:para,',',1,2) <> 0 then --3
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
			end if;	--3
			--l_para := l_code_desc||','||l_flashing_mode;
	 	else --2
  		select code_desc into l_code_desc
			from emas_code_mapping
			where class_id = 'vms,tmd,asi'
			and code = trim(:para);
		--	l_para := l_code_desc;
	 	end if;	 --2
	 	
    l_para := l_code_desc||','||l_flashing_mode;
       	
  else if substr(:equip_site_id,3,3) = 'ted' and :ctrl_type = 'cdd' then --1
					l_para := :para;
	
	else if substr(:equip_site_id,3,3) = 'lsw' and :ctrl_type = 'cdl' then --1
					l_para := 'set dimming level in '||:para||'%';
	
	else if INSTR(:para,',',1) <> 0 then --1
					select code_desc into l_code_desc
					from emas_code_mapping
					where class_id = substr(:equip_site_id,3,3)
					and ctrl_type = :ctrl_type
					and code = substr(:para,1,INSTR(:para,',',1)-1);
					--l_para := l_code_desc;
	else --1
					select code_desc into l_code_desc
					from emas_code_mapping
					where class_id = substr(:equip_site_id,3,3)
					and ctrl_type = :ctrl_type
					and code = :para;  
				  --l_para := l_code_desc;	
	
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
 return ('');
  
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate versionFlags2="0" templateName="rwbeige"/>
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
  <td colspan="11" class="cell_title">PRE-DEFINED PLAN COMMAND</td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
 </tr>
 
  <tr>
  <td class="cell_blank"></td>
  <td colspan="3" rowspan="1" class="cell_weight_bold">Start Date / Time:&nbsp;<rw:field formatMask="DD/MM/RRRR HH24MI" id="TIME1" src="TIME1"> &Field </rw:field></td>
  <td colspan="5" rowspan="1" class="cell_weight_bold"></td>
  <td colspan="3" rowspan="1" class="cell_weight_bold">End Date / Time:&nbsp;<rw:field formatMask="DD/MM/RRRR HH24MI" id="TIME2" src="TIME2"> &Field </rw:field></td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
  <td colspan="1" rowspan="2" class="cell_border">Date</td>
  <td colspan="1" rowspan="2" class="cell_border">Time</td>
  <td colspan="1" rowspan="2" class="cell_border">PP_ID</td>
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
        <td colspan="1" class="cell_highlight_results"><rw:field id="PP_ID" src="PP_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="EQUIP_TYPE" src="EQUIP_TYPE"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="IW_ID" src="IW_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="USER_PROF" src="USER_PROF"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="USER_ID" src="USER_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="EQUIP_SITE_ID" src="EQUIP_SITE_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="loc_desc" src="loc_desc"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="CMD_TYPE" src="CMD_TYPE"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="PARA" src="PARA"> &Field </rw:field></td>
    </tr>   
 </rw:foreach>

</table>

</body>

</html>

<!--
</rw:report> 
-->
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             