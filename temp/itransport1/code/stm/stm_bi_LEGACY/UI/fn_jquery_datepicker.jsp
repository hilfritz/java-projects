<%-- 
    Document    : fn_time.jsp
    Modified     : Harvy Louise Torres
    Description : This module contains all the function for the time (Hour & Min)
    History     : 

    Date           User                 Comments
    03.07.2012      HT          Initialization
--%>

<script type="text/javascript">    
    $(function(){
        
        //Datepicker function
        $('#jDatepicker').datepicker({
           changeMonth: true,
           changeYear: true,
           dateFormat: 'dd/mm/yy',
           autoSize:true,
           maxDate: "+0d"
        });
        
        
        // Create many datepicker
        for(var j=1; j<10; j++){
            $('#jDatepicker'+j).datepicker({
            changeMonth: true,
            changeYear: true,
            dateFormat: 'dd/mm/yy',
            autoSize:true,
            maxDate: "+0d"
            });
        }
        
        // 1 month Date Picker
        $("#from").datepicker({
            defaultDate: "+0d",
            changeMonth: true,
            changeYear: true,
            dateFormat: 'dd/mm/yy',
            onSelect: function(){ 
                var min = $(this).datepicker('getDate')||new Date();
                var max = new Date(min.getTime());
                max.setMonth(max.getMonth() + 1);
                $("#to").datepicker('option', {minDate: min, maxDate: max});
           }
        });
        
        $("#to").datepicker({
            defaultDate: "+1m",
            changeMonth: true,
            changeYear: true,
            dateFormat: 'dd/mm/yy',
            maxDate: "+1m"
        });
                
       // 2 Days Date Picker
       $("#from2").datepicker({
            defaultDate: "+0d",
            changeMonth: true,
            changeYear: true,
            dateFormat: 'dd/mm/yy',
            maxDate: "+0d",
            onSelect: function(){ 
                var min = $(this).datepicker('getDate')||new Date();
                var max = new Date(min.getTime());
                max.setDate(max.getDate() + 1);
                $("#to2").datepicker('option', {minDate: min, maxDate: max});
           }
        });
        
        $("#to2").datepicker({
            defaultDate: "+1d",
            changeMonth: true,
            changeYear: true,
            dateFormat: 'dd/mm/yy',
            maxDate: "+1d"
        });
        
       // 7 Days Date Picker
       $("#from7").datepicker({
            defaultDate: "+0d",
            changeMonth: true,
            changeYear: true,
            dateFormat: 'dd/mm/yy',
            onSelect: function(){ 
                var min = $(this).datepicker('getDate')||new Date();
                var max = new Date(min.getTime());
                max.setDate(max.getDate() + 7);
                $("#to7").datepicker('option', {minDate: min, maxDate: max});
           }
        });
        
        $("#to7").datepicker({
            defaultDate: "+1w",
            changeMonth: true,
            changeYear: true,
            dateFormat: 'dd/mm/yy',
            maxDate: "+1w"
        });
        
       // 2 Months Date Picker
       $("#from2m").datepicker({
            defaultDate: "+0d",
            changeMonth: true,
            changeYear: true,
            dateFormat: 'dd/mm/yy',
            onSelect: function(){ 
                var min = $(this).datepicker('getDate')||new Date();
                var max = new Date(min.getTime());
                max.setMonth(max.getMonth() + 2);
                $("#to2m").datepicker('option', {minDate: min, maxDate: max});
           }
        });
        
        $("#to2m").datepicker({
            defaultDate: "+2m",
            changeMonth: true,
            changeYear: true,
            dateFormat: 'dd/mm/yy',
            maxDate: "+2m"
        });
        
        
        $("#m1from").datepicker({
            defaultDate: "+0d",
            changeMonth: true,
            changeYear: true,
            dateFormat: 'dd/mm/yy',
            onSelect: function(){ 
                var min = $(this).datepicker('getDate')||new Date();
                var max = new Date(min.getTime());
                max.setMonth(max.getMonth() + 1);
                $("#to").datepicker('option', {minDate: min, maxDate: max});
           }
        });
        
        $("#m1to").datepicker({
            defaultDate: "+1m",
            changeMonth: true,
            changeYear: true,
            dateFormat: 'dd/mm/yy',
            maxDate: "+1m"
        });
        
        $("#m2from").datepicker({
            defaultDate: "+0d",
            changeMonth: true,
            changeYear: true,
            dateFormat: 'dd/mm/yy',
            onSelect: function(){ 
                var min = $(this).datepicker('getDate')||new Date();
                var max = new Date(min.getTime());
                max.setMonth(max.getMonth() + 1);
                $("#to").datepicker('option', {minDate: min, maxDate: max});
           }
        });
        
        $("#m2to").datepicker({
            defaultDate: "+1m",
            changeMonth: true,
            changeYear: true,
            dateFormat: 'dd/mm/yy',
            maxDate: "+1m"
        });
        
    });  
</script>