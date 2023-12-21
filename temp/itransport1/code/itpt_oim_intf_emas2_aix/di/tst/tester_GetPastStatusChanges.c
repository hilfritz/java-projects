#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif


void PrintStatusChanges(T_StatusChanges * p);


void TestMtGetPastStatusChanges( void * arg )
{
    int	    vl_ret;
    T_StatusChanges * pl_traf=NULL;
    char    * StartDateTime = "01/01/2002 00:01";
    char    * EndDateTime = "01/01/2005 23:59";

    int	    vl_tid = (int) arg;

    printf( "%4d: GetPastStatusChanges: in\n", vl_tid );

    printf( "%4d: Retrieving Past Status Changes between (%s, %s)...\n",
		    vl_tid,
		    StartDateTime, 
		    EndDateTime);

    vl_ret = GetPastStatusChanges(
		StartDateTime, 
		EndDateTime,
		&pl_traf);

#ifndef WIN32
    sleep( 3 );
#else
    Sleep( 3000 );
#endif

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret);

    /*
    printf("\nPast Status Changes RESULTS:\n");

    PrintStatusChanges(pl_traf);
    */

    FreeStatusChanges(pl_traf);

    printf( "%4d: GetPastStatusChanges: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}

void PrintStatusChanges(T_StatusChanges * p)
{
    while (p)
    {
	XPRNSTR(p->Instance);
	XPRNSTR(p->Attribute);
	XPRNSTR(p->ChangeDT);
	XPRNSTR(p->Description);

	printf("\n");
	p = p->Next;
    }
}

