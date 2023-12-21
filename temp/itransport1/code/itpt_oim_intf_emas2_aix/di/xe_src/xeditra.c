/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * MODULE  : XEDITRA
 * FICHIER : xEDITRA.C
 **********************************************************************
 * DESCRIPTION :
 *
 * This file contains functions that handle the program tracing.
 *
 **********************************************************************
 * HISTORIQUE
 * VERSION DATE     AUTEUR MODIF   DESCRIPTION
 * 1.0     09-01-03 TOH            Creation
 * 1.2     29-03-05 GLB            ADC14 related work
 *********************************************************************/

/* LOCAL HEADERS ****************************************************/
#include "xdcdi.h"
#include "xeditra.h"

/* SYSTEM HEADERS ***************************************************/
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdarg.h>
#include <errno.h>
#ifdef WIN32
#include <time.h>
#include <windows.h>
#else
#include <time.h>
#include <sys/time.h>
#endif

/* GLOBAL VARIABLES *************************************************/
static FILE* pg_trace = stdout;
static unsigned int vg_level = TRA_ALL;
/*static unsigned int vg_level = TRA_NONE;*/

/* FUNCTIONS ********************************************************/
#define TIMESTAMPSIZE 20

void GetTimestamp(char *now) {
#ifdef WIN32
    SYSTEMTIME st;
    GetSystemTime(&st);
    sprintf(now, "%02d/%02d/%04d %02d:%02d:%02d.%03d", st.wDay, st.wMonth, st.wYear, st.wHour, st.wMinute, st.wSecond, st.wMilliseconds);
#else
    double now1;
    time_t now2;
    struct timeval tim;
    gettimeofday(&tim, NULL);
    now1 = tim.tv_sec + (tim.tv_usec / 1000000.0);
    now2 = (time_t) now1;
    strftime(now, (size_t) 20, "%d/%m/%Y %T", localtime(&now2));
#endif
}

EXPORT void EnableLogFile(int enable) {
    if (enable) {
        vg_level = TRA_ALL;
    } else {
        vg_level = TRA_NONE;
    }
}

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
EXPORT int OpenTraceFile(const char * va_filename) {
    int vl_ret = OK;

    if (va_filename && ((pg_trace = fopen(va_filename, "a")) == NULL)) {
        fprintf(stderr, "Error : OpenTraceFile : %s.\n", strerror(errno));
        pg_trace = stdout;
        vl_ret = NOK;
    }
    return (vl_ret);
}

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
EXPORT int CloseTraceFile() {
    int vl_ret = OK;

    if (pg_trace && pg_trace != stdout && (fclose(pg_trace) != 0)) {
        fprintf(stderr, "Error : CloseTraceFile : %s.\n", strerror(errno));
        vl_ret = NOK;
    }

    pg_trace = stdout;

    return (vl_ret);
}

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
EXPORT int WriteTrace(unsigned int va_level, const char * pa_text, ...) {
    int vl_ret = OK;
    va_list vl_arglist;
    char timeNow[TIMESTAMPSIZE];
    char vl_message[512];
    const char *pa_level;
    char *pl_p;

    if (vg_level & va_level) {
        switch (va_level) {
            case TRA_DEBUG1: pa_level = "DEBUG1";
                break;
            case TRA_DEBUG2: pa_level = "DEBUG2";
                break;
            case TRA_DEBUG3: pa_level = "DEBUG3";
                break;
            case TRA_FUNCTION: pa_level = "FUNCTION";
                break;
            case TRA_INFO: pa_level = "INFO";
                break;
            case TRA_MESSAGE: pa_level = "MESSAGE";
                break;
            case TRA_SGBD: pa_level = "SGBD";
                break;
            case TRA_INTERFACE: pa_level = "INTERFACE";
                break;
            case TRA_WARNING: pa_level = "WARNING";
                break;
            case TRA_FATAL: pa_level = "FATAL";
                break;
            default: pa_level = "UNKNOWN";
                break;
        }

        if (pg_trace == NULL) {
            fprintf(stderr, "Error : WriteTrace : null pointer to file.\n");
            vl_ret = NOK;
        } else {
            va_start(vl_arglist, pa_text);
            vsprintf(vl_message, pa_text, vl_arglist);

            if ((pl_p = strrchr(vl_message, '\n')) != NULL)
                *pl_p = '\0';

            GetTimestamp(timeNow);
            printf("[%s]%s - %s\n", timeNow, pa_level, vl_message);
            fprintf(pg_trace, "[%s]%s - %s\n", timeNow, pa_level, vl_message);
            fflush(pg_trace);
        }
    }
    return ( vl_ret);
}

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
 * 	success	- 1.
 * 	failure - 0.
 *
 * CONDITION D'ERREUR :
 * CONDITION LIMITES :
 ********************************************************************/
EXPORT int SetTraceLevel(unsigned int va_level) {
    vg_level = va_level;

    return (vg_level);
}
