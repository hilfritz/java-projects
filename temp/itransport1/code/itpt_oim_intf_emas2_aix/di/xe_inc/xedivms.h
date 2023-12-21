/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * MODULE  : XEDI
 * FICHIER : XEDIVMS.H
 **********************************************************************
 * DESCRIPTION :
 *
 * This file contains definitions for some of the internal functions.
 *
 * Function declared here are:
 *	- SetTID
 *	- SetTMD
 *	- SetTED
 *	- SetTTD
 *	- GetTID
 *	- GetTED
 *	- GetTMD
 *	- GetTTD
 *
 **********************************************************************
 * HISTORIQUE
 * VERSION DATE     AUTEUR MODIF   DESCRIPTION
 * 1.0     09-01-03 TOH            Creation
 *********************************************************************/

#ifndef xedivms
#define xedivms

/* LOCAL HEADERS ****************************************************/
#include "xdydi_ax.h"			/* Data struct definition */

/* FUNCTIONS: INTERNAL **********************************************/

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : SetTID
 **********************************************************************
 * DESCRIPTION :
 *
 * Insert a list of TID messages into MSG_TID table with
 * va_excode and va_catid.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_vmstype	- VMS type (TID, TED, TMD, TTD).
 * 	va_excode	- expressway code.
 * 	va_catid	- category identifier.
 * 	va_mode		- operation mode (0: Platform, 1:Fallback).
 * 	pa_vms		- list of messages.
 *
 * PARAMETRE EN SORTIE :
 * VALEUR DE RETOUR :
 * 	success - 1.
 * 	failure - 0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
int SetTID(char *va_vmstype, int va_excode,
        int va_catid, int va_mode, XEDIT_TID * pa_vms);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : SetTMD
 **********************************************************************
 * DESCRIPTION :
 *
 * Insert a list of TMD messages into MSG_TMD table with
 * va_excode and va_catid.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_vmstype	- VMS type (TID, TED, TMD, TTD).
 * 	va_excode	- expressway code.
 * 	va_catid	- category identifier.
 * 	va_mode		- operation mode (0: Platform, 1:Fallback).
 * 	pa_vms		- list of messages.
 *
 * PARAMETRE EN SORTIE :
 * VALEUR DE RETOUR :
 * 	success - 1.
 * 	failure - 0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
int SetTMD(char *va_vmstype, int va_excode,
        int va_catid, int va_mode, XEDIT_TMD * pa_vms);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : SetTED
 **********************************************************************
 * DESCRIPTION :
 *
 * Insert a list of TED messages into MSG_TED table with
 * va_excode and va_catid.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_vmstype	- VMS type (TID, TED, TMD, TTD).
 * 	va_excode	- expressway code.
 * 	va_catid	- category identifier.
 * 	va_mode		- operation mode (0: Platform, 1:Fallback).
 * 	pa_vms		- list of messages.
 *
 * PARAMETRE EN SORTIE :
 * VALEUR DE RETOUR :
 * 	success - 1.
 * 	failure - 0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
int SetTED(char *va_vmstype, int va_excode,
        int va_catid, int va_mode, XEDIT_TED * pa_vms);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : SetTTD
 **********************************************************************
 * DESCRIPTION :
 *
 * Insert a list of TTD messages into MSG_TTD table with
 * va_excode and va_catid.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_vmstype	- VMS type (TID, TED, TMD, TTD).
 * 	va_excode	- expressway code.
 * 	va_catid	- category identifier.
 * 	va_mode		- operation mode (0: Platform, 1:Fallback).
 * 	pa_vms		- list of messages.
 *
 * PARAMETRE EN SORTIE :
 * VALEUR DE RETOUR :
 * 	success - 1.
 * 	failure - 0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
int SetTTD(char *va_vmstype, int va_excode,
        int va_catid, int va_mode, XEDIT_TTD * pa_vms);

/*********************************************************************
 * STERIA * Project TT187
 **********************************************************************
 * SERVICE  : SetFullGraphicVMS
 **********************************************************************
 * DESCRIPTION :
 *
 * Insert a list of VMS messages into MSG_VMS_FG table with
 * va_excode and va_catid.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_vmstype	- VMS type (TIP, TEP, TTP, TSP, TIC).
 * 	va_excode	- expressway code.
 * 	va_catid	- category identifier.
 *	va_mode		- operation mode (0:Platform, 1:Fallback).
 * 	pa_vms		- list of messages.
 *
 * PARAMETRE EN SORTIE :
 * VALEUR DE RETOUR :
 * 	success - 1.
 * 	failure - 0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
int SetFullGraphicVMS(char *va_vmstype, int va_excode, int va_catid, int va_mode, XEDIT_VMS_FG * pa_vms);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetTID
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve the list of TID messages with va_excode and va_catid.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_vmstype	- VMS type (TID, TED, TMD, TTD).
 * 	va_excode	- expressway code.
 * 	va_catid	- category identifier.
 *
 * PARAMETRE EN SORTIE :
 * 	pa_vms		- list of messages.
 *
 * VALEUR DE RETOUR :
 * 	success - 1.
 * 	failure - 0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
int GetTID(char *va_vmstype, int va_excode,
        int va_catid, XEDIT_TID **pa_vms);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetTED
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve the list of TED messages with va_excode and va_catid.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_vmstype	- VMS type (TID, TED, TMD, TTD).
 * 	va_excode	- expressway code.
 * 	va_catid	- category identifier.
 *
 * PARAMETRE EN SORTIE :
 * 	pa_vms		- list of messages.
 *
 * VALEUR DE RETOUR :
 * 	success - 1.
 * 	failure - 0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
int GetTED(char *va_vmstype, int va_excode,
        int va_catid, XEDIT_TED **pa_vms);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetTMD
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve the list of TMD messages with va_excode and va_catid.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_vmstype	- VMS type (TID, TED, TMD, TTD).
 * 	va_excode	- expressway code.
 * 	va_catid	- category identifier.
 *
 * PARAMETRE EN SORTIE :
 * 	pa_vms		- list of messages.
 *
 * VALEUR DE RETOUR :
 * 	success - 1.
 * 	failure - 0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
int GetTMD(char *va_vmstype, int va_excode,
        int va_catid, XEDIT_TMD **pa_vms);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : GetTTD
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve the list of TTD messages with va_excode and va_catid.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_vmstype	- VMS type (TID, TED, TMD, TTD).
 * 	va_excode	- expressway code.
 * 	va_catid	- category identifier.
 *
 * PARAMETRE EN SORTIE :
 * 	pa_vms		- list of messages.
 *
 * VALEUR DE RETOUR :
 * 	success - 1.
 * 	failure - 0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
int GetTTD(char *va_vmstype, int va_excode,
        int va_catid, XEDIT_TTD **pa_vms);

/*********************************************************************
 * STERIA * Project TT187
 **********************************************************************
 * SERVICE  : GetFullGraphicVMS
 **********************************************************************
 * DESCRIPTION :
 *
 * Retrieve the list of Full Graphic VMS messages with va_excode and va_catid.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_vmstype	- VMS type (TIP, TEP, TTP, TSP, TIC).
 * 	va_excode	- expressway code.
 * 	va_catid	- category identifier.
 *
 * PARAMETRE EN SORTIE :
 * 	pa_vms		- list of messages.
 *
 * VALEUR DE RETOUR :
 * 	success - 1.
 * 	failure - 0 or ORACLE error code.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
int GetFullGraphicVMS(char *va_vmstype, int va_excode, int va_catid, XEDIT_VMS_FG **pa_vms);

#endif /* xedivms */

