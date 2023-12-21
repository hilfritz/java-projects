#include "stdafx.h"
#include "ConfigFile.h"

#define	NO_ERRORS			0
#define	FILE_NOT_FOUND		1
#define	CANNOT_CREATE_FILE	2
#define	CANNOT_RENAME_FILE	3
#define	CANNOT_DELETE_FILE	4
#define	CANNOT_CLOSE_FILE	5
#define	TAG_NOT_FOUND		6
#define	WRONG_FORMAT		7
#define	BUFFER_OVERFLOW		8

CConfigFile::CConfigFile()
{
	errorCode = NO_ERRORS;
}

int CConfigFile::freadline(FILE* file, _bstr_t& buffer)
{
	char character[2] = " ";

	buffer = "";

	while (!feof(file))
	{
		character[0] = fgetc(file);

		if (character[0] == '\r')
		{
			printf("Found return\n");
		}
		else if (character[0] == '\n')
		{
			break;
		}
		else if (character[0] != EOF)
		{
			buffer = buffer + character;
		}
	}
	return buffer.length();
}

bool CConfigFile::SetConfigFile(const char* file)
{
	FILE *configFile;

	if ((configFile = fopen(file, "r")) == NULL)
	{
		if ((configFile = fopen(file, "w")) == NULL)
		{
			errorCode = CANNOT_CREATE_FILE;
			filename = "";
			return false;
		}
	}

	if (fclose(configFile) != 0)
	{
		printf("Cannot close file\n");
		if (errorCode == NO_ERRORS)
		{
			errorCode = CANNOT_CLOSE_FILE;
		}
		return false;
	}

	filename = file;
	return true;
}

bool CConfigFile::GetTagValue(const char* tag, _bstr_t& buffer)
{
	FILE *configFile;
	bool bFound = false;

	buffer = "";

	errorCode = NO_ERRORS;
	
	if ((configFile = fopen(filename, "r")) == NULL)
	{
		errorCode = FILE_NOT_FOUND;
		return false;
	}

	while (!feof(configFile))
	{
		if (freadline(configFile, buffer) != 0)
		{
			if (_stricmp((char*)buffer,tag) == 0)
			{
				if (freadline(configFile, buffer) != 0)
				{
					bFound = true;
					break;
				}
				else
				{
					printf("Error in the format of the configure file\n");
					errorCode = WRONG_FORMAT;
					bFound = false;
					break;
				}
			}
		}
	}

	if (!bFound && errorCode == NO_ERRORS) 
	{
		errorCode = TAG_NOT_FOUND;
	}

	if (fclose(configFile) != 0)
	{
		printf("Cannot close file\n");
		if (errorCode == NO_ERRORS)
		{
			errorCode = CANNOT_CLOSE_FILE;
		}
		return false;
	}

	return bFound;
}

bool CConfigFile::GetTagValue(const char* tag, char* buffer, int bufferLength)
{
	_bstr_t tempBuffer;
	bool result;

	result = GetTagValue(tag, tempBuffer);

	if (result)
	{
		if ((int)tempBuffer.length() >= bufferLength)
		{
			errorCode = BUFFER_OVERFLOW;
			strcpy(buffer, "");
			return false;
		}
		else
		{
			strcpy(buffer, (char*)tempBuffer);
		}
	}
	else
	{
		strcpy(buffer, "");
	}
	return result;
}

bool CConfigFile::RemoveTagValue(const char* tag, const char* value)
{
	FILE *oldConfigFile, *newConfigFile;
	_bstr_t buffer;

	errorCode = NO_ERRORS;

	if (rename(filename, "tmp") != 0)
	{
		printf("Cannot rename filename\n");
		errorCode = CANNOT_RENAME_FILE;
		return false;
	}

	if ((oldConfigFile = fopen("tmp", "r")) == NULL)
	{
		errorCode = FILE_NOT_FOUND;
		return false;
	}

	if ((newConfigFile = fopen(filename, "w")) == NULL)
	{
		errorCode = CANNOT_CREATE_FILE;
		return false;
	}

	while (!feof(oldConfigFile))
	{
		freadline(oldConfigFile, buffer);

		if (_stricmp(buffer,tag) != 0)
		{
			fprintf(newConfigFile, "%s\n", buffer);
		}
		else
		{
			if (freadline(oldConfigFile, buffer) == 0)
			{
				printf("Error in the format of the configure file\n");
				errorCode = WRONG_FORMAT;
				break;
			}
		}
	}
	
	if (_fcloseall() != 2)
	{
		errorCode = CANNOT_CLOSE_FILE;
		return false;
	}

	if (remove("tmp") != 0)
	{
		errorCode = CANNOT_DELETE_FILE;
		printf("Cannot delete file\n");
		return false;
	}

	if (errorCode == NO_ERRORS)
	{
		return true;
	}
	else 
	{
		return false;
	}
}

bool CConfigFile::SetTagValue(const char* tag, const char* value)
{
	FILE *oldConfigFile, *newConfigFile;
	_bstr_t buffer;
	char uniqueName[] = "TAPXXXXXX";
	bool emptyFile = false, valueSet = false;

	errorCode = NO_ERRORS;
	if ((strcmp(tag,"") == 0) || (strcmp(value, "") == 0))
	{
		return false;
	}

	if(_mktemp(uniqueName) == NULL)
	{
         printf("Problem finding a unique filename\n");
		 return false;
	}

	if (rename(filename, uniqueName) != 0)
	{
		printf("Cannot rename filename\n");
		errorCode = CANNOT_RENAME_FILE;
		return false;
	}

	if ((oldConfigFile = fopen(uniqueName, "r")) == NULL)
	{
		errorCode = FILE_NOT_FOUND;
		return false;
	}

	if ((newConfigFile = fopen(filename, "w")) == NULL)
	{
		errorCode = CANNOT_CREATE_FILE;
		return false;
	}

	if (!feof(oldConfigFile) && freadline(oldConfigFile, buffer) == 0)
	{
		emptyFile = true;
	}

	while (!feof(oldConfigFile) || buffer.length() != 0)
	{
		fprintf(newConfigFile, "%s", (char*)buffer);

		if (_stricmp((char*)buffer,tag) == 0)
		{
			if (freadline(oldConfigFile, buffer) != 0 ) 
			{
				fprintf(newConfigFile, "\n%s", value);
				valueSet = true;
			}
			else
			{
				printf("Error in the format of the configure file\n");
				errorCode = WRONG_FORMAT;
				break;
			}
		}

		if (!feof(oldConfigFile))
		{
			fprintf(newConfigFile, "\n");
		}

		freadline(oldConfigFile, buffer);
	}

	if (!valueSet && errorCode == NO_ERRORS)
	{
		if (!emptyFile)
		{
			fprintf(newConfigFile, "\n\n");
		}
		fprintf(newConfigFile, "%s\n%s", tag, value);
	}

	if (fclose(oldConfigFile) != 0 || fclose(newConfigFile) != 0)
	{
		errorCode = CANNOT_CLOSE_FILE;
		return false;
	}
   
	if (remove(uniqueName) != 0)
	{
		errorCode = CANNOT_DELETE_FILE;
		printf("Cannot delete file\n");
		return false;
	}

	if (errorCode == NO_ERRORS)
	{
		return true;
	}
	else 
	{
		return false;
	}
}

int CConfigFile::GetErrorCode()
{
	return errorCode;
}
