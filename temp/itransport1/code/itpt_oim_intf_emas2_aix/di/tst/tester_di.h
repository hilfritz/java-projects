/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* MODULE  : XEDI 
* FICHIER : TESTER_DI.H 
**********************************************************************
* DESCRIPTION :
*
* This file contains common tester functions.  These functions 
* accept various inputs from the stdin.
* 
**********************************************************************
* HISTORIQUE                                   
* VERSION DATE     AUTEUR MODIF   DESCRIPTION
* 1.0     09-01-03 TOH            Creation
*********************************************************************/

#ifndef tester_di 
#define tester_di 

/* Local Headers ****************************************************/
#include "xedi.h"
#include "xdcdi.h"

/* Constants ********************************************************/
/* Macros ***********************************************************/
#define XGETDT(VAR)		ReadDT(#VAR, (VAR))
#define XGETSTR(VAR,LEN)	ReadStr(#VAR, (VAR), (LEN))
#define XGETINT(VAR)		VAR = ReadInt(#VAR)
#define XGETFLT(VAR)		VAR = ReadFloat(#VAR)

#define XPRNSTR(VAR)		printf(#VAR " = %s\n", (VAR))
#define XPRNINT(VAR)		printf(#VAR " = %d\n", (VAR))
#define XPRNFLT(VAR)		printf(#VAR " = %.3f\n", (VAR))

/* Functions ********************************************************/

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : ReadDT
**********************************************************************
* DESCRIPTION :
* Read a date/time string from the stdin.
**********************************************************************
* PARAMETRE EN ENTREE :
* 	va_name - display name of the input required from the user.
*
* PARAMETRE EN SORTIE :
* 	va_buf - data/time string read from the stdin.
*
* VALEUR DE RETOUR :
* CONDITION D'ERREUR :
* CONDITION LIMITES :
*********************************************************************/
void 	ReadDT(const char * va_name, char * va_buf);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : ReadStr
**********************************************************************
* DESCRIPTION :
* Read a string from the stdin.
**********************************************************************
* PARAMETRE EN ENTREE : 
* 	va_name - display name of the input required from the user.
* 	va_len - max length of the output buffer.
*
* PARAMETRE EN SORTIE :
*	va_buf - string read from the stdin.
*
* VALEUR DE RETOUR :
* CONDITION D'ERREUR :
* CONDITION LIMITES :
*********************************************************************/
void 	ReadStr(const char * va_name, char * va_buf, int va_len);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : ReadInt
**********************************************************************
* DESCRIPTION :
* Read an integer from the stdin.
**********************************************************************
* PARAMETRE EN ENTREE : 
* 	va_name - display name of the input required from the user.
*
* PARAMETRE EN SORTIE :
*
* VALEUR DE RETOUR :	
* 	Value of the integer read.
*
* CONDITION D'ERREUR :
* CONDITION LIMITES :
*********************************************************************/
int 	ReadInt(const char * va_name);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : ReadFloat
**********************************************************************
* DESCRIPTION :
* Read a float from the stdin.
**********************************************************************
* PARAMETRE EN ENTREE : 
* 	va_name - display name of the input required from the user.
*
* PARAMETRE EN SORTIE :
*
* VALEUR DE RETOUR :
* 	value of the floating number read from the stdin.
*
* CONDITION D'ERREUR :
* CONDITION LIMITES :
*********************************************************************/
float 	ReadFloat(const char * va_name);

#endif /* tester_di */

