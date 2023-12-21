--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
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
