// ------------------------------------------------------------------------- //

// ------------------------------------------------------------------------- //
#if !defined(AFX_KEYSTROKEENGINE_H__B7A94103_89BD_4D54_8CDA_1104DB39FC31__INCLUDED_)
#define AFX_KEYSTROKEENGINE_H__B7A94103_89BD_4D54_8CDA_1104DB39FC31__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <list>
using namespace std;

enum Special_Keys
{
	SK_None,
	SK_ShiftLock,
	SK_ShiftUnlock,
	SK_CtrlLock,
	SK_CtrlUnlock,
	SK_AltLock,
	SK_AltUnlock,
	SK_Delay,
	SK_StartRepeat,
	SK_EndRepeat
};
enum Key_Action
{
	Action_KeyDown,
	Action_KeyUp,
	Action_KeyPress
};
enum KeyType
{
	Key_NotFound,
	Key_Ignore,
	Key_Normal,
	Key_Alt,
	Key_Ctrl,
	Key_Shift,
	Key_CtrlAlt,
	Key_CtrlShift,
	Key_AltShift,
	Key_CtrlAltShift,
	Key_StartRepeat,
	Key_Delay
};
typedef struct tagKeyStruct
{
	BYTE Vk;
	UINT nScan;
	Key_Action nAction;
	Special_Keys nSpecial;
	int nOptional;
} KeyStruct;

class CWindowEngine;

class CKeystrokeEngine  
{
public:
	CKeystrokeEngine (const CString &sKeys);
    virtual ~CKeystrokeEngine();

	void	SetPause (bool bPause, int nPause);
	void	SetWndTitle (LPCSTR lpszTitle);
	void	SetWndClass (LPCSTR lpszClass);
	void	SetExactMatch (bool bExact);
	void	SetCaseSensitive (bool bCaseSensitive);
	void	SetReActivate (bool bReactivate, int nMiliseconds);
    void	SetSendToWnd (bool bSendToWnd);

	void	ParseKeys();
	int		GetKeyParam (const CString &sSource, CString &sDest, int nStart);
	KeyType	GetNextSpecialKey(CString sKey, KeyStruct &key);
	bool	SendKeys ();
	bool	SendSingleKey(KeyStruct &key, CWindowEngine &wnd, bool bCtrlLocked, bool bAltLocked, bool bShiftLocked);

protected:	
	bool	m_bCtrlPressed, m_bAltPressed, m_bShiftPressed;
	bool	m_bPause, m_bSendToWnd, m_bExact, m_bCaseSensitive, m_bReactivate;
	int		m_nPause, m_nReActivate;
	CString m_sKeys;
	LPCSTR  m_lpszWndTitle, m_lpszWndClass;

	list<KeyStruct>	m_KeyList;
};

#endif // !defined(AFX_KEYSTROKEENGINE_H__B7A94103_89BD_4D54_8CDA_1104DB39FC31__INCLUDED_)
