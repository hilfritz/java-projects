/*
	Date Submitted: Wed Jul 24 16:45:58 EDT 2002
	Project Name: Release 5.1
	Script Name:  V510_16.sql
	Description : Create non-persistent table AssignLabor and add columns to it.
	Specification Name/Bug Number(Issue Number) : 025342CR
	Status : SUBMIT
	Create Index : No
*/

/************** Add ASSIGNLABOR Table **************/

insert into maxtables
(app, tbname, description, tbalias, curtbalias, changed,
restoredata)
Values ('WOTRACK','ASSIGNLABOR','Non-Persistent table to dispatch/plan labor','V_ASSIGNLABOR','V_ASSIGNLABOR','N','N')
;

insert into maxtables2
 (tbname,servicename,classname,siteorgtype, persistent,userdefined, addrowstamp, inherited, eauditenabled)
Values (
'ASSIGNLABOR','WORKORDER','psdi.app.workorder.virtual.AssignLaborSet','SYSTEM','N','N','N','N','N')
;

insert into maxtablescfg
(app, tbname, description, tbalias, curtbalias, changed,
restoredata,
 servicename,classname,siteorgtype, persistent,userdefined, addrowstamp, inherited, eauditenabled)
Values (
'WOTRACK','ASSIGNLABOR','Non-Persistent table to dispatch/plan labor','V_ASSIGNLABOR','V_ASSIGNLABOR','N','N','WORKORDER','psdi.app.workorder.virtual.AssignLaborSet','SYSTEM','N','N','N','N','N')
;

insert into maxsyscolumns
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq )
Values (
'ASSIGNLABOR','CRAFT','CRAFT',1,'UPPER',8,0,'Y',NULL,NULL,'N','N','LABOR','LABORCODE','N','N','N','The craft that is needed to meet this requirement','N',NULL,'Craft',999,NULL
)
;

insert into maxsyscolumns
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq )
Values (
'ASSIGNLABOR','LOCATION','LOCATION',2,'UPPER',8,0,'Y',NULL,NULL,'N','N','LOCATIONS','LOCATION','N','N','N','Identifies the Work Location','N',NULL,'Location',999,NULL
)
;

insert into maxsyscolumns
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq )
Values (
'ASSIGNLABOR','SUPERVISOR','SUPERVISOR',3,'UPPER',8,0,'Y',NULL,NULL,'N','N','LABOR','LABORCODE','N','N','N','The person who is the direct supervisor of a labor person.','N',NULL,'Supervisor',999,NULL
)
;

insert into maxsyscolumns
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq )
Values (
'ASSIGNLABOR','WORKTYPE','WORKTYPE',4,'UPPER',5,0,'Y',NULL,NULL,'N','N','WORKTYPE','WORKTYPE','N','N','N','Work Order Type','N',NULL,'Work Type',999,NULL
)
;

insert into maxsyscolumns
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq )
Values (
'ASSIGNLABOR','SHIFTNUM','SHIFTNUM',5,'UPPER',8,0,'Y',NULL,NULL,'N','N','SHIFT','SHIFTNUM','N','N','N','Shift For This Date Range','N',NULL,'Shift',999,NULL
)
;

insert into maxsyscolumns
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq )
Values (
'ASSIGNLABOR','FROMDATE','FROMDATE',6,'DATETIME',10,0,'Y',NULL,NULL,'N','N',NULL,NULL,'N','N','N','Date Range Starting from','N',NULL,'From',999,NULL
)
;

insert into maxsyscolumns
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq )
Values (
'ASSIGNLABOR','TODATE','TODATE',7,'DATETIME',10,0,'Y',NULL,NULL,'N','N',NULL,NULL,'N','N','N','Date Range ending on','N',NULL,'To',999,NULL
)
;

insert into maxsyscolumns
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq )
Values (
'ASSIGNLABOR','ASSIGNED','ASSIGNED',8,'YORN',1,0,'N',NULL,NULL,'N','N',NULL,NULL,'Y','N','N','Is Labor Assigned?','N',NULL,'Assigned',999,NULL
)
;


insert into maxsyscolscfg
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq , persistent, userdefined, domainid, objectdefaultvalue, translatable, customclassname, canautonum, esigenabled, eauditenabled)
Values (
'ASSIGNLABOR','CRAFT','CRAFT',1,'UPPER',8,0,'Y',NULL,NULL,'N','N','LABOR','LABORCODE','N','N','N','The craft that is needed to meet this requirement','N',NULL,'Craft',999,NULL,'N','N',NULL,NULL,'N',NULL,'N','N','N'
)
;

insert into maxsyscolscfg
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq , persistent, userdefined, domainid, objectdefaultvalue, translatable, customclassname, canautonum, esigenabled, eauditenabled)
Values (
'ASSIGNLABOR','LOCATION','LOCATION',2,'UPPER',8,0,'Y',NULL,NULL,'N','N','LOCATIONS','LOCATION','N','N','N','Identifies the Work Location','N',NULL,'Location',999,NULL,'N','N',NULL,NULL,'N',NULL,'N','N','N'
)
;

insert into maxsyscolscfg
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq , persistent, userdefined, domainid, objectdefaultvalue, translatable, customclassname, canautonum, esigenabled, eauditenabled)
Values (
'ASSIGNLABOR','SUPERVISOR','SUPERVISOR',3,'UPPER',8,0,'Y',NULL,NULL,'N','N','LABOR','LABORCODE','N','N','N','The person who is the direct supervisor of a labor person.','N',NULL,'Supervisor',999,NULL,'N','N',NULL,NULL,'N',NULL,'N','N','N'
)
;

insert into maxsyscolscfg
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq , persistent, userdefined, domainid, objectdefaultvalue, translatable, customclassname, canautonum, esigenabled, eauditenabled)
Values (
'ASSIGNLABOR','WORKTYPE','WORKTYPE',4,'UPPER',5,0,'Y',NULL,NULL,'N','N','WORKTYPE','WORKTYPE','N','N','N','Work Order Type','N',NULL,'Work Type',999,NULL,'N','N',NULL,NULL,'N',NULL,'N','N','N'
)
;

insert into maxsyscolscfg
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq , persistent, userdefined, domainid, objectdefaultvalue, translatable, customclassname, canautonum, esigenabled, eauditenabled)
Values (
'ASSIGNLABOR','SHIFTNUM','SHIFTNUM',5,'UPPER',8,0,'Y',NULL,NULL,'N','N','SHIFT','SHIFTNUM','N','N','N','Shift For This Date Range','N',NULL,'Shift',999,NULL,'N','N',NULL,NULL,'N',NULL,'N','N','N'
)
;

insert into maxsyscolscfg
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq , persistent, userdefined, domainid, objectdefaultvalue, translatable, customclassname, canautonum, esigenabled, eauditenabled)
Values (
'ASSIGNLABOR','FROMDATE','FROMDATE',6,'DATETIME',10,0,'Y',NULL,NULL,'N','N',NULL,NULL,'N','N','N','Date Range Starting from','N',NULL,'From',999,NULL,'N','N',NULL,NULL,'N',NULL,'N','N','N'
)
;

insert into maxsyscolscfg
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq , persistent, userdefined, domainid, objectdefaultvalue, translatable, customclassname, canautonum, esigenabled, eauditenabled)
Values (
'ASSIGNLABOR','TODATE','TODATE',7,'DATETIME',10,0,'Y',NULL,NULL,'N','N',NULL,NULL,'N','N','N','Date Range ending on','N',NULL,'To',999,NULL,'N','N',NULL,NULL,'N',NULL,'N','N','N'
)
;

insert into maxsyscolscfg
 (tbname,name,colalias,colno,maxtype,length,scale,nulls,maxvlname,maxvltype,
  isldkey,isldowner,sameastable,sameascolumn,mustbe,changed,
	ispositive,remarks,nullwithdefault,defaultvalue,columntitle,dlfilterlistorder,
	primarykeycolseq , persistent, userdefined, domainid, objectdefaultvalue, translatable, customclassname, canautonum, esigenabled, eauditenabled)
Values (
'ASSIGNLABOR','ASSIGNED','ASSIGNED',8,'YORN',1,0,'N',NULL,NULL,'N','N',NULL,NULL,'Y','N','N','Is Labor Assigned?','N',NULL,'Assigned',999,NULL,'N','N',NULL,NULL,'N',NULL,'N','N','N'
)
;


insert into maxsyscolumns2
 (tbname, name, objectdefaultvalue, domainid, persistent,
	customclassname, translatable, userdefined, canautonum, esigenabled, eauditenabled)
Values ('ASSIGNLABOR','CRAFT',NULL,NULL,'N','psdi.app.workorder.virtual.FldAssignLaborCraft','N','N','N','N','N')
;

insert into maxsyscolumns2
 (tbname, name, objectdefaultvalue, domainid, persistent,
	customclassname, translatable, userdefined, canautonum, esigenabled, eauditenabled)
Values ('ASSIGNLABOR','LOCATION',NULL,NULL,'N','psdi.app.workorder.virtual.FldAssignLaborLocation','N','N','N','N','N')
;

insert into maxsyscolumns2
 (tbname, name, objectdefaultvalue, domainid, persistent,
	customclassname, translatable, userdefined, canautonum, esigenabled, eauditenabled)
Values ('ASSIGNLABOR','SUPERVISOR',NULL,NULL,'N','psdi.app.workorder.virtual.FldAssignLaborSupervisor','N','N','N','N','N')
;

insert into maxsyscolumns2
 (tbname, name, objectdefaultvalue, domainid, persistent,
	customclassname, translatable, userdefined, canautonum, esigenabled, eauditenabled)
Values ('ASSIGNLABOR','WORKTYPE',NULL,NULL,'N','psdi.app.workorder.virtual.FldAssignLaborWorkType','N','N','N','N','N')
;

insert into maxsyscolumns2
 (tbname, name, objectdefaultvalue, domainid, persistent,
	customclassname, translatable, userdefined, canautonum, esigenabled, eauditenabled)
Values ('ASSIGNLABOR','SHIFTNUM',NULL,NULL,'N','psdi.app.workorder.virtual.FldAssignLaborShiftNum','N','N','N','N','N')
;

insert into maxsyscolumns2
 (tbname, name, objectdefaultvalue, domainid, persistent,
	customclassname, translatable, userdefined, canautonum, esigenabled, eauditenabled)
Values ('ASSIGNLABOR','FROMDATE',NULL,NULL,'N','psdi.app.workorder.virtual.FldAssignLaborFromDate','N','N','N','N','N')
;

insert into maxsyscolumns2
 (tbname, name, objectdefaultvalue, domainid, persistent,
	customclassname, translatable, userdefined, canautonum, esigenabled, eauditenabled)
Values ('ASSIGNLABOR','TODATE',NULL,NULL,'N','psdi.app.workorder.virtual.FldAssignLaborToDate','N','N','N','N','N')
;

insert into maxsyscolumns2
 (tbname, name, objectdefaultvalue, domainid, persistent,
	customclassname, translatable, userdefined, canautonum, esigenabled, eauditenabled)
Values ('ASSIGNLABOR','ASSIGNED',NULL,NULL,'N',NULL,'N','N','N','N','N')
;


