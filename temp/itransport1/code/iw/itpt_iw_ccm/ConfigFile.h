#if !defined(__CONFIG_FILE_H__)
#define __CONFIG_FILE_H__
#include <io.h>
#include <comdef.h>
#include <stdio.h>

class CConfigFile
{
private:
	_bstr_t filename;
	int	    errorCode;

	int freadline(FILE* file, _bstr_t& buffer);

public:
	CConfigFile();
	bool GetTagValue(const char* tag, _bstr_t& buffer);
	bool GetTagValue(const char* tag, char* buffer, int bufferLength);
	int  GetErrorCode();
	bool RemoveTagValue(const char* tag, const char* value);
	bool SetConfigFile(const char* file);
	bool SetTagValue(const char* tag, const char* value);


// Implementation
protected:
};
#endif
