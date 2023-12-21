<%-- 
    Document    : fn_time.jsp
    Modified     : Harvy Louise Torres
    Description : This module contains all the function for the time (Hour & Min)
    History     : 

    Date           User                 Comments
    03.07.2012      HT          Initialization
--%>

<script type="text/javascript">
    function validateDate(ctrl, ctrlString){
        if (ctrl.value == "" || ctrl.value == "dd/mm/yyyy")
        {
            alert(ctrlString+" Error: Please select a date in dd/mm/yyyy format");
            ctrl.focus();
            return false;
        }
    }
    
    function resetCmbBxVal(ctrl){
        ctrl.options.length = 0;
    }
        
    function loadValueToOptions(ctrl, ctrlValue){
        ctrl.options[ctrl.options.length] = new Option(ctrlValue,ctrlValue,false,false);
    }
    
    function setSelectedIndex(ctrl, ctrlValue){
        for(var x = 0; x < ctrl.options.length; x++){
            if(ctrl.options[x].value == ctrlValue){
                ctrl.options[x].selected = true;
                return;
            }
        }
        
    }
    
    function loadCmbBxTime(ctrl, timeInitVal, timeEndVal, timeInterval){
        for(var x = parseInt(timeInitVal); x<parseInt(timeEndVal, 10); x=x+parseInt(timeInterval, 10)){
            if (x < 10){
                loadValueToOptions(ctrl, '0'+x);
            }else{
                loadValueToOptions(ctrl, x);
            }
        }
    }

    function setFromStartTime(ctrlStartHr, ctrlStartMin, ctrlEndHr, ctrlEndMin, ctrlInterval){
        checkCmbBxTime(ctrlStartHr, ctrlStartMin, ctrlEndHr, ctrlEndMin, ctrlInterval, false);
    }
    
    function setFromRadioButton(ctrlStartHr, ctrlStartMin, ctrlEndHr, ctrlEndMin, ctrlInterval){
        checkCmbBxTime(ctrlStartHr, ctrlStartMin, ctrlEndHr, ctrlEndMin, ctrlInterval, true);
    }
    
    function checkCmbBxTime(ctrlStartHr, ctrlStartMin, ctrlEndHr, ctrlEndMin, ctrlInterval, isBtnDriven){
        
        var getInterval = parseInt(checkRdBtnValue(ctrlInterval), 10);
        
        if (ctrlStartHr.value <= 23){
            if (ctrlStartMin.value < 60){
                
                if (ctrlStartHr.value <= 23 && getInterval == 60){
                    
                    if (ctrlStartHr.value < 23){
                        resetCmbBxVal(ctrlEndHr);
                        loadCmbBxTime(ctrlEndHr, parseInt(ctrlStartHr.value, 10)+1, 25, 1);

                        if(isBtnDriven == true){
                            loadCmbBxMin(ctrlStartMin, getInterval);
                        }
                        
                        resetCmbBxVal(ctrlEndMin);
                        loadValueToOptions(ctrlEndMin, "00");
                    }else{
                        resetCmbBxVal(ctrlEndHr);
                        loadValueToOptions(ctrlEndHr, 24);

                        if(isBtnDriven == true){
                            loadCmbBxMin(ctrlStartMin, getInterval);
                        }

                        resetCmbBxVal(ctrlEndMin);
                        loadValueToOptions(ctrlEndMin, "00");
                    }
                    
       
                }else if (ctrlStartHr.value <= 23 && getInterval <= 60){
                    //Load Hour
                    resetCmbBxVal(ctrlEndHr);
                    loadCmbBxTime(ctrlEndHr, parseInt(ctrlStartHr.value, 10), 25, 1);
                            
                    if(isBtnDriven == true){
                        loadCmbBxMin(ctrlStartMin, getInterval);
                    }

                    if (getInterval == 60){
                        resetCmbBxVal(ctrlEndMin);
                        loadValueToOptions(ctrlEndMin, "00");
                    }else{
                        if((parseInt(ctrlStartMin.value, 10)+getInterval) >= 55){
                            if (ctrlStartHr.value == "23"){
                                resetCmbBxVal(ctrlEndHr);
                                loadValueToOptions(ctrlEndHr, "24");

                                resetCmbBxVal(ctrlEndMin);
                                loadValueToOptions(ctrlEndMin, "00");
                            }else{
                                resetCmbBxVal(ctrlEndHr);
                                loadCmbBxTime(ctrlEndHr, parseInt(ctrlStartHr.value, 10)+1, 25, 1);

                                resetCmbBxVal(ctrlEndMin);
                                loadCmbBxTime(ctrlEndMin, 0, 60, getInterval);
                            }
                        }else{
                            resetCmbBxVal(ctrlEndMin);
                            loadCmbBxTime(ctrlEndMin, (getInterval + parseInt(ctrlStartMin.value, 10)), 60, getInterval);
                        }
                    }
                }
            }
        }
    }
    
    
    function loadCmbBxNewHr(ctrlStartHr, ctrlEndHr){
        
        resetCmbBxVal(ctrlEndHr);
        
        if((parseInt(ctrlStartHr.value, 10) + 8) < 23){

            for(var x=parseInt(ctrlStartHr.value, 10); x<=(parseInt(ctrlStartHr.value, 10) + 8); x++){
                if (x<10){
                    loadValueToOptions(ctrlEndHr, '0'+x);
                }else{
                    loadValueToOptions(ctrlEndHr, x);
                }
            }

        }else if((parseInt(ctrlStartHr.value, 10) + 8) >= 23){

            for(var x=parseInt(ctrlStartHr.value, 10); x<23; x++){
                loadValueToOptions(ctrlEndHr, x);
            }

        }
        
    }
    
    function loadCmbBxHr(ctrlStartHr, ctrlStartMin, ctrlEndHr, ctrlEndMin, timeInterval){
        var getInterval = parseInt(checkRdBtnValue(timeInterval), 10);
            
        if(getInterval < 60){
            if (ctrlStartHr.value != ctrlEndHr.value){
                if(ctrlEndHr.value == 24){
                    resetCmbBxVal(ctrlEndMin);
                    loadValueToOptions(ctrlEndMin, "00");
                }else{
                    resetCmbBxVal(ctrlEndMin);
                    loadCmbBxTime(ctrlEndMin, parseInt(0, 10), 60, getInterval);
                }
            }else{
                resetCmbBxVal(ctrlEndMin);
                loadCmbBxTime(ctrlEndMin, (parseInt(ctrlStartMin.value, 10) + getInterval), 60, getInterval);

            }
        }
        
    }
    
    function checkCmbBxTimeHrIntvl(ctrlStartHr, ctrlEndHr){
        
        if (ctrlStartHr.value <= 23){
            //Load Hour
            resetCmbBxVal(ctrlEndHr);
            loadCmbBxTime(ctrlEndHr, (parseInt(ctrlStartHr.value, 10)+1), 25, 1);
        }
    }
    
    function checkCmbBxTimeNoIntvl(ctrlStartHr, ctrlStartMin, ctrlEndHr, ctrlEndMin){
        
        var getInterval = 5;
        
        if (ctrlStartHr.value <= 23){
            if (ctrlStartMin.value < 60){
                //Load Hour
                resetCmbBxVal(ctrlEndHr);
                loadCmbBxTime(ctrlEndHr, parseInt(ctrlStartHr.value, 10), 25, 1);

                if((parseInt(ctrlStartMin.value, 10)+getInterval) >= 55){
                    if (ctrlStartHr.value == "23"){
                        resetCmbBxVal(ctrlEndHr);
                        loadValueToOptions(ctrlEndHr, "24");

                        resetCmbBxVal(ctrlEndMin);
                        loadValueToOptions(ctrlEndMin, "00");
                    }else{
                        resetCmbBxVal(ctrlEndHr);
                        loadCmbBxTime(ctrlEndHr, parseInt(ctrlStartHr.value, 10)+1, 25, 1);

                        resetCmbBxVal(ctrlEndMin);
                        loadCmbBxTime(ctrlEndMin, 0, 60, getInterval);
                    }
                }else{
                    resetCmbBxVal(ctrlEndMin);
                    loadCmbBxTime(ctrlEndMin, (getInterval + parseInt(ctrlStartMin.value, 10)), 60, getInterval);
                }
            }
        }
    }
    
    function loadCmbBxHrNoIntvl(ctrlStartHr, ctrlStartMin, ctrlEndHr, ctrlEndMin){
        var getInterval = 5;
            
        if(getInterval < 60){
            if (ctrlStartHr.value != ctrlEndHr.value){
                if(ctrlEndHr.value == 24){
                    resetCmbBxVal(ctrlEndMin);
                    loadValueToOptions(ctrlEndMin, "00");
                }else{
                    resetCmbBxVal(ctrlEndMin);
                    loadCmbBxTime(ctrlEndMin, parseInt(0, 10), 60, getInterval);
                }
            }else{
                resetCmbBxVal(ctrlEndMin);
                loadCmbBxTime(ctrlEndMin, (parseInt(ctrlStartMin.value, 10) + getInterval), 60, getInterval);

            }
        }
        
    }
    
    function loadCmbBxMin(ctrlMin, timeInterval){
        if (timeInterval == 60){
            resetCmbBxVal(ctrlMin);
            loadValueToOptions(ctrlMin, "00");
        }else{
            resetCmbBxVal(ctrlMin);
            loadCmbBxTime(ctrlMin, 0, 60, timeInterval);
        }
    }
    
    function checkRdBtnValue(ctrl){
        for(var x = 0; x < ctrl.length; x++){
            if(ctrl[x].checked == true){
                return ctrl[x].value;
            }
        }
    }
</script>