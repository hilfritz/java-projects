
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-strict.dtd">
<html>
<div id="ste_working" style="display: none; position: absolute;z-index: 2;width: 300px;top: expression(document.body.clientHeight/2); 
left: expression(document.body.clientWidth/2 - 100)">
<table cellspacing="1" cellpadding="2" border="0" width="100%" >
	<tr ><td align="center" valign="center"><img src="../../images/ste_progressbar.gif"></td>
	</tr>
</table>
</div>
<script language="javascript">

	function mycheckFunction(){
	var mylist_records = document.getElementById("records_total").value;
	var mydata;
	var i,j,flag;
	
		j = 0;	flag = 0;
		document.getElementById("location_list").value = "";
		
		
		for(i=0;i<mylist_records;i++){
			
			if(document.getElementById(i + "_check").status==true){
			
			
				if(j==0){
				
				document.getElementById("location_list").value = document.getElementById(i + "_location").value;
				document.getElementById("loc_desc").value = document.getElementById(i + "_location_desc").value;
				flag = 1;
				j = 1;
				}
				else{
				flag = 1;
				document.getElementById("location_list").value = document.getElementById("location_list").value + "," + document.getElementById(i + "_location").value;
				document.getElementById("loc_desc").value =  document.getElementById("loc_desc").value + "*;-," + document.getElementById(i + "_location_desc").value;
				
				}
			
			
			}
				
			
		
		}
		
		//alert(document.getElementById("loc_desc").value);
		
		
		if(flag>0){
			document.getElementById("ste_working").style.display = ""; 
			addDBForm.submit();
			//alert(document.getElementById("location_list").value);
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
<%@ include file="ste_table.jsp" %>


<jsp:useBean id="ste_discrepancy" class="ste.tls.app.location.ste_discrepancy_list_location"  scope="page" />



    <h3 align="center" >Location Discrepancy Listing for TLS</h3>
    
    
    <br>
    
    
    
	<table width="100%" border="0" cellspacing="2" cellpadding="2" >
	  <tr>
	    <td valign="top" width="70">Location in GLIDE which does not exist in UMH
		</td>
	    <td width="800"  align="left"><%= ste_discrepancy.getResult() %></td>
	    <td valign="middle" valign="top"  width="*" align="center">&nbsp;
			<form action="ste_discrepancy_listing_main_add_db.jsp" method="post" name="addDBForm" target="myownframe"> 	
			<input type="hidden" name="location_list" value=""><input type="hidden" name="loc_desc" value="">
			<input type="button" value="Upload to UMH" onclick="mycheckFunction();"></form>
			<form action="ste_discrepancy_listing_main_save_file.jsp" method="post" name="addFileForm1" target="_blank">  
			<input type="submit" value="Save to txt File">
			<input type="hidden" name="file_type" value="1"></form>
			<form action="ste_discrepancy_listing_main_save_file.jsp" method="post" name="addFileForm2" target="_blank">  
			<input type="submit" value="Save to Excel File">
			<input type="hidden" name="file_type" value="2"></form>
			
			
	  </tr>
	</table>




    <br>
    <hr>
        <br>
    
    	<table width="100%" border="0" cellspacing="2" cellpadding="2" >
	  <tr>
	    <td valign="top" width="63" >Location in UMH which does not exist in GLIDE
		</td>
	    <td width="800" align="left"><%= ste_discrepancy.getResult1() %></td>
	    <td valign="middle" valign="top"  width="*" align="center">&nbsp;
			<form action="ste_discrepancy_listing_main_save_file1.jsp" method="post" name="addFileForm3" target="_blank">  
			<input type="submit" value="Save to txt File">
			<input type="hidden" name="file_type" value="1"></form>
			<form action="ste_discrepancy_listing_main_save_file1.jsp" method="post" name="addFileForm4" target="_blank">  
			<input type="submit" value="Save to Excel File">
			<input type="hidden" name="file_type" value="2"></form>
			
			
	  </tr>
	</table>
    


<iframe name="myownframe" id="myownframe" src="" height="0" frameborder="0" ></iframe>



</body>
</html>