
<!--                                                       begin jsp\app\tstloc\aspect.jsp.                              -->

<%--                                                      
*********************************************************************************************************
Name: aspect.jsp

Aspect page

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
<title>MAXIMO - TLS Traffic Signal - Aspect</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <%  
        MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
        String locationID = "";
        String checkString = "";
        MboSetRemote mbosetremote;
        MboRemote mboremote;
        int JALnum,VEHnum,PEDnum,tempIntValue;
  String lastJALService = "",JALServiceFrequency="",sPM="";      
   
        
        tempIntValue = 0;
        JALnum = 0;
        VEHnum = 0;
        PEDnum = 0;
        
        if(msBean.isEmpty() == false){
         locationID = msBean.getMbo().getString("location");
          //ste.tls.app.location.Locaspectattr.setKeyValue(locationID);
          ste.tls.app.location.Locpoleattr.setKeyValue(locationID);
          ste.tls.app.location.Locpoleattr.setKeyValue1("ASPECT");
          
         
          mbosetremote = msBean.getMbo().getMboSet("LOCASPATTR"); 
          
         int s7int = mbosetremote.count();
           
            
          for(int i = 0;i<s7int;i++){
                
                mboremote = mbosetremote.getMbo(i);
                checkString = mboremote.getString("COMPNT_TYP");
                if(checkString.equalsIgnoreCase("VEHICULAR ASPECT")){
                  tempIntValue = mboremote.getInt("TOTAL") ;
                  VEHnum = tempIntValue + VEHnum;
                }
                if(checkString.equalsIgnoreCase("PEDESTRIAN ASPECT")){
                 tempIntValue = mboremote.getInt("TOTAL") ;
                 PEDnum = tempIntValue + PEDnum;
                }
                if(checkString.equalsIgnoreCase("JAL ASPECT")){
                 tempIntValue = mboremote.getInt("TOTAL") ;
                 JALnum = tempIntValue + JALnum;
                }
               
                
                
          }  
           
            
     //getting the Pole Painting Service
//     mbosetremote = msBean.getMbo().getMboSet("LOC_WO");   
//     mbosetremote.setWhere("istask = 'Y' and MAN_JOBDONE_TM is not null and PMNUM in (select PMNUM from PM where PM_TYP = 'JAL' and siteid = 'TLS')");
//     mbosetremote.setOrderBy(" MAN_JOBDONE_TM DESC");
//     mbosetremote.reset();
//     mboremote = mbosetremote.getMbo(0);
//     if(mboremote!=null){
//     
//     lastJALService = mboremote.getString("MAN_JOBDONE_TM");
//     sPM = mboremote.getString("PMNUM");
//     
//     //getting the frequency
//     mbosetremote = msBean.getMbo().getMboSet("LOC_PM");   
//     mbosetremote.setWhere("PMNUM = '"+ sPM +"'");
//     mbosetremote.reset();
//     mboremote = mbosetremote.getMbo(0);
//      if(mboremote!=null){
//      JALServiceFrequency = mboremote.getString("FREQUENCY");
//      JALServiceFrequency = JALServiceFrequency + "  " + mboremote.getString("FREQUNIT");
//      }
//      
//    
//    }
    
    
    
        }
        
        
        
        
     %>
      <form	 action="aspect.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >

         <!--                                                      Main Location Section                           -->
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="130,100,313,132,226,79"	 form="mainForm"	 height="175"	 left="15"	 vspacing="-10" >
            <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"		size="62"  gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
            <psdi:textinput 	 label="Intersection No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INTERSEC_NUM"	 displaytype="DEFAULT"/>
            
            
                              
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


            <psdi:grid 	 id="grid5"	 border="true"	 colwidths="230,150,120,250,150,80"	 form="mainForm"	 title="Installation Details"	 top="65"	 vspacing="0" >

               <%--                                                      
                  
               <psdi:textinput   label="No of JAL Aspect:"  gridrow="4"  gridcol="2"  mbosetid="rec"  mboattribute="num_jal_asp"  displaytype="DEFAULT"  />
               <psdi:textinput   label="No of Vehicular Aspect:"  gridrow="5"  gridcol="2"  mbosetid="rec"  mboattribute="num_veh_asp"  displaytype="DEFAULT" />
               <psdi:textinput   label="No of Pedestrian Crossing Aspect:"  gridrow="5"  gridcol="5"  mbosetid="rec"  mboattribute="num_ped_asp"  displaytype="DEFAULT" />
             
                      --%>
               <psdi:textinput 	 label="Installation Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ASP_INSTL_CTRTR"	 displaytype="CARDNUM"	 lookup="companies"/>
               <psdi:label 	 align="right"	 gridcol="4"	 gridrow="1"	 text="No of JAL Aspect:"/>
               <psdi:label 	 align="left"	 gridcol="5"	 gridrow="1"	 text="<%=Integer.toString(JALnum)%>"/>
               <psdi:textinput 	 label="Installation Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ASP_INSTL_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:label 	 align="right"	 gridcol="4"	 gridrow="2"	 text="No of Vehicular Aspect:"/>
               <psdi:label 	 align="left"	 gridcol="5"	 gridrow="2"	 text="<%=Integer.toString(VEHnum)%>"/>
               <psdi:textinput 	 label="DLP End Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ASP_DLP_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:label 	 align="right"	 gridcol="4"	 gridrow="3"	 text="No of Pedestrian Crossing Aspect:"/>
               <psdi:label 	 align="left"	 gridcol="5"	 gridrow="3"	 text="<%=Integer.toString(PEDnum)%>"/>
            </psdi:grid>
         </psdi:grid>

         <%--                                                  
  *********************************************************************************************************
     Aspect 1 to Many relationship
  *********************************************************************************************************
              --%>
         <br>
         <psdi:table	 form="mainForm"	 id="aspect_table"	 mbosetid="LOCASPATTR"	 parentmbo="rec"	 relationship="LOCASPATTR"	 rowsperpage="6"	 tabletype="editable"	 title="Aspect Data" >
             <psdi:appdefault mboattribute="pole_compnt_typ" defaultvalue="ASPECT"/>
            <psdi:tablebody	 norowmsg="No Aspect found." >
               <psdi:columndefinition 	 dataattribute="COMPNT_TYP"	 description="Aspect Type"	 width="19%"/>
               <psdi:columndefinition 	 dataattribute="COMPNT_CODE"	 description="Aspect"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="LOC_ASP_DYNA.description"	 description="Description"	 width="30%" sortable="false" showfilterfield="false"/>
               <psdi:columndefinition 	 dataattribute="COMPNT_QTY"	 description="Quantity"	 width="7%"/>
               <psdi:columndefinition 	 dataattribute="unit"	 description="Unit(per Set)"	 width="7%"/>
               <psdi:columndefinition 	 dataattribute="total"	 description="Total"	 width="7%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Aspect"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="134,196,159,145,90,126,125"	 form="mainForm" >
                     <psdi:textinput 	 label="Aspect Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="LOCASPATTR"	 mboattribute="COMPNT_TYP"	 displaytype="CARDNUM"	 lookup="aspecttypes"/>
                     <psdi:grid 	 id="grid7"	 colwidths="106,143"	 form="mainForm"	 left="699"	 title="Data Modified"	 top="-7" >
                        <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOCASPATTR"	 mboattribute="MODIFIED_BY"	 displaytype="DEFAULT"	 readonly="true"/>
                        <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="LOCASPATTR"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 readonly="true"/>
                     </psdi:grid>
                     <psdi:textinput 	 label="Aspect:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOCASPATTR"	 mboattribute="COMPNT_CODE"	 displaytype="DEFAULT"	 lookup="aspectdescriptions"/>
                     <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="LOCASPATTR"	 mboattribute="LOC_ASP_DYNA.description"	 displaytype="DESCRIPTION"	 readonly="true"/>
                     <psdi:textinput 	 label="Quantity:"	 gridrow="3"	 gridcol="2"	 mbosetid="LOCASPATTR"	 mboattribute="COMPNT_QTY"	 size="5"/>
                     <psdi:textinput 	 label="Unit(per Set):"	 gridrow="4"	 gridcol="2"	 mbosetid="LOCASPATTR"	 mboattribute="unit"	 size="5"/>
                     <psdi:textinput 	 label="Total:"	 gridrow="5"	 gridcol="2"	 mbosetid="LOCASPATTR"	 mboattribute="total"	 readonly="true"	 size="5"/>
                     <psdi:textinput 	 gridrow="3"	 gridcol="6"	 mbosetid="LOCASPATTR"	 mboattribute="location"	 style="display:none;"/>
                  </psdi:grid>
                  <psdi:grid 	 id="TblButtons4"	 buttons="3"	 buttonwidth="120"	 form="mainForm"	 top="40" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Aspect"/>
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

<!--                                                      end jsp\app\tstloc\aspect.jsp                             -->
