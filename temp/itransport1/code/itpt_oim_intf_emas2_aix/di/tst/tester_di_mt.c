
/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* MODULE  : TESTER_DI_MT
* FICHIER : TESTER_DI_MT.C
**********************************************************************
* DESCRIPTION :
*
* This file contains a TestMter program for multithreading.
*
**********************************************************************
* HISTORIQUE                                   
* VERSION DATE     AUTEUR MODIF   DESCRIPTION
* 1.0     05-03-04 TOH            Creation
*********************************************************************/

#define _REENTRANT

/* LOCAL HEADERS ****************************************************/
#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"

/* SYSTEM HEADERS ***************************************************/
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <windows.h>
#include <process.h>

#define random rand
#endif

#define MAX_NUM_FUN 28 

void(*fun[MAX_NUM_FUN])() = { TestMtGetPastPMCSMeasures, 
			     TestMtGetPastTrafficMeasures,
			     TestMtGetPastTechnicalAlarms,
			     TestMtGetCurrentAlerts,
			     TestMtGetCurrentAlarms,
			     TestMtGetPastStatusChanges,
			     TestMtInsertLabel,
			     TestMtDeleteLabel,
			     TestMtModifyLabel,
			     TestMtReadLabels,
			     TestMtInsertNewELS,
			     TestMtDeleteELS,
			     TestMtUpdateELS,
			     TestMtGetELS,
			     TestMtGetPastAndCurrentELS,
			     TestMtSetVMSLibrary,
			     TestMtGetVMS,
			     TestMtInsertVMSCategory,
			     TestMtUpdateVMSCategory,
			     TestMtDeleteVMSCategory,
			     TestMtInsertScenario,
			     TestMtUpdateScenario,
			     TestMtDeleteScenario,
			     TestMtGetScenario,
			     TestMtSetScheduledScn,
			     TestMtGetScheduledScenario,
			     TestMtDeleteScheduledScn,
			     TestMtReadRecipients
			     };

/* PROGRAM MAIN LOOP ************************************************/
void main ( int argc, char ** argv )
{
    unsigned int	vl_level=0;
    int			vl_max=10, vl_cnt=0;

#ifndef WIN32
    thread_t		*pl_t = 0;
#else
    HANDLE		*pl_t = 0;
#endif

    switch ( argc )
    {
	case 3:
	    vl_level = atoi( argv[2] );
	    SetTrace( vl_level );
	    printf( "main: debug level %d.\n", vl_level );
	case 2:
	    vl_max = atoi( argv[1] );
	    printf( "main: maximum number of threads: %d.\n", vl_max );
    }

    printf( "main: start.\n" );

#ifndef WIN32
    pl_t = (thread_t*) malloc( sizeof(thread_t) * vl_max );
#else
    pl_t = (HANDLE*) malloc( sizeof(HANDLE) * vl_max );
#endif

    for ( vl_cnt = 0; vl_cnt < vl_max; vl_cnt++ )
    {
#ifndef WIN32
	thr_create( NULL, 0, (void*(*)()) fun[random() % MAX_NUM_FUN],
		(void*) vl_cnt, NULL, &pl_t[vl_cnt] );
	printf( "%4d: THREAD CREATED.\n", vl_cnt );
	sleep( random() % 3 );
#else
	pl_t[vl_cnt] = CreateThread( NULL, 0, 
	    (LPTHREAD_START_ROUTINE) fun[random() % MAX_NUM_FUN], 
	    (void*) vl_cnt, 0, NULL );
	Sleep( random() % 3000 );
#endif
    }

#ifndef WIN32
    while ( thr_join(0, NULL, NULL) == 0 );
#else
    WaitForMultipleObjects( vl_max, pl_t, TRUE, INFINITE );
#endif

    free( pl_t );

    printf( "main: end.\n" );
}


