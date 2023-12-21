/******************************************************************************************/
/* 									FaxRecipient.h										  */
/*----------------------------------------------------------------------------------------*/ 
/*					This class is to implement IW fax recipient	properties				  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors			: KokWee															  */
/* Created			: 11/08/2003														  */
/* Last modified	: 11/08/2003														  */
/******************************************************************************************/

#if !defined(FAXRECIPIENT_H)
#define FAXRECIPIENT_H


#include <vector>


#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000



/******************************************************************************************/
/*										CFaxRecipient Class								  */
/******************************************************************************************/
class CFaxRecipient
{
public:
	//Contructor
	CFaxRecipient();
	CFaxRecipient(CString name, CString salu, CString desi, CString org, CString hp,  CString phone, CString pager, CString fax);

	// Getter methods
	CString	GetName()						{ return m_Name; }
	CString	GetOrganisation()				{ return m_Organisation; }
	CString	GetSalutation()					{ return m_Salutation; }
	CString	GetDesignation()				{ return m_Designation; }
	CString	GetHandphoneNo()				{ return m_HandponeNo;	}
	CString	GetPhoneNo()					{ return m_PhoneNo;	}
	CString	GetPagerNo()					{ return m_PagerNo;	}
	CString	GetFaxNo()						{ return m_FaxNo;	}

	// Setter methods
	void	SetName(CString name)			{ m_Name=name;	}
	void	SetOrganisation(CString org)	{ m_Organisation=org;	}
	void	SetSalutation(CString salu)		{ m_Salutation=salu;	}
	void	SetDesignation(CString des)		{ m_Designation=des;	}
	void	SetHandphoneNo(CString phone)	{ m_HandponeNo=phone;	}
	void	SetPhoneNo(CString phone)		{ m_PhoneNo=phone;	}
	void	SetPagerNo(CString pager)		{ m_PagerNo=pager;	}
	void	SetFaxNo(CString fax)			{ m_FaxNo=fax;	}

private:
	CString m_Name;
	CString m_Organisation;
	CString m_Salutation;
	CString m_Designation;
	CString	m_HandponeNo;
	CString	m_PhoneNo;
	CString	m_PagerNo;
	CString	m_FaxNo;
};

typedef std::vector<CFaxRecipient>		RecipientVector;
typedef std::vector<CString>			MemberVector;

/******************************************************************************************/
/*									CFaxGroupRecipient Class							  */
/******************************************************************************************/
class CFaxGroupRecipient
{
public:

	CFaxGroupRecipient();
	CFaxGroupRecipient(CString name, CString Desc, MemberVector members);

	// Accessor method
	CString	GetGroupName()				{ return m_GroupName; }
	void	SetGroupName(CString group)	{ m_GroupName=group; }
	CString	GetGroupDesc()				{ return m_GroupDesc; }
	void	SetGroupDesc(CString desc)	{ m_GroupDesc=desc; }

	MemberVector* GetGroupMembers()		{ return &m_GroupMembers; }

private:
	CString			m_GroupName;
	CString			m_GroupDesc;
	MemberVector	m_GroupMembers;
};

typedef std::vector<CFaxGroupRecipient> GroupRecipientVector;

/******************************************************************************************/
/*									CFaxEventLabel Class								  */
/******************************************************************************************/
class CFaxEventLabel
{
public:
	CFaxEventLabel();
	CFaxEventLabel(CString label, CString type, CString value="", int seqno=0);

	CString GetEventLabel()	{ return m_EventLabel; }
	CString GetEventType()	{ return m_Eventtype; }
	CString GetEventValue()	{ return m_EventValue; }
	int		GetEventSeqNo() { return m_SeqNo; }

	void	SetEventLabel(CString label)	{ m_EventLabel=label; }
	void	SetEventType(CString type)		{ m_Eventtype=type; }
	void	SetEventValue(CString value)	{ m_EventValue=value; }
	void	SetEventSeqNo(int seqno)		{ m_SeqNo=seqno; }
		
private:
	CString m_EventLabel;
	CString m_Eventtype;
	CString m_EventValue;
	int		m_SeqNo;
};

typedef std::vector<CFaxEventLabel> EventLabelVector;

#endif