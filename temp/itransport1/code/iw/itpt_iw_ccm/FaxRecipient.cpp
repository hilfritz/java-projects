/******************************************************************************************/
/* 									FaxRecipient.cpp									  */
/*----------------------------------------------------------------------------------------*/ 
/*					This class is to implement IW fax recipient	properties				  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors			: KokWee															  */
/* Created			: 11/08/2003														  */
/* Last modified	: 11/08/2003														  */
/******************************************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "FaxRecipient.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/******************************************************************************************/
/*								CFaxRecipient default Constructor						  */
/******************************************************************************************/
CFaxRecipient::CFaxRecipient()
{
		m_Name			= _T("");
		m_Organisation	= _T("");
		m_Salutation	= _T("");
		m_Designation	= _T("");
		m_HandponeNo	= _T("");
		m_PhoneNo		= _T("");
		m_PagerNo		= _T("");
		m_FaxNo			= _T("");
}

/******************************************************************************************/
/*								CFaxRecipient Constructor								  */
/******************************************************************************************/
CFaxRecipient::CFaxRecipient(CString name, CString salu, CString desi, CString org, CString hp, CString phone, CString pager, CString fax)
{
		m_Name			= name;
		m_Salutation	= salu;
		m_Designation	= desi;
		m_Organisation	= org;
		m_HandponeNo	= hp;
		m_PhoneNo		= phone;
		m_PagerNo		= pager;
		m_FaxNo			= fax;
}

/******************************************************************************************/
/*							CFaxGroupRecipient default Constructor						  */
/******************************************************************************************/
CFaxGroupRecipient::CFaxGroupRecipient()
{
	m_GroupName=_T("");
	m_GroupDesc=_T("");
}

/******************************************************************************************/
/*								CFaxGroupRecipient Constructor							  */
/******************************************************************************************/
CFaxGroupRecipient::CFaxGroupRecipient(CString name, CString desc, MemberVector members)
{
	m_GroupName=name;
	m_GroupDesc=desc;
	m_GroupMembers = members;
}

/******************************************************************************************/
/*								CFaxEventLabel default Constructor						  */
/******************************************************************************************/
CFaxEventLabel::CFaxEventLabel()
{
	m_EventLabel	= _T("");
	m_Eventtype		= _T("");
}

/******************************************************************************************/
/*								CFaxEventLabel  Constructor								  */
/******************************************************************************************/
CFaxEventLabel::CFaxEventLabel(CString label, CString type, CString value, int seqno)
{
	m_EventLabel	= label;
	m_Eventtype		= type;
	m_EventValue	= value;
	m_SeqNo			= seqno;
}
