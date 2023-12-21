// EquipmentControlUtil.h: interface for the EquipmentControlUtil class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_EQUIPMENTCONTROLUTIL_H__2AA328D3_504E_4CCA_9219_8D3659980CDE__INCLUDED_)
#define AFX_EQUIPMENTCONTROLUTIL_H__2AA328D3_504E_4CCA_9219_8D3659980CDE__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

class EquipmentControlUtil  
{
public:
	EquipmentControlUtil();
	virtual ~EquipmentControlUtil();

	static void ParseCommandReply(CString sCommand, CString& equipId, CString& ctrlType, int& replyCode);

	static bool IsToggleDurationApplicable(CString eqtType);
	static short GetToggleDuration(CString eqtType);
	static bool SetToggleDuration(CString eqtType, short duration);
};

#endif // !defined(AFX_EQUIPMENTCONTROLUTIL_H__2AA328D3_504E_4CCA_9219_8D3659980CDE__INCLUDED_)
