<%-- 
    Document    : webscripts.jsp
    History     : 

    Date           User                 Comments
    15.05.2012      HT          Below are the lists of all scripts that are 
                                used for all reports.
    21.06.2012      HT          Separate the js and css declarations
--%>

<!-- This comes first as to declare the jqueries and css -->
<%@ include file="webincludes.jsp"%>

<%@ include file="fn_time.jsp"%>

<%@ include file="fn_jquery_button.jsp"%>

<%@ include file="fn_jquery_datepicker.jsp"%>

<%@ include file="fn_jquery_iframe.jsp"%>

<script type="text/javascript">

    //Disable the right click function. To Enable during production
    $(document).ready(function(){
        $(document).bind("contextmenu",function(e){
            return false;
        });
    });

    function onInsertNumber(getData, getCtrl){
       if(isNaN(getData)==true){
            alert("You have inserted not a number data!");
            getCtrl.value = "";
        }else{
            return true;
        }
    }
     
    function setKeyDB(newDate, setDate){
        return ((Math.ceil((newDate.getTime()-setDate.getTime())/(1000*60*60*24)) > 120) ? "dbconn1" : "dbconn1");
    }

    // REPORT: Road Safety Detector Report
    function setLessKeyDB(newDate, setDate){
        return ((Math.ceil((newDate.getTime()-setDate.getTime())/(1000*60*60*24)) > 90) ? "dbconn1" : "dbconn1");
    }

    function setHistKeyDB(newDate, setDate){
        return ((Math.ceil((newDate.getTime()-setDate.getTime())/(1000*60*60*24)) = 1) ? "dbconn1" : "dbconn1");
    }

    function setOneKeyDB(setDate){
	return "dbconn1";
    }

    
    function setTempKeyDB(){
	return "dbconn1";
    }
</script>