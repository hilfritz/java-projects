// PushViewBase.cpp: implementation of the PushViewBase class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "PushViewBase.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

PushViewBase::PushViewBase():m_mutex(FALSE, NULL)
{
	orb = NULL;
	rootPOA = NULL;
	serverPOA = NULL;
	rootContext = NULL;

	eventQueue.RemoveAll();

	pApp = (CIWApp *)AfxGetApp();

	m_deactivate_object= false;

	m_bInitialORB=false;
	m_ChannelInit=false;
}

PushViewBase::~PushViewBase()
{
	eventQueue.RemoveAll();
}

void PushViewBase::setChannelName(char *_name)
{
	channel_name = _name;
}

bool PushViewBase::InitialORB()
{
	CString sService("NameService=iioploc://");
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();
	sService = sService + pIWApp->sIP+":"+pIWApp->sPort+"/NameService";
	char *pService = new char[sService.GetLength()+1];
	strcpy(pService, (LPCSTR)sService);

	try
	{
		int argc=3;
		char *argv[]=
		{	class_name,
			"-ORBInitRef",
			pService
		};

		if (orb == NULL)
			orb = CORBA::ORB_init(argc, argv);

		// get a reference to the root POA
		obj = orb->resolve_initial_references("RootPOA");
		rootPOA = PortableServer::POA::_narrow(obj);
		rootContext =  CosNaming::NamingContext::_narrow(orb->resolve_initial_references("NameService"));

		policies.length(1);
		policies[(CORBA::ULong)0] =
			rootPOA->create_lifespan_policy(PortableServer::TRANSIENT); //PERSISTENT);

		poa_manager = rootPOA->the_POAManager();

		if (serverPOA != NULL) {
			serverPOA->destroy(true, false);
		}

		serverPOA = rootPOA->create_POA(poa_name, poa_manager, policies);
	}
	catch (const CORBA::Exception& e) {
		log.InsertExceptionError(_T("PushViewBase::InitialORB()"), CCorbaIW::handle_exception(e));
		delete[] pService;
		return false;
	}
	delete[] pService;

	return true;
}

void PushViewBase::setPOAName(char *_name)
{
	poa_name = _name;
}

BOOL PushViewBase::Start(bool isReInitChannel)
{
	try
	{
		CosEventChannelAdmin::EventChannel_var channel = NULL;
		//	pushSupplier = NULL;

		if (!isReInitChannel) {
			if (pushSupplier != NULL )
			{
				try
				{
					// To avoid the duplicate channel when re-connect   by yxb 01/11/2005
					
					pushSupplier->disconnect_push_supplier();
					
					//  pushSupplier = NULL;
					log.InsertLog(_T("Event"),_T("PushViewBase::Start()"), _T("disconnect push supplier successfully"));
				}
				
				catch(const CORBA::Exception& e)
				{
					//log.InsertExceptionError(_T("PushViewBase::Start()"), _T("disconnect_push_supplier"));
					//		pushSupplier = NULL;  //version 6.18
					log.InsertExceptionError(_T("PushViewBase::Start() - disconnect_push_supplier "), CCorbaIW::handle_exception(e));
				}
			}
		}

		CosNaming::Name fullname;
		fullname.length(3);
		fullname[0].id = (const char *) "ITRANSPORT";//project name
		fullname[0].kind = (const char *) "";

		fullname[1].id = (const char *) "EVENT_CHANNEL";//module namev
		fullname[1].kind = (const char *) "";

		fullname[2].id = (const char *) channel_name;//interface name
		fullname[2].kind = (const char *) "";
		log.InsertLog(_T("IW CORBA"), _T("PushViewBase::start()"), _T("init channel"));
		channel = CosEventChannelAdmin::EventChannel::_narrow(rootContext->resolve(fullname));
		log.InsertLog(_T("IW CORBA"), _T("PushViewBase::start()"), _T("init pushSupplier"));
		pushSupplier = channel->for_consumers()->obtain_push_supplier();

		CORBA::String_var consumer_name(CORBA::string_dup(class_name));

		objId = PortableServer::string_to_ObjectId(consumer_name);

		if (m_deactivate_object) {
			try{
				serverPOA->deactivate_object(objId);
			}
			catch(const CORBA::Exception& e)
			{
				log.InsertExceptionError(_T("PushViewBase::Start()"), _T("deactivate_object") );
			}
		}
		m_deactivate_object=true;
		log.InsertLog(_T("IW CORBA"), _T("PushViewBase::start()"), _T("activate_object_with_id"));
		serverPOA->activate_object_with_id(objId, this);
		log.InsertLog(_T("IW CORBA"), _T("PushViewBase::start()"), _T("POAManager->activate"));
		serverPOA->the_POAManager()->activate();
		log.InsertLog(_T("IW CORBA"), _T("PushViewBase::start()"), _T("servant_to_reference"));
		CORBA::Object_var reference = serverPOA->servant_to_reference(this);
		log.InsertLog(_T("IW CORBA"), _T("PushViewBase::start()"), _T("connect_push_consumer"));
		pushSupplier->connect_push_consumer(this->_this());

		return TRUE;
	}
	catch(const CORBA::Exception& e)
	{
		log.InsertExceptionError(_T("PushViewBase::Start()"), CCorbaIW::handle_exception(e));

		return FALSE;
	}

	return TRUE;
}

void PushViewBase::Shutdown()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();

	if(!CORBA::is_nil(serverPOA))
	{
		try
		{
			if (pushSupplier != NULL )
			{
				try
				{
					pushSupplier->disconnect_push_supplier();
				}

				catch(...)
				{
					log.InsertExceptionError(_T("PushViewBase::Shutdown()"), _T("disconnect_push_supplier"));

					pushSupplier = NULL; // 01/03/2006
				}
			}

			try
			{
				serverPOA->deactivate_object(objId);
			}

			catch(...)
			{
				log.InsertExceptionError(_T("PushViewBase::Shutdown()"), _T("deactivate_object"));
			}

			if (serverPOA != NULL)
			{
				serverPOA->the_POAManager()->_release();
				serverPOA=NULL;
			}
		}
		catch(const CORBA::Exception& e)
		{
			CIWErrorLog log;
			log.InsertExceptionError(_T("PushViewBase::Shutdown()"), _T("error"));
			serverPOA=NULL;
		}
	}
}

void PushViewBase::setClassName(char *_name)
{
	class_name = _name;
}

void PushViewBase::push(const CORBA::Any& data)
{
	try{
		itransport::OIEventObject _val;
		itransport::_extract_from_any(data, _val);
		WriteToBuffer(_val);
	}

	catch(...)
	{
		log.InsertExceptionError(_T("PushViewBase::push(const CORBA::Any& data) Failed "),_T(""));
	}
	return;
}

void PushViewBase::WriteToBuffer(itransport::OIEventObject _val)
{
	const clock_t begin_time = clock();
	{
		// lock the code within the scope.
		// At the end of the scope the CSingleLock is destroyed and the lock is unlocked.
		CSingleLock sLock(&m_mutex);
		if (!sLock.Lock(5000))
		{
			log.InsertExceptionError("PushViewBase::WriteToBuffer ",_T("Lock Failed."));
		}

		eventQueue.Add(_val);
		if (eventQueue.GetSize() > 99 )
		{
			CString str;
			str.Format("%d", eventQueue.GetSize());
			log.InsertLog("PushViewBase::WriteToBuffer :",_T("Event Queue Length: "), str);
		}

		if (!sLock.Unlock())
		{
			log.InsertExceptionError("PushViewBase::WriteToBuffer ",_T("UnLock Failed."));
		}
	}

	float duration = float(clock () - begin_time);
	if (duration > 100)
	{
		log.MessageFormat("PushViewBase::WriteToBuffer", "end. duration - [%.2fms]", duration);
	}
}

/*
   Dispacth Message Function 6.16
*/
int PushViewBase::TimerTriggerDispatch()
{
	int queueSize = eventQueue.GetSize();

	while (eventQueue.GetSize() > 0)
	{
		itransport::OIEventObject tempObj;
		try
		{
			log.Trace("PushViewBase::TimerTriggerDispatch", "start.");
			{
				// lock the code within the scope.
				// At the end of the scope the CSingleLock is destroyed and the lock is unlocked.
				CSingleLock sLock(&m_mutex);
				if (!sLock.Lock(5000))
				{
					log.InsertExceptionError("PushViewBase::TimerTriggerDispatch ",_T("Lock Failed."));
				}

				tempObj = eventQueue.ElementAt(0);
				eventQueue.RemoveAt(0);
				eventQueue.FreeExtra();

				if (!sLock.Unlock())
				{
					log.InsertExceptionError("PushViewBase::TimerTriggerDispatch ",_T("UnLock Failed."));
				}
			}

			DispatchMessageQue(tempObj);
			log.TraceFormat("PushViewBase::TimerTriggerDispatch", "end. EventNo - [%s]", StringUtil::toString(tempObj.EventNo));
		}
		catch(...)
		{
			CString sTemp;
			sTemp.Format("Event ID: %ld, QueSize: %d", tempObj.EventNo, eventQueue.GetSize());
			log.InsertExceptionError("PushViewBase - Loop Failed\t", sTemp);
		}
	}

	return queueSize;
}

void PushViewBase::DispatchMessageQue(itransport::OIEventObject _val)
{
}

void PushViewBase::disconnect_push_consumer()
{
	log.InsertLog(_T("IW CORBA"), _T("PushViewBase::disconnect_push_consumer"), channel_name);
	
	if (channel_name == "oi_iw"){
		pApp->pCorbaIW->LaunchEventChannel("Push");
	}
	
	if (channel_name == "oi_iw_pmcs")
	{
		pApp->pCorbaIW->LaunchPMCSEventChannel("Push");
	}
	
	if (channel_name == "oi_iw_rt")
	{
		pApp->pCorbaIW->LaunchRTEventChannel("Push");
	}	
	log.InsertLog(_T("IW CORBA"), _T("PushViewBase::disconnect_push_consumer"), _T(" "));
}

void PushViewBase::startService(bool isReInitChannel)
{
	bool bLoop(false);
	int nRetried(0);
	CString sTemp, sClassName(class_name);

	while(!bLoop )
	{
		try
		{
			if(!m_bInitialORB){
				log.InsertLog(_T("IW CORBA"), _T("PushViewBase::startService"), _T("Start Initialize ORB"));
				m_bInitialORB = InitialORB();
				log.InsertLog(_T("IW CORBA"), _T("PushViewBase::startService"), _T("Finish Initialize ORB"));
			}

			if (m_bInitialORB)
			{
				log.InsertLog(_T("IW CORBA"), sClassName, _T("Initialize Done"));
				bLoop = Start(isReInitChannel);
			}
			else
			{
				sTemp = sClassName+ _T(" Initial ORB Failed");
			}

			if (bLoop == false)
			{
				log.InsertLog(_T("IW CORBA"), _T("PushViewBase::startService"), _T("bLoop is false"));
				Sleep(5000);

				nRetried++;
				sTemp.Format("Retried %d times", nRetried);
				log.InsertExceptionError(sClassName, sTemp);
			}
			else
			{
				sTemp = sClassName+ _T(" Channel Start Successfully.");
				//	bLoop= true;
				log.InsertLog(_T("IW CORBA"),sClassName, _T("CORBA Event Channel Start Successfully"));
				m_ChannelInit= true;
				break;
			}
		}
		catch(...)
		{
			log.InsertExceptionError(sClassName, _T("Exception occured during the channel start up"));
		}

		Sleep(5000);
	}
}
