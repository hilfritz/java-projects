/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* MODULE  : XEDI 
* File : XEDISCN.H
**********************************************************************
* DESCRIPTION :
*
* This file contains definitions for some of the internal functions.
* 
* Function declared here are:
*	- InsertCmds
*	- DeleteCmds
*	- GetCmds
*
**********************************************************************
* HISTORY                                   
* VERSION DATE     AUTHOR MODIF   DESCRIPTION
* 1.0     09-01-03 TOH            Creation
* 1.1     15/03/04 GLB            Add oracle context
*********************************************************************/

#ifndef xediscn
#define xediscn

/* LOCAL HEADERS ****************************************************/
#include "xdydi_ax.h"			/* Data struct definition */

/* FUNCTIONS: INTERNAL **********************************************/

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : InsertCmds
**********************************************************************
* DESCRIPTION :
*
* Insert the list of commands into the CMD table.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_scnid	- Scenario identifier.
* 	pa_cmd		- List of commands.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int InsertCmds(int va_dbid,int va_scnid, XEDIT_CMD * pa_cmd);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : DeleteCmds
**********************************************************************
* DESCRIPTION :
*
* Remove all commands in CMD table with <va_scnid>.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_scnid	- Scenario identifier.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int DeleteCmds(int va_dbid,int va_scnid);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : GetCmds
**********************************************************************
* DESCRIPTION :
*
* Retrieve the list of commands from CMD table with <va_scnid>.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_scnid	- scenario identifier.
*
* OUTPUT PARAMETER :
* 	pa_cmd		- list of commands.
*
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int GetCmds(int va_dbid,int va_scnid, XEDIT_CMD ** pa_cmd);

#endif /* xediscn */

