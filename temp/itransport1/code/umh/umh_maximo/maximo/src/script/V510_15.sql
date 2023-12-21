/*
	Date Submitted: Wed Jul 24 14:33:06 EDT 2002
	Project Name: Release 5.1
	Script Name:  V510_15.sql
	Description : Attach psdi.app.inventory.FldInvBalancesBinNum to the BINNUM column of InvBalances.
	Specification Name/Bug Number(Issue Number) : 024327CR
	Status : SUBMIT
	Create Index : No
*/

/************** Modify Column on INVBALANCES Table **************/


update maxsyscolscfg set customclassname = 'psdi.app.inventory.FldInvBalancesBinNum' where tbname = 'INVBALANCES' and name = 'BINNUM'
;


update maxsyscolumns2 set customclassname = 'psdi.app.inventory.FldInvBalancesBinNum' where tbname = 'INVBALANCES' and name = 'BINNUM'
;


