// Crypto.cpp: implementation of the CCrypto class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "Crypto.h"
#include "Wincrypt.h"

#include <string>

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

using namespace std;
//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CCrypto::CCrypto()
{

}

CCrypto::~CCrypto()
{

}


CString CCrypto::EncryptStr()
{
	HCRYPTPROV hCryptProv = NULL; 
	HCRYPTKEY hKey = NULL; 
	HCRYPTKEY hXchgKey = NULL; 
	HCRYPTHASH hHash = NULL; 

	//PBYTE pbKeyBlob; 
	DWORD dwKeyBlobLen; 

	PBYTE pbBuffer; 
	DWORD dwBlockLen; 
	DWORD dwBufferLen; 
	DWORD dwCount; 


	// Get handle to the default provider. 
	if(CryptAcquireContext(
	   &hCryptProv,					// Handle to the CSP
	   NULL,						// Container name 
	   NULL,						// Provider name
	   PROV_RSA_FULL,				// Provider type
	   0))							// Flag values
	{
		TRACE("A cryptographic provider has been acquired. \n");
	}
	else
	{ 
		// Some sort of error occurred in acquiring the context. 
		// Create a new default key container. 
		if(CryptAcquireContext(
		   &hCryptProv, 
		   NULL, 
		   NULL,
		   PROV_RSA_FULL, 
		   CRYPT_NEWKEYSET)) 
		{
		   TRACE("A new key container has been created.\n");
		}
		else
		{
			/*
			// for printing error message
			LPVOID lpMsgBuf;
			FormatMessage( 
				FORMAT_MESSAGE_ALLOCATE_BUFFER | 
				FORMAT_MESSAGE_FROM_SYSTEM | 
				FORMAT_MESSAGE_IGNORE_INSERTS,
				NULL,
				GetLastError(),
				MAKELANGID(LANG_NEUTRAL, SUBLANG_DEFAULT), // Default language
				(LPTSTR) &lpMsgBuf,
				0,
				NULL 
			);
			// Process any inserts in lpMsgBuf.
			// ...
			// Display the string.
			MessageBox( NULL, (LPCTSTR)lpMsgBuf, "Error", MB_OK | MB_ICONINFORMATION );
			// Free the buffer.
			LocalFree( lpMsgBuf );
			*/

		   TRACE("Error during CryptAcquireContext!"); 
		   //return FALSE;
		   return "Error during CryptAcquireContext !";
		}
	}


	// Create a hash object. 
	if(CryptCreateHash(
		   hCryptProv, 
		   CALG_MD5, 
		   0, 
		   0, 
		   &hHash))
	{
		TRACE("A hash object has been created. \n");
	}
	else
	{
		TRACE("Error during CryptCreateHash!\n");
		//return FALSE;
		return "Error during CryptCreateHash !";
	}  


	// Hash the password. 
	if(CryptHashData(
		   hHash, 
		   (BYTE *)CRYPTO_PASSWORD, 
		   strlen(CRYPTO_PASSWORD), 
		   0))
	 {
		TRACE("The password has been added to the hash. \n");
	 }
	 else
	 {
		 TRACE("Error during CryptHashData. \n"); 
		 //return FALSE;
		 return "Error during CryptHashData !";
	 }

	 
	// Derive a session key from the hash object. 
	if(CryptDeriveKey(
		   hCryptProv, 
		   ENCRYPT_ALGORITHM, 
		   hHash, 
		   0, 
		   &hKey))
	 {
		TRACE("An encryption key is derived from the password hash. \n"); 
	 }
	 else
	 {
		TRACE("Error during CryptDeriveKey!\n"); 
		//return FALSE;
		return "Error during CryptDeriveKey !";
	 }

	 
	// Destroy the hash object. 
	CryptDestroyHash(hHash); 
	hHash = 0; 
	 
	
	// Determine number of bytes to encrypt at a time. 
	// This must be a multiple of ENCRYPT_BLOCK_SIZE.
	// ENCRYPT_BLOCK_SIZE is set by a #define statement.
	dwBlockLen = 1000 - 1000 % ENCRYPT_BLOCK_SIZE; 

	// Determine the block size. If a block cipher is used, 
	// it must have room for an extra block. 
	if (ENCRYPT_BLOCK_SIZE > 1) 
		dwBufferLen = dwBlockLen + ENCRYPT_BLOCK_SIZE; 
	else 
		dwBufferLen = dwBlockLen; 
    

	// Allocate memory. 
	if (pbBuffer = (BYTE *)malloc(dwBufferLen))
	{
		TRACE("Memory has been allocated for the buffer. \n");
	}
	else
	{ 
		TRACE("Out of memory. \n"); 
	    //return FALSE;
		return "Out of memory !";
	}

	
	// Encrypt data. 
	int i; 
	dwCount = pData->GetLength();
	for (i = 0; i < dwCount; i++) pbBuffer[i] = pData->GetAt(i);
	pbBuffer[i] = '\0';

	if(!CryptEncrypt(
		 hKey, 
		 0, 
		 TRUE, 
		 0, 
		 pbBuffer, 
		 &dwCount, 
		 dwBufferLen))
	{ 
	   TRACE("Error during CryptEncrypt. \n"); 
   	   //return FALSE;
	   return "Error during CryptEncrypt !";
	} 

	*pData = Bytes2String(&pbBuffer, dwCount);
	//*pData = pData->Left(dwCount); 

	// Free memory. 
	if(pbBuffer) free(pbBuffer); 
	
	// Destroy session key. 
	if(hKey) CryptDestroyKey(hKey); 

	// Release key exchange key handle. 
	if(hXchgKey) CryptDestroyKey(hXchgKey); 
 
	// Destroy hash object. 
	if(hHash) CryptDestroyHash(hHash); 
 
	// Release provider handle. 
	if(hCryptProv) 	CryptReleaseContext(hCryptProv, 0);

	//return TRUE; 
	return "OK";
}


CString CCrypto::DecryptStr()
{
	HCRYPTPROV hCryptProv; 
	HCRYPTKEY hKey; 
	HCRYPTHASH hHash; 
 
	//PBYTE pbKeyBlob = NULL; 
	DWORD dwKeyBlobLen; 
 
	PBYTE pbBuffer; 
	DWORD dwBlockLen; 
	DWORD dwBufferLen; 
	DWORD dwCount; 


	// Get handle to the default provider. 
	if(CryptAcquireContext(
	   &hCryptProv,					// Handle to the CSP
	   NULL,						// Container name 
	   NULL,						// Provider name
	   PROV_RSA_FULL,				// Provider type
	   0))							// Flag values
	{
		TRACE("A cryptographic provider has been acquired. \n");
	}
	else
	{ 
		// Some sort of error occurred in acquiring the context. 
		// Create a new default key container. 
		if(CryptAcquireContext(
		   &hCryptProv, 
		   NULL, 
		   NULL,
		   PROV_RSA_FULL, 
		   CRYPT_NEWKEYSET)) 
		{
		   TRACE("A new key container has been created.\n");
		}
		else
		{
			/*
			// for printing error message
			LPVOID lpMsgBuf;
			FormatMessage( 
				FORMAT_MESSAGE_ALLOCATE_BUFFER | 
				FORMAT_MESSAGE_FROM_SYSTEM | 
				FORMAT_MESSAGE_IGNORE_INSERTS,
				NULL,
				GetLastError(),
				MAKELANGID(LANG_NEUTRAL, SUBLANG_DEFAULT), // Default language
				(LPTSTR) &lpMsgBuf,
				0,
				NULL 
			);
			// Process any inserts in lpMsgBuf.
			// ...
			// Display the string.
			MessageBox( NULL, (LPCTSTR)lpMsgBuf, "Error", MB_OK | MB_ICONINFORMATION );
			// Free the buffer.
			LocalFree( lpMsgBuf );
			*/

		   TRACE("Error during CryptAcquireContext!"); 
		   //return FALSE;
		   return "Error during CryptAcquireContext !";
		}
	}

	
	// Create a hash object. 
	if(!CryptCreateHash(
		   hCryptProv, 
		   CALG_MD5, 
		   0, 
		   0, 
		   &hHash))
	{
		TRACE("Error during CryptCreateHash!");
		//return FALSE;
		return "Error during CryptCreateHash !";
	}
	
	
	// Hash in the password data. 
	if(!CryptHashData(
		   hHash, 
		   (BYTE *)CRYPTO_PASSWORD, 
		   strlen(CRYPTO_PASSWORD), 
		   0)) 
	{
		TRACE("Error during CryptHashData!"); 
		//return FALSE;
		return "Error during CryptHashData !";
	}

	
	// Derive a session key from the hash object. 
	if(!CryptDeriveKey(
		  hCryptProv, 
		  ENCRYPT_ALGORITHM, 
		  hHash, 
		  0, 
		  &hKey))
	{
		TRACE("Error during CryptDeriveKey!"); 
		//return FALSE;
		return "Error during CryptDeriveKey !";
	}


	// Destroy the hash object. 
	CryptDestroyHash(hHash); 
	hHash = 0; 
	

	// Determine the number of bytes to decrypt at a time. 
	// This must be a multiple of ENCRYPT_BLOCK_SIZE. 
	dwBlockLen = 1000 - 1000 % ENCRYPT_BLOCK_SIZE; 
	dwBufferLen = dwBlockLen; 


	// Allocate memory. 
	if(!(pbBuffer = (BYTE *)malloc(dwBufferLen)))
	{
	   TRACE("Out of memory!\n");
	   //return FALSE;
	   return "Out of memory !";
	}
		
	// Decrypt data. 
	dwCount = String2Bytes(*pData, &pbBuffer);

	if(!CryptDecrypt(
		  hKey, 
		  0, 
		  TRUE, 
		  0, 
		  pbBuffer, 
		  &dwCount))
	{
	   TRACE("Error during CryptDecrypt!"); 
	   //return FALSE;
	   return "Error during CryptDecrypt !";
	}

	pbBuffer[dwCount] = '\0';
	*pData = pbBuffer;
	//*pData = pData->Left(dwCount); 

	// Free memory. 
	//if(pbKeyBlob) free(pbKeyBlob);
	if(pbBuffer) free(pbBuffer); 
 
	// Destroy session key. 
	if(hKey) CryptDestroyKey(hKey); 

	// Destroy hash object. 
	if(hHash) CryptDestroyHash(hHash); 

	// Release provider handle. 
	if(hCryptProv) CryptReleaseContext(hCryptProv, 0); 

	//return TRUE;
	return "OK";
}


CString CCrypto::Bytes2String(PBYTE *pbBuffer, DWORD dwCount)
{
	CString sRet = "";
	for (int i = 0; i < dwCount; i++) {
		sRet += Byte2Ascii((*pbBuffer)[i]);
	}
	return sRet;
}


CString CCrypto::Byte2Ascii(BYTE b)
{
	CString sRet = "";
	CString sTable = "0123456789ABCDEF";
	int bH = (b & 0xf0) >> 4;
	int bL = (b & 0x0f);

	sRet = sTable.Mid(bH, 1);
	sRet += sTable.Mid(bL, 1);

	return sRet;
}


BYTE CCrypto::Ascii2Byte(CString str)
{
	BYTE b = 0;
	CString sTable = "0123456789ABCDEF";
	CString s;
	int idx;

	if (str.GetLength() > 0) {
		if (str.GetLength() > 2) str.Right(2);
		for (int i = 0; i < str.GetLength(); i++) {
			s = str.Mid(i, 1);
			idx = sTable.Find(s);
			if (idx != -1) b += idx * (pow(16, (1 - i)));
		}
	}
	return b;
}


DWORD CCrypto::String2Bytes(CString str, PBYTE *pbBuffer)
{
	DWORD len = 0;

	int nLen(-1);

	nLen = str.GetLength();
	if ((nLen % 2) != 0) 
		str = "0" + str;

	// Yongwei 13062005 - To modify from CString to string
	string  std_str = str;
	nLen = std_str.length();
	while (nLen > 0) {
/*		
		(*pbBuffer)[len++] = Ascii2Byte(str.Left(2)); 
    	str = str.Right(nLen - 2);
		nLen = str.GetLength();
*/
		(*pbBuffer)[len++] = Ascii2Byte(std_str.substr(0,2).c_str()); 
   		std_str = std_str.substr(2, nLen);
		nLen = std_str.length();

	}
	return len;
}
