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
 *	- GetPastTrafficMeasures
 *	- GetPastPMCSMeasures
 *	- GetPastTrafficAlerts
 *	- GetPastTechnicalAlarms
 *	- GetCurrentAlerts
 *	- GetCurrentAlarms
 *	- GetPastStatusChanges
 *	- InsertNewELS
 *	- DeleteELS
 *	- GetPastAndCurrentELS
 *	- GetELS
 *	- UpdateELS
 *	- SetVMS
 *	- GetVMSLibrary
 *	- InsertVMSCategory
 *	- UpdateVMSCategory
 *	- DeleteVMSCategory
 *	- InsertScenario
 *	- UpdateScenario
 *	- DeleteScenario
 *	- GetScenario
 *	- SetScheduledScn
 *	- GetScheduledScenario
 *	- DeleteScheduledScn
 *
 * +++ ADDED: 24-04-03, TOH+++
 *	- CreateNewLabel
 *	- DeleteLabel
 *	- ModifyLabel
 *	- ReadLabels
 *	- ReadRecipients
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


/* LOCAL HEADERS ****************************************************/
#include "xdydi.h"
#include "xdydi_ax.h"			/* Data struct definition */


/* DEBUGGING FUNCTIONS **********************************************/
EXPORT int StartTrace(const char * va_filename);
EXPORT int StopTrace();
EXPORT int SetTrace(unsigned int va_level);


/* PUBLISHED INTERFACES: XEDIMEA.PC *********************************/

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetPastTrafficMeasures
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
EXPORT int GetPastTrafficMeasures(
        L_Date va_startDT,
        L_Date va_endDT,
        T_TrafficMeasures ** pa_traf);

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
EXPORT int Get1MinPastLaneTrafficMeasures(
        L_Date va_startDT,
        L_Date va_endDT,
        T_LaneTrafficMeasures ** pa_traf);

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
EXPORT int Get5MinPastLaneTrafficMeasures(
        L_Date va_startDT,
        L_Date va_endDT,
        T_LaneTrafficMeasures ** pa_traf);


/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetPastPMCSMeasures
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
EXPORT int GetPastPMCSMeasures(
        L_Date va_startDT,
        L_Date va_endDT,
        T_PMCS ** pa_pmcs);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetPastTrafficAlerts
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
EXPORT int GetPastTrafficAlerts(
        L_Date va_startDT,
        L_Date va_endDT,
        T_PastAlerts ** pa_alerts);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetPastTechnicalAlarms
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
EXPORT int GetPastTechnicalAlarms(
        L_Date va_startDT,
        L_Date va_endDT,
        T_PastAlarms ** pa_alarms);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetCurrentAlerts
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
EXPORT int GetCurrentAlerts(
        T_CurrentAlerts ** pa_alerts);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetCurrentAlarms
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
EXPORT int GetCurrentAlarms(
        T_CurrentAlarms ** pa_alarms);


/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetPastStatusChanges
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
EXPORT int GetPastStatusChanges(
        L_Date va_startDT,
        L_Date va_endDT,
        T_StatusChanges ** pa_status);


/* PUBLISHED INTERFACES: XEDIELS.PC *********************************/

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : InsertNewELS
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
EXPORT int InsertNewELS(T_ELS * pa_els);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : DeleteELS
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
EXPORT int DeleteELS(long va_elsid);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetPastAndCurrentELS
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
EXPORT int GetPastAndCurrentELS(
        L_Date va_startDT,
        L_Date va_endDT,
        T_ELS ** pa_els);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetELS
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
EXPORT int GetELS(long va_elsid, T_ELS ** pa_els);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : UpdateELS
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
EXPORT int UpdateELS(T_ELS * pa_els);


/* PUBLISHED INTERFACES: XEDIVMS.PC *********************************/

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : SetVMS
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
EXPORT int SetVMS(
        char *va_vmstype, int va_excode,
        int va_catid, int va_mode, void * pa_msg);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetVMSLibrary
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
EXPORT int GetVMSLibrary(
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
EXPORT int InsertVMSCategory(int va_catid, char * va_label);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : UpdateVMSCategory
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
EXPORT int UpdateVMSCategory(int va_catid, char * va_label);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : DeleteVMSCategory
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
EXPORT int DeleteVMSCategory(int va_catid);


/* PUBLISHED INTERFACES: XEDISCN.PC *********************************/

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : InsertScenario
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
EXPORT int InsertScenario(
        int va_scntype, int va_scnact, int va_scnstate,
        char * va_scndesc, T_CMD * pa_cmd);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : UpdateScenario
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
EXPORT int UpdateScenario(
        int va_scnid, int va_scntype, int va_scnact,
        int va_scnstate, char * va_scndesc, T_CMD * pa_cmd);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : DeleteScenario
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
EXPORT int DeleteScenario(int va_scnid);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetScenario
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
EXPORT int GetScenario(
        int va_scntype, int va_scnact,
        T_SCN ** pa_scn);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : SetScheduledScn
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
EXPORT int SetScheduledScn(T_SCN_PROG * pa_scnprog);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetScheduledScenario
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
EXPORT int GetScheduledScenario(T_SCN_PROG ** pa_scnprog);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : DeleteScheduledScn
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
EXPORT int DeleteScheduledScn(int va_prog);


/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : CreateNewLabel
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
EXPORT int CreateNewLabel(int va_labtype, int va_labid,
        char * va_lab, int va_labpos);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : DeleteLabel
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
EXPORT int DeleteLabel(int va_labtype, int va_labid);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : ModifyLabel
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
EXPORT int ModifyLabel(int va_labtype, int va_labid,
        char * va_lab, int va_labpos);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : ReadLabels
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
EXPORT int ReadLabels(int va_labtype, T_LABEL ** pa_labels);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : ReadRecipients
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
EXPORT int ReadRecipients(T_RECIPIENT ** pa_rec);


/* MEMORY FREEING UTILITIES *****************************************/
EXPORT void FreeTrafficMeasures(T_TrafficMeasures * pa_traf);

/* TT187 */
EXPORT void FreeLaneTrafficMeasures(T_LaneTrafficMeasures * pa_traf);

EXPORT void FreePMCS(T_PMCS * pa_pmcs);

EXPORT void FreePastAlerts(T_PastAlerts * pa_alerts);

EXPORT void FreePastAlarms(T_PastAlarms * pa_alarms);

EXPORT void FreeCurrentAlerts(T_CurrentAlerts * pa_alerts);

EXPORT void FreeCurrentAlarms(T_CurrentAlarms * pa_alarms);

EXPORT void FreeStatusChanges(T_StatusChanges * pa_status);

EXPORT void FreeVMS(const char * va_type, void * pl_vms);

EXPORT void FreeTID(T_TID * pa_vms);

EXPORT void FreeTMD(T_TMD * pa_vms);

EXPORT void FreeTED(T_TED * pa_vms);

EXPORT void FreeTTD(T_TTD * pa_vms);

EXPORT void FreeFullGraphicVMS(T_VMS_FG * pa_vms);

EXPORT void FreeScenario(T_SCN * pa_scn);

EXPORT void FreeCmds(T_CMD * pa_cmd);

EXPORT void FreeSchedule(T_SCN_PROG * pa_prog);

EXPORT void FreeELS(T_ELS * pa_els);

EXPORT void FreeLabels(T_LABEL * pa_labels);

EXPORT void FreeRecipients(T_RECIPIENT * pa_rec);

#endif /* xedi */

