// StringUtil.cpp: implementation of the StringUtil class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "StringUtil.h"
#include <cstring>

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

StringUtil::StringUtil()
{
	//m_lpszW = NULL;
}

StringUtil::~StringUtil()
{
	//delete[] m_lpszW;
}

void StringUtil::S2W(CString string, LPWSTR m_lpszW) {
	LPTSTR lpstr = string.GetBuffer(string.GetLength());
	int nLen = MultiByteToWideChar(CP_ACP, 0, lpstr, -1, NULL, NULL);
	MultiByteToWideChar(CP_ACP, 0, lpstr, -1, m_lpszW, nLen);
}


int StringUtil::Join(CString& strDesc, const char delim,
		const std::vector<CString>& tokens, BOOL bAppend)
{
	int size = tokens.size();
	if (size == 0) {
		strDesc = "";
		return 0;
	}

	if(!bAppend)
		strDesc = tokens.at(0);
	else {
		strDesc += delim;
		strDesc += tokens.at(0);
	}

	if (size > 1)
		for (int i = 1; i < size; ++i) {
			strDesc += delim;
			strDesc += tokens.at(i);
		}
	return size;
}

int StringUtil::Join(CString& strDesc, const CString& delim,
					 const std::vector<CString>& tokens, BOOL bAppend)
{
	int size = tokens.size();
	if (size == 0) {
		strDesc = "";
		return 0;
	}
	
	if(!bAppend)
		strDesc = tokens.at(0);
	else {
		strDesc += delim;
		strDesc += tokens.at(0);
	}
	
	if (size > 1)
		for (int i = 1; i < size; ++i) {
			strDesc += delim;
			strDesc += tokens.at(i);
		}
		return size;
}

CString StringUtil::UrlEncode(const CString str)
{
	CString desc = _T("");
	for (int i = 0; i < str.GetLength(); ++i) {
		switch (str[i]) {
			//These are reserved characters. If the message contains
			//these characters, they need to be encoded
			case '$':desc+="%24"; break;
			case '&':desc+="%26"; break;
			case '+':desc+="%2B"; break;
			case ', ':desc+="%2C"; break;
			case '/':desc+="%2F"; break;
			case ':':desc+="%3A"; break;
			case ';':desc+="%3B"; break;
			case '=':desc+="%3D"; break;
			case '?':desc+="%3F"; break;
			case '@':desc+="%40"; break;
			//These are unsafe characters. They always need to be encoded
			case ' ':desc+="%20"; break;
			case '<':desc+="%3C"; break;
			case '>':desc+="%3E"; break;
			case '#':desc+="%23"; break;
			case '%':desc+="%25"; break;
			case '{':desc+="%7B"; break;
			case '}':desc+="%7D"; break;
			case '|':desc+="%7C"; break;
			case '\\':desc+="%5C"; break;
			case '^':desc+="%5E"; break;
			case '~':desc+="%7E"; break;
			case '[':desc+="%5B"; break;
			case ']':desc+="%5D"; break;
			case '`':desc+="%60"; break;
			//Other characters don't need to be encoded
			default: desc+=str[i]; break;
		}
	}
	return desc;
}

BOOL StringUtil::IsMatch(const CString keyword, const CString message)
{
	CString keywordTemp = keyword;
	keywordTemp.TrimLeft();
	keywordTemp.TrimRight();
	keywordTemp.MakeUpper();
	if (!keywordTemp.IsEmpty()) {
		CString msgTemp = message;
		msgTemp.MakeUpper();
		if (-1 == msgTemp.Find((LPCTSTR)keywordTemp))  //not found
			return FALSE;
	}
	return TRUE;
}

CString StringUtil::toString(LONGLONG number)
{
	CString output;
	output.Format("%I64d", number);
	return output;
}

CString StringUtil::toString(long number)
{
	CString output;
	output.Format("%ld", number);
	return output;
}

CString StringUtil::toString(int number)
{
	CString output;
	output.Format("%d", number);
	return output;
}

CString StringUtil::toString(unsigned int number)
{
	CString output;
	output.Format("%d", number);
	return output;
}

CString StringUtil::toString(short number)
{
	CString output;
	output.Format("%d", number);
	return output;
}

CString StringUtil::toString(unsigned short number)
{
	CString output;
	output.Format("%d", number);
	return output;
}

CString StringUtil::toString(double number)
{
	CString output;
	output.Format("%f", number);
	return output;
}

CString StringUtil::toString(bool number)
{
	if (number)
		return CString("true");
	else
		return CString("");
}

CString StringUtil::toString(char character)
{
	CString output;
	output.Format("%c", character);
	return output;
}

CString StringUtil::DuplicateChar(char c, int times)
{
	CString result = "";
	for (int i = 0; i < times; ++i)
		result += c;
	return result;
}

void StringUtil::PadLeft(CString& str, const char c, int length)
{
	if (str.GetLength() > length) {
		str = str.Right(length);
		return;
	}

	str = DuplicateChar(c, length - str.GetLength()) + str;
}

void StringUtil::PadRight(CString& str, const char c, int length)
{
	if (str.GetLength() > length) {
		str = str.Left(length);
		return;
	}

	str = str + DuplicateChar(c, length - str.GetLength());
}

bool matchhere(char *regexp, char *text);
bool matchstar(int c, char *regexp, char *text);
bool match(char *regexp, char *text);

/** 
 * @brief Simple case sensitive regexp matching. Regexp supports '^,'$','.','*'
 * 
 * @param regexp
 * @param text
 * 
 * @return 
 */
bool StringUtil::SimpleRegExMatch(CString regexp, CString text)
{
	char * c_regexp = new char[regexp.GetLength()];
	char * c_text = new char[text.GetLength()];
	bool res = false;
	try {
		c_regexp = strcpy(c_regexp, regexp);
		c_text = strcpy(c_text, text);

		res = match(c_regexp, c_text);
	}
	catch (...)
	{
		delete[] c_regexp;
		delete[] c_text;
		return res;
	}
	delete[] c_regexp;
	delete[] c_text;
	return res;
}

/* match: search for regexp anywhere in text */
static bool match(char *regexp, char *text)
{
	if (regexp[0] == '^')
		return matchhere(regexp+1, text);
	do {    /* must look even if string is empty */
		if (matchhere(regexp, text))
			return true;
	} while (*text++ != '\0');
	return false;
}

/* matchhere: search for regexp at beginning of text */
static bool matchhere(char *regexp, char *text)
{
	if (regexp[0] == '\0')
		return true;
	if (regexp[1] == '*')
		return matchstar(regexp[0], regexp+2, text);

	if (regexp[0] == '$' && regexp[1] == '\0')
		return *text == '\0';
	if (*text!='\0' && (regexp[0]=='.' || regexp[0]==*text))
		return matchhere(regexp+1, text+1);
	return false;
}

/* matchstar: search for c*regexp at beginning of text */
static bool matchstar(int c, char *regexp, char *text)
{
	do {   /* a * matches zero or more instances */
		if (matchhere(regexp, text))
			return true;
	} while (*text != '\0' && (*text++ == c || c == '.'));
	return false;
}

static bool CompareAndSwap(CStringArray& array, int pos)
{
   CString temp;
   int posFirst = pos;
   int posNext = pos + 1;

   if (array.GetAt(posFirst).CompareNoCase(array.GetAt(posNext)) > 0)
   {
      temp = array.GetAt(posFirst);
      array.SetAt(posFirst, array.GetAt(posNext));
      array.SetAt(posNext, temp);
      return true;
   }

   return false;
}

bool StringUtil::Contains(std::vector<CString> list, CString item)
{
	for (int i = 0; i < list.size(); i++)
	{
		if (list[i].CompareNoCase(item) == 0)
		{
			return true;
		}
	}

	return false;
}

void StringUtil::Sort(CStringArray& array)
{
   bool bNotDone = true;

   while (bNotDone)
   {
      bNotDone = false;
      for(int pos = 0; pos < array.GetUpperBound(); pos++)
         bNotDone |= CompareAndSwap(array, pos);
   }
}
