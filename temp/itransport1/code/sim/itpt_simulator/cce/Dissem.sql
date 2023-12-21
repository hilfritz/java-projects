--------------------------------------------------------
--  File created - Friday-April-04-2014   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Table DISSEM_IR
--------------------------------------------------------

  CREATE TABLE "SIMULATOR"."DISSEM_IR" 
   (	"IR_ID" VARCHAR2(20 BYTE), 
	"MSG" VARCHAR2(500 BYTE), 
	"SYSID" VARCHAR2(10 BYTE), 
	"ELS_ID1" VARCHAR2(20 BYTE), 
	"UP_POINT" VARCHAR2(20 BYTE), 
	"DN_POINT" VARCHAR2(20 BYTE), 
	"DIR" VARCHAR2(20 BYTE), 
	"LOC_DETAIL" VARCHAR2(100 BYTE)
   ) PCTFREE 10 PCTUSED 40 INITRANS 1 MAXTRANS 255 NOCOMPRESS LOGGING
  STORAGE(INITIAL 65536 NEXT 1048576 MINEXTENTS 1 MAXEXTENTS 2147483645
  PCTINCREASE 0 FREELISTS 1 FREELIST GROUPS 1 BUFFER_POOL DEFAULT)
  TABLESPACE "DBO" ;
