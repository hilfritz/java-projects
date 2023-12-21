/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * MODULE  : XEDI
 * FICHIER : XEDI.H
 **********************************************************************
 * DESCRIPTION :
 *
 * This file contains all the published external DI interfaces.
 *
 * DI interfaces published are:
 *	- XEDI01_TrafficMeasures
 *	- XEDI02_PMCS
 *	- XEDI03_PastAlerts
 *	- XEDI04_PastAlarms
 *	- XEDI05_CurrentAlerts
 *	- XEDI06_CurrentAlarms
 *	- XEDI07_StatusChanges
 *	- XEDI21_InsertELS
 *	- XEDI22_DeleteELS
 *	- XEDI23_GetELS
 *	- XEDI24_GetELS
 *	- XEDI25_UpdateELS
 *	- XEDI31_SetVMS
 *	- XEDI32_GetVMS
 *	- XEDI33_InsertVMSCategory
 *	- XEDI34_UpdateVMSCategory
 *	- XEDI35_DeleteVMSCategory
 *	- XEDI41_InsertScenario
 *	- XEDI42_UpdateScenario
 *	- XEDI43_DeleteScenario
 *	- XEDI44_GetScenario
 *	- XEDI45_SetScheduledScn
 *	- XEDI46_GetScheduledScn
 *	- XEDI47_DeleteScheduledScn
 *
 * +++ ADDED: 24-04-03, TOH+++
 *	- XEDI51_CreateNewLabel
 *	- XEDI52_DeleteLabel
 *	- XEDI53_ModifyLabel
 *	- XEDI54_ReadLabels
 *	- XEDI61_ReadRecipients
 *
 **********************************************************************
 * HISTORIQUE
 * VERSION DATE     AUTEUR MODIF   DESCRIPTION
 * 1.0     13-09-02 TOH            Creation
 * 1.1	  24-04-03 TOH		  Added services from ICD2.
 *********************************************************************/

#ifndef xedi
#define xedi

/* WINDOWS COMPILER DIRECTIVES **************************************/
#ifdef WIN32
#ifdef __cplusplus
#define EXPORT extern "C" __declspec (dllexport)
#else
#define EXPORT __declspec (dllexport)
#endif /* __cplusplus */

#include <windows.h>
#else
#define EXPORT extern
#endif /* WIN32 */

/***********************************************************************
 * +++MODIFIED: 2003-04-29, TOH+++                                      *
 * Change the name of the structure types to make it compatible with    *
 * those defined in ICD document.                                       *
 ***********************************************************************/
#define XEDI01_TrafficMeasures GetPastTrafficMeasures
#define XEDI02_PMCS GetPastPMCSMeasures
#define XEDI03_PastAlerts GetPastTrafficAlerts
#define XEDI04_PastAlarms GetPastTechnicalAlarms
#define XEDI05_CurrentAlerts GetCurrentAlerts
#define XEDI06_CurrentAlarms GetCurrentAlarms
#define XEDI07_StatusChanges GetPastStatusChanges
#define XEDI21_InsertELS InsertNewELS
#define XEDI22_DeleteELS DeleteELS
#define XEDI23_GetELS GetPastAndCurrentELS
#define XEDI24_GetELS GetELS
#define XEDI25_UpdateELS UpdateELS
#define XEDI31_SetVMS SetVMS
#define XEDI32_GetVMS GetVMSLibrary
#define XEDI33_InsertVMSCategory InsertVMSCategory
#define XEDI34_UpdateVMSCategory UpdateVMSCategory
#define XEDI35_DeleteVMSCategory DeleteVMSCategory
#define XEDI41_InsertScenario InsertScenario
#define XEDI42_UpdateScenario UpdateScenario
#define XEDI43_DeleteScenario DeleteScenario
#define XEDI44_GetScenario GetScenario
#define XEDI45_SetScheduledScn SetScheduledScn
#define XEDI46_GetScheduledScn GetScheduledScenario
#define XEDI47_DeleteScheduledScn DeleteScheduledScn
#define XEDI51_CreateNewLabel CreateNewLabel
#define XEDI52_DeleteLabel DeleteLabel
#define XEDI53_ModifyLabel ModifyLabel
#define XEDI54_ReadLabels ReadLabels
#define XEDI61_ReadRecipients ReadRecipients
#define XEDI62_Get1MinPastLaneTrafficMeasures Get1MinPastLaneTrafficMeasures
#define XEDI63_Get5MinPastLaneTrafficMeasures Get5MinPastLaneTrafficMeasures

/* LOCAL HEADERS ****************************************************/
#include "xdydi_ax.h"			/* Data struct definition */


/* DEBUGGING FUNCTIONS **********************************************/
EXPORT int StartTrace(const char * va_filename);
EXPORT int StopTrace();
EXPORT int SetTrace(unsigned int va_level);


/* PUBLISHED INTERFACES: XEDIMEA.PC *********************************/

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI01_TrafficMeasures
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve traffic measure data between <va_startDT> and
 * <va_endDT> from the database.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_startDT 	- starting date/time of traffic measures data.
 * 	va_endDT 	- ending date/time of traffic measures data.
 *
 * PARAMETRE EN SORTIE :
 * 	pa_traf 	- list of traffic measures between va_startDT
 * 		  	  and va_endDT.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI01_TrafficMeasures(
        XEDIL_DATE va_startDT,
        XEDIL_DATE va_endDT,
        XEDIT_TrafficMeasures ** pa_traf);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI02_PMCS
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve PMCS data between <va_startDT> and <va_endDT> from the
 * database.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_startDT 	- starting date/time of PMCS data.
 * 	va_endDT 	- ending date/time of PMCS data.
 *
 * PARAMETRE EN SORTIE :
 * 	pa_pmcs 	- list of PMCS measures between va_startDT
 * 		  	  and va_endDT.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI02_PMCS(
        XEDIL_DATE va_startDT,
        XEDIL_DATE va_endDT,
        XEDIT_PMCS ** pa_pmcs);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI03_PastAlerts
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve past traffic alerts between <va_startDT> and <va_endDT>
 * from the database.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_startDT 	- starting date/time of traffic alert data.
 * 	va_endDT 	- ending date/time of traffic alert data.
 *
 * PARAMETRE EN SORTIE :
 * 	pa_alerts	- list of past traffic alerts between
 * 			  va_startDT and va_endDT.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI03_PastAlerts(
        XEDIL_DATE va_startDT,
        XEDIL_DATE va_endDT,
        XEDIT_PastAlerts ** pa_alerts);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI04_PastAlarms
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve past techincal alarms between <va_startDT> and <va_endDT>
 * from the database.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_startDT 	- starting date/time of technical alarm data.
 * 	va_endDT 	- ending date/time of technical alarm data.
 *
 * PARAMETRE EN SORTIE :
 * 	pa_alarm	- list of past techincal alarms between
 * 			  va_startDT and va_endDT.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI04_PastAlarms(
        XEDIL_DATE va_startDT,
        XEDIL_DATE va_endDT,
        XEDIT_PastAlarms ** pa_alarms);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI05_CurrentAlerts
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve the current traffic alerts.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 *
 * PARAMETRE EN SORTIE :
 * 	pa_alerts	- list of current traffic alerts.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI05_CurrentAlerts(
        XEDIT_CurrentAlerts ** pa_alerts);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI06_CurrentAlarms
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve the current technical alarms.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 *
 * PARAMETRE EN SORTIE :
 * 	pa_alarms	- list of current technical alarms.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI06_CurrentAlarms(
        XEDIT_CurrentAlarms ** pa_alarms);


/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI07_StatusChanges
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve the list of equipment status changes between <va_startDT>
 * and <va_endDT>.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_startDT 	- starting date/time of status changes data.
 * 	va_endDT 	- ending date/time of status changes data.
 *
 * PARAMETRE EN SORTIE :
 * 	pa_status	- list of status changes data.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI07_StatusChanges(
        XEDIL_DATE va_startDT,
        XEDIL_DATE va_endDT,
        XEDIT_StatusChanges ** pa_status);


/* PUBLISHED INTERFACES: XEDIELS.PC *********************************/

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI21_InsertELS
 **********************************************************************
 * DESCRIPTION :
 *
 * Create a new ELS record in the database.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	pa_els		- pointer to the new ELS data.
 *
 * PARAMETRE EN SORTIE :
 *
 * VALEUR DE RETOUR :
 * 	success:	Return the new ELS_NUM.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI21_InsertELS(XEDIT_ELS * pa_els);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI22_DeleteELS
 **********************************************************************
 * DESCRIPTION :
 *
 * Delete an existing ELS record from the database.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_elsid 	- ELS_NUM of the ELS record to delete.
 *
 * PARAMETRE EN SORTIE :
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI22_DeleteELS(long va_elsid);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI23_GetELS
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve a list of past ELS records with ELS_EDT date/time between
 * <va_startDT> and <va_endDT> as well as those without ELS_EDT
 * date/time.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_startDT	- first ending date/time of the ELS.
 * 	va_endDT	- last ending date/time of the ELS.
 *
 * PARAMETRE EN SORTIE :
 * 	pa_els		- list of past ELS records.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI23_GetELS(
        XEDIL_DATE va_startDT,
        XEDIL_DATE va_endDT,
        XEDIT_ELS ** pa_els);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI24_GetELS
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve an ELS record from the database.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_elsid	- ELS_NUM of the ELS record to retrieve.
 *
 * PARAMETRE EN SORTIE :
 * 	pa_els		- pointer to a ELS record.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI24_GetELS(long va_elsid, XEDIT_ELS ** pa_els);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI25_UpdateELS
 **********************************************************************
 * DESCRIPTION :
 *
 * Update the content of an existing ELS record in the database.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	pa_els		- pointer to a ELS record.
 *
 * PARAMETRE EN SORTIE :
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI25_UpdateELS(XEDIT_ELS * pa_els);


/* PUBLISHED INTERFACES: XEDIVMS.PC *********************************/

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI31_SetVMS
 **********************************************************************
 * DESCRIPTION :
 *
 * Store a list of VMS messages in the library under a particular
 * VMS type, expressway code and category.
 *
 * NB: the list of existing VMS messages will be REPLACED with the
 *     new messages.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_vmstype	- one of the VMS types (TID, TED, TMD, TTD).
 * 	va_excode	- expressway code.
 * 	va_catid	- category identifier.
 * 	va_mode		- operation mode (0: Platform, 1: Fallback).
 * 	pa_msg		- list of new VMS messages.
 *
 * PARAMETRE EN SORTIE :
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI31_SetVMS(
        char *va_vmstype, int va_excode,
        int va_catid, int va_mode, void * pa_msg);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI32_GetVMS
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve a list of VMS messages from the library with the
 * particular VMS type, expressway code and category.
 *
 * NB: Only those with OP_MODE = 1 (Fallback) are retrieved.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_vmstype	- one of the VMS types (TID, TED, TMD, TTD).
 * 	va_excode	- expressway code.
 * 	va_catid	- category identifier.
 *
 * PARAMETRE EN SORTIE :
 * 	pa_msg		- list of selected VMS messages.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI32_GetVMS(
        char *va_vmstype, int va_excode,
        int va_catid, void **pa_msg);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI33_InsertCategory
 **********************************************************************
 * DESCRIPTION :
 *
 * Create a new VMS category in the library.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_catid	- new category identifier.
 * 	va_label	- new category label.
 *
 * PARAMETRE EN SORTIE :
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI33_InsertVMSCategory(int va_catid, char * va_label);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI34_UpdateVMSCategory
 **********************************************************************
 * DESCRIPTION :
 *
 * Change the label for a particular VMS category.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_catid	- category identifier.
 * 	va_label	- new category label.
 *
 * PARAMETRE EN SORTIE :
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI34_UpdateVMSCategory(int va_catid, char * va_label);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI35_DeleteVMSCategory
 **********************************************************************
 * DESCRIPTION :
 *
 * Delete a particular VMS category from the library.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_catid	- category identifier.
 *
 * PARAMETRE EN SORTIE :
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI35_DeleteVMSCategory(int va_catid);


/* PUBLISHED INTERFACES: XEDISCN.PC *********************************/

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI41_InsertScenario
 **********************************************************************
 * DESCRIPTION :
 *
 * Create a new scenario in the database.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_scntype	- Fire or normal scenario.
 * 	va_scnact	- Activation or deactivation scenario.
 * 	va_scnstate	- Enabled or disabled.
 * 	va_scndesc	- Scenario description.
 * 	pa_cmd		- list of commands in the scenario.
 *
 * PARAMETRE EN SORTIE :
 *
 * VALEUR DE RETOUR :
 * 	success:	SCN_NUM.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI41_InsertScenario(
        int va_scntype, int va_scnact, int va_scnstate,
        char * va_scndesc, XEDIT_CMD * pa_cmd);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI42_UpdateScenario
 **********************************************************************
 * DESCRIPTION :
 *
 * Modify the content of a scenario in the database.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_scnid	- Scenario identifier.
 * 	va_scntype	- Fire or normal scenario.
 * 	va_scnact	- Activation or deactivation scenario.
 * 	va_scnstate	- Enabled or disabled.
 * 	va_scndesc	- Scenario description.
 * 	pa_cmd		- list of commands in the scenario.
 *
 * PARAMETRE EN SORTIE :
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI42_UpdateScenario(
        int va_scnid, int va_scntype, int va_scnact,
        int va_scnstate, char * va_scndesc, XEDIT_CMD * pa_cmd);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI43_DeleteScenario
 **********************************************************************
 * DESCRIPTION :
 *
 * Delete a scenario from the database.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_scnid	- Scenario identifier.
 *
 * PARAMETRE EN SORTIE :
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI43_DeleteScenario(int va_scnid);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI44_GetScenario
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve a list of scenarios from the database with the particular
 * type (fire or normal) and mode (activation or deactivation).
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_scntype	- scenario type (fire or normal).
 * 	va_scnact	- scenario mode (activation or deactivation).
 *
 * PARAMETRE EN SORTIE :
 * 	pa_scn		- list of selected scenarios.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI44_GetScenario(
        int va_scntype, int va_scnact,
        XEDIT_SCN ** pa_scn);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI45_SetScheduledScn
 **********************************************************************
 * DESCRIPTION :
 *
 * Schedule a particular scenario.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	pa_scnprog	- pointer to a scheduling data.
 *
 * PARAMETRE EN SORTIE :
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI45_SetScheduledScn(XEDIT_SCN_PROG * pa_scnprog);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI46_GetScheduledScn
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve a list of all existing scenario schedules.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 *
 * PARAMETRE EN SORTIE :
 * 	pa_scnprog	- list of scheduling data.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI46_GetScheduledScn(XEDIT_SCN_PROG ** pa_scnprog);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI47_DeleteScheduledScn
 **********************************************************************
 * DESCRIPTION :
 *
 * Remove a particular schedule from the database.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_prog		- schedule number.
 *
 * PARAMETRE EN SORTIE :
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI47_DeleteScheduledScn(int va_prog);


/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI51_CreateNewLabel
 **********************************************************************
 * DESCRIPTION :
 *
 * Create a new label.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 *	va_labtype:	Label type identifier.
 *	va_labid:	Label identifier.
 *	va_lab:		Label.
 *	va_labpos:	Label position in the rule editor lists.
 *
 * PARAMETRE EN SORTIE :
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI51_CreateNewLabel(int va_labtype, int va_labid,
        char * va_lab, int va_labpos);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI52_DeleteLabel
 **********************************************************************
 * DESCRIPTION :
 *
 * Delete a label.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 *	va_labtype:	Label type identifier.
 *	va_labid:	Label identifier.
 *
 * PARAMETRE EN SORTIE :
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI52_DeleteLabel(int va_labtype, int va_labid);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI53_ModifyLabel
 **********************************************************************
 * DESCRIPTION :
 *
 * Modify a label.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 *	va_labtype:	Label type identifier.
 *	va_labid:	Label identifier.
 *	va_lab:		Label.
 *	va_labpos:	Label position in the rule editor lists.
 **
 * PARAMETRE EN SORTIE :
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI53_ModifyLabel(int va_labtype, int va_labid,
        char * va_lab, int va_labpos);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI54_ReadLabels
 **********************************************************************
 * DESCRIPTION :
 *
 * Read labels of a specific type.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 *	va_labtype:	Label type identifier.
 *
 * PARAMETRE EN SORTIE :
 *	pa_labels:	List of labels.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI54_ReadLabels(int va_labtype, XEDIT_LABEL ** pa_labels);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : XEDI61_ReadRecipients
 **********************************************************************
 * DESCRIPTION :
 *
 * Read all recipients.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 *
 * PARAMETRE EN SORTIE :
 *	pa_rec:		List of recipients.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI61_ReadRecipients(XEDIT_RECIPIENT ** pa_rec);

/*********************************************************************
 * STERIA * Project TT187
 **********************************************************************
 * SERVICE  : Get1MinPastLaneTrafficMeasures
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve 1 min lane traffic measure data between <va_startDT> and
 * <va_endDT> from the database.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_startDT 	- starting date/time of traffic measures data.
 * 	va_endDT 	- ending date/time of traffic measures data.
 *
 * PARAMETRE EN SORTIE :
 * 	pa_traf 	- list of traffic measures between va_startDT
 * 		  	  and va_endDT.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI62_Get1MinPastLaneTrafficMeasures(
        XEDIL_DATE va_startDT,
        XEDIL_DATE va_endDT,
        XEDIT_LaneTrafficMeasures ** pa_traf);
/*********************************************************************
 * STERIA * Project TT187
 **********************************************************************
 * SERVICE  : Get5MinPastLaneTrafficMeasures
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve 5 min lane traffic measure data between <va_startDT> and
 * <va_endDT> from the database.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_startDT 	- starting date/time of traffic measures data.
 * 	va_endDT 	- ending date/time of traffic measures data.
 *
 * PARAMETRE EN SORTIE :
 * 	pa_traf 	- list of traffic measures between va_startDT
 * 		  	  and va_endDT.
 *
 * VALEUR DE RETOUR :
 * 	success:	1.
 * 	failure:	0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int XEDI63_Get5MinPastLaneTrafficMeasures(
        XEDIL_DATE va_startDT,
        XEDIL_DATE va_endDT,
        XEDIT_LaneTrafficMeasures ** pa_traf);

/* MEMORY FREEING UTILITIES *****************************************/
EXPORT void FreeTrafficMeasures(XEDIT_TrafficMeasures * pa_traf);

/* TT187 */
EXPORT void FreeLaneTrafficMeasures(XEDIT_LaneTrafficMeasures * pa_traf);

EXPORT void FreePMCS(XEDIT_PMCS * pa_pmcs);

EXPORT void FreePastAlerts(XEDIT_PastAlerts * pa_alerts);

EXPORT void FreePastAlarms(XEDIT_PastAlarms * pa_alarms);

EXPORT void FreeCurrentAlerts(XEDIT_CurrentAlerts * pa_alerts);

EXPORT void FreeCurrentAlarms(XEDIT_CurrentAlarms * pa_alarms);

EXPORT void FreeStatusChanges(XEDIT_StatusChanges * pa_status);

EXPORT void FreeVMS(const char * va_type, void * pl_vms);

EXPORT void FreeTID(XEDIT_TID * pa_vms);

EXPORT void FreeTMD(XEDIT_TMD * pa_vms);

EXPORT void FreeTED(XEDIT_TED * pa_vms);

EXPORT void FreeTTD(XEDIT_TTD * pa_vms);

EXPORT void FreeFullGraphicVMS(XEDIT_VMS_FG * pa_vms);

EXPORT void FreeScenario(XEDIT_SCN * pa_scn);

EXPORT void FreeCmds(XEDIT_CMD * pa_cmd);

EXPORT void FreeSchedule(XEDIT_SCN_PROG * pa_prog);

EXPORT void FreeELS(XEDIT_ELS * pa_els);

EXPORT void FreeLabels(XEDIT_LABEL * pa_labels);

EXPORT void FreeRecipients(XEDIT_RECIPIENT * pa_rec);

#endif /* xedi */

