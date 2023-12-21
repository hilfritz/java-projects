<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel"%>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="TM_NetInfoJunc" DTDVersion="9.0.2.0.0">
  <xmlSettings xmlTag="TM_NetInfoJunc" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <reportHtmlEscapes>
    <beforeReportHtmlEscape>
    <![CDATA[<html>
<body dir=&Direction bgcolor="#ffffff">
]]>
    </beforeReportHtmlEscape>
    <beforeFormHtmlEscape>
    <![CDATA[<html>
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
  </reportHtmlEscapes>
  <data>
    <userParameter name="P_SITE_ID" datatype="character" width="40"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT 	ALL 
SITE_SPLIT_PLAN.PHASE_ID, 
TO_CHAR(SITE_SPLIT_PLAN.SPLIT_PLAN_NO)  SPLIT_PLAN_NO, 
SITE_SPLIT_PLAN.SPLIT_VAL, SITE_PLAN_STATUS.CYCLE_TIME
FROM 	SITE_SPLIT_PLAN,SITE_PLAN_STATUS
WHERE 	SITE_SPLIT_PLAN.SITE_ID=:P_SITE_ID
AND	
SITE_PLAN_STATUS.SPLIT_PLAN_NO=SITE_SPLIT_PLAN.SPLIT_PLAN_NO 
AND        SITE_PLAN_STATUS.SITE_ID=:P_SITE_ID
UNION
SELECT DECODE(trim(SITE_PHASE_INTERGREEN.PHASE_NAME),
     '1','A','2','B','3','C','4','D','5','E','6','F','7','G','8','H','9','I','10','J',trim(SITE_PHASE_INTERGREEN.PHASE_NAME)) PHASE_ID,
'Intergreen for the phase'  SPLIT_PLAN_NO,
SITE_PHASE_INTERGREEN.INTERGREEN_TIME SPLIT_VAL,NULL
FROM SITE_PHASE_INTERGREEN
WHERE SITE_PHASE_INTERGREEN.SITE_ID=:P_SITE_ID]]>
      </select>
      <displayInfo x="1.60852" y="0.92712" width="0.69995" height="0.19995"/>
      <group name="G_3">
        <displayInfo x="1.21130" y="2.08545" width="1.49426" height="0.60156"
        />
        <dataItem name="SPLIT_PLAN_NO" datatype="vchar2" columnOrder="13"
         width="40" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor
           expression="TO_CHAR ( SITE_SPLIT_PLAN.SPLIT_PLAN_NO )"
           descriptiveExpression="SPLIT_PLAN_NO" order="2" width="40"/>
        </dataItem>
        <dataItem name="CYCLE_TIME" oracleDatatype="number" columnOrder="15"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <xmlSettings xmlTag="CYCLE_LENGTH1"/>
          <dataDescriptor expression="SITE_PLAN_STATUS.CYCLE_TIME"
           descriptiveExpression="CYCLE_TIME" order="4"
           oracleDatatype="number" width="22" precision="38"/>
        </dataItem>
      </group>
      <group name="G_2">
        <displayInfo x="1.41956" y="3.13062" width="1.16089" height="0.43066"
        />
        <dataItem name="PHASE_ID" datatype="vchar2" columnOrder="12" width="2"
         defaultWidth="10000" defaultHeight="10000">
          <dataDescriptor expression="SITE_SPLIT_PLAN.PHASE_ID"
           descriptiveExpression="PHASE_ID" order="1" width="2"/>
        </dataItem>
      </group>
      <group name="G_1">
        <displayInfo x="1.18005" y="4.15515" width="1.63257" height="0.94336"
        />
        <dataItem name="SPLIT_VAL" oracleDatatype="number" columnOrder="14"
         width="22" defaultWidth="70000" defaultHeight="10000"
         breakOrder="none">
          <dataDescriptor expression="SITE_SPLIT_PLAN.SPLIT_VAL"
           descriptiveExpression="SPLIT_VAL" order="3" oracleDatatype="number"
           width="22" precision="38"/>
        </dataItem>
        <formula name="CF_SPLIT_VAL" source="cf_split_valformula"
         datatype="number" width="20" precision="10" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[select  phase_id||' of '||site_id phase_site,plan_no,lcl,hcl 
from  ss_link_plan    
where (ss_no,region_name) in 
		(select ss_no,region_name 
		from	region 
		where   site_id=:p_site_id)
and  plan_no in (select link_plan_no 
                          from    site_plan_status 
                          where site_id=:p_site_id)]]>
      </select>
      <displayInfo x="3.78125" y="0.97913" width="0.69995" height="0.19995"/>
      <group name="G_link_plan">
        <displayInfo x="3.61255" y="1.64783" width="1.32495" height="1.11426"
        />
        <dataItem name="phase_site" datatype="vchar2" columnOrder="19"
         width="45" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="phase_id || &apos; of &apos; || site_id"
           descriptiveExpression="PHASE_SITE" order="1" width="45"/>
        </dataItem>
        <dataItem name="plan_no" oracleDatatype="number" columnOrder="16"
         width="22" defaultWidth="30000" defaultHeight="10000">
          <dataDescriptor expression="plan_no" descriptiveExpression="PLAN_NO"
           order="2" oracleDatatype="number" width="22" precision="1"/>
        </dataItem>
        <dataItem name="lcl" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="lcl" descriptiveExpression="LCL"
           order="3" oracleDatatype="number" width="22" precision="3"/>
        </dataItem>
        <dataItem name="hcl" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="hcl" descriptiveExpression="HCL"
           order="4" oracleDatatype="number" width="22" precision="3"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select>
      <![CDATA[select cycle_plan_no,cycle_length
from ss_cycle_plan
where (ss_no,region) in 
		(select ss_no,region_name 
		from	region 
		where   site_id=:p_site_id) 
]]>
      </select>
      <displayInfo x="5.87500" y="0.98962" width="0.69995" height="0.19995"/>
      <group name="G_cycle_plan">
        <displayInfo x="5.53516" y="1.68958" width="1.37964" height="0.60156"
        />
        <dataItem name="cycle_plan_no" oracleDatatype="number"
         columnOrder="20" width="22" defaultWidth="40000"
         defaultHeight="10000">
          <dataDescriptor expression="cycle_plan_no"
           descriptiveExpression="CYCLE_PLAN_NO" order="1" width="22"
           precision="2"/>
        </dataItem>
        <dataItem name="cycle_length" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="cycle_length"
           descriptiveExpression="CYCLE_LENGTH" order="2" width="22"
           precision="3"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select>
      <![CDATA[SELECT LOC_DESC 
FROM GIS_INTERSECTION  
where node_id = (select node_id from gis_glide_site
where site_id=:p_site_id)
]]>
      </select>
      <displayInfo x="7.63550" y="0.89587" width="0.69995" height="0.19995"/>
      <group name="G_LOC_DESC">
        <displayInfo x="7.37903" y="1.67908" width="1.21301" height="0.43066"
        />
        <dataItem name="LOC_DESC" datatype="vchar2" columnOrder="22"
         width="254" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="LOC_DESC"
           descriptiveExpression="LOC_DESC" order="1" width="254"/>
        </dataItem>
      </group>
    </dataSource>
    <crossProduct name="G_5">
      <xmlSettings xmlTag="G_4" OuterXmlTag="LIST_G_4"/>
      <displayInfo x="0.95300" y="1.65002" width="2.09412" height="2.13965"/>
      <dimension>
        <group name="G_3"/>
      </dimension>
      <dimension>
        <group name="G_2"/>
      </dimension>
    </crossProduct>
    <formula name="CF_zero_split_value" source="cf_zero_split_valueformula"
     datatype="number" width="20" precision="10" breakOrder="none">
      <displayInfo x="1.01050" y="0.27087" width="1.41663" height="0.19995"/>
    </formula>
  </data>
  <layout>
  <section name="main">
    <body>
      <frame name="M_G_5_GRPFR">
        <geometryInfo x="0.00000" y="0.00000" width="1.93750" height="0.56250"
        />
        <generalLayout verticalElasticity="variable"
         horizontalElasticity="variable"/>
        <visualSettings fillPattern="transparent"/>
        <repeatingFrame name="R_G_3" source="G_3" printDirection="down"
         minWidowRecords="1" columnMode="no">
          <geometryInfo x="0.00000" y="0.37500" width="1.93750"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings fillPattern="transparent"
           fillBackgroundColor="TableHeading"/>
          <field name="F_SPLIT_PLAN_NO" source="SPLIT_PLAN_NO"
           alignment="start">
            <font face="Arial" size="10" bold="yes" textColor="TextColor"/>
            <geometryInfo x="0.00000" y="0.37500" width="0.87500"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <advancedLayout printObjectOnPage="allPage"
             basePrintingOn="enclosingObject"/>
          </field>
        </repeatingFrame>
        <frame name="M_G_3_HDR">
          <geometryInfo x="0.00000" y="0.18750" width="0.87500"
           height="0.18750"/>
          <advancedLayout printObjectOnPage="allPage"
           basePrintingOn="anchoringObject"/>
          <visualSettings fillPattern="transparent"
           fillBackgroundColor="TableHeading"/>
          <text name="B_SPLIT_PLAN_NO">
            <geometryInfo x="0.00000" y="0.18750" width="0.87500"
             height="0.18750"/>
            <visualSettings fillBackgroundColor="TableHeading"/>
            <textSegment>
              <font face="Arial" size="10" bold="yes" textColor="TextColor"/>
              <string>
              <![CDATA[Split Plan No]]>
              </string>
            </textSegment>
          </text>
        </frame>
        <repeatingFrame name="R_G_2" source="G_2" printDirection="across"
         minWidowRecords="1" columnMode="no">
          <geometryInfo x="0.87500" y="0.00000" width="1.06250"
           height="0.56250"/>
          <generalLayout verticalElasticity="expand"
           horizontalElasticity="expand"/>
          <visualSettings fillPattern="transparent"
           fillBackgroundColor="TableHeading"/>
          <field name="F_PHASE_ID" source="PHASE_ID" alignment="start">
            <font face="Arial" size="10" bold="yes" textColor="TextColor"/>
            <geometryInfo x="0.87500" y="0.00000" width="1.06250"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
          </field>
          <frame name="M_G_1_HDR">
            <geometryInfo x="0.87500" y="0.18750" width="1.06250"
             height="0.18750"/>
            <advancedLayout printObjectOnPage="allPage"
             basePrintingOn="anchoringObject"/>
            <visualSettings fillPattern="transparent"
             fillBackgroundColor="TableHeading"/>
            <text name="B_SPLIT_VAL">
              <geometryInfo x="0.87500" y="0.18750" width="1.06250"
               height="0.18750"/>
              <visualSettings fillBackgroundColor="TableHeading"/>
              <textSegment>
                <font face="Arial" size="10" bold="yes" textColor="TextColor"
                />
                <string>
                <![CDATA[Split Val]]>
                </string>
              </textSegment>
            </text>
          </frame>
          <repeatingFrame name="R_G_1" source="G_1" printDirection="down"
           minWidowRecords="1" columnMode="no">
            <geometryInfo x="0.87500" y="0.37500" width="1.06250"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings fillPattern="transparent"
             fillBackgroundColor="TableCell"/>
            <field name="F_SPLIT_VAL" source="SPLIT_VAL" alignment="start">
              <font face="Arial" size="10"/>
              <geometryInfo x="0.87500" y="0.37500" width="1.06250"
               height="0.18750"/>
              <generalLayout verticalElasticity="expand"/>
            </field>
          </repeatingFrame>
        </repeatingFrame>
        <frame name="M_G_2_HDR">
          <geometryInfo x="0.25000" y="0.00000" width="0.62500"
           height="0.18750"/>
          <advancedLayout printObjectOnPage="allPage"
           basePrintingOn="anchoringObject"/>
          <visualSettings fillPattern="transparent"
           fillBackgroundColor="TableHeading"/>
          <text name="B_PHASE_ID">
            <geometryInfo x="0.25000" y="0.00000" width="0.62500"
             height="0.18750"/>
            <visualSettings fillBackgroundColor="r25g50b75"/>
            <textSegment>
              <font face="Arial" size="10" bold="yes" textColor="TextColor"/>
              <string>
              <![CDATA[Phase Id]]>
              </string>
            </textSegment>
          </text>
        </frame>
      </frame>
      <matrix name="X_G_5" horizontalFrame="R_G_3" verticalFrame="R_G_2"
       xProductGroup="G_5">
        <geometryInfo x="0.87500" y="0.37500" width="1.06250" height="0.18750"
        />
      </matrix>
    </body>
    <margin>
      <image name="B_1_SEC2" templateSection="main">
        <geometryInfo x="0.50000" y="0.31250" width="1.40625" height="0.37500"
        />
        <visualSettings fillPattern="transparent" fillBackgroundColor="black"
         linePattern="transparent" lineBackgroundColor="black"/>
        <points>
          <point x="0.00000" y="0.00000"/>
          <point x="1.40625" y="0.37500"/>
          <point x="0.50000" y="0.31250"/>
          <point x="1.40625" y="0.37500"/>
        </points>
        <binaryData encoding="hexidecimal" dataId="image.B_1_SEC2">
          
74946483 93167800 42007F00 00FFFFFF BCBC8989 89562F2F 5E5E5ECC 8D8D2BEC
ECE9CFCF 9F9F9F2F FDFDFBBD BD8B8E8E 2D5F5FCE 2D2D5A5D 5DBAFEFE FD2E2E5C
CECE8D5E 5E9DE9E9 F69F9F5F 8D8D5C8B 8B595C5C 8AFBFBF9 2F2FCEBA BA28CCCC
2BFDFDFC CECE2E2B 2BC85A5A 872D2DCB 8C8C59EB EBB82E2E 2D2C2C29 CECECDB9
B986EAEA B75A5A27 2B2BF78B 8B580000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00129F40 00000000 00C20000 00007800 42000080
FF003080 C1840B0A 1C388031 A2C58C01 16884182 40844106 2E48A868 8133E043
07000874 0030A061 8F830A0C 143040A3 E7400408 0E8C5912 90E7C69B 03102859
83172589 820424EC F90438A0 51801A06 2859D080 A18B9C27 163060B2 96A0C794
2B0ECC68 C158E7CC 0315386D FA0617A0 C10A0A0E 00F82550 E20F8B00 BAAC6A30
9AA7C893 0FA63C3A F514C4CB 016BFE7D 1B70C001 47000018 0E8BE111 81450400
24252887 1EE45C94 750AD518 E06086E8 0F850A10 0B6162AF 4FB4AF7E 8500F0A0
21039B19 96205A05 F3EB628C 43DAC509 651DABC5 99A56E7D 90217240 59041E32
17DA2164 B6D3D00A CE6C28B6 D3E16184 00760628 1DD635EC D29308CD 80A4FBA4
FF898616 5258B0E1 E3808F0E 1B200FF0 5C37A40B 0E183078 90516970 83B00E04
7E28A0C7 48040040 2181BDA4 A0418100 E5408287 BD00A060 0F153850 A3030C58
40810A06 4614D502 0C789FDA 441C70F1 26000878 F1A00ACD 74E1A980 0C602080
724118CF 10001648 10810F6D D850EF44 1218F2DF 810C3811 E4883E19 60035249
60926609 3D40F127 05185002 4A8D10E4 81800E18 74D1C78C EDC8104D 80004083
E30B21F8 40AF8E0A 7424219A 0A1974A3 87060591 4A8E51E4 D5E78218 9851C782
3E7403AA 8E1150C4 688141D8 B2D10D08 2810E995 46E4D62B 9B6A3AF6 A4A176E8
1DD75D7E 78C71E41 8A508141 761498B2 5D920CD9 E712AB25 10A06579 864826A7
FF4CA618 0185A042 E486A486 BE0900C2 0116DAF5 D8AA76E4 C46C8752 0092A1A0
046920C6 05A9AAF1 DCA40ABA B2D2A502 7800C08A 0640E1D3 0A0E76B2 9FA50630
07EDA366 4866A650 56C89399 ADCA74C1 4A81F974 BE270FC6 898394B1 005B5E21
899220E0 448A296B 7DE74C08 6850FEAF 2D108031 8D0CB5F3 94092697 83D6A314
C7822AA0 04E92860 521CCBF1 14B2B6BA 9313C11A 105040C1 12FBAF6E 8923E853
64AE1540 B2B0582A 00024E42 C67A0009 8FEA3900 84C152E4 1F11A6C2 E422300A
F2FBF15E A17A3001 33079E68 B29CCE19 AC406291 451B2000 DB25A86F 200EEA40
B100D414 A8B520A1 2659F125 C123EBBA 29CF3D30 D0F19A00 4C337DD8 361001B5
FFD63648 8DE7424F 78023001 F2BBE1D0 E8182BE1 0ADB1C50 3181AC6B 00E6B749
4F2D14D1 04085BC8 6CAB2120 908ED108 30CD2E4E 730090A2 81B65009 7A8A5E60
3F23BE67 600564E4 433B52A7 D0081D31 C1BF6718 A082983D 202AFEBD 1D5830C1
83006D3D 2EA46618 9969BF59 8BA06ABB 2D3FF8E7 4F048022 480DCF48 1209032C
7ED0B805 20E49A31 8183E425 F7BE97E4 908CDB25 BF6024AD 3E4FFDEF 44F75A80
ACF00058 0CAF8010 20040CBD C3080850 40BC0011 85ABFA83 0018C43F 88108080
E2C9C205 75F59600 20308831 D0220908 93930C40 908CFAB0 6CAC382C 311E7058
70085041 04101BA1 1ED60100 1871630D 3230080E F421040C 64950118 83920010
FF938000 E12107E4 B2950C70 14893930 29075271 C6004C27 8C4350C7 0903B213
2E11F328 00B2600C A700040C 80788839 706008A5 70A80010 33570AB0 60111837
A5029BE3 2F087B02 0698814C 9871B48F 142223DC 98A3CF80 30698508 50420C38
C4CF8861 1182CB50 25B600CF 9B360026 3C08A19B 17522442 0632F98F 1180081D
C804CF98 A09F8F1C 7F974458 F1403A21 1F8B44C2 E74019C0 C59831F1 94DA6045
090069C0 5672F580 64004625 87D00E09 A1F38149 30292118 600CBD74 2395A482
2B290983 1652FB27 876CF8C0 08A29088 C4102799 841A842D 5916C00C C1F49B44
C9889410 7C440AF0 398CA413 D50F9910 8BD84375 24DC7426 0320D0C0 00733F80
FF493089 13A7BAC9 3971BB90 0092E74E 001DB772 20B7926C 67A33798 0BC872E4
6C880C8E 5D3DA9AF 4F802089 293CD7A6 5E100A41 E5629F53 C4286006 D9F34C36
50D3230D 52E43B59 000608B0 579C25C3 6C193900 0A26E460 8E1D594D 0B005000
56F0DC90 9442E813 A9F540A8 2496AEBC 762A4169 73C16EC9 8A980CBD CE113A7B
96A6F479 90FCB1A0 54B884D4 6EF469A4 05662E15 87C0012A 10AA8404 C6184300
6084004C E0018CC9 21410040 CDAA74CC AB445620 500984D3 9E85F99F 647A2854
29B540B8 61DE9915 C8636100 794EA2B2 7D7141F0 60639A92 5C3616F9 9E5D01A0
5D0AA592 96531784 64106E5D 4B56D762 81709F1C 59200020 625462ED 8CACF4EB
D62E13A7 831F72E1 B106A400 C1006BF1 46C28333 9A7D6AAA 41720CD4 5EA485B7
951CE345 3B894872 20B10B08 A1D10600 010A8212 3206D5CE A6730090 084E0065
9AF41F65 45CBA541 F24258A5 555FE008 DB0E57FE 40DDB7B5 5FE22B49 AE58FA47
7FBCFDEF AF7FFB00 E00B085A B10100B3 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000 00000000 00000000 00000000 00000000
00000000 00000000 00000000 00000000
        </binaryData>
      </image>
      <text name="B_OR$BODY_SECTION">
        <geometryInfo x="4.08325" y="0.25000" width="0.33350" height="0.16675"
        />
        <textSegment>
          <font face="Courier New" size="10"/>
          <string>
          <![CDATA[test]]>
          </string>
        </textSegment>
      </text>
    </margin>
  </section>
  </layout>
  <programUnits>
    <function name="cf_split_valformula" returnType="number">
      <textSource>
      <![CDATA[function CF_SPLIT_VALFormula return Number is
begin
	if :split_plan_no<>'Intergreen for the phase' then
	  if :split_val <0 then
  		return 32768+:split_val;
  	elsif :split_val=0 then
  		return :cf_zero_split_value;
  	else
  		return round(:split_val*:cycle_time/100);
  	end if;
	else
		return :split_val;  	
	end if;
end;]]>
      </textSource>
    </function>
    <function name="cf_zero_split_valueformula" returnType="number">
      <textSource>
      <![CDATA[function CF_zero_split_valueFormula return Number is
L_cycle_value number;
L_sum_value_1 number;
L_sum_value_2 number;

begin
SELECT 	nvl(sum(cycle_time),0)
into 	L_cycle_value
FROM 	SITE_PLAN_STATUS
WHERE SITE_ID=:P_SITE_ID;

SELECT 	nvl(sum(round(SPLIT_VAL/100*L_cycle_value)),0) 
into 	l_sum_value_1
FROM 	SITE_split_PLAN A,SITE_PLAN_STATUS B
WHERE A.SITE_ID=:P_SITE_ID
and		B.site_id=:P_SITE_ID
and		A.SPLIT_PLAN_NO=B.SPLIT_PLAN_NO 
and		split_val>0;

SELECT 	nvl(sum(32768+SITE_SPLIT_PLAN.SPLIT_VAL),0) 
into 	l_sum_value_2
FROM 	SITE_split_PLAN
WHERE SITE_ID=:P_SITE_ID
and		split_val<0;

return(L_cycle_value-L_sum_value_1-l_sum_value_2);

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
  <reportPrivate defaultReportType="matrix" templateName="rwbeige"
   sectionTitle="test"/>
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
  <o:Author>Zhang ChunHua</o:Author>
  <o:LastAuthor>Zhang ChunHua</o:LastAuthor>
  <o:Created>2004-06-17T03:04:14Z</o:Created>
  <o:LastSaved>2004-06-17T03:05:23Z</o:LastSaved>
  <o:Company>CET</o:Company>
  <o:Version>9.3821</o:Version>
 </o:DocumentProperties>
 <o:OfficeDocumentSettings>
  <o:DownloadComponents/>
  <o:LocationOfComponents HRef="file:\\Printer%20server\BACKUP\Tools\Office2000_Disk\msowc.cab"/>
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
	font-size:16.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;}
.xl25
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;}
.xl26
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	white-space:normal;}
.xl27
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:1.0pt solid windowtext;
	white-space:normal;}
.xl28
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:1.0pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl29
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:1.0pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl30
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:1.0pt solid windowtext;
	border-right:none;
	border-bottom:1.0pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl31
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	white-space:normal;}
.xl32
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:1.0pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl33
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:1.0pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl34
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:1.0pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl35
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:1.0pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl36
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:1.0pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl37
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl38
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl39
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl40
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl41
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl42
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	white-space:normal;}
.xl43
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:1.0pt solid windowtext;
	background:#00CCFF;
	mso-pattern:auto none;
	white-space:normal;}
.xl44
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	background:#00CCFF;
	mso-pattern:auto none;
	white-space:normal;}
.xl45
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:.5pt solid windowtext;
	background:#00CCFF;
	mso-pattern:auto none;
	white-space:normal;}
.xl46
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:.5pt solid windowtext;
	background:#00CCFF;
	mso-pattern:auto none;
	white-space:normal;}
.xl47
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;}
.xl48
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:1.0pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-pattern:auto none;
	white-space:normal;}
.xl49
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl50
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl51
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl52
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-pattern:auto none;
	white-space:normal;}
.xl53
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	background:#00CCFF;
	mso-pattern:auto none;
	white-space:normal;}
.xl54
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl55
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl56
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;}

.xl57
	{mso-style-parent:style0;
	font-size:10.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	white-space:normal;}
-->
</style>
<!--[if gte mso 9]><xml>
 <x:ExcelWorkbook>
  <x:ExcelWorksheets>
   <x:ExcelWorksheet>
    <x:Name>Sheet1</x:Name>
    <x:WorksheetOptions>
     <x:DefaultRowHeight>300</x:DefaultRowHeight>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>15</x:ActiveRow>
       <x:ActiveCol>5</x:ActiveCol>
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
  <x:WindowHeight>10365</x:WindowHeight>
  <x:WindowWidth>17100</x:WindowWidth>
  <x:WindowTopX>120</x:WindowTopX>
  <x:WindowTopY>75</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<body link=blue vlink=purple class=xl26>

<table x:str border=0 cellpadding=0 cellspacing=0 width=864 style='border-collapse:
 collapse;table-layout:fixed;width:648pt'>
 <col class=xl26 width=110 style='mso-width-source:userset;mso-width-alt:4059;
 width:83pt'>
 <col class=xl26 width=110 style='mso-width-source:userset;mso-width-alt:4059;
 width:83pt'>
 <col class=xl26 width=110 style='mso-width-source:userset;mso-width-alt:4059;
 width:83pt'>
 <col class=xl26 width=110 style='mso-width-source:userset;mso-width-alt:4059;
 width:83pt'>
 <col class=xl26 width=110 style='mso-width-source:userset;mso-width-alt:4059;
 width:83pt'>
 <col class=xl26 width=110 style='mso-width-source:userset;mso-width-alt:4059;
 width:83pt'>
 <col class=xl26 width=110 style='mso-width-source:userset;mso-width-alt:4059;
 width:83pt'>
 
<tr class=xl25 height=27 style='height:20.25pt'>
  <td height=27 class=xl24 colspan=3 width=398 style='height:20.25pt;
  mso-ignore:colspan;width:299pt'>Junction Information</td>
  <td class=xl25 width=110 style='width:83pt'></td>
 </tr>

 <tr height=21 style='height:15.75pt'>
  <td height=21 colspan=7 class=xl26 style='height:15.75pt;mso-ignore:colspan'></td>
 <tr>

 <tr>  
  <td height=21 class=xl57 colspan=3 >Site Id: <rw:field id="p_site_id" src="p_site_id"> &Field </rw:field></td>
 </tr>
 
 <tr>
  <rw:foreach id="g_loc_desc" src="g_loc_desc">
   <td class=xl57 colspan=7 >Location: <rw:field id="loc_desc" src="loc_desc"> &Field </rw:field></td>
  </rw:foreach>
 </tr>

 <tr height=21 style='height:15.75pt'>
  <td height=21 colspan=7 class=xl26 style='height:15.75pt;mso-ignore:colspan'></td>
 </tr>

 <tr class=xl31 height=22 style='height:16.5pt'>
  <td height=22 class=xl27 width=101 style='height:16.5pt;width:76pt'>Split
  Plan</td>

<rw:foreach id="phase_id" src="G_2">
  <td class=xl28 width=110 style='width:116pt'>Phase <rw:field id="F_PHASE_ID" src="PHASE_ID"> &Field </rw:field></td>
</rw:foreach>
  <td class=xl28 width=110 style='width:116pt'>Cycle Time(sec)</td>
 </tr>

 <rw:foreach id="split_plan" src="G_3">

 <tr height=21 style='height:15.75pt'>

  <td height=21 class=xl32 width=101 style='height:15.75pt;border-top:none;
  width:76pt' x:num><rw:field id="F_SPLIT_PLAN_NO" src="SPLIT_PLAN_NO"> &Field </rw:field></td>

  <rw:foreach id="RG21414" src="G_2">

     <rw:foreach id="RG11414" src="G_1">
        <td class=xl33 width=110 style='width:83pt'><rw:field id="F_SPLIT_VAL" src="CF_SPLIT_VAL"> &Field </rw:field></td>
     </rw:foreach>

  </rw:foreach>

 <td class=xl33 width=110 style='width:83pt'><rw:field id="F_CYCLE_TIME" src="CYCLE_TIME"> &Field </rw:field></td>

 </tr>

</rw:foreach>


 <tr height=21 style='height:15.75pt'>
  <td height=21 colspan=7 class=xl26 style='height:15.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr class=xl31 height=85 style='height:63.75pt'>
  <td height=85 class=xl27 width=101 style='height:63.75pt;width:76pt'>Link
  Plan</td>
  <td class=xl28 width=154 style='width:116pt'>Low Cycle Offset</td>
  <td class=xl29 width=143 style='border-left:none;width:107pt'>High Cycle
  Offset</td>
  <td class=xl48 width=115 style='border-left:none;width:86pt'>Phase ID of Site ID</td>
  <td colspan=3 class=xl31 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="link_plan" src="g_link_plan">
 <tr height=21 style='height:15.75pt'>
  <td height=21 class=xl49 width=101 style='height:15.75pt;width:76pt' x:num><rw:field id="plan_no" src="plan_no"> &Field </rw:field></td>
  <td class=xl50 width=154 style='width:116pt'><rw:field id="lcl" src="lcl"> &Field </rw:field></td>
  <td class=xl51 width=143 style='border-left:none;width:107pt'><rw:field id="hcl" src="hcl"> &Field </rw:field></td>
  <td class=xl52 width=115 style='border-left:none;width:86pt'><rw:field id="phase_site" src="phase_site"> &Field </rw:field></td>
  <td colspan=3 class=xl26 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=21 style='height:15.75pt'>
  <td height=21 colspan=7 class=xl26 style='height:15.75pt;mso-ignore:colspan'></td>
 </tr>

 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=101 style='width:76pt'></td>
  <td width=154 style='width:116pt'></td>
  <td width=143 style='width:107pt'></td>
  <td width=115 style='width:86pt'></td>
  <td width=111 style='width:83pt'></td>
  <td width=119 style='width:89pt'></td>
  <td width=121 style='width:91pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>


