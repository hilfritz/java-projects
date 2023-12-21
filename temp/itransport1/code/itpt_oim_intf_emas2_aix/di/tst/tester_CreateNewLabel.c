#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif

int vg_num = 0;

void TestMtInsertLabel( void * arg )
{
    int	    vl_ret, vl_i;
    int	    LabelTypeCode, LabelID, Position;
    char    Label[65];

    int	    vl_tid = (int) arg;

    printf( "%4d: InsertLabel: in\n", vl_tid );

    for ( vl_i = 9990; vl_i < 9995; vl_i++ )
    {
      /*LabelTypeCode = 1000 + vg_num;*/
	LabelTypeCode = 99;
	LabelID = vl_i;
	Position = vl_i;
	sprintf( Label, "MT Test %d", vl_i );

	printf( "%4d: Creating new label (%d, %d, %s, %d)...\n", 
		    vl_tid,
		    LabelTypeCode,
		    LabelID,
		    Label,
		    Position);

	vl_ret = CreateNewLabel(LabelTypeCode, LabelID, Label, Position);

	printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret);
    }

    printf( "%4d: InsertLabel: out\n", vl_tid );


#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}
