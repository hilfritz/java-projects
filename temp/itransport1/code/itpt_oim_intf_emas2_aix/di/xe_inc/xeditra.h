/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * MODULE  : XEDITRA
 * FICHIER : xEDITRA.H
 **********************************************************************
 * DESCRIPTION :
 *
 * This file contains functions that handle the program tracing.
 *
 **********************************************************************
 * HISTORIQUE
 * VERSION DATE     AUTEUR MODIF   DESCRIPTION
 * 1.0     09-01-03 TOH            Creation
 *********************************************************************/

#ifndef xeditra
#define xeditra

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

/* CONSTANTS ********************************************************/
#define TRA_DEBUG1		(1 << 0)
#define TRA_DEBUG2		(1 << 1)
#define TRA_DEBUG3		(1 << 2)
#define TRA_FUNCTION		(1 << 3)
#define TRA_INFO		(1 << 4)
#define TRA_MESSAGE		(1 << 5)
#define TRA_SGBD		(1 << 6)
#define TRA_INTERFACE		(1 << 7)
#define TRA_WARNING		(1 << 8)
#define TRA_FATAL		(1 << 9)
#define TRA_ALL			(0xffffffff)
#define TRA_NONE		(0x00000000)

/* MACROS ***********************************************************/

#define XDEBUG			1
#if XDEBUG
#define TRACE			WriteTrace

#define TRACEINPUT(F,V,T)	WriteTrace(TRA_DEBUG1, \
					#F": "#V"=(%"#T")", (V));
#else
#define TRACE			(void)

#define TRACEINPUT(F,V,T)	(void)(TRA_DEBUG1, \
					#F": "#V"=(%"#T")", (V));
#endif

/* FUNCTIONS ********************************************************/

EXPORT void EnableLogFile(int enable);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : OpenTraceFile
 **********************************************************************
 * DESCRIPTION :
 *
 * Open a trace file for writing with <va_filename> as the filename.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_filename	- full path name.
 *
 * PARAMETRE EN SORTIE :
 * VALEUR DE RETOUR :
 * 	success - 1.
 * 	failure - 0.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int OpenTraceFile(const char * va_filename);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : CloseTraceFile
 **********************************************************************
 * DESCRIPTION :
 *
 * Close the existing trace file.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * PARAMETRE EN SORTIE :
 * VALEUR DE RETOUR :
 * 	success - 1.
 * 	failure - 0.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int CloseTraceFile();

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : WriteTrace
 **********************************************************************
 * DESCRIPTION :
 *
 * Write the line of text into the trace file or the stdout.
 *
 * NB: WriteTrace outputs to the stdout if no trace file is opened.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_level	- trace level.
 * 	pa_text		- line of text to output.
 *
 * PARAMETRE EN SORTIE :
 * VALEUR DE RETOUR :
 * 	success - 1.
 * 	failure - 0.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int WriteTrace(unsigned int va_level, const char * pa_text, ...);

/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * SERVICE  : SetTraceLevel
 **********************************************************************
 * DESCRIPTION :
 *
 * Set a new trace level.
 *
 **********************************************************************
 * PARAMETRE EN ENTREE :
 * 	va_level	- new trace level.
 *
 * PARAMETRE EN SORTIE :
 * VALEUR DE RETOUR :
 * 	Return the new trace level.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 *********************************************************************/
EXPORT int SetTraceLevel(unsigned int va_level);

#endif /* xeditra */

