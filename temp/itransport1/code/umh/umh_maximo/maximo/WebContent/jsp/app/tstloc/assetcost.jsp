
<!--                                                       begin jsp\app\tstloc\assetcost.jsp.                              -->

<%--                                                      
*********************************************************************************************************
Name: assetcost.jsp

assetcost page

author : adji
*********************************************************************************************************
                           --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="LOCATIONS" actionclass="psdi.jsp.app.location.Actions" orderby="location" apprestrictions="LOC_TYP = 'JUNCTION' AND TYPE='OPERATING'">
<psdi:appdefault mboattribute="IS_VIP" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PRIORITY" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PART_TM" defaultvalue="N"/>
<psdi:appdefault mboattribute="DISABLED" defaultvalue="N"/>
<psdi:appdefault mboattribute="GLIDE_IND" defaultvalue="N"/>
<psdi:appdefault mboattribute="HAS_DL" defaultvalue="N"/>
<psdi:appdefault mboattribute="type" defaultvalue="OPERATING"/>
<psdi:appdefault mboattribute="loc_typ" defaultvalue="JUNCTION"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - TLS Traffic Signal - Asset Cost</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <%@ page import="java.text.*" %>
      <%
       MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
     	String locationID = "",costAssetString="";;
       MboSetRemote mbosetremote;
        MboRemote mboremote;
        NumberFormat nf = NumberFormat.getInstance();
        double totalcost,tempFloatValue;
        totalcost = 0.00;
          
        if(msBean.isEmpty() == false){
          locationID = msBean.getMbo().getString("location");
           ste.tls.app.location.Locascostattr.setKeyValue(locationID);
        
          mbosetremote = msBean.getMbo().getMboSet("LOCASCOSTATTR"); 
          
      int s7int = mbosetremote.count();
          
            
          for(int i = 0;i<s7int;i++){
                
                mboremote = mbosetremote.getMbo(i);
                tempFloatValue = mboremote.getDouble("COST_WO_GST") ;
                totalcost = tempFloatValue + totalcost;
                
          }
          
          
           costAssetString = "$" + Double.toString(totalcost);    
          
        }
       
      %>
      <form	 action="assetcost.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >

         <!--                                                      Main Location Section                           -->
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="130,100,303,119,103,119,106"	 form="mainForm"	 left="15"	 vspacing="-10" >
            <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"   	size="62" gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
            <psdi:textinput 	 label="Intersection No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INTERSEC_NUM"	 displaytype="DEFAULT"/>
            
            
            <psdi:label 	 align="right"	 gridcol="6"	 gridrow="1"	 text="Total Asset Cost:"/>
            <psdi:label 	 align="left"	 gridcol="7"	 gridrow="1"	 text="<%=costAssetString%>"/>
            
            
            
                              
         <%	if (!rec.isNewRow())
	{
%>
              <psdi:textinput 	 label="Region:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="parent"	 displaytype="DEFAULT"	 lookup="tlslocations"/>
               
                <psdi:textinput 	 label="Division:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="loc_region.parent"	 displaytype="DEFAULT"	 readonly="true"/>
             
<%
	}else{
%>
     
     		<psdi:textinput 	 label="Region:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="lo3"	 displaytype="DEFAULT"	 lookup="tlslocations"/>
               
     
     <psdi:textinput 	 label="Division:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="loc_region1.parent"	 displaytype="DEFAULT"	 readonly="true"/>
            
<%
	}
%>       
           
            
            
            
         </psdi:grid>
         <br>
         <psdi:table	 form="mainForm"	 id="assetcost_table"	 mbosetid="LOCASCOSTATTR"	 parentmbo="rec"	 relationship="LOCASCOSTATTR"	 rowsperpage="6"	 tabletype="editable"	 title="Asset Cost Data" >
            <psdi:tablebody	 norowmsg="No Asset Cost found." >
               <psdi:columndefinition 	 dataattribute="AST_DESC"	 description="Types of Work"	 width="70%"/>
               <psdi:columndefinition 	 dataattribute="COST_WO_GST"	 description="Cost w/o GST"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Asset Cost"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="150,300,171,352"	 form="mainForm" >
                     <psdi:textinput 	 label="Types of Work:"	 gridrow="1"	 gridcol="2"	 mbosetid="LOCASCOSTATTR"	 mboattribute="AST_DESC"	 displaytype="DESCRIPTION"	 lookup="assetWorkDescription"/>
                     <psdi:grid 	 id="grid5"	 colwidths="106,143"	 form="mainForm"	 left="724"	 title="Data Modified"	 vspacing="-10" >
                        <psdi:textinput 	 readonly="true" label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOCASCOSTATTR"	 mboattribute="MODIFIED_BY"	 displaytype="DEFAULT"/>
                        <psdi:textinput 	 readonly="true" label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="LOCASCOSTATTR"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 />
                     </psdi:grid>
                     <psdi:textinput 	 label="Cost w/o GST:"	 gridrow="1"	 gridcol="4"	 mbosetid="LOCASCOSTATTR"	 mboattribute="COST_WO_GST"/>
                     <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="LOCASCOSTATTR"	 mboattribute="location"	 style="display:none;"/>
                  </psdi:grid>
                  <psdi:grid 	 id="TblButtons4"	 buttons="3"	 buttonwidth="120"	 form="mainForm"	 top="40" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Asset Cost"/>
                     <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                     <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                      end jsp\app\tstloc\assetcost.jsp                             -->
