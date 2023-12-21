#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif


void TestMtDeleteVMSCategory( void * arg )
{

    int	    vl_ret,vl_i;

    int	    vl_tid = (int) arg;

    printf( "%4d: DeleteVMSCategory: in\n", vl_tid );

    for(vl_i=0;vl_i<3;vl_i++) {

	printf( "%4d: Delete Category %d...\n", vl_tid, vl_i);

	vl_ret = DeleteVMSCategory( 50+vl_i );

	printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret);
    }

    printf( "%4d: DeleteVMSCategory: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}



