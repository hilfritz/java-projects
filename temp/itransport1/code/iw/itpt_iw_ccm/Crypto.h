// Crypto.h: interface for the CCrypto class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_CRYPTO_H__5DB2D441_F174_4042_98E7_45656F79CFD2__INCLUDED_)
#define AFX_CRYPTO_H__5DB2D441_F174_4042_98E7_45656F79CFD2__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


#define CRYPTO_PASSWORD	"tt0103"

#define ENCRYPT_ALGORITHM CALG_3DES_112 
#define ENCRYPT_BLOCK_SIZE 8 


#include <wincrypt.h>
#include <math.h>


class CCrypto  
{
public:
	CCrypto();
	virtual ~CCrypto();

	CString *pData;

	CString EncryptStr();
	CString DecryptStr();

	CString Bytes2String(PBYTE *pbBuffer, DWORD dwCount);
	DWORD String2Bytes(CString str, PBYTE *pbBuffer);
	CString Byte2Ascii(BYTE b);
	BYTE Ascii2Byte(CString str);
};

#endif // !defined(AFX_CRYPTO_H__5DB2D441_F174_4042_98E7_45656F79CFD2__INCLUDED_)


