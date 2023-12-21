/*
	Project Name: Release 5.1
	Script Name:  510_14.ora
	Description : Adds Edit History Work Orders action to action combobox.
	Specification Name/Bug Number(Issue Number) : 024718CR
	Create Index : No
*/

/************** Modify EDITHIST Sig Option on app WOTRACK **************/


update sigoption set menugroup = '6', menuposition = '1' where app='WOTRACK' and optionname='EDITHIST'
;


/************** Modify RUNREPORTS Sig Option on app WOTRACK **************/


update sigoption set menugroup = '7' where app='WOTRACK' and optionname='RUNREPORTS'
;


/************** Modify DUPLICATE Sig Option on app WOTRACK **************/


update sigoption set menugroup = '7' where app='WOTRACK' and optionname='DUPLICATE'
;


/************** Modify BOOKMARK Sig Option on app WOTRACK **************/


update sigoption set menugroup = '7' where app='WOTRACK' and optionname='BOOKMARK'
;

