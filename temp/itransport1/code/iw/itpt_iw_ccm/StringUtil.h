// StringUtil.h: interface for the StringUtil class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_STRINGUTIL_H__A87AAAD3_4A92_4C70_B645_39E2EA593896__INCLUDED_)
#define AFX_STRINGUTIL_H__A87AAAD3_4A92_4C70_B645_39E2EA593896__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#include <vector>

/** 
 * @brief Self-managed string utility
 */
class StringUtil  
{
	public:
		StringUtil();
		virtual ~StringUtil();

		static void S2W(CString string, LPWSTR m_lpszW);

		/**
		 * @brief Split a string delimited by an input character to tokens
		 *
		 * @param strSrc Source string
		 * @param delim Delimiting character
		 * @param tokens Array of string after spliting
		 * @param bAppend True means append to tokens, otherwise replace
		 *
		 * @return number of tokens
		 */
		template <typename T>
			static int Split(CString strSrc, T delim,
					CStringArray& tokens, BOOL bAppend = FALSE)
			{
				if(!bAppend)
					tokens.RemoveAll();

				int nFind=-1;
				int nNum=0;
				while( (nFind = strSrc.Find(delim)) != -1)
				{
					tokens.Add(strSrc.Left(nFind));
					strSrc.Delete(0, nFind+1);
					nNum++;
				}
				tokens.Add(strSrc);
				nNum++;
				return nNum;
			}

		template <typename T>
			static int Join(CString& strDesc, T delim,
					CStringArray& tokens, BOOL bAppend = FALSE)
			{
				int size = tokens.GetSize();
				if (size == 0) {
					strDesc = "";
					return 0;
				}

				if(!bAppend)
					strDesc = tokens.GetAt(0);
				else {
					strDesc += delim;
					strDesc += tokens.GetAt(0);
				}

				if (size > 1)
					for (int i = 1; i < size; ++i) {
						strDesc += delim;
						strDesc += tokens.GetAt(i);
					}
				return size;
			}

		static int Join(CString& strDesc, const char delim, const
				std::vector<CString>& tokens, BOOL bAppend=FALSE);
		static int Join(CString& strDesc, const CString& delim, const
				std::vector<CString>& tokens, BOOL bAppend=FALSE);
		static CString UrlEncode(const CString str);
		static BOOL IsMatch(const CString keyword, const CString message);
		static CString toString(LONGLONG number);
		static CString toString(long number);
		static CString toString(int number);
		static CString toString(unsigned int number);
		static CString toString(short number);
		static CString toString(unsigned short number);
		static CString toString(double number);
		static CString toString(bool number);
		static CString toString(char character);
		static CString DuplicateChar(char c, int times);
		static void PadLeft(CString& str, const char c, int length);
		static void PadRight(CString& str, const char c, int length);
		static bool SimpleRegExMatch(CString regexp, CString text);
		static bool Contains(std::vector<CString> list, CString item);
		static void Sort(CStringArray& array);
	private:
		//LPWSTR m_lpszW;
};

#endif // !defined(AFX_STRINGUTIL_H__A87AAAD3_4A92_4C70_B645_39E2EA593896__INCLUDED_)
