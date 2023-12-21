--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Package EA_OPE
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE "DBO"."EA_OPE" IS

   PROCEDURE SP_EA_OPE_JOB;
   PROCEDURE SP_EA_OPE (Rpt_Mon in varchar2);--start up scripts

   PROCEDURE SP_EA_OPE01(Rpt_Mon in varchar2); 
   PROCEDURE SP_EA_OPE02(Rpt_Mon in varchar2); 
   
   PROCEDURE SP_EA_OPE03(Rpt_Mon in varchar2); 

   PROCEDURE SP_EA_OPE04(Rpt_Mon in varchar2); 

   PROCEDURE SP_EA_OPE05(Rpt_Mon in varchar2); 
   
   PROCEDURE SP_EA_OPE06(Rpt_Mon in varchar2); 

   PROCEDURE SP_EA_OPE07(Rpt_Mon in varchar2); 
   
   PROCEDURE SP_EA_OPE08(Rpt_Mon in varchar2); 
END EA_OPE;

/
--------------------------------------------------------
--  DDL for Package EA_OPE_BK
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE "DBO"."EA_OPE_BK" IS
   PROCEDURE SP_EA_OPE (SDN1 in Number, EDN1 in Number, SDN2 in Number, EDN2 in Number, SDN3 in Number, EDN3 in Number,
SDN4 in Number, EDN4 in Number, SDN5 in Number, EDN5 in Number, RspTime1 in Number, ClrTime1 in Number, 
RspTime2 in Number, ClrTime2 in Number, RspTime3 in Number, ClrTime3 in Number, RspTime4 in Number, ClrTime4 in Number, 
RspTime5 in Number, ClrTime5 in Number, CdrName in VarChar2, Rpt_Mon in varchar2);--start up scripts

   PROCEDURE SP_EA_OPE01(CdrName in varchar2, Rpt_Mon in varchar2);--for emas report 231 prepare data
   PROCEDURE SP_EA_OPE02(CdrName in varchar2, Rpt_Mon in varchar2);--for emas report 232 prepare data
   --PROCEDURE SP_EMAS233(Rpt_Mon in varchar2);--for emas report 233 prepare data
   
   PROCEDURE SP_EA_OPE03(SDN1 in Number, EDN1 in Number, SDN2 in Number, EDN2 in Number, SDN3 in Number, EDN3 in Number,
SDN4 in Number, EDN4 in Number, SDN5 in Number, EDN5 in Number, RspTime1 in Number, ClrTime1 in Number, 
RspTime2 in Number, ClrTime2 in Number, RspTime3 in Number, ClrTime3 in Number, RspTime4 in Number, ClrTime4 in Number, 
RspTime5 in Number, ClrTime5 in Number, CdrName in VarChar2, Rpt_Mon in varchar2);--for emas report 234 prepare data

   PROCEDURE SP_EA_OPE04(SDN1 in Number, EDN1 in Number, SDN2 in Number, EDN2 in Number, SDN3 in Number, EDN3 in Number,
SDN4 in Number, EDN4 in Number, SDN5 in Number, EDN5 in Number, RspTime1 in Number, ClrTime1 in Number, 
RspTime2 in Number, ClrTime2 in Number, RspTime3 in Number, ClrTime3 in Number, RspTime4 in Number, ClrTime4 in Number, 
RspTime5 in Number, ClrTime5 in Number, CdrName in VarChar2, Rpt_Mon in varchar2);--for emas report 235 prepare data

   PROCEDURE SP_EA_OPE05(SDN1 in Number, EDN1 in Number, SDN2 in Number, EDN2 in Number, SDN3 in Number, EDN3 in Number,
SDN4 in Number, EDN4 in Number, SDN5 in Number, EDN5 in Number, RspTime1 in Number, ClrTime1 in Number, 
RspTime2 in Number, ClrTime2 in Number, RspTime3 in Number, ClrTime3 in Number, RspTime4 in Number, ClrTime4 in Number, 
RspTime5 in Number, ClrTime5 in Number, CdrName in VarChar2, Rpt_Mon in varchar2);--for emas reprot 236 prepare data
   
   PROCEDURE SP_EA_OPE06(SDN1 in Number, EDN1 in Number, SDN2 in Number, EDN2 in Number, SDN3 in Number, EDN3 in Number,
SDN4 in Number, EDN4 in Number, SDN5 in Number, EDN5 in Number, RspTime1 in Number, ClrTime1 in Number, 
RspTime2 in Number, ClrTime2 in Number, RspTime3 in Number, ClrTime3 in Number, RspTime4 in Number, ClrTime4 in Number, 
RspTime5 in Number, ClrTime5 in Number, CdrName in VarChar2, Rpt_Mon in varchar2);--for emas report 237 prepare data

   PROCEDURE SP_EA_OPE07(SDN1 in Number, EDN1 in Number, SDN2 in Number, EDN2 in Number, SDN3 in Number, EDN3 in Number,
SDN4 in Number, EDN4 in Number, SDN5 in Number, EDN5 in Number, RspTime1 in Number, ClrTime1 in Number, 
RspTime2 in Number, ClrTime2 in Number, RspTime3 in Number, ClrTime3 in Number, RspTime4 in Number, ClrTime4 in Number, 
RspTime5 in Number, ClrTime5 in Number, CdrName in VarChar2, Rpt_Mon in varchar2);--for emas report 238 prepare data
   
   PROCEDURE SP_EA_OPE08(SDN1 in Number, EDN1 in Number, SDN2 in Number, EDN2 in Number, SDN3 in Number, EDN3 in Number,
SDN4 in Number, EDN4 in Number, SDN5 in Number, EDN5 in Number, RspTime1 in Number, ClrTime1 in Number, 
RspTime2 in Number, ClrTime2 in Number, RspTime3 in Number, ClrTime3 in Number, RspTime4 in Number, ClrTime4 in Number, 
RspTime5 in Number, ClrTime5 in Number, CdrName in VarChar2, Rpt_Mon in varchar2);--for emas report 239 prepare data

END EA_OPE_BK;

/
--------------------------------------------------------
--  DDL for Package EMAS24
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE "DBO"."EMAS24" IS
  PROCEDURE SP_EMAS24;--start up scripts
  FUNCTION WEEKDAY(mdate in date) RETURN BOOLEAN;
  PROCEDURE SP_EMAS241(last_mon in varchar2);--prepare data for emas report 241
  PROCEDURE SP_EMAS242(last_mon in varchar2);--prepare data for emas report 242
  PROCEDURE SP_EMAS243(last_mon in varchar2);--prepare data for emas report 243
  PROCEDURE SP_EMAS244(last_mon in varchar2);--prepare data for emas report 244
  PROCEDURE SP_EMAS245(last_mon in varchar2);--prepare data for emas report 245
  PROCEDURE SP_EMAS246(last_mon in varchar2);--prepare data for emas report 246
  PROCEDURE SP_EMAS247(last_mon in varchar2);--prepare data for emas report 247
  PROCEDURE SP_EMAS248(last_mon in varchar2);--prepare data for emas report 248
END EMAS24;

/
--------------------------------------------------------
--  DDL for Package ERP
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE "DBO"."ERP" AS  -- spec

  FUNCTION VERIFY_DAY(p_day DATE,
	p_d_unwanted	IN VARCHAR2,
	p_d_selected	IN VARCHAR2) RETURN BOOLEAN;

  FUNCTION VERIFY_DAY_2(p_day DATE,
	p_d_selected	IN VARCHAR2) RETURN BOOLEAN;
        
        
  PROCEDURE ERP_TRAFCON_NEW(
        p_configdate IN DATE,
	p_ds IN VARCHAR2,
	p_sdate1 IN DATE,p_edate1 IN DATE,
	p_sdate2 IN DATE,p_edate2 IN DATE,
	p_day	IN VARCHAR2,
        holiday IN NUMBER,
	p_stime			IN VARCHAR2,
	P_etime			IN VARCHAR2,
	p_inv			IN NUMBER,
        p_mptime1 IN VARCHAR2,
        p_mptime2 IN VARCHAR2,
        p_optime1 IN VARCHAR2,
        p_optime2 IN VARCHAR2,
        p_eptime1 IN VARCHAR2,
        p_eptime2 IN VARCHAR2,
        p_zone IN VARCHAR2,
        p_user  IN VARCHAR2);
        

END Erp;

/
--------------------------------------------------------
--  DDL for Package GLIDE
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE "DBO"."GLIDE" IS
   FUNCTION EXTRACT_REPEAT_STRING(p_str VARCHAR2) RETURN VARCHAR2; 
   --take away extra substring from given string
   --for example:  p_str:='abcd/abc/efg/abc', return 'abcd/abc/efg' 
  PROCEDURE Sp_Glide32(p_selecteddate IN DATE);
  
  PROCEDURE Sp_Glide33; 
  
  PROCEDURE Sp_Glide35(p_month IN VARCHAR2);
  
  PROCEDURE Sp_Glide36;
END Glide;

/
--------------------------------------------------------
--  DDL for Package ISM_JOB_PROCEDURE
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE "DBO"."ISM_JOB_PROCEDURE" AS 

  /* TODO enter package declarations (types, exceptions, methods etc) here */ 
  PROCEDURE SP_EA_LTM_RESP_JOB;
  
  PROCEDURE SP_EMAS_LTM_RESP_JOB;
  
  PROCEDURE SP_EA_LATE_RESP_JOB;
  
  PROCEDURE SP_EMAS_LATE_RESP_JOB;
  
  PROCEDURE SP_EA_NUM_BKDN_VEH_JOB;
    
  PROCEDURE SP_EA_ELS_OTHERINFO_JOB;
  
  PROCEDURE SP_EMAS_ELS_OTHERINFO_JOB;
  
  PROCEDURE SP_EA_OVR_PER_RECO_CRW_JOB; 
  
  PROCEDURE SP_EA_ACC_BKDW_MONTHLY_JOB; 
  
  PROCEDURE SP_STM_EMAS_ACC_BKDW_MTH_JOB;
  

END ISM_JOB_PROCEDURE;

/
--------------------------------------------------------
--  DDL for Package STM_EMAS_OPR_RPT
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE "DBO"."STM_EMAS_OPR_RPT" IS

   PROCEDURE SP_STM_EMAS_23_JOB;

   PROCEDURE SP_STM_EMAS_23 (Rpt_Mon in varchar2);--start up scripts

   PROCEDURE SP_STM_EMAS_231(Rpt_Mon in varchar2);--for emas report 231 prepare data
   PROCEDURE SP_STM_EMAS_232(Rpt_Mon in varchar2);--for emas report 232 prepare data
   --PROCEDURE SP_STM_EMAS_233(Rpt_Mon in varchar2);--for emas report 233 prepare data
   
   PROCEDURE SP_STM_EMAS_234(Rpt_Mon in varchar2);--for emas report 234 prepare data

   PROCEDURE SP_STM_EMAS_235(Rpt_Mon in varchar2);--for emas report 235 prepare data

   PROCEDURE SP_STM_EMAS_236(Rpt_Mon in varchar2);--for emas reprot 236 prepare data
   
   PROCEDURE SP_STM_EMAS_237(Rpt_Mon in varchar2);--for emas report 237 prepare data

   PROCEDURE SP_STM_EMAS_238(Rpt_Mon in varchar2);--for emas report 238 prepare data
   
   PROCEDURE SP_STM_EMAS_239(Rpt_Mon in varchar2);--for emas report 239 prepare data  



END STM_EMAS_OPR_RPT;

/
--------------------------------------------------------
--  DDL for Package STM_EMAS_TUN_OPR
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE "DBO"."STM_EMAS_TUN_OPR" IS
  PROCEDURE SP_STM_EMAS_24_JOB;
  PROCEDURE SP_STM_EMAS_24(p_mon in varchar2);--start up scripts
  FUNCTION STM_WEEKDAY(mdate in date) RETURN BOOLEAN;
  PROCEDURE SP_STM_EMAS_241(p_mon in varchar2);--prepare data for emas report 241
  PROCEDURE SP_STM_EMAS_242(p_mon in varchar2);--prepare data for emas report 242
  PROCEDURE SP_STM_EMAS_243(p_mon in varchar2);--prepare data for emas report 243
  PROCEDURE SP_STM_EMAS_244(p_mon in varchar2);--prepare data for emas report 244
  PROCEDURE SP_STM_EMAS_245(p_mon in varchar2);--prepare data for emas report 245
  PROCEDURE SP_STM_EMAS_246(p_mon in varchar2);--prepare data for emas report 246
  PROCEDURE SP_STM_EMAS_247(p_mon in varchar2);--prepare data for emas report 247
  PROCEDURE SP_STM_EMAS_248(p_mon in varchar2);--prepare data for emas report 248
END STM_EMAS_TUN_OPR;

/
--------------------------------------------------------
--  DDL for Package STM_EMAS27
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE "DBO"."STM_EMAS27" IS
  PROCEDURE SP_STM_EMAS27_JOB;
  PROCEDURE SP_STM_EMAS27(p_mon IN VARCHAR2);--start up scripts
  FUNCTION WEEKDAY(p_date IN DATE) RETURN BOOLEAN;
  FUNCTION GETSEQNO(p_eway_name IN VARCHAR2, p_loc_type IN NUMBER) RETURN NUMBER;
  PROCEDURE Delete_Month_Data(p_mon IN VARCHAR2,p_tablename VARCHAR2);
  --delete data of this month(p_month) in this table(p_tablename)

  --PROCEDURE SP_STM_EMAS271(p_mon IN VARCHAR2);--prepare data for emas report 271
  PROCEDURE SP_STM_EMAS2721(p_mon IN VARCHAR2);--prepare data for emas report 2721
  PROCEDURE SP_STM_EMAS2722(p_mon IN VARCHAR2);--prepare data for emas report 2722
  PROCEDURE SP_STM_EMAS2723(p_mon IN VARCHAR2);--prepare data for emas report 2723
  PROCEDURE SP_STM_EMAS2724(p_mon IN VARCHAR2);--prepare data for emas report 2724
  PROCEDURE SP_STM_EMAS2725(p_mon IN VARCHAR2);--prepare data for emas report 2725
  PROCEDURE SP_STM_EMAS2726(p_mon IN VARCHAR2);--prepare data for emas report 2726
  PROCEDURE SP_STM_EMAS2727(p_mon IN VARCHAR2);--prepare data for emas report 2727
  PROCEDURE SP_STM_EMAS2731(p_mon IN VARCHAR2);--prepare data for emas report 2731
  PROCEDURE SP_STM_EMAS2732(p_mon IN VARCHAR2);--prepare data for emas report 2732
  PROCEDURE SP_STM_EMAS2733(p_mon IN VARCHAR2);--prepare data for emas report 2733
  PROCEDURE SP_STM_EMAS2734(p_mon IN VARCHAR2);--prepare data for emas report 2734
  PROCEDURE SP_STM_EMAS2735(p_mon IN VARCHAR2);--prepare data for emas report 2735
  PROCEDURE SP_STM_EMAS2736(p_mon IN VARCHAR2);--prepare data for emas report 2736

END STM_EMAS27;

/
--------------------------------------------------------
--  DDL for Package STM_EMAS27_WEEK
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE "DBO"."STM_EMAS27_WEEK" IS
  PROCEDURE SP_STM_EMAS27_WEEK_JOB;
  PROCEDURE SP_STM_EMAS27_WEEK1;
  PROCEDURE SP_STM_EMAS27_WEEK2;
  PROCEDURE SP_STM_EMAS27_WEEK3;
  PROCEDURE SP_STM_EMAS27_WEEK(sdate in date, edate in date);--start up scripts
  FUNCTION WEEKDAY(p_date IN DATE) RETURN BOOLEAN;
  FUNCTION GETSEQNO(p_eway_name IN VARCHAR2, P_LOC_TYPE IN NUMBER) RETURN NUMBER;
  PROCEDURE Delete_Week_Data(p_week IN number,p_tablename VARCHAR2);
 -- PROCEDURE Delete_Day_Data(p_day IN VARCHAR2,p_tablename VARCHAR2);

  --delete data of this month(p_month) in this table(p_tablename)

  --PROCEDURE SP_STM_EMAS271(p_mon IN VARCHAR2);--prepare data for emas report 271
  PROCEDURE SP_STM_EMAS2721_WEEK(sdate in date, edate in date);--prepare data for emas report 2721
  PROCEDURE SP_STM_EMAS2722_WEEK(sdate in date, edate in date);--prepare data for emas report 2722
  PROCEDURE SP_STM_EMAS2723_WEEK(sdate in date, edate in date);--prepare data for emas report 2723
  PROCEDURE SP_STM_EMAS2724_WEEK(sdate in date, edate in date);--prepare data for emas report 2724
  PROCEDURE SP_STM_EMAS2725_WEEK(sdate in date, edate in date);--prepare data for emas report 2725
  PROCEDURE SP_STM_EMAS2726_WEEK(sdate in date, edate in date);--prepare data for emas report 2726
  PROCEDURE SP_STM_EMAS2727_WEEK(sdate in date, edate in date);--prepare data for emas report 2727
  PROCEDURE SP_STM_EMAS2731_WEEK(sdate in date, edate in date);--prepare data for emas report 2731
  PROCEDURE SP_STM_EMAS2732_WEEK(sdate in date, edate in date);--prepare data for emas report 2732
  PROCEDURE SP_STM_EMAS2733_WEEK(sdate in date, edate in date);--prepare data for emas report 2733
  PROCEDURE SP_STM_EMAS2734_WEEK(sdate in date, edate in date);--prepare data for emas report 2734
  PROCEDURE SP_STM_EMAS2735_WEEK(sdate in date, edate in date);--prepare data for emas report 2735
  PROCEDURE SP_STM_EMAS2736_WEEK(sdate in date, edate in date);--prepare data for emas report 2736

END STM_EMAS27_WEEK;

/
--------------------------------------------------------
--  DDL for Package STM_EMAS27_WEEKLY
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE "DBO"."STM_EMAS27_WEEKLY" IS
  PROCEDURE SP_STM_EMAS27_WEEKLY;--start up scripts
  FUNCTION WEEKDAY(p_date IN DATE) RETURN BOOLEAN;
  FUNCTION GETSEQNO(p_eway_name IN VARCHAR2) RETURN NUMBER;
  PROCEDURE Delete_Week_Data(p_week IN VARCHAR2,p_tablename VARCHAR2);
 -- PROCEDURE Delete_Day_Data(p_day IN VARCHAR2,p_tablename VARCHAR2); 
   
  --delete data of this month(p_month) in this table(p_tablename)
  
  --PROCEDURE SP_STM_EMAS271(p_mon IN VARCHAR2);--prepare data for emas report 271
  PROCEDURE SP_STM_EMAS2721_WEEKLY(p_week IN VARCHAR2);--prepare data for emas report 2721
  PROCEDURE SP_STM_EMAS2722_WEEKLY(p_week IN VARCHAR2);--prepare data for emas report 2722
  PROCEDURE SP_STM_EMAS2723_WEEKLY(p_week IN VARCHAR2);--prepare data for emas report 2723
  PROCEDURE SP_STM_EMAS2724_WEEKLY(p_week IN VARCHAR2);--prepare data for emas report 2724
  PROCEDURE SP_STM_EMAS2725_WEEKLY(p_week IN VARCHAR2);--prepare data for emas report 2725
  PROCEDURE SP_STM_EMAS2726_WEEKLY(p_week IN VARCHAR2);--prepare data for emas report 2726
  PROCEDURE SP_STM_EMAS2727_WEEKLY(p_week IN VARCHAR2);--prepare data for emas report 2727
  PROCEDURE SP_STM_EMAS2731_WEEKLY(p_week IN VARCHAR2);--prepare data for emas report 2731
  PROCEDURE SP_STM_EMAS2732_WEEKLY(p_week IN VARCHAR2);--prepare data for emas report 2732
  PROCEDURE SP_STM_EMAS2733_WEEKLY(p_week IN VARCHAR2);--prepare data for emas report 2733
  PROCEDURE SP_STM_EMAS2734_WEEKLY(p_week IN VARCHAR2);--prepare data for emas report 2734
  PROCEDURE SP_STM_EMAS2735_WEEKLY(p_week IN VARCHAR2);--prepare data for emas report 2735
  PROCEDURE SP_STM_EMAS2736_WEEKLY(p_week IN VARCHAR2);--prepare data for emas report 2736
  
END STM_EMAS27_WEEKLY;

/
--------------------------------------------------------
--  DDL for Package TIDM_DATA
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE "DBO"."TIDM_DATA" AS
/******************************************************************************
   NAME:       DAS_CONFIG
   PURPOSE:

   REVISIONS:
   Ver        Date        Author           Description
   ---------  ----------  ---------------  ------------------------------------
   1.0        01/Jul/08             1. Created this package.
******************************************************************************/

  PROCEDURE PROC_PUT_CONFIG_DATA;

END TIDM_DATA;

/
--------------------------------------------------------
--  DDL for Package TRAFFIC_DATA
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE "DBO"."TRAFFIC_DATA" as

  /* TODO enter package declarations (types, exceptions, methods etc) here */
procedure delete_olddata;
procedure drop_table;
procedure insert_data;
procedure syncdata;
end traffic_data;

/
