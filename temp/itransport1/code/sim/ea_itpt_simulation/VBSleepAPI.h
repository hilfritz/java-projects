long WINAPI ConnectServer(char *server, char *port);
void WINAPI DisConServer(); 
long WINAPI SendToServer(char *buff); 
long WINAPI RecvFromServer(char *buff,int len); 
