#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif

#define NUM_CURRENT 206

void TestMtDeleteELS( void * arg )
{

    int	    vl_ret;

    int	    vl_tid = (int) arg;

    printf( "%4d: DeleteELS: in\n", vl_tid );
    printf( "%4d: Deleting ELS\n", vl_tid );

    vl_ret = DeleteELS(NUM_CURRENT);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret);

    printf( "%4d: DeleteELS: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}


