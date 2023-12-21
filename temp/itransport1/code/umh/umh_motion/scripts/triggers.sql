CREATE OR REPLACE TRIGGER wo_after_insert_update
AFTER INSERT OR UPDATE
   ON workorder REFERENCING NEW AS NEW OLD AS OLD 
   FOR EACH ROW
DECLARE
MOTION_WEATHER VARCHAR2(100) := '';
ISLOOP VARCHAR2(1) := 'N';
PRAGMA AUTONOMOUS_TRANSACTION;  
BEGIN

  IF (:new.SITEID = 'TLS') THEN
    IF (TRIM(:new.REPT_FAILURECODE) = 'LOOP' AND :new.WORKTYPE='CM') THEN
       ISLOOP := 'Y';
    END IF;

    IF (:new.WEATHER_COND_DRIZZ='Y') then 
       MOTION_WEATHER:= MOTION_WEATHER || 'DRIZZ';
    END IF;
  
    IF (:new.WEATHER_COND_HRAIN='Y') then 
      IF (LENGTH(MOTION_WEATHER) > 0) THEN
        MOTION_WEATHER := MOTION_WEATHER || ', ';
      END IF;
    
      MOTION_WEATHER:= MOTION_WEATHER || 'HRAIN';
    END IF;
  
    IF (:new.WEATHER_COND_LIGHT='Y') then 
      IF (LENGTH(MOTION_WEATHER) > 0) THEN
        MOTION_WEATHER := MOTION_WEATHER || ', ';
      END IF;
    
      MOTION_WEATHER:= MOTION_WEATHER || 'LIGHT';
    END IF;
  
    IF (:new.WEATHER_COND_RAIN='Y') then 
      IF (LENGTH(MOTION_WEATHER) > 0) THEN
        MOTION_WEATHER := MOTION_WEATHER || ', ';
      END IF;
    
      MOTION_WEATHER:= MOTION_WEATHER ||  'RAIN';
    END IF;
  
    IF (:new.WEATHER_COND_SUNNY='Y') then 
      IF (LENGTH(MOTION_WEATHER) > 0) THEN
        MOTION_WEATHER := MOTION_WEATHER || ', ';
      END IF;
    
      MOTION_WEATHER:= MOTION_WEATHER ||  'SUNNY';
    END IF;
  
    IF (:new.WEATHER_COND_THUND='Y') then
      IF (LENGTH(MOTION_WEATHER) > 0) THEN
        MOTION_WEATHER := MOTION_WEATHER || ', ';
      END IF;
     
      MOTION_WEATHER:= MOTION_WEATHER || 'THUND';
    END IF;
  
    IF (:new.WEATHER_COND_CLOUD='Y') then
      IF (LENGTH(MOTION_WEATHER) > 0) THEN
        MOTION_WEATHER := MOTION_WEATHER || ', ';
      END IF;
     
      MOTION_WEATHER:= MOTION_WEATHER || 'CLOUDY';
    END IF;
  ELSE
     MOTION_WEATHER:= :new.ENV_COND;
  END IF;
  
  IF (:new.SITEID = 'EMAS' OR :new.SITEID = 'EA' OR (:new.SITEID='TLS' AND ISLOOP='N') OR :new.SITEID='WVT') THEN
     Insert into WORKORDER_MOTION_TEMP
     ( ROWSTAMP,WONUM,PARENT,STATUS,STATUSDATE,WORKTYPE,LEADCRAFT,DESCRIPTION,EQNUM,LOCATION,JPNUM,FAILDATE,CHANGEBY,CHANGEDATE,ESTDUR,ESTLABHRS,ESTMATCOST,ESTLABCOST,ESTTOOLCOST,PMNUM,ACTLABHRS,ACTMATCOST,ACTLABCOST,ACTTOOLCOST,HASCHILDREN,OUTLABCOST,OUTMATCOST,OUTTOOLCOST,HISTORYFLAG,CONTRACT,WOPRIORITY,WOPM6,WOPM7,TARGCOMPDATE,TARGSTARTDATE,WOEQ1,WOEQ2,WOEQ3,WOEQ4,WOEQ5,WOEQ6,WOEQ7,WOEQ8,WOEQ9,WOEQ10,WOEQ11,WOEQ12,WO1,WO2,WO3,WO4,WO5,WO6,WO7,WO8,WO9,WO10,LDKEY,REPORTEDBY,REPORTDATE,PHONE,PROBLEMCODE,CALENDAR,INTERRUPTABLE,DOWNTIME,ACTSTART,ACTFINISH,SCHEDSTART,SCHEDFINISH,REMDUR,CREWID,SUPERVISOR,WOEQ13,WOEQ14,WOPM1,WOPM2,WOPM3,WOPM4,WOPM5,WOJP1,WOJP2,WOJP3,WOJP4,WOJP5,WOL1,WOL2,WOL3,WOL4,WOLABLNK,RESPONDBY,EQLOCPRIORITY,CALCPRIORITY,CHARGESTORE,FAILURECODE,WOLO1,WOLO2,WOLO3,WOLO4,WOLO5,WOLO6,WOLO7,WOLO8,WOLO9,WOLO10,GLACCOUNT,ESTSERVCOST,ACTSERVCOST,DISABLED,ESTATAPPRLABHRS,ESTATAPPRLABCOST,ESTATAPPRMATCOST,ESTATAPPRTOOLCOST,ESTATAPPRSERVCOST,WOSEQUENCE,HASFOLLOWUPWORK,WORTS1,WORTS2,WORTS3,WORTS4,WORTS5,WFID,WFACTIVE,SOURCESYSID,OWNERSYSID,FOLLOWUPFROMWONUM,PMDUEDATE,PMEXTDATE,PMNEXTDUEDATE,WOASSIGNMNTQUEUEID,WORKLOCATION,WOWQ1,WOWQ2,WOWQ3,WOJP6,WOJP7,WOJP8,WOJP9,WOJP10,WO11,WO12,WO13,WO14,WO15,WO16,WO17,WO18,WO19,WO20,EXTERNALREFID,APISEQ,INTERID,MIGCHANGEID,SENDERSYSID,EXPDONE,FINCNTRLID,GENERATEDFORPO,GENFORPOLINEID,ORGID,SITEID,TASKID,INSPECTOR,MEASUREMENTVALUE,MEASUREDATE,OBSERVATION,POINTNUM,WOJO1,WOJO2,WOJO3,WOJO4,WOJO5,WOJO6,WOJO7,WOJO8,CHANGECHILDSTATUS,ISTASK,INTERSEC_NUM,LOC_REGION,LOC_DIVISION,EQPT_TYP,NOTIFY_DT,MAN_ACK_TM,MAN_INPRG_TM,MAN_JOBDONE_TM,SMS_ACK_TM,SMS_INPRG_TM,SMS_JOBDONE_TM,REPT_TYPE,REPT_NAM,REPT_CNTCT_NUM,REPT_DT,REPT_FAILURECODE,REPT_PROBLEMCODE,CSO_NAME,ALLOW_DOWN_TM,EOT_REQ_DT,EOT_DUR_HR,AGENCY,ENV_COND,ALARM_ID,ALARM_CLOSE_TIME,FAULT_ON_SITE_INDI,CMP_TYPE,CMP_QTY_REPL,CMP_POLE_NO,TELCO_OFFICER,TELCO_LTA_OFFICER,TELCO_STATUS,TELCO_DOCKET,TELCO_REFER_DT,TELCO_ACTION_DT,TELCO_CLEAR_DT,TELCO_EXP_COMP_DT,PWGRD_FAULT_NUM,PWGRD_STATUS,PWGRD_REFER_DT,PWGRD_ACTION_DT,PWGRD_CLEAR_DT,LTA_CLASS,IMP_6MTH_RSTN,N_IMP_REASON,EXP_DT_6MTH,DEPT_NRO,LOC_TYP,ENGINEER,ENG_PHONE,ENG_APPT,IS_CHARGEABLE,FAULT_DETECT_DT,MAN_JBDONE_FNL_TM,IS_TELCO_FAULT,IS_PWGRD_FAULT,PWGRD_OFFICER,PWGRD_LTA_OFFICER,IFMS,REPT_RMK,ALLOW_RESP_TM,ASS_CONTRACTOR,SCH_PM_DT,ACT_PM_DT,TSK_CAUSECODE,TSK_REMEDYCODE,REPT_FDBCK_DT,RECTIFY_STATUS,LOC_DESC,DEFECT_FOUND,RMK,RESPONSE_DUR,MON_LVL,CTRLR_INSTL_CTRTR,FEEDER_CABLE,ASS_CNTRTLOGIN,ROUTE_TO_MTEAM,EOT_PROP_DT,EOT_ACT_COMP_DT,REPT_CMP_POLENO,REPT_CMP_TYPE,EQ_LOC_DESC,LOOPS_FAULTY,LST_SVC_DT,DLP_INFO,EOT_DUR_DAY,TOTAL_DOWN_TM,TOTAL_COMP_TM,CMP_MODEL,ACT_STRT_PM_DT,ACT_COMP_PM_DT,COMPJNC_SHT_DWN_TM,COMPJNC_BOOT_UP_TM,RMK_CT,RMK_MT,RMK_ACT_CT,RMK_ACT_TELCO,RMK_ACT_PWGRD,RMK_FAULT_TELCO,RMK_FAULT_PWGRD,RMK_FOL_ACT,RMK_FOL,RMK_EXT_REASON,RMK_REMEDY,RMK_CHARGEABLE,CTRT_LTA_OFFICER,TARG_RESP_DT,DOWN_DUR,FDBCK_RESP_DUR,TARG_REPT_FDBCK_DT,IS_DLP,SUPER_ORIGIN,TO_GEN_PM_FOLLOWUP,RMK_VER_MT,RMK_VER_CT,VER_DT,ORIGIN_WO,HAS_FW_WO,IS_VERIFIED_PM,RMK_RPTFLT_MT,RMK_RPTFLT_CT,MT_VERIFY_NAME,RMK_ESCALATION,ASS_CTRT_NAM,ORIGIN_TSK,PWGRD_EXP_COMP_DT,IS_DOWNTIME,IS_AV_TO_OPS,IS_CM_SCH,IS_LD,EQ_PRIORITY,MT_CODE,DEPARTMENT,LTST_REINST_DT,REINST_DT,EOTDATE,JOBDONEDATE,UPDATE_DUR,IS_INTERMITTENT,PB_PED_NO,IS_PM_WITHIN_RANGE,SCH_COMP_DT,WEATHER_COND_SUNNY,WEATHER_COND_DRIZZ,WEATHER_COND_RAIN,WEATHER_COND_HRAIN,WEATHER_COND_LIGHT,ACT_COMP_DT,PDA_ACK_TM,PDA_INPRG_TM,PDA_JOBDONE_TM,ACT_COMP_DUR,INITIAL_RESP_TM,FINAL_RESP_TM,MAN_FINAL_TM,ACT_PM_DUR,SECOND_EOT_PROD_DT,FINAL_EOT_PROD_DT,OTHERS_LTA_OFFICER,THIRD_COMP_NAME,THIRD_CONTR_NAME,OTHERS_REFER_DT,THIRDCONTRCONTNAME,OTHERS_EXP_COMP_DT,OTHERS_CLEAR_DT,OTHERS_STATUS,RML_FAULT_OTHERS,OTHERS_ACTION_DT,RMK_ACT_CT_OTHERS,CHKDUPLICATE,INITIAL_EOT_DUR_DA,SECOND_EOT_DUR_DAY,FINAL_EOT_DUR_DAY,INITIAL_RMK_EXT_RE,SECOND_RMK_EXT_REA,FINAL_RMK_EXT_REAS,ALLOW_REPAIR_TM,ACTUAL_REPAIR_TM,PM,WEATHER_COND_THUND,RFV_DT,RFV_NAME,PDA_INPRG_SIMNUM,PDA_INPSCD_SIMNUM,PLANNED,OTHERS_ITA_OFFICER,PDA_JOBDONE_SIMNUM,PDA_JOBDONESCD_SIM,LQD_DAMAGE,LOOPDEPARTMENT,LOOPCOMPANY,OFFICER_NAME,OFFCONTACTNO,HPCONTACTNO,ADVANCEDACCNO,LOOPEMAIL,PDA_INPRGSCD_TM,PDA_JOBDONESCD_TM,RJEOT,DOWNTIMECHK,RMK_ACT_OTHERS,IPC_INSTL_CTRTR,IPC_INSTL_DT,IPC_DLP_END_DT,IPC_TYP,NUM_IPC,IPC_RMK,GMP_INSTL_CTRTR,GMP_INSTL_DT,GMP_DLP_END_DT,GMP_TYP,NUM_GMP,GMP_RMK,LOCATION_AREA,FINALTARGDATE,LASTREPAIRDT,SAPNO,INITIAL_EOT_PROD_D,INITIAL_EOT_PROP_D,SECOND_EOT_PROP_DT,FINAL_EOT_PROP_DT,SUBCONTRACTOR,CANCANCEL,MOTION_ACK_TM,MOTION_INPRG_TM,MOTION_JOBDONE_TM,MOTION_INPRGSCD_TM,MOTION_JBDONSCD_TM,MOTION_WEATHER,TRIGGER_DATE)
     Values 
     (:new.ROWSTAMP,:new.WONUM,:new.PARENT,:new.STATUS,:new.STATUSDATE,:new.WORKTYPE,:new.LEADCRAFT,:new.DESCRIPTION,:new.EQNUM,:new.LOCATION,:new.JPNUM,:new.FAILDATE,:new.CHANGEBY,:new.CHANGEDATE,:new.ESTDUR,:new.ESTLABHRS,:new.ESTMATCOST,:new.ESTLABCOST,:new.ESTTOOLCOST,:new.PMNUM,:new.ACTLABHRS,:new.ACTMATCOST,:new.ACTLABCOST,:new.ACTTOOLCOST,:new.HASCHILDREN,:new.OUTLABCOST,:new.OUTMATCOST,:new.OUTTOOLCOST,:new.HISTORYFLAG,:new.CONTRACT,:new.WOPRIORITY,:new.WOPM6,:new.WOPM7,:new.TARGCOMPDATE,:new.TARGSTARTDATE,:new.WOEQ1,:new.WOEQ2,:new.WOEQ3,:new.WOEQ4,:new.WOEQ5,:new.WOEQ6,:new.WOEQ7,:new.WOEQ8,:new.WOEQ9,:new.WOEQ10,:new.WOEQ11,:new.WOEQ12,:new.WO1,:new.WO2,:new.WO3,:new.WO4,:new.WO5,:new.WO6,:new.WO7,:new.WO8,:new.WO9,:new.WO10,:new.LDKEY,:new.REPORTEDBY,:new.REPORTDATE,:new.PHONE,:new.PROBLEMCODE,:new.CALENDAR,:new.INTERRUPTABLE,:new.DOWNTIME,:new.ACTSTART,:new.ACTFINISH,:new.SCHEDSTART,:new.SCHEDFINISH,:new.REMDUR,:new.CREWID,:new.SUPERVISOR,:new.WOEQ13,:new.WOEQ14,:new.WOPM1,:new.WOPM2,:new.WOPM3,:new.WOPM4,:new.WOPM5,:new.WOJP1,:new.WOJP2,:new.WOJP3,:new.WOJP4,:new.WOJP5,:new.WOL1,:new.WOL2,:new.WOL3,:new.WOL4,:new.WOLABLNK,:new.RESPONDBY,:new.EQLOCPRIORITY,:new.CALCPRIORITY,:new.CHARGESTORE,:new.FAILURECODE,:new.WOLO1,:new.WOLO2,:new.WOLO3,:new.WOLO4,:new.WOLO5,:new.WOLO6,:new.WOLO7,:new.WOLO8,:new.WOLO9,:new.WOLO10,:new.GLACCOUNT,:new.ESTSERVCOST,:new.ACTSERVCOST,:new.DISABLED,:new.ESTATAPPRLABHRS,:new.ESTATAPPRLABCOST,:new.ESTATAPPRMATCOST,:new.ESTATAPPRTOOLCOST,:new.ESTATAPPRSERVCOST,:new.WOSEQUENCE,:new.HASFOLLOWUPWORK,:new.WORTS1,:new.WORTS2,:new.WORTS3,:new.WORTS4,:new.WORTS5,:new.WFID,:new.WFACTIVE,:new.SOURCESYSID,:new.OWNERSYSID,:new.FOLLOWUPFROMWONUM,:new.PMDUEDATE,:new.PMEXTDATE,:new.PMNEXTDUEDATE,:new.WOASSIGNMNTQUEUEID,:new.WORKLOCATION,:new.WOWQ1,:new.WOWQ2,:new.WOWQ3,:new.WOJP6,:new.WOJP7,:new.WOJP8,:new.WOJP9,:new.WOJP10,:new.WO11,:new.WO12,:new.WO13,:new.WO14,:new.WO15,:new.WO16,:new.WO17,:new.WO18,:new.WO19,:new.WO20,:new.EXTERNALREFID,:new.APISEQ,:new.INTERID,:new.MIGCHANGEID,:new.SENDERSYSID,:new.EXPDONE,:new.FINCNTRLID,:new.GENERATEDFORPO,:new.GENFORPOLINEID,:new.ORGID,:new.SITEID,:new.TASKID,:new.INSPECTOR,:new.MEASUREMENTVALUE,:new.MEASUREDATE,:new.OBSERVATION,:new.POINTNUM,:new.WOJO1,:new.WOJO2,:new.WOJO3,:new.WOJO4,:new.WOJO5,:new.WOJO6,:new.WOJO7,:new.WOJO8,:new.CHANGECHILDSTATUS,:new.ISTASK,:new.INTERSEC_NUM,:new.LOC_REGION,:new.LOC_DIVISION,:new.EQPT_TYP,:new.NOTIFY_DT,:new.MAN_ACK_TM,:new.MAN_INPRG_TM,:new.MAN_JOBDONE_TM,:new.SMS_ACK_TM,:new.SMS_INPRG_TM,:new.SMS_JOBDONE_TM,:new.REPT_TYPE,:new.REPT_NAM,:new.REPT_CNTCT_NUM,:new.REPT_DT,:new.REPT_FAILURECODE,:new.REPT_PROBLEMCODE,:new.CSO_NAME,:new.ALLOW_DOWN_TM,:new.EOT_REQ_DT,:new.EOT_DUR_HR,:new.AGENCY,:new.ENV_COND,:new.ALARM_ID,:new.ALARM_CLOSE_TIME,:new.FAULT_ON_SITE_INDI,:new.CMP_TYPE,:new.CMP_QTY_REPL,:new.CMP_POLE_NO,:new.TELCO_OFFICER,:new.TELCO_LTA_OFFICER,:new.TELCO_STATUS,:new.TELCO_DOCKET,:new.TELCO_REFER_DT,:new.TELCO_ACTION_DT,:new.TELCO_CLEAR_DT,:new.TELCO_EXP_COMP_DT,:new.PWGRD_FAULT_NUM,:new.PWGRD_STATUS,:new.PWGRD_REFER_DT,:new.PWGRD_ACTION_DT,:new.PWGRD_CLEAR_DT,:new.LTA_CLASS,:new.IMP_6MTH_RSTN,:new.N_IMP_REASON,:new.EXP_DT_6MTH,:new.DEPT_NRO,:new.LOC_TYP,:new.ENGINEER,:new.ENG_PHONE,:new.ENG_APPT,:new.IS_CHARGEABLE,:new.FAULT_DETECT_DT,:new.MAN_JBDONE_FNL_TM,:new.IS_TELCO_FAULT,:new.IS_PWGRD_FAULT,:new.PWGRD_OFFICER,:new.PWGRD_LTA_OFFICER,:new.IFMS,:new.REPT_RMK,:new.ALLOW_RESP_TM,:new.ASS_CONTRACTOR,:new.SCH_PM_DT,:new.ACT_PM_DT,:new.TSK_CAUSECODE,:new.TSK_REMEDYCODE,:new.REPT_FDBCK_DT,:new.RECTIFY_STATUS,:new.LOC_DESC,:new.DEFECT_FOUND,:new.RMK,:new.RESPONSE_DUR,:new.MON_LVL,:new.CTRLR_INSTL_CTRTR,:new.FEEDER_CABLE,:new.ASS_CNTRTLOGIN,:new.ROUTE_TO_MTEAM,:new.EOT_PROP_DT,:new.EOT_ACT_COMP_DT,:new.REPT_CMP_POLENO,:new.REPT_CMP_TYPE,:new.EQ_LOC_DESC,:new.LOOPS_FAULTY,:new.LST_SVC_DT,:new.DLP_INFO,:new.EOT_DUR_DAY,:new.TOTAL_DOWN_TM,:new.TOTAL_COMP_TM,:new.CMP_MODEL,:new.ACT_STRT_PM_DT,:new.ACT_COMP_PM_DT,:new.COMPJNC_SHT_DWN_TM,:new.COMPJNC_BOOT_UP_TM,:new.RMK_CT,:new.RMK_MT,:new.RMK_ACT_CT,:new.RMK_ACT_TELCO,:new.RMK_ACT_PWGRD,:new.RMK_FAULT_TELCO,:new.RMK_FAULT_PWGRD,:new.RMK_FOL_ACT,:new.RMK_FOL,:new.RMK_EXT_REASON,:new.RMK_REMEDY,:new.RMK_CHARGEABLE,:new.CTRT_LTA_OFFICER,:new.TARG_RESP_DT,:new.DOWN_DUR,:new.FDBCK_RESP_DUR,:new.TARG_REPT_FDBCK_DT,:new.IS_DLP,:new.SUPER_ORIGIN,:new.TO_GEN_PM_FOLLOWUP,:new.RMK_VER_MT,:new.RMK_VER_CT,:new.VER_DT,:new.ORIGIN_WO,:new.HAS_FW_WO,:new.IS_VERIFIED_PM,:new.RMK_RPTFLT_MT,:new.RMK_RPTFLT_CT,:new.MT_VERIFY_NAME,:new.RMK_ESCALATION,:new.ASS_CTRT_NAM,:new.ORIGIN_TSK,:new.PWGRD_EXP_COMP_DT,:new.IS_DOWNTIME,:new.IS_AV_TO_OPS,:new.IS_CM_SCH,:new.IS_LD,:new.EQ_PRIORITY,:new.MT_CODE,:new.DEPARTMENT,:new.LTST_REINST_DT,:new.REINST_DT,:new.EOTDATE,:new.JOBDONEDATE,:new.UPDATE_DUR,:new.IS_INTERMITTENT,:new.PB_PED_NO,:new.IS_PM_WITHIN_RANGE,:new.SCH_COMP_DT,:new.WEATHER_COND_SUNNY,:new.WEATHER_COND_DRIZZ,:new.WEATHER_COND_RAIN,:new.WEATHER_COND_HRAIN,:new.WEATHER_COND_LIGHT,:new.ACT_COMP_DT,:new.PDA_ACK_TM,:new.PDA_INPRG_TM,:new.PDA_JOBDONE_TM,:new.ACT_COMP_DUR,:new.INITIAL_RESP_TM,:new.FINAL_RESP_TM,:new.MAN_FINAL_TM,:new.ACT_PM_DUR,:new.SECOND_EOT_PROD_DT,:new.FINAL_EOT_PROD_DT,:new.OTHERS_LTA_OFFICER,:new.THIRD_COMP_NAME,:new.THIRD_CONTR_NAME,:new.OTHERS_REFER_DT,:new.THIRDCONTRCONTNAME,:new.OTHERS_EXP_COMP_DT,:new.OTHERS_CLEAR_DT,:new.OTHERS_STATUS,:new.RML_FAULT_OTHERS,:new.OTHERS_ACTION_DT,:new.RMK_ACT_CT_OTHERS,:new.CHKDUPLICATE,:new.INITIAL_EOT_DUR_DA,:new.SECOND_EOT_DUR_DAY,:new.FINAL_EOT_DUR_DAY,:new.INITIAL_RMK_EXT_RE,:new.SECOND_RMK_EXT_REA,:new.FINAL_RMK_EXT_REAS,:new.ALLOW_REPAIR_TM,:new.ACTUAL_REPAIR_TM,:new.PM,:new.WEATHER_COND_THUND,:new.RFV_DT,:new.RFV_NAME,:new.PDA_INPRG_SIMNUM,:new.PDA_INPSCD_SIMNUM,:new.PLANNED,:new.OTHERS_ITA_OFFICER,:new.PDA_JOBDONE_SIMNUM,:new.PDA_JOBDONESCD_SIM,:new.LQD_DAMAGE,:new.LOOPDEPARTMENT,:new.LOOPCOMPANY,:new.OFFICER_NAME,:new.OFFCONTACTNO,:new.HPCONTACTNO,:new.ADVANCEDACCNO,:new.LOOPEMAIL,:new.PDA_INPRGSCD_TM,:new.PDA_JOBDONESCD_TM,:new.RJEOT,:new.DOWNTIMECHK,:new.RMK_ACT_OTHERS,:new.IPC_INSTL_CTRTR,:new.IPC_INSTL_DT,:new.IPC_DLP_END_DT,:new.IPC_TYP,:new.NUM_IPC,:new.IPC_RMK,:new.GMP_INSTL_CTRTR,:new.GMP_INSTL_DT,:new.GMP_DLP_END_DT,:new.GMP_TYP,:new.NUM_GMP,:new.GMP_RMK,:new.LOCATION_AREA,:new.FINALTARGDATE,:new.LASTREPAIRDT,:new.SAPNO,:new.INITIAL_EOT_PROD_D,:new.INITIAL_EOT_PROP_D,:new.SECOND_EOT_PROP_DT,:new.FINAL_EOT_PROP_DT,:new.SUBCONTRACTOR,:new.CANCANCEL, :new.MOTION_ACK_TM,:new.MOTION_INPRG_TM,:new.MOTION_JOBDONE_TM,:new.MOTION_INPRGSCD_TM,:new.MOTION_JBDONSCD_TM,MOTION_WEATHER,sysdate);
   
     commit;
  END IF;

END;
/

CREATE OR REPLACE TRIGGER eqpt_after_insert_update
AFTER INSERT OR UPDATE
   ON equipment REFERENCING NEW AS NEW OLD AS OLD 
   FOR EACH ROW
DECLARE
PRAGMA AUTONOMOUS_TRANSACTION;  
BEGIN

  IF (:new.SITEID = 'EMAS' OR :new.SITEID = 'EA' OR :new.SITEID='TLS' OR :new.SITEID='WVT') THEN
   Insert into EQUIPMENT_MOTION_TEMP
   ( ROWSTAMP,EQNUM,PARENT,SERIALNUM,ASSETNUM,LOCATION,DESCRIPTION,VENDOR,FAILURECODE,MANUFACTURER,PURCHASEPRICE,REPLACECOST,INSTALLDATE,WARRANTYEXPDATE,METERREADING,AVGMETERUNIT,TOTALCOST,YTDCOST,BUDGETCOST,CLASSIFICATION,CALNUM,ISRUNNING,ITEMNUM,READINGDATE,UNCHARGEDCOST,TOTUNCHARGEDCOST,TOTDOWNTIME,STATUSDATE,CHANGEDATE,CHANGEBY,EQ1,EQ2,EQ3,EQ4,EQ5,EQ6,EQ7,EQ8,EQ9,EQ10,EQ11,EQ12,EQ13,EQ14,EQ15,EQ16,EQ17,EQ18,EQ19,EQ20,EQ21,EQ22,LDKEY,METERREADING2,AVGMETERUNIT2,METERLABEL1,METERLABEL2,METERUNIT1,METERUNIT2,READINGDATE2,EQ23,EQ24,PRIORITY,INVCOST,GLACCOUNT,ROTSUSPACCT,CHILDREN,BINNUM,DISABLED,CLASSSTRUCTUREID,INHERITMETER1CHANG,INHERITMETER2CHANG,METER1WEIGHTPRCNT,METER2WEIGHTPRCNT,IMPORTDELTAMETER1,IMPORTDELTAMETER2,SOURCESYSID,OWNERSYSID,EXTERNALREFID,SITEID,ORGID,ROLLOVER1,ROLLOVER2,REG_IND,LABEL,EQPT_TYP,MON_LVL,FUNC,COMM_DT,ASSETATTRIBUTE,ASSET_COST,EQ_QTY,DECOMM_DT,REPLACE_DT,REPLACE_TYPE,AGENCY,KM_MARKING,LAMP_POST_NUM,LEASED_LINE_NUM,DIRECTION,DLP_END_DT,WARR_START_DT,WARR_END_DT,CNTRT_ROUTE_FLG,INSTL_CTRT,MAINT_CTRT,EXPRESSWAYCODE,RMK,PUB_ACC_NUM,LOOP_TYP,LOC_DESC,EML_NTFY_SYSADM,EML_NTFY_USER,FELCODE,EQCODE,PHASE,REPT_REQUIRED,WEIGHTAGE,MODELNUM,BRND_NAM,STRUCT_DESIGN,MT_CODE,SYSTEM,POLE_TYP,DEPARTMENT,IN_PM_SCHED,ORRIRR,GRC,CDC,CONSTITUENCY,CORRIDOR_ID,VMS_POSITION,TELCO_NO,LOC_EQ,IP_ADD,FIRM_WARE,ADSL_SIM,EQPTRFID,VMS_TYPE,CANTIVEL_FUL_GTRY,SHDR_CENTRE_MEDIAN,LP_NO,BUILDING_NAM,IS_PM_SCHED,MOUNT_LOCATION,SUBCONTRACTOR,NPARKNUMBER,PUBNUM,FUNTYPE,MDB,DBAC,GPSCOORDINATE,SUBSYSTEM,TRIGGER_DATE)
   Values 
   (:new.ROWSTAMP,:new.EQNUM,:new.PARENT,:new.SERIALNUM,:new.ASSETNUM,:new.LOCATION,:new.DESCRIPTION,:new.VENDOR,:new.FAILURECODE,:new.MANUFACTURER,:new.PURCHASEPRICE,:new.REPLACECOST,:new.INSTALLDATE,:new.WARRANTYEXPDATE,:new.METERREADING,:new.AVGMETERUNIT,:new.TOTALCOST,:new.YTDCOST,:new.BUDGETCOST,:new.CLASSIFICATION,:new.CALNUM,:new.ISRUNNING,:new.ITEMNUM,:new.READINGDATE,:new.UNCHARGEDCOST,:new.TOTUNCHARGEDCOST,:new.TOTDOWNTIME,:new.STATUSDATE,:new.CHANGEDATE,:new.CHANGEBY,:new.EQ1,:new.EQ2,:new.EQ3,:new.EQ4,:new.EQ5,:new.EQ6,:new.EQ7,:new.EQ8,:new.EQ9,:new.EQ10,:new.EQ11,:new.EQ12,:new.EQ13,:new.EQ14,:new.EQ15,:new.EQ16,:new.EQ17,:new.EQ18,:new.EQ19,:new.EQ20,:new.EQ21,:new.EQ22,:new.LDKEY,:new.METERREADING2,:new.AVGMETERUNIT2,:new.METERLABEL1,:new.METERLABEL2,:new.METERUNIT1,:new.METERUNIT2,:new.READINGDATE2,:new.EQ23,:new.EQ24,:new.PRIORITY,:new.INVCOST,:new.GLACCOUNT,:new.ROTSUSPACCT,:new.CHILDREN,:new.BINNUM,:new.DISABLED,:new.CLASSSTRUCTUREID,:new.INHERITMETER1CHANG,:new.INHERITMETER2CHANG,:new.METER1WEIGHTPRCNT,:new.METER2WEIGHTPRCNT,:new.IMPORTDELTAMETER1,:new.IMPORTDELTAMETER2,:new.SOURCESYSID,:new.OWNERSYSID,:new.EXTERNALREFID,:new.SITEID,:new.ORGID,:new.ROLLOVER1,:new.ROLLOVER2,:new.REG_IND,:new.LABEL,:new.EQPT_TYP,:new.MON_LVL,:new.FUNC,:new.COMM_DT,:new.ASSETATTRIBUTE,:new.ASSET_COST,:new.EQ_QTY,:new.DECOMM_DT,:new.REPLACE_DT,:new.REPLACE_TYPE,:new.AGENCY,:new.KM_MARKING,:new.LAMP_POST_NUM,:new.LEASED_LINE_NUM,:new.DIRECTION,:new.DLP_END_DT,:new.WARR_START_DT,:new.WARR_END_DT,:new.CNTRT_ROUTE_FLG,:new.INSTL_CTRT,:new.MAINT_CTRT,:new.EXPRESSWAYCODE,:new.RMK,:new.PUB_ACC_NUM,:new.LOOP_TYP,:new.LOC_DESC,:new.EML_NTFY_SYSADM,:new.EML_NTFY_USER,:new.FELCODE,:new.EQCODE,:new.PHASE,:new.REPT_REQUIRED,:new.WEIGHTAGE,:new.MODELNUM,:new.BRND_NAM,:new.STRUCT_DESIGN,:new.MT_CODE,:new.SYSTEM,:new.POLE_TYP,:new.DEPARTMENT,:new.IN_PM_SCHED,:new.ORRIRR,:new.GRC,:new.CDC,:new.CONSTITUENCY,:new.CORRIDOR_ID,:new.VMS_POSITION,:new.TELCO_NO,:new.LOC_EQ,:new.IP_ADD,:new.FIRM_WARE,:new.ADSL_SIM,:new.EQPTRFID,:new.VMS_TYPE,:new.CANTIVEL_FUL_GTRY,:new.SHDR_CENTRE_MEDIAN,:new.LP_NO,:new.BUILDING_NAM,:new.IS_PM_SCHED,:new.MOUNT_LOCATION,:new.SUBCONTRACTOR,:new.NPARKNUMBER,:new.PUBNUM,:new.FUNTYPE,:new.MDB,:new.DBAC,:new.GPSCOORDINATE,:new.SUBSYSTEM, sysdate);
   
   commit;
  END IF;
END;

CREATE OR REPLACE TRIGGER locations_after_insert_update
AFTER INSERT OR UPDATE
   ON locations REFERENCING NEW AS NEW OLD AS OLD 
   FOR EACH ROW
DECLARE
IS_UPDATE VARCHAR2(1) := 'N';
IS_INSERT VARCHAR2(1) := 'N';
PRAGMA AUTONOMOUS_TRANSACTION;  
BEGIN

 -- need to exclude ROWSTAMP, CHANGEBY, CHANGEDATE columns
   IF (:old.LOCATION IS NULL) THEN
     IS_INSERT :=  'Y';
     DBMS_OUTPUT.PUT_LINE('IS_INSERT = ' || IS_INSERT );
   END IF;
   
   IF (:new.LOCATION = :old.LOCATION AND (                                             
:new.DESCRIPTION <> :old.DESCRIPTION OR                                       
:new.LDKEY <> :old.LDKEY OR                                                   
:new.TYPE <> :old.TYPE OR                                                     
:new.CONTROLACC <> :old.CONTROLACC OR                                         
:new.GLACCOUNT <> :old.GLACCOUNT OR                                           
:new.PURCHVARACC <> :old.PURCHVARACC OR                                       
:new.INVOICEVARACC <> :old.INVOICEVARACC OR                                   
:new.CURVARACC <> :old.CURVARACC OR                                           
:new.SHRINKAGEACC <> :old.SHRINKAGEACC OR                                     
:new.INVCOSTADJACC <> :old.INVCOSTADJACC OR                                   
:new.RECEIPTVARACC <> :old.RECEIPTVARACC OR                                                                        
:new.LO1 <> :old.LO1 OR                                                       
:new.LO2 <> :old.LO2 OR                                                       
:new.LO3 <> :old.LO3 OR                                                       
:new.LO4 <> :old.LO4 OR                                                       
:new.LO5 <> :old.LO5 OR                                                       
:new.DISABLED <> :old.DISABLED OR                                             
:new.OLDCONTROLACC <> :old.OLDCONTROLACC OR                                   
:new.OLDSHRINKAGEACC <> :old.OLDSHRINKAGEACC OR                               
:new.OLDINVCOSTADJACC <> :old.OLDINVCOSTADJACC OR                             
:new.CLASSSTRUCTUREID <> :old.CLASSSTRUCTUREID OR                             
:new.GISPARAM1 <> :old.GISPARAM1 OR                                           
:new.GISPARAM2 <> :old.GISPARAM2 OR                                           
:new.GISPARAM3 <> :old.GISPARAM3 OR                                           
:new.LO6 <> :old.LO6 OR                                                       
:new.LO7 <> :old.LO7 OR                                                       
:new.LO8 <> :old.LO8 OR                                                       
:new.LO9 <> :old.LO9 OR                                                       
:new.LO10 <> :old.LO10 OR                                                     
:new.LO11 <> :old.LO11 OR                                                     
:new.LO12 <> :old.LO12 OR                                                     
:new.LO13 <> :old.LO13 OR                                                     
:new.LO14 <> :old.LO14 OR                                                     
:new.LO15 <> :old.LO15 OR                                                     
:new.SOURCESYSID <> :old.SOURCESYSID OR                                       
:new.OWNERSYSID <> :old.OWNERSYSID OR                                         
:new.EXTERNALREFID <> :old.EXTERNALREFID OR                                   
:new.APISEQ <> :old.APISEQ OR                                                 
:new.INTERID <> :old.INTERID OR                                               
:new.MIGCHANGEID <> :old.MIGCHANGEID OR                                       
:new.SENDERSYSID <> :old.SENDERSYSID OR                                       
:new.SITEID <> :old.SITEID OR                                                 
:new.ORGID <> :old.ORGID OR                                                   
:new.INTLABREC <> :old.INTLABREC OR                                           
:new.ISDEFAULT <> :old.ISDEFAULT OR                                           
:new.SHIPTOADDRESSCODE <> :old.SHIPTOADDRESSCODE OR                           
:new.SHIPTOLABORCODE <> :old.SHIPTOLABORCODE OR                               
:new.BILLTOADDRESSCODE <> :old.BILLTOADDRESSCODE OR                           
:new.BILLTOLABORCODE <> :old.BILLTOLABORCODE OR                               
:new.INTERSEC_NUM <> :old.INTERSEC_NUM OR                                     
:new.LEASE_LINE_NUM <> :old.LEASE_LINE_NUM OR                                 
:new.PUB_ACC_NUM <> :old.PUB_ACC_NUM OR                                       
:new.ASSET_NUM <> :old.ASSET_NUM OR                                           
:new.INSTL_CTRT <> :old.INSTL_CTRT OR                                         
:new.INSTL_DT <> :old.INSTL_DT OR                                             
:new.COMM_DT <> :old.COMM_DT OR                                               
:new.COMM_RMK <> :old.COMM_RMK OR                                             
:new.DECOMM_DT <> :old.DECOMM_DT OR                                           
:new.MAINT_CTRT <> :old.MAINT_CTRT OR                                         
:new.PAINT_CTRT_AFT <> :old.PAINT_CTRT_AFT OR                                 
:new.CTLR_INSTL_CTRTR <> :old.CTLR_INSTL_CTRTR OR                             
:new.CTLR_INSTL_DT <> :old.CTLR_INSTL_DT OR                                   
:new.CTLR_DLP_END_DT <> :old.CTLR_DLP_END_DT OR                               
:new.POLE_INSTL_CTRTR <> :old.POLE_INSTL_CTRTR OR                             
:new.POLE_INSTL_DT <> :old.POLE_INSTL_DT OR                                   
:new.POLE_DLP_END_DT <> :old.POLE_DLP_END_DT OR                               
:new.PB_INSTL_CTRTR <> :old.PB_INSTL_CTRTR OR                                 
:new.PB_INSTL_DT <> :old.PB_INSTL_DT OR                                       
:new.PB_DLP_END_DT <> :old.PB_DLP_END_DT OR                                   
:new.LED_INSTL_CTRTR <> :old.LED_INSTL_CTRTR OR                               
:new.LED_INSTL_DT <> :old.LED_INSTL_DT OR                                     
:new.LED_DLP_END_DT <> :old.LED_DLP_END_DT OR                                 
:new.BZ_INSTL_CTRTR <> :old.BZ_INSTL_CTRTR OR                                 
:new.BZ_INSTL_DT <> :old.BZ_INSTL_DT OR                                       
:new.BZ_DLP_END_DT <> :old.BZ_DLP_END_DT OR                                   
:new.ASP_INSTL_CTRTR <> :old.ASP_INSTL_CTRTR OR                               
:new.ASP_INSTL_DT <> :old.ASP_INSTL_DT OR                                     
:new.ASP_DLP_END_DT <> :old.ASP_DLP_END_DT OR                                 
:new.CD_INSTL_CTRTR <> :old.CD_INSTL_CTRTR OR                                 
:new.CD_INSTL_DT <> :old.CD_INSTL_DT OR                                       
:new.CD_DLP_END_DT <> :old.CD_DLP_END_DT OR                                   
:new.RECABLING_DT <> :old.RECABLING_DT OR                                     
:new.RECABLING_CTRTR <> :old.RECABLING_CTRTR OR                               
:new.IS_PRIORITY <> :old.IS_PRIORITY OR                                       
:new.IS_VIP <> :old.IS_VIP OR                                                 
:new.IS_PART_TM <> :old.IS_PART_TM OR                                         
:new.PART_TM_OP <> :old.PART_TM_OP OR                                         
:new.RMK <> :old.RMK OR                                                       
:new.GLIDE_IND <> :old.GLIDE_IND OR                                           
:new.FEEDER_CABLE <> :old.FEEDER_CABLE OR                                     
:new.ASSET_COST <> :old.ASSET_COST OR                                         
:new.CNTRT_ROUTE_FLG <> :old.CNTRT_ROUTE_FLG OR                               
:new.LED_WRTY_CTRTR <> :old.LED_WRTY_CTRTR OR                                 
:new.LED_WRTY_STR_DT <> :old.LED_WRTY_STR_DT OR                               
:new.LED_WRTY_END_DT <> :old.LED_WRTY_END_DT OR                               
:new.NUM_PB_BIG <> :old.NUM_PB_BIG OR                                         
:new.NUM_PB_SMALL <> :old.NUM_PB_SMALL OR                                     
:new.NUM_BZ_AUAL <> :old.NUM_BZ_AUAL OR                                       
:new.NUM_BZ_ATCU <> :old.NUM_BZ_ATCU OR                                       
:new.NUM_CD <> :old.NUM_CD OR                                                 
:new.CTLR_COMM_DT <> :old.CTLR_COMM_DT OR                                     
:new.CTLR_DECOMM_DT <> :old.CTLR_DECOMM_DT OR                                 
:new.CTLR_TYP <> :old.CTLR_TYP OR                                             
:new.NUM_CTLR <> :old.NUM_CTLR OR                                             
:new.NUM_METER_BOX <> :old.NUM_METER_BOX OR                                   
:new.NUM_DISTBN_BOX <> :old.NUM_DISTBN_BOX OR                                 
:new.CTLR_PARTS <> :old.CTLR_PARTS OR                                         
:new.CTLR_RMK <> :old.CTLR_RMK OR                                             
:new.PARENT <> :old.PARENT OR                                                 
:new.LOC_TYP <> :old.LOC_TYP OR                                               
:new.POLE_PAINT_FREQ <> :old.POLE_PAINT_FREQ OR                               
:new.LAST_POLE_PAINT_DT <> :old.LAST_POLE_PAINT_DT OR                         
:new.PAVE_TYP <> :old.PAVE_TYP OR                                             
:new.PCT_R_PAVE <> :old.PCT_R_PAVE OR                                         
:new.HAS_DL <> :old.HAS_DL OR                                                 
:new.JUNC_TYP <> :old.JUNC_TYP OR                                             
:new.JUNC_MON_LVL <> :old.JUNC_MON_LVL OR                                     
:new.NUM_JAL_ASP <> :old.NUM_JAL_ASP OR                                       
:new.CD_TYP <> :old.CD_TYP OR                                                 
:new.PRIORITY <> :old.PRIORITY OR                                             
:new.POLE_MAINT_CTRT <> :old.POLE_MAINT_CTRT OR                               
:new.LED_MAINT_CTRT <> :old.LED_MAINT_CTRT OR                                 
:new.EXPRESSWAYCODE <> :old.EXPRESSWAYCODE OR                                 
:new.DIRECTION <> :old.DIRECTION OR                                           
:new.LED_COMM_DT <> :old.LED_COMM_DT OR                                       
:new.RECABLING_COMM_DT <> :old.RECABLING_COMM_DT OR                           
:new.LED_RETRO_DT <> :old.LED_RETRO_DT OR                                     
:new.PAVE_RMK <> :old.PAVE_RMK OR                                             
:new.CTLR_MAINT_CTRT <> :old.CTLR_MAINT_CTRT OR                               
:new.POLE_COMM_DT <> :old.POLE_COMM_DT OR                                     
:new.FEEDER_CABLE_RMK <> :old.FEEDER_CABLE_RMK OR                             
:new.LED_MAINT_CTRTR <> :old.LED_MAINT_CTRTR OR                               
:new.INSTL_CTRTR <> :old.INSTL_CTRTR OR                                       
:new.LED_LAST_REPL_DT <> :old.LED_LAST_REPL_DT OR                             
:new.POLE_RMK <> :old.POLE_RMK OR                                             
:new.CD_RMK <> :old.CD_RMK OR                                                 
:new.PB_RMK <> :old.PB_RMK OR                                                 
:new.BZ_RMK <> :old.BZ_RMK OR                                                 
:new.DLP_END_DT <> :old.DLP_END_DT OR                                         
:new.PB_TYP <> :old.PB_TYP OR                                                 
:new.BZ_TYP <> :old.BZ_TYP OR                                                 
:new.IS_C_ERP <> :old.IS_C_ERP OR                                             
:new.IS_C_MRT <> :old.IS_C_MRT OR                                             
:new.IS_C_RED <> :old.IS_C_RED OR                                             
:new.IS_C_VIP <> :old.IS_C_VIP OR                                             
:new.IS_C_OTHERS <> :old.IS_C_OTHERS OR                                       
:new.IS_L_HDB <> :old.IS_L_HDB OR                                             
:new.IS_L_PRIVATE <> :old.IS_L_PRIVATE OR                                     
:new.IS_L_IND <> :old.IS_L_IND OR                                             
:new.IS_L_BUSINT <> :old.IS_L_BUSINT OR                                       
:new.IS_L_VIP <> :old.IS_L_VIP OR                                             
:new.IS_L_OTHERS <> :old.IS_L_OTHERS OR                                       
:new.C_RMK <> :old.C_RMK OR                                                   
:new.L_RMK <> :old.L_RMK OR                                                   
:new.LS_SCHD_RMK <> :old.LS_SCHD_RMK OR                                       
:new.LS_SCHD_CMT <> :old.LS_SCHD_CMT OR                                       
:new.LOOP_INSTL_CTRTR <> :old.LOOP_INSTL_CTRTR OR                             
:new.LOOP_MAINT_CTRT <> :old.LOOP_MAINT_CTRT OR                               
:new.VRFY_DT <> :old.VRFY_DT OR                                               
:new.IS_CTLR <> :old.IS_CTLR OR                                               
:new.IS_FEATURE <> :old.IS_FEATURE OR                                         
:new.IS_C_FLYOVR <> :old.IS_C_FLYOVR OR                                       
:new.IS_C_BRIDGE <> :old.IS_C_BRIDGE OR                                       
:new.IS_L_FLYOVR <> :old.IS_L_FLYOVR OR                                       
:new.IS_L_BRIDGE <> :old.IS_L_BRIDGE OR                                       
:new.LAST_CTLR_SVC_DT <> :old.LAST_CTLR_SVC_DT OR                             
:new.LAST_PEST_SVC_DT <> :old.LAST_PEST_SVC_DT OR                             
:new.USR_DISABLED <> :old.USR_DISABLED OR                                     
:new.SYS_DISABLED <> :old.SYS_DISABLED OR                                     
:new.MT_CODE <> :old.MT_CODE OR                                               
:new.TELCO_NO <> :old.TELCO_NO OR                                             
:new.PHASE_NO <> :old.PHASE_NO OR                                             
:new.IMP_RSTC <> :old.IMP_RSTC OR                                             
:new.IMP_RMK <> :old.IMP_RMK OR                                               
:new.Y_START <> :old.Y_START OR                                               
:new.Y_END <> :old.Y_END OR                                                   
:new.Y_START_LAST <> :old.Y_START_LAST OR                                     
:new.Y_END_LAST <> :old.Y_END_LAST OR                                         
:new.N_DATE <> :old.N_DATE OR                                                 
:new.N_DATE_LAST <> :old.N_DATE_LAST OR                                       
:new.LST_REINST_DT <> :old.LST_REINST_DT OR                                   
:new.LTST_REINST_DT <> :old.LTST_REINST_DT OR                                 
:new.IMP_RMK_Y <> :old.IMP_RMK_Y OR                                           
:new.ORRIRR <> :old.ORRIRR OR                                                 
:new.GRC <> :old.GRC OR                                                       
:new.CDC <> :old.CDC OR                                                       
:new.CONSTITUENCY <> :old.CONSTITUENCY OR                                     
:new.LOC_EQ <> :old.LOC_EQ OR                                                 
:new.LOCRFID <> :old.LOCRFID OR                                               
:new.LOCATION_AREA <> :old.LOCATION_AREA OR                                   
:new.CORRIDOR_ID <> :old.CORRIDOR_ID OR                                       
:new.CTLR_IRS_CTRTR <> :old.CTLR_IRS_CTRTR OR                                 
:new.IRS_DECOMM_DT <> :old.IRS_DECOMM_DT OR                                   
:new.IRS_COMM_DT <> :old.IRS_COMM_DT OR                                       
:new.IRS_TYPE <> :old.IRS_TYPE OR                                             
:new.IRS_DLP_END_DT <> :old.IRS_DLP_END_DT OR                                 
:new.IRS_NUM_CTLR <> :old.IRS_NUM_CTLR OR                                     
:new.IPC_INSTL_CTRTR <> :old.IPC_INSTL_CTRTR OR                               
:new.IPC_INSTL_DT <> :old.IPC_INSTL_DT OR                                     
:new.IPC_DLP_END_DT <> :old.IPC_DLP_END_DT OR                                 
:new.IPC_TYP <> :old.IPC_TYP OR                                               
:new.NUM_IPC <> :old.NUM_IPC OR                                               
:new.IPC_RMK <> :old.IPC_RMK OR                                               
:new.GMP_INSTL_CTRTR <> :old.GMP_INSTL_CTRTR OR                               
:new.GMP_INSTL_DT <> :old.GMP_INSTL_DT OR                                     
:new.GMP_DLP_END_DT <> :old.GMP_DLP_END_DT OR                                 
:new.GMP_TYP <> :old.GMP_TYP OR                                               
:new.NUM_GMP <> :old.NUM_GMP OR                                               
:new.GMP_RMK <> :old.GMP_RMK OR                                               
:new.ADSL_SIM <> :old.ADSL_SIM OR                                             
:new.ORR <> :old.ORR OR                                                       
:new.IRR <> :old.IRR OR                                                       
:new.FUNTYPE <> :old.FUNTYPE OR                                               
:new.GMP_COMM_DT <> :old.GMP_COMM_DT OR                                       
:new.GPSCOORDINATE <> :old.GPSCOORDINATE )                                
) THEN
     IS_UPDATE := 'Y';
   END IF;
   
   IF (:new.SITEID = 'EMAS' OR :new.SITEID = 'EA' OR (:new.SITEID='TLS' AND (IS_UPDATE='Y' OR IS_INSERT='Y')) OR :new.SITEID='WVT') THEN
     Insert into LOCATIONS_MOTION_TEMP
     ( ROWSTAMP,LOCATION,DESCRIPTION,LDKEY,TYPE,CONTROLACC,GLACCOUNT,PURCHVARACC,INVOICEVARACC,CURVARACC,SHRINKAGEACC,INVCOSTADJACC,RECEIPTVARACC,CHANGEBY,CHANGEDATE,LO1,LO2,LO3,LO4,LO5,DISABLED,OLDCONTROLACC,OLDSHRINKAGEACC,OLDINVCOSTADJACC,CLASSSTRUCTUREID,GISPARAM1,GISPARAM2,GISPARAM3,LO6,LO7,LO8,LO9,LO10,LO11,LO12,LO13,LO14,LO15,SOURCESYSID,OWNERSYSID,EXTERNALREFID,APISEQ,INTERID,MIGCHANGEID,SENDERSYSID,SITEID,ORGID,INTLABREC,ISDEFAULT,SHIPTOADDRESSCODE,SHIPTOLABORCODE,BILLTOADDRESSCODE,BILLTOLABORCODE,INTERSEC_NUM,LEASE_LINE_NUM,PUB_ACC_NUM,ASSET_NUM,INSTL_CTRT,INSTL_DT,COMM_DT,COMM_RMK,DECOMM_DT,MAINT_CTRT,PAINT_CTRT_AFT,CTLR_INSTL_CTRTR,CTLR_INSTL_DT,CTLR_DLP_END_DT,POLE_INSTL_CTRTR,POLE_INSTL_DT,POLE_DLP_END_DT,PB_INSTL_CTRTR,PB_INSTL_DT,PB_DLP_END_DT,LED_INSTL_CTRTR,LED_INSTL_DT,LED_DLP_END_DT,BZ_INSTL_CTRTR,BZ_INSTL_DT,BZ_DLP_END_DT,ASP_INSTL_CTRTR,ASP_INSTL_DT,ASP_DLP_END_DT,CD_INSTL_CTRTR,CD_INSTL_DT,CD_DLP_END_DT,RECABLING_DT,RECABLING_CTRTR,IS_PRIORITY,IS_VIP,IS_PART_TM,PART_TM_OP,RMK,GLIDE_IND,FEEDER_CABLE,ASSET_COST,CNTRT_ROUTE_FLG,LED_WRTY_CTRTR,LED_WRTY_STR_DT,LED_WRTY_END_DT,NUM_PB_BIG,NUM_PB_SMALL,NUM_BZ_AUAL,NUM_BZ_ATCU,NUM_CD,CTLR_COMM_DT,CTLR_DECOMM_DT,CTLR_TYP,NUM_CTLR,NUM_METER_BOX,NUM_DISTBN_BOX,CTLR_PARTS,CTLR_RMK,PARENT,LOC_TYP,POLE_PAINT_FREQ,LAST_POLE_PAINT_DT,PAVE_TYP,PCT_R_PAVE,HAS_DL,JUNC_TYP,JUNC_MON_LVL,NUM_JAL_ASP,CD_TYP,PRIORITY,POLE_MAINT_CTRT,LED_MAINT_CTRT,EXPRESSWAYCODE,DIRECTION,LED_COMM_DT,RECABLING_COMM_DT,LED_RETRO_DT,PAVE_RMK,CTLR_MAINT_CTRT,POLE_COMM_DT,FEEDER_CABLE_RMK,LED_MAINT_CTRTR,INSTL_CTRTR,LED_LAST_REPL_DT,POLE_RMK,CD_RMK,PB_RMK,BZ_RMK,DLP_END_DT,PB_TYP,BZ_TYP,IS_C_ERP,IS_C_MRT,IS_C_RED,IS_C_VIP,IS_C_OTHERS,IS_L_HDB,IS_L_PRIVATE,IS_L_IND,IS_L_BUSINT,IS_L_VIP,IS_L_OTHERS,C_RMK,L_RMK,LS_SCHD_RMK,LS_SCHD_CMT,LOOP_INSTL_CTRTR,LOOP_MAINT_CTRT,VRFY_DT,IS_CTLR,IS_FEATURE,IS_C_FLYOVR,IS_C_BRIDGE,IS_L_FLYOVR,IS_L_BRIDGE,LAST_CTLR_SVC_DT,LAST_PEST_SVC_DT,USR_DISABLED,SYS_DISABLED,MT_CODE,TELCO_NO,PHASE_NO,IMP_RSTC,IMP_RMK,Y_START,Y_END,Y_START_LAST,Y_END_LAST,N_DATE,N_DATE_LAST,LST_REINST_DT,LTST_REINST_DT,IMP_RMK_Y,ORRIRR,GRC,CDC,CONSTITUENCY,LOC_EQ,LOCRFID,LOCATION_AREA,CORRIDOR_ID,CTLR_IRS_CTRTR,IRS_DECOMM_DT,IRS_COMM_DT,IRS_TYPE,IRS_DLP_END_DT,IRS_NUM_CTLR,IPC_INSTL_CTRTR,IPC_INSTL_DT,IPC_DLP_END_DT,IPC_TYP,NUM_IPC,IPC_RMK,GMP_INSTL_CTRTR,GMP_INSTL_DT,GMP_DLP_END_DT,GMP_TYP,NUM_GMP,GMP_RMK,ADSL_SIM,ORR,IRR,FUNTYPE,GMP_COMM_DT,GPSCOORDINATE,TRIGGER_DATE)
     Values 
     (:new.ROWSTAMP,:new.LOCATION,:new.DESCRIPTION,:new.LDKEY,:new.TYPE,:new.CONTROLACC,:new.GLACCOUNT,:new.PURCHVARACC,:new.INVOICEVARACC,:new.CURVARACC,:new.SHRINKAGEACC,:new.INVCOSTADJACC,:new.RECEIPTVARACC,:new.CHANGEBY,:new.CHANGEDATE,:new.LO1,:new.LO2,:new.LO3,:new.LO4,:new.LO5,:new.DISABLED,:new.OLDCONTROLACC,:new.OLDSHRINKAGEACC,:new.OLDINVCOSTADJACC,:new.CLASSSTRUCTUREID,:new.GISPARAM1,:new.GISPARAM2,:new.GISPARAM3,:new.LO6,:new.LO7,:new.LO8,:new.LO9,:new.LO10,:new.LO11,:new.LO12,:new.LO13,:new.LO14,:new.LO15,:new.SOURCESYSID,:new.OWNERSYSID,:new.EXTERNALREFID,:new.APISEQ,:new.INTERID,:new.MIGCHANGEID,:new.SENDERSYSID,:new.SITEID,:new.ORGID,:new.INTLABREC,:new.ISDEFAULT,:new.SHIPTOADDRESSCODE,:new.SHIPTOLABORCODE,:new.BILLTOADDRESSCODE,:new.BILLTOLABORCODE,:new.INTERSEC_NUM,:new.LEASE_LINE_NUM,:new.PUB_ACC_NUM,:new.ASSET_NUM,:new.INSTL_CTRT,:new.INSTL_DT,:new.COMM_DT,:new.COMM_RMK,:new.DECOMM_DT,:new.MAINT_CTRT,:new.PAINT_CTRT_AFT,:new.CTLR_INSTL_CTRTR,:new.CTLR_INSTL_DT,:new.CTLR_DLP_END_DT,:new.POLE_INSTL_CTRTR,:new.POLE_INSTL_DT,:new.POLE_DLP_END_DT,:new.PB_INSTL_CTRTR,:new.PB_INSTL_DT,:new.PB_DLP_END_DT,:new.LED_INSTL_CTRTR,:new.LED_INSTL_DT,:new.LED_DLP_END_DT,:new.BZ_INSTL_CTRTR,:new.BZ_INSTL_DT,:new.BZ_DLP_END_DT,:new.ASP_INSTL_CTRTR,:new.ASP_INSTL_DT,:new.ASP_DLP_END_DT,:new.CD_INSTL_CTRTR,:new.CD_INSTL_DT,:new.CD_DLP_END_DT,:new.RECABLING_DT,:new.RECABLING_CTRTR,:new.IS_PRIORITY,:new.IS_VIP,:new.IS_PART_TM,:new.PART_TM_OP,:new.RMK,:new.GLIDE_IND,:new.FEEDER_CABLE,:new.ASSET_COST,:new.CNTRT_ROUTE_FLG,:new.LED_WRTY_CTRTR,:new.LED_WRTY_STR_DT,:new.LED_WRTY_END_DT,:new.NUM_PB_BIG,:new.NUM_PB_SMALL,:new.NUM_BZ_AUAL,:new.NUM_BZ_ATCU,:new.NUM_CD,:new.CTLR_COMM_DT,:new.CTLR_DECOMM_DT,:new.CTLR_TYP,:new.NUM_CTLR,:new.NUM_METER_BOX,:new.NUM_DISTBN_BOX,:new.CTLR_PARTS,:new.CTLR_RMK,:new.PARENT,:new.LOC_TYP,:new.POLE_PAINT_FREQ,:new.LAST_POLE_PAINT_DT,:new.PAVE_TYP,:new.PCT_R_PAVE,:new.HAS_DL,:new.JUNC_TYP,:new.JUNC_MON_LVL,:new.NUM_JAL_ASP,:new.CD_TYP,:new.PRIORITY,:new.POLE_MAINT_CTRT,:new.LED_MAINT_CTRT,:new.EXPRESSWAYCODE,:new.DIRECTION,:new.LED_COMM_DT,:new.RECABLING_COMM_DT,:new.LED_RETRO_DT,:new.PAVE_RMK,:new.CTLR_MAINT_CTRT,:new.POLE_COMM_DT,:new.FEEDER_CABLE_RMK,:new.LED_MAINT_CTRTR,:new.INSTL_CTRTR,:new.LED_LAST_REPL_DT,:new.POLE_RMK,:new.CD_RMK,:new.PB_RMK,:new.BZ_RMK,:new.DLP_END_DT,:new.PB_TYP,:new.BZ_TYP,:new.IS_C_ERP,:new.IS_C_MRT,:new.IS_C_RED,:new.IS_C_VIP,:new.IS_C_OTHERS,:new.IS_L_HDB,:new.IS_L_PRIVATE,:new.IS_L_IND,:new.IS_L_BUSINT,:new.IS_L_VIP,:new.IS_L_OTHERS,:new.C_RMK,:new.L_RMK,:new.LS_SCHD_RMK,:new.LS_SCHD_CMT,:new.LOOP_INSTL_CTRTR,:new.LOOP_MAINT_CTRT,:new.VRFY_DT,:new.IS_CTLR,:new.IS_FEATURE,:new.IS_C_FLYOVR,:new.IS_C_BRIDGE,:new.IS_L_FLYOVR,:new.IS_L_BRIDGE,:new.LAST_CTLR_SVC_DT,:new.LAST_PEST_SVC_DT,:new.USR_DISABLED,:new.SYS_DISABLED,:new.MT_CODE,:new.TELCO_NO,:new.PHASE_NO,:new.IMP_RSTC,:new.IMP_RMK,:new.Y_START,:new.Y_END,:new.Y_START_LAST,:new.Y_END_LAST,:new.N_DATE,:new.N_DATE_LAST,:new.LST_REINST_DT,:new.LTST_REINST_DT,:new.IMP_RMK_Y,:new.ORRIRR,:new.GRC,:new.CDC,:new.CONSTITUENCY,:new.LOC_EQ,:new.LOCRFID,:new.LOCATION_AREA,:new.CORRIDOR_ID,:new.CTLR_IRS_CTRTR,:new.IRS_DECOMM_DT,:new.IRS_COMM_DT,:new.IRS_TYPE,:new.IRS_DLP_END_DT,:new.IRS_NUM_CTLR,:new.IPC_INSTL_CTRTR,:new.IPC_INSTL_DT,:new.IPC_DLP_END_DT,:new.IPC_TYP,:new.NUM_IPC,:new.IPC_RMK,:new.GMP_INSTL_CTRTR,:new.GMP_INSTL_DT,:new.GMP_DLP_END_DT,:new.GMP_TYP,:new.NUM_GMP,:new.GMP_RMK,:new.ADSL_SIM,:new.ORR,:new.IRR,:new.FUNTYPE,:new.GMP_COMM_DT,:new.GPSCOORDINATE, sysdate);
   
     commit;
   END IF;
END;
/


CREATE OR REPLACE TRIGGER wo_before_insert_update
BEFORE INSERT OR UPDATE  
   ON workorder_MOTION_TEMP REFERENCING NEW AS NEW OLD AS OLD 
   FOR EACH ROW
DECLARE
PRAGMA AUTONOMOUS_TRANSACTION;   
BEGIN

   delete from WORKORDER_MOTION_TEMP where wonum= :new.wonum;
   commit;
END;
/

CREATE OR REPLACE TRIGGER eqpt_before_insert_update
BEFORE INSERT OR UPDATE  
   ON EQUIPMENT_MOTION_TEMP REFERENCING NEW AS NEW OLD AS OLD 
   FOR EACH ROW
DECLARE
PRAGMA AUTONOMOUS_TRANSACTION;   
BEGIN

   delete from EQUIPMENT_MOTION_TEMP where eqnum= :new.eqnum and siteid = :new.siteid;
   commit;
END;
/

CREATE OR REPLACE TRIGGER locations_before_insert_update
BEFORE INSERT OR UPDATE  
   ON LOCATIONS_MOTION_TEMP REFERENCING NEW AS NEW OLD AS OLD 
   FOR EACH ROW
DECLARE
PRAGMA AUTONOMOUS_TRANSACTION;   
BEGIN

   delete from LOCATIONS_MOTION_TEMP where location = :new.location and siteid = :new.siteid;
   commit;
END;
/

CREATE OR REPLACE TRIGGER wo_before_insert
BEFORE INSERT
   ON workorder 
   FOR EACH ROW
BEGIN

   :new.changedate := sysdate;

END;
/

CREATE OR REPLACE TRIGGER wo_before_update
BEFORE UPDATE
   ON workorder 
   FOR EACH ROW
BEGIN

   :new.changedate := sysdate;

END;
/

CREATE OR REPLACE TRIGGER eqpt_before_insert
BEFORE INSERT
   ON equipment 
   FOR EACH ROW
BEGIN

   :new.changedate := sysdate;

END;
/

CREATE OR REPLACE TRIGGER eqpt_before_update
BEFORE UPDATE
   ON equipment 
   FOR EACH ROW
BEGIN

   :new.changedate := sysdate;

END;
/

CREATE OR REPLACE TRIGGER location_before_insert
BEFORE INSERT
   ON locations 
   FOR EACH ROW
BEGIN

   :new.changedate := sysdate;

END;
/

CREATE OR REPLACE TRIGGER location_before_update
BEFORE UPDATE
   ON locations 
   FOR EACH ROW
BEGIN

   :new.changedate := sysdate;

END;
/

CREATE OR REPLACE TRIGGER dynalist_before_update
BEFORE UPDATE
   ON dyna_list 
   FOR EACH ROW
BEGIN

   :new.MODIFIED_DT := sysdate;

END;
/

CREATE OR REPLACE TRIGGER dynalist_before_insert
BEFORE INSERT
   ON dyna_list 
   FOR EACH ROW
BEGIN

   :new.MODIFIED_DT := sysdate;

END;
/

CREATE OR REPLACE TRIGGER servicectrt_before_update
BEFORE UPDATE
   ON servicecontract 
   FOR EACH ROW
BEGIN

   :new.modified_dt := sysdate;

END;
/
CREATE OR REPLACE TRIGGER servicectrt_before_insert
BEFORE INSERT
   ON servicecontract 
   FOR EACH ROW
BEGIN

   :new.modified_dt := sysdate;

END;
/

CREATE OR REPLACE TRIGGER wopriority_before_insert
BEFORE INSERT
   ON workpriority 
   FOR EACH ROW
BEGIN

   :new.changedate := sysdate;

END;
/

CREATE OR REPLACE TRIGGER wopriority_before_update
BEFORE UPDATE
   ON workpriority 
   FOR EACH ROW
BEGIN

   :new.changedate := sysdate;

END;
/

CREATE OR REPLACE TRIGGER company_before_insert
BEFORE INSERT
   ON companies 
   FOR EACH ROW
BEGIN

   :new.changedate := sysdate;

END;
/

CREATE OR REPLACE TRIGGER company_before_update
BEFORE UPDATE
   ON companies 
   FOR EACH ROW
BEGIN

   :new.changedate := sysdate;

END;
/

CREATE OR REPLACE TRIGGER labor_before_update
BEFORE UPDATE
   ON labor 
   FOR EACH ROW
BEGIN

   :new.modified_dt := sysdate;

END;
/
CREATE OR REPLACE TRIGGER labor_before_insert
BEFORE INSERT
   ON labor 
   FOR EACH ROW
BEGIN

   :new.modified_dt := sysdate;

END;
/

CREATE OR REPLACE TRIGGER WOASSIGNMNTQUEUE_before_insert
BEFORE INSERT
   ON WOASSIGNMNTQUEUE
   FOR EACH ROW
BEGIN

   :new.changedate := sysdate;

END;
/

CREATE OR REPLACE TRIGGER WOASSIGNMNTQUEUE_before_update
BEFORE UPDATE
   ON WOASSIGNMNTQUEUE 
   FOR EACH ROW
BEGIN

   :new.changedate := sysdate;

END;
/

CREATE OR REPLACE TRIGGER failurecode_before_update
BEFORE UPDATE
   ON failurecode 
   FOR EACH ROW
BEGIN

   update failurelist set modified_dt= sysdate where failurecode = :new.failurecode and siteid = :new.siteid;

END;
/