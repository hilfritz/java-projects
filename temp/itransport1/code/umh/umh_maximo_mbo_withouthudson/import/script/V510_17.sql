/*
	Date Submitted: Wed Jul 24 16:45:17 EDT 2002
	Project Name: Release 5.1
	Script Name:  V510_17.sql
	Description : Set custom class names for LaborCode, LaborHrs, ScheduleDate, and Craft in the Assignments table and
			  changed the column title for LaborCode in the Assignments table.
	Specification Name/Bug Number(Issue Number) : 025342CR
	Status : SUBMIT
	Create Index : No
*/

/************** Modify Column on ASSIGNMENT Table **************/


update maxsyscolumns set  columntitle = 'Labor Code' where tbname = 'ASSIGNMENT' and name = 'LABORCODE'
;


update maxsyscolscfg set columntitle = 'Labor Code' where tbname = 'ASSIGNMENT' and name = 'LABORCODE'
;



update maxsyscolscfg set customclassname = 'psdi.app.workorder.FldAssignLaborCode' where tbname = 'ASSIGNMENT' and name = 'LABORCODE'
;


update maxsyscolumns2 set customclassname = 'psdi.app.workorder.FldAssignLaborCode' where tbname = 'ASSIGNMENT' and name = 'LABORCODE'
;



/************** Modify Column on ASSIGNMENT Table **************/


update maxsyscolscfg set customclassname = 'psdi.app.workorder.FldAssignScheduleDate' where tbname = 'ASSIGNMENT' and name = 'SCHEDULEDATE'
;


update maxsyscolumns2 set customclassname = 'psdi.app.workorder.FldAssignScheduleDate' where tbname = 'ASSIGNMENT' and name = 'SCHEDULEDATE'
;



/************** Modify Column on ASSIGNMENT Table **************/


update maxsyscolscfg set customclassname = 'psdi.app.workorder.FldAssignLaborHrs' where tbname = 'ASSIGNMENT' and name = 'LABORHRS'
;


update maxsyscolumns2 set customclassname = 'psdi.app.workorder.FldAssignLaborHrs' where tbname = 'ASSIGNMENT' and name = 'LABORHRS'
;



/************** Modify Column on ASSIGNMENT Table **************/


update maxsyscolscfg set customclassname = 'psdi.app.labor.FldLaborcode' where tbname = 'ASSIGNMENT' and name = 'CRAFT'
;


update maxsyscolumns2 set customclassname = 'psdi.app.labor.FldLaborcode' where tbname = 'ASSIGNMENT' and name = 'CRAFT'
;


