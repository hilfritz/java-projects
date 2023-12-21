#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif

void PrintRecipients(T_RECIPIENT * p);

void TestMtReadRecipients( void * arg )
{
    int	    vl_ret;
    T_RECIPIENT* pl_Recipient=NULL;

    int	    vl_tid = (int) arg;

    printf( "%4d: TestReadRecipients: in\n", vl_tid );

    vl_ret = ReadRecipients(&pl_Recipient);

//    PrintRecipients(pl_Recipient);

    FreeRecipients(pl_Recipient);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

    printf( "%4d: ReadRecipients: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}

void PrintRecipients(T_RECIPIENT * p)
{
    while (p)
    {
	XPRNINT(p->MR);
	XPRNSTR(p->Name);
	XPRNSTR(p->FName);
	XPRNSTR(p->NBFax);
	XPRNSTR(p->NBPager);
	XPRNSTR(p->NBTel1);
	XPRNSTR(p->NBTel2);
	XPRNSTR(p->NBTel3);
	XPRNSTR(p->GrpLabel);
	XPRNSTR(p->DifLabel);

	printf("\n");
	p = p->Next;
    }
}

