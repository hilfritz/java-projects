
<jsp:useBean id="ste_discrepancy" class="ste.jeyes.app.equipment.ste_discrepancy_list" scope="page" />

<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-strict.dtd">
<html>

<script language="javascript">

	function mycheckFunction(){
	var mylist_records = document.getElementById("records_total").value;
	var mydata;
	var i,j,flag;
	
		j = 0;	flag = 0;
		document.getElementById("asset_list").value = "";
		document.getElementById("mt_code_list").value  = "";
		
		for(i=0;i<mylist_records;i++){
			
			if(document.getElementById(i + "_check").status==true){
			
			
				if(j==0){
				
				document.getElementById("asset_list").value = document.getElementById(i + "_asset").value;
				document.getElementById("mt_code_list").value = document.getElementById(i + "_mt_code").value;
				flag = 1;
				j = 1;
				}
				else{
				flag = 1;
				document.getElementById("asset_list").value = document.getElementById("asset_list").value + "," + document.getElementById(i + "_asset").value;
				document.getElementById("mt_code_list").value = document.getElementById("mt_code_list").value + "," + document.getElementById(i + "_mt_code").value;
				
				}
			
			
			}
			
		
		}
		 
		
		if(flag>0){
			document.getElementById("ste_working").style.display = ""; 
			addDBForm.submit();
		
		}
	
	}
	
	
	function checkAll(){
	var mylist_records = document.getElementById("records_total").value;
	
		if(document.getElementById("headerchecker").status==true){
		
					for(i=0;i<mylist_records;i++){
					
					document.getElementById(i + "_check").status = true;
					
				
					}
		
		}
		else{
		
			for(i=0;i<mylist_records;i++){
					
					document.getElementById(i + "_check").status = false;
					
				
					}
		}
			
	
	}
</script>

<link rel=stylesheet type="text/css" href="../../css/power.css">
<body style="background-color: #EDEEED;">
<div id="ste_working" style="display: ; position: absolute;z-index: 2;width: 300px;top: expression(document.body.clientHeight/2); 
left: expression(document.body.clientWidth/2 - 100)">
<table cellspacing="1" cellpadding="2" border="0" width="100%" >
	<tr ><td align="center" valign="center"><img src="../../images/ste_progressbar.gif"></td>
	</tr>
</table>
</div>
<%@ include file="ste_table.jsp" %>


    <% if (request.getParameter("errorMsg") != null) { %>
    <center><FONT SIZE="3" COLOR="red"><%= request.getParameter("errorMsg") %></FONT></center>
	<% }%>

    <h3 align="center" >Equipment Discrepancy Listing for J-Eyes</h3>
    
    
    <br>
    
    
    
	<table width="100%" border="0" cellspacing="2" cellpadding="2" >
	  <tr>
	    <td valign="top" width="70">Equipment in File which does not exist in UMH
		</td>
	    <td width="800"  align="left"><%= ste_discrepancy.getResult() %></td>
	    <td valign="middle" valign="top"  width="*" align="center">&nbsp;
			<form action="ste_discrepancy_listing_main_add_db.jsp" method="post" name="addDBForm" target="myownframe"> 	
			<input type="hidden" name="asset_list" id="asset_list" value="">
			<input type="hidden" name="mt_code_list" id="mt_code_list" value="">
			<input type="button" value="Upload MAXIMO" onclick="mycheckFunction();" style="cursor:hand;"></form>
			<form action="ste_discrepancy_listing_main_save_file.jsp" method="post" name="addFileForm" target="myownframe">  
			<input type="submit" value="Save to txt File" style="cursor:hand;">
			<input type="hidden" name="file_type" value="1"></form>
			<form action="ste_discrepancy_listing_main_save_file.jsp" method="post" name="addFileForm" target="myownframe">  
			<input type="submit" value="Save to Excel File" style="cursor:hand;">
			<input type="hidden" name="file_type" value="2"></form>
			
			
	  </tr>
	</table>




    <br>
    <hr>
        <br>
    
    
    
	<table width="100%" border="0" cellspacing="2" cellpadding="2" >
	  <tr>
	    <td valign="top" width="63" >Equipment in UMH which does not exist in FILE
		</td>
	    <td width="800" align="left"><%= ste_discrepancy.getResult1() %></td>
	    <td valign="middle" width="*" align="center">&nbsp;
			
	  </tr>
	</table>


<iframe name="myownframe" id="myownframe" src="" height="0" frameborder="0" ></iframe>



</body>
<script language="javascript">
document.getElementById("ste_working").style.display = "none"; 
</script>
</html>