#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif



void TestMtGetPastAndCurrentELS( void * arg )
{
    int	    vl_ret;
    T_ELS* pl_els=NULL;
    T_ELS* pl_els_temp=NULL;
    char    * StartDateTime = "01/01/2002 00:01";
    char    * EndDateTime = "01/01/2005 23:59";

    int	    vl_tid = (int) arg;

    printf( "%4d: GetPastAndCurrentELS: in\n", vl_tid );

    printf( "%4d: Retrieving Past And Current ELS between (%s, %s)...\n",
		    vl_tid,
		    StartDateTime, 
		    EndDateTime);

    vl_ret = GetPastAndCurrentELS(
		StartDateTime, 
		EndDateTime,
		&pl_els);

#ifndef WIN32
    sleep( 5 );
#else
    Sleep( 5000 );
#endif

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret);

    /*
    printf("\nPast And Current ELS RESULTS:\n");
	pl_els_temp=pl_els;
	while (pl_els_temp)
	{
		printf("%d\t",pl_els_temp->ELSID);
		pl_els_temp=pl_els_temp->Next;
	}
    */

    FreeELS(pl_els);

    printf( "%4d: GetPastAndCurrentELS: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}

