// Crypto.h: interface for the CCrypto class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_CRYPTO_H__FA365DFB_7C82_4D6C_8F21_9EE31B4BEFA2__INCLUDED_)
#define AFX_CRYPTO_H__FA365DFB_7C82_4D6C_8F21_9EE31B4BEFA2__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#define CRYPTO_PASSWORD	"tt0103"

#define ENCRYPT_ALGORITHM CALG_3DES_112 
#define ENCRYPT_BLOCK_SIZE 8 

#include <wincrypt.h>
#include <math.h>

/**
 * <p>Title: CCrypto/p>
 * <p>Description: Class to do password encryption and decryption</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Yongwei		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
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

#endif // !defined(AFX_CRYPTO_H__FA365DFB_7C82_4D6C_8F21_9EE31B4BEFA2__INCLUDED_)
