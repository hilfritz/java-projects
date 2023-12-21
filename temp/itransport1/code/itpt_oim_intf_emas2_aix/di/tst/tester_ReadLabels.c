#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif

void PrintLabels(T_LABEL * p);

void TestMtReadLabels( void * arg )
{
    int	    vl_ret;
    T_LABEL* pl_Label=NULL;

    int	    vl_tid = (int) arg;

    printf( "%4d: TestReadLabels: in\n", vl_tid );


    vl_ret = ReadLabels(99,&pl_Label);

//    PrintLabels(pl_Label);

    FreeLabels(pl_Label);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

    printf( "%4d: TestReadLabels: out\n", vl_tid );


#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}

void PrintLabels(T_LABEL * p)
{
    while (p)
    {
	XPRNINT(p->LabelID);
	XPRNSTR(p->Label);

	printf("\n");
	p = p->Next;
    }
}

