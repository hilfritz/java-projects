#ifndef CGDATA_H
#define CGDATA_H

#define UNAME_LEN      20 
#define PWD_LEN        11 

struct emp_info 
{ 
    char     emp_name[UNAME_LEN]; 
    float      salary; 
	emp_info* next;
}; 

int sql_error(char *msg);
int readData(emp_info** data);
void freeData(emp_info* data);
void printData(emp_info* data);
int connectToDB(char* username,char* password, char* datasid);

#endif
