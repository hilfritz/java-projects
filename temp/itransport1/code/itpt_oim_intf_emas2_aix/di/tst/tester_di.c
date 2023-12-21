/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* MODULE  : TESTER_DI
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

/* Local Headers ****************************************************/
#include "tester_di.h"

/* System Headers ***************************************************/
#include <stdio.h>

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
void ReadDT(const char * va_name, char * va_buf)
{
    char	vl_tmp[128];

    sprintf(vl_tmp, "%s (DD/MM/YYYY HH:MI)", va_name);

    ReadStr(vl_tmp, va_buf, 17);
}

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
void ReadStr(const char * va_name, char * va_buf, int va_len)
{
    int		vl_char=0, vl_cnt=0;

    printf(" Enter %s (str%d) : ", va_name, va_len);

    while (vl_char = getchar())
    {
	if (vl_cnt >= va_len) break;
	if ((vl_char == EOF) || (vl_char == '\n')) break;
	va_buf[vl_cnt++] = vl_char;
    }

    va_buf[vl_cnt] = '\0';

    printf(" %s \n", va_buf);
}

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
int ReadInt(const char * va_name)
{
    int		vl_val;

    printf(" Enter %s (int) : ", va_name);
    scanf("%d", &vl_val);

    /* Remove the '\n' in the buffer */
    getchar();

    printf(" %d \n", vl_val);

    return vl_val;
}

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
float ReadFloat(const char * va_name)
{
    float vl_val;

    printf(" Enter %s (float) : ", va_name);
    scanf("%f", &vl_val);

    /* Remove the '\n' in the buffer */
    getchar();

    printf(" %f \n", vl_val);

    return vl_val;
}


