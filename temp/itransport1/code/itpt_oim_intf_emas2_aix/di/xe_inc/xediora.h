/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * MODULE  : XEDIORA
 * FICHIER : xEDIORA.H
 **********************************************************************
 * DESCRIPTION :
 *
 * This file contains functions that handle common oracle connections
 * and errors.
 *
 **********************************************************************
 * HISTORIQUE
 * VERSION DATE     AUTEUR MODIF   DESCRIPTION
 * 1.0     09-01-03 TOH            Creation
 * 1.1     09-06-04 TOH            Added XEDIL_ORA_DATEFMT2
 *                                 Added vg_ora_datefmt2
 *********************************************************************/

#ifndef xediora
#define xediora
#ifdef __cplusplus
extern "C" {
#endif

    /* CONSTANTS ********************************************************/
#define XEDIL_ORA_USER		"PSLTAG109"
#define XEDIL_ORA_PASS		"xlZKAjqa"
    /*
    #define XEDIL_ORA_USER		"emas"
    #define XEDIL_ORA_PASS		"tell"
     */
#define XEDIL_ORA_HOST		"EMAS"
#define XEDIL_ORA_DATEFMT	"DD/MM/YYYY HH24:MI"
#define XEDIL_ORA_DATEFMT2	"DD/MM/YYYY HH24:MI:SS"
#define	XEDIL_FETCH_SIZE	50	/* records per fetch */
#define XEDIL_MAX_CONNECTION	500

    /* MACROS ***********************************************************/
#define BUILDSTR(SRC,DST)	strncpy((DST), \
				(char*)(SRC)->arr, \
				(size_t)(SRC)->len); \
				(DST)[(SRC)->len] = '\0';

    /* GLOBAL VARIABLES *************************************************/
    typedef struct S_Connection {
        sql_context ctx;
        short active;
    } T_Connection;

    extern T_Connection vg_ora_conns[];

    extern char *vg_ora_datefmt;
    extern char *vg_ora_datefmt2;

    extern int sqlglm(char*, int*, int*);

    /* FUNCTIONS ********************************************************/

    /*********************************************************************
     * STERIA * Project TRAFFIC EXPERT
     **********************************************************************
     * SERVICE  : OraConnect
     **********************************************************************
     * DESCRIPTION :
     *
     * Connect to the ORACLE database.
     *
     **********************************************************************
     * PARAMETRE EN ENTREE :
     * 	va_connstr	- ORACLE connect string.
     * 			  eg. "username/password@hostname"
     *
     * PARAMETRE EN SORTIE :
     * VALEUR DE RETOUR :
     * 	success - 1.
     * 	failure - ORACLE error code.
     *
     * CONDITION D'ERREUR :
     * CONDITION LIMITES :
     *********************************************************************/
    int OraConnect(int * va_dbid,
            const char * va_user, const char * va_pass, const char *va_host);

    int OraDecode(char * va_str,
            const char * va_user, const char * va_pass, const char * va_host);

    /*********************************************************************
     * STERIA * Project TRAFFIC EXPERT
     **********************************************************************
     * SERVICE  : OraDisconnect
     **********************************************************************
     * DESCRIPTION :
     *
     * Disconnect from the ORACLE database.
     *
     * NB: All transactions are committed during disconnecting.
     *
     **********************************************************************
     * PARAMETRE EN ENTREE :
     * PARAMETRE EN SORTIE :
     * VALEUR DE RETOUR :
     * 	success - 1.
     * 	failure - ORACLE error code.
     *
     * CONDITION D'ERREUR :
     * CONDITION LIMITES :
     *********************************************************************/
    int OraDisconnect(int va_dbid);


    /*********************************************************************
     * STERIA * Project TRAFFIC EXPERT
     **********************************************************************
     * SERVICE  : OraRollback
     **********************************************************************
     * DESCRIPTION :
     *
     * Perform an ORACLE rollback to discard all the transactions.
     *
     **********************************************************************
     * PARAMETRE EN ENTREE :
     * PARAMETRE EN SORTIE :
     * VALEUR DE RETOUR :
     * 	success - 1.
     * 	failure - ORACLE error code.
     *
     * CONDITION D'ERREUR :
     * CONDITION LIMITES :
     *********************************************************************/
    int OraRollback(int va_dbid);

    /*********************************************************************
     * STERIA * Project TRAFFIC EXPERT
     **********************************************************************
     * SERVICE  : OraPrintError
     **********************************************************************
     * DESCRIPTION :
     *
     * Print the last ORACLE error to stdout.
     *
     **********************************************************************
     * PARAMETRE EN ENTREE :
     * PARAMETRE EN SORTIE :
     * VALEUR DE RETOUR :
     * CONDITION D'ERREUR :
     * CONDITION LIMITES :
     *********************************************************************/
    void OraPrintError();

    /*********************************************************************
     * STERIA * Project TRAFFIC EXPERT
     **********************************************************************
     * SERVICE  : LastOraError
     **********************************************************************
     * DESCRIPTION :
     *
     * Retrieve the last ORACLE error for the module.
     *
     **********************************************************************
     * PARAMETRE EN ENTREE :
     * PARAMETRE EN SORTIE :
     * VALEUR DE RETOUR :
     *	return a pointer to the last error message buffer.
     *
     * CONDITION D'ERREUR :
     * CONDITION LIMITES :
     *********************************************************************/
    const char *LastOraError();
#ifdef __cplusplus
}
#endif

#endif /* xediora */

