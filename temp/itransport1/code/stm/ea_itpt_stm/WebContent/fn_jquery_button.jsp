<%-- 
    Document    : fn_jquery_iframe.jsp
    Created     : Harvy Louise Torres
    Description : This module contains all the function for the iframe
    History     : 

    Date           User                 Comments
    03.07.2012      HT          Initialization
--%>

<script type="text/javascript">  
    $(function(){
        //Button function
        $("#jButton").button();
        
        // Create many buttons
        for(var j=1; j<1000; j++){
            $("#jButton"+j).button();
        }
    });  
</script>