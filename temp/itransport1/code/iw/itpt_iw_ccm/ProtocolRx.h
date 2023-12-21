// ProtocolRx.h: interface for the CProtocolRx class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_PROTOCOLRX_H__DFEE9DEE_9AF1_11D2_A6CE_204C4F4F5020__INCLUDED_)
#define AFX_PROTOCOLRX_H__DFEE9DEE_9AF1_11D2_A6CE_204C4F4F5020__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#include "IWErrorLog.h"	
#include "StringUtil.h"

enum _verb
{
  verb_sb   = 250,
  verb_will = 251,
  verb_wont = 252,
  verb_do   = 253, 
  verb_dont = 254
};

enum _state
{
  state_data,   //we expect a data byte
  state_code,   //we expect a code
  state_option  //we expect an option
};

enum _option
{
  TOPT_BIN = 0,   // Binary Transmission
  TOPT_ECHO = 1,  // Echo
  TOPT_RECN = 2,  // Reconnection
  TOPT_SUPP = 3,  // Suppress Go Ahead
  TOPT_APRX = 4,  // Approx Message Size Negotiation
  TOPT_STAT = 5,  // Status
  TOPT_TIM = 6,   // Timing Mark
  TOPT_REM = 7,   // Remote Controlled Trans and Echo
  TOPT_OLW = 8,   // Output Line Width
  TOPT_OPS = 9,   // Output Page Size
  TOPT_OCRD = 10, // Output Carriage-Return Disposition
  TOPT_OHT = 11,  // Output Horizontal Tabstops
  TOPT_OHTD = 12, // Output Horizontal Tab Disposition
  TOPT_OFD = 13,  // Output Formfeed Disposition
  TOPT_OVT = 14,  // Output Vertical Tabstops
  TOPT_OVTD = 15, // Output Vertical Tab Disposition
  TOPT_OLD = 16,  // Output Linefeed Disposition
  TOPT_EXT = 17,  // Extended ASCII
  TOPT_LOGO = 18, // Logout
  TOPT_BYTE = 19, // Byte Macro
  TOPT_DATA = 20, // Data Entry Terminal
  TOPT_SUP = 21,  // SUPDUP
  TOPT_SUPO = 22, // SUPDUP Output
  TOPT_SNDL = 23, // Send Location
  TOPT_TERM = 24, // Terminal Type
  TOPT_EOR = 25,  // End of Record
  TOPT_TACACS = 26, // TACACS User Identification
  TOPT_OM = 27,   // Output Marking
  TOPT_TLN = 28,  // Terminal Location Number
  TOPT_3270 = 29, // Telnet 3270 Regime
  TOPT_X3 = 30,  // X.3 PAD
  TOPT_NAWS = 31, // Negotiate About Window Size
  TOPT_TS = 32,   // Terminal Speed
  TOPT_RFC = 33,  // Remote Flow Control
  TOPT_LINE = 34, // Linemode
  TOPT_XDL = 35,  // X Display Location
  TOPT_ENVIR = 36,// Telnet Environment Option
  TOPT_AUTH = 37, // Telnet Authentication Option
  TOPT_NENVIR = 39,// Telnet Environment Option
  TOPT_EXTOP = 255, // Extended-Options-List
  TOPT_ERROR = 256  // Magic number
};

class VirtualConsole
{
	public:
		VirtualConsole():buffer("") {
		}

		virtual void Initialize() {
			stdin1 = ::GetStdHandle(STD_INPUT_HANDLE);
			stdout1 = ::GetStdHandle(STD_OUTPUT_HANDLE);
			stderr1 = ::GetStdHandle(STD_ERROR_HANDLE);

			SetConsoleInputMode(ENABLE_LINE_INPUT | ENABLE_ECHO_INPUT | ENABLE_PROCESSED_INPUT);
		}

		virtual ~VirtualConsole() {
		}

		virtual BOOL GetConsoleInputMode(LPDWORD lpMode) {
			return ::GetConsoleMode(stdin1, lpMode);
		}

		virtual BOOL GetConsoleOutputMode(LPDWORD lpMode) {
			return ::GetConsoleMode(stdout1, lpMode);
		}

		virtual BOOL SetConsoleInputMode(DWORD dwMode) {
			return ::SetConsoleMode(stdin1, dwMode);
		}

		virtual BOOL SetConsoleOutputMode(DWORD dwMode) {
			return ::SetConsoleMode(stdout1, dwMode);
		}

		virtual BOOL SetConsoleTextAttribute(WORD wAttributes) {
			return ::SetConsoleTextAttribute(stdout1, wAttributes);
		}

		virtual BOOL FillConsoleOutputCharacter(TCHAR cCharacter,
				DWORD nLength, COORD dwWriteCoord, PDWORD lpNumberOfCharsWritten) {
			return ::FillConsoleOutputCharacter(stdout1, cCharacter, nLength, 
					dwWriteCoord, lpNumberOfCharsWritten);
		}

		virtual BOOL WriteConsole(
				const VOID *lpBuffer, 
				DWORD nNumberOfCharsToWrite,
				LPDWORD lpNumberOfCharsWritten, 
				LPVOID lpReserved) {
			return ::WriteConsole(stdout1, lpBuffer,
					nNumberOfCharsToWrite, lpNumberOfCharsWritten,
					lpReserved);
		}

		virtual BOOL GetConsoleScreenBufferInfo(
				PCONSOLE_SCREEN_BUFFER_INFO lpConsoleScreenBufferInfo) {
			return ::GetConsoleScreenBufferInfo(stdout1, lpConsoleScreenBufferInfo);
		}

		virtual BOOL SetConsoleCursorPosition(COORD dwCursorPosition) {
			return ::SetConsoleCursorPosition(stdout1, dwCursorPosition);
		}

		virtual BOOL SetConsoleTitle(LPCTSTR lpConsoleTitle) {
			return ::SetConsoleTitle(lpConsoleTitle);
		}

		virtual void WriteToLog() {
		}

		virtual CString* GetBuffer() {
			return &buffer;
		}

		virtual void ClearBuffer() {
			buffer = "";
		}
	public:
		HANDLE stdin1;
		HANDLE stdout1;
		HANDLE stderr1;
	protected:
		CString buffer;
};

class HiddenConsole : public VirtualConsole
{
	private:
		DWORD mode;
		CIWErrorLog log;
	public:
		HiddenConsole() {
		}

		virtual ~HiddenConsole() {
		}

		virtual void Initialize() {
			mode = ENABLE_LINE_INPUT | ENABLE_ECHO_INPUT | ENABLE_PROCESSED_INPUT;
		}

		virtual BOOL GetConsoleInputMode(LPDWORD lpMode) {
			*lpMode = mode; 
			return TRUE;
		}

		virtual BOOL GetConsoleOutputMode(LPDWORD lpMode) {
			return TRUE;
		}

		virtual BOOL SetConsoleInputMode(DWORD dwMode) {
			mode = dwMode;
			return TRUE;
		}

		virtual BOOL SetConsoleOutputMode(DWORD dwMode) {
			return TRUE;
		}

		virtual BOOL SetConsoleTextAttribute(WORD wAttributes) {
			return TRUE;
		}

		virtual BOOL FillConsoleOutputCharacter(TCHAR cCharacter,
				DWORD nLength, COORD dwWriteCoord, PDWORD lpNumberOfCharsWritten) 
		{
			*lpNumberOfCharsWritten = nLength;
			buffer += StringUtil::DuplicateChar((char)cCharacter, nLength);
			return TRUE;
		}

		virtual BOOL WriteConsole(
				const VOID *lpBuffer, 
				DWORD nNumberOfCharsToWrite,
				LPDWORD lpNumberOfCharsWritten, 
				LPVOID lpReserved) {

			*lpNumberOfCharsWritten = nNumberOfCharsToWrite;
			CString msg = (const char*) lpBuffer;
			buffer += msg;
			return TRUE;
		}

		virtual BOOL GetConsoleScreenBufferInfo(
				PCONSOLE_SCREEN_BUFFER_INFO lpConsoleScreenBufferInfo) {
			lpConsoleScreenBufferInfo->dwCursorPosition.X = 0;
			lpConsoleScreenBufferInfo->dwCursorPosition.Y = 0;
			return TRUE;
		}

		virtual BOOL SetConsoleCursorPosition(COORD dwCursorPosition) {
			return TRUE;
		}

		virtual BOOL SetConsoleTitle(LPCTSTR lpConsoleTitle) {
			return TRUE;
		}

		void WriteToLog() {
			log.Trace("", "Received from telnet: " + buffer);
			buffer = "";
		}
};

class CProtocolRx
{
	public:
		CProtocolRx();
		virtual ~CProtocolRx();
		void TelnetProtocol(SOCKET server, unsigned char code);
		void SetVirtualConsole(VirtualConsole* console); 
	private:
		VirtualConsole* virtualConsole;
};

#endif // !defined(AFX_PROTOCOLRX_H__DFEE9DEE_9AF1_11D2_A6CE_204C4F4F5020__INCLUDED_)
