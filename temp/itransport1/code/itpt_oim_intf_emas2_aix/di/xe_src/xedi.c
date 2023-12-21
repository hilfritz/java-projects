/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * MODULE  : XEDI
 * FICHIER : xEDI.C
 **********************************************************************
 * DESCRIPTION :
 *
 * This file contains the DLL entry function for XEDI module.
 *
 **********************************************************************
 * HISTORIQUE
 * VERSION DATE     AUTEUR MODIF   DESCRIPTION
 * 1.0     13-09-02 TOH            Creation
 *********************************************************************/

/* LOCAL HEADERS ****************************************************/
#include "xdcdi.h"
#include "xedi_ax.h"
#include "xeditra.h"

/* SYSTEM HEADERS ***************************************************/
#include <stdio.h>

/* FUNCTIONS ********************************************************/
#ifdef WIN32
#include <Windows.h>

extern CRITICAL_SECTION vg_ora_lock;

int WINAPI DllMain(HINSTANCE hInstance, DWORD fdwReason, PVOID pvReserved) {
    switch (fdwReason) {
        case DLL_PROCESS_ATTACH:
        case DLL_THREAD_ATTACH:
            OpenTraceFile(NULL);

            InitializeCriticalSection(&vg_ora_lock);

            break;
        case DLL_THREAD_DETACH:
        case DLL_PROCESS_DETACH:

            //	    DeleteCriticalSection( &vg_ora_lock );

            CloseTraceFile();
            break;
    }
    return TRUE;
}
#endif /* WIN32 */

/* Debugging Functions **********************************************/
EXPORT int StartTrace(const char * va_filename) {
    return OpenTraceFile(va_filename);
}

EXPORT int StopTrace() {
    return CloseTraceFile();
}

EXPORT int SetTrace(unsigned int va_level) {
    return SetTraceLevel(va_level);
}


