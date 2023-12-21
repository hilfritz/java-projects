<LINK REL="StyleSheet" HREF="css/modal.css" TYPE="text/css"/>

<!-- jquery -->
<link type="text/css" href="../css/jquery-ui-1.8.18.custom.css" rel="Stylesheet"/>
<script type="text/javascript" src="../js/jquery-1.7.1.js"></script>
<script type="text/javascript" src="../js/jquery-1.7.1.min.js"></script>
<script type="text/javascript" src="../js/jquery-ui-1.8.18.custom.min.js"></script>

<link type="text/css" href="css/jquery-ui-1.8.18.custom.css" rel="Stylesheet"/>
<script type="text/javascript" src="js/jquery-1.7.1.js"></script>
<script type="text/javascript" src="js/jquery-1.7.1.min.js"></script>
<script type="text/javascript" src="js/jquery-ui-1.8.18.custom.min.js"></script>

<script type="text/javascript" src="js/jquery.jcarousel.pack.js"></script>
<script type="text/javascript" src="js/jquery.jcarousel.setup.js"></script>


<!-- customized js -->
<script language="javascript" type="text/javascript" src="js/common.js"></script>
<script language="javascript" type="text/javascript" src="js/browser_detection.js"></script>
<script language="javascript" type="text/javascript" src="js/anim.js"></script>

<!-- This portion defines the selectable style-->
<style>
    #feedback { font-size: 1.4em;}
    #jSelectable .ui-selecting { background: #feca40;}
    #jSelectable .ui-selected {background: #f39814; color: white;}
    #jSelectable {list-style-type: none; margin: 0; padding: 0;}
    #jSelectable li {margin: 3px; padding: 1px; float: left; width: 100px; height: 80px; font-size: 1.2em; text-align: center;}
    
    .ui-progressbar-value{background-image: url('images/pbar-ani.gif');}
    
    /* This script is for google chrome style */
    ::-webkit-scrollbar{
        height: 10px;
        width: 10px;
        background: #c8ccd0;
    }

    ::-webkit-scrollbar-thumb{
        background: #2e4057;
        -webkit-box-shadow: 0px 1px 2px rgba(200,204,208,75);
    }

    ::-webkit-scrollbar-corner{
        background: #c8ccd0;
    }
</style>


<script type="text/javascript">
    
    var iconic = {
        header: "ui-icon-circle-arrow-e",
        headerSelected: "ui-icon-circle-zoomin"
    };
    
    var iconic2 = {
        header: "ui-icon-folder-collapsed",
        headerSelected: "ui-icon-folder-open"
    }
    
    //Disable the right click function. To Enable during production
    $(document).ready(function(){
        $(document).bind("contextmenu",function(e){
            return false;
        });
    });

    $(function(){
        
        // Progress bar
        $("#jProgressbar").progressbar({
                value: 59
        });
            
        //Selectable
        $("#jSelectable").selectable();
        
        //Slider
        $("jSlider").slider({
            orientation: "vertical"
        });
        
        // Radio Button function
        $("#jRadio").buttonset();
        
        // Simple Accordion with bounceslide animation
        $("#jAccordion").accordion({
            autoHeight: false,
            navigation: true,
            collapsible: true,
            active: false,
            animated: 'slide',//'bounceslide',
            icons: iconic
        });
        
         // Simple Accordion without animation
        $("#jAccordion2").accordion({
            autoHeight: false,
            navigation: true,
            collapsible: true,
            icons: iconic2
        });
        
        // Simple Accordion
        $("#jAccordion3").accordion({
            autoHeight: false,
            navigation: true,
            collapsible: true,
            animated: 'bounceslide',
            icons: iconic
        });
        
        //Button function
        $("#jButton").button();
        
        // Create many buttons
        for(var j=1; j<1000; j++){
            $("#jButton"+j).button();
        }
                
        $("#check").button();
        
        $("#jButtonSet").buttonset();
        
        //Datepicker function
        $('#jDatepicker').datepicker({
           changeMonth: true,
           changeYear: true,
           dateFormat: 'dd/mm/yy',
           autoSize:true,
           maxDate: "+1Y"
        });
        
        // Create many datepicker
        for(var j=1; j<10; j++){
            $('#jDatepicker'+j).datepicker({
            changeMonth: true,
            changeYear: true,
            dateFormat: 'dd/mm/yy',
            autoSize:true,
            maxDate: "+1Y"
            });
        }
        
    });  
</script>

<script language="javascript">
           
    var invalidNum = 0;
        
    function checkDiffMonths(arg0,arg1,arg2,arg3){
        var splitDt1 = arg0.split("/");
        var splitDt2 = arg1.split("/");

        var dtPick = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);
        var dtPick2 = new Date(splitDt2[2], (splitDt2[1]-1), splitDt2[0]);
        
        if (dtPick.getTime() > dtPick2.getTime()){
            alert('Error: start date cannot be ahead of end date.');
            arg2.value = "";
            arg3.value = "";
            return false;
        }
    }
    
    function returnDateDifference(dt1,dt2){

        var splitDt1 = dt1.split("/");
        var splitDt2 = dt2.split("/");

        var dtPick = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);
        var dtPick2 = new Date(splitDt2[2], (splitDt2[1]-1), splitDt2[0]);

        var day = 1000*60*60*24;

        return Math.ceil((dtPick2.getTime()-dtPick.getTime())/day);
    }

    function dateStartInMonths(dt){
        var splitDt1 = dt.split("/");
        return new Date(splitDt1[2], (splitDt1[1]), 0).getDate();
    }

    function dateEndInMonths(dt){
        var splitDt1 = dt.split("/");
        return new Date(splitDt1[2], (splitDt1[1]), 0).getDate();
    }

    function checkSameMonth(dt1,dt2,arg0){
        var splitDt1 = dt1.split("/");
        var splitDt2 = dt2.split("/");
        
        if ((splitDt1[1]) != (splitDt2[1])){
            alert("Date Error: Start and End Date must have the same month.")
            arg0.value = "";
            return false;
        }
    }

    /*
    * This function checks the difference between two dates in a given period.
    * 
    * arg0 - allowed day
    * arg1 - start date
    * arg2 - end date
    * arg3 - form
    **/

    function diffStartDate(arg0, arg1, arg2, arg3, arg4){
         
        if(returnDateDifference(arg1, arg2) <= invalidNum){
            alert("Selected start date should not exceed or the same with end date.");
            arg3.value = "";
            return false;
        }
         
        if(returnDateDifference(arg1, arg2)>arg0){
            alert("Selected end date is more than "+arg4);
            arg3.value = "";
            return false;
        }
    }

    function diffEndDate(arg0, arg1, arg2, arg3, arg4){

        if(returnDateDifference(arg1, arg2) <= invalidNum){
            alert("Selected start date should not exceed end date.");
            arg3.value = "";
            return false;
        }
        
        if(returnDateDifference(arg1, arg2)>arg0){
            alert("Selected end date is more than "+arg4);
            arg3.value = "";
            return false;
        }

    }
    
    function validateDate(input){
            var validformat=/^\d{2}\/\d{2}\/\d{4}$/ 
            var returnval=false;
            var dateval = input;

            if (!validformat.test(dateval))
            returnval = false;
            else
            { 
            //Detailed check for valid date ranges
            var dayfield=dateval.split("/")[0];
            var monthfield=dateval.split("/")[1];
            var yearfield=dateval.split("/")[2];
            var dayobj = new Date(yearfield, monthfield-1, dayfield)
            if ((dayobj.getMonth()+1!=monthfield)||(dayobj.getDate()!=dayfield)||(dayobj.getFullYear()!=yearfield))
                returnval=false;
            else
            returnval=true;
            }

            return returnval;
    }

    // check is number
    function checkNumber(fData)
    {
        var reg = new RegExp("^[-]?[0-9]+[\.]?[0-9]*$");
        return reg.test(fData)
    }

    function popMsg(Msg){
            alert(Msg);
            top.document.location = "<%=STATweb%>Template.html";
    }

    function popDisable(){
            alert('Please use the date icon to select a date');
            document.location = "<%=STATweb%>/EMAS209_StatusChgCfg.jsp";
    }
</script>