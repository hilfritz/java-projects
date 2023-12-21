package itransport.image.kpe;

import itransport.image.secureFTP;
import java.util.Vector;

// Referenced classes of package itransport.image.kpe:
//            KpeImage, KPELog

public class SecureFTPThread extends Thread
{
    public static class MyThreadGroup extends ThreadGroup
    {

        public void uncaughtException(Thread thread, Throwable throwable)
        {
            KPELog.logString(String.valueOf(String.valueOf((new StringBuffer("Thread ")).append(thread.getName()).append(" died"))));
        }

        public MyThreadGroup(String s)
        {
            super(s);
        }
    }


    private secureFTP webftp[];
    private secureFTP dissftp[];
    String web_type;
    String file_name;
    public static ThreadGroup workerThreads = new MyThreadGroup("Worker Threads");

    public SecureFTPThread(String s)
    {
        super(workerThreads, s);
        webftp = null;
        dissftp = null;
        web_type = null;
        file_name = null;
        if(KpeImage._no_web != 0)
        {
            webftp = new secureFTP[KpeImage._no_web];
        }
        if(KpeImage._no_diss != 0)
        {
            dissftp = new secureFTP[KpeImage._no_diss];
        }
    }

    public void setType(String type)
    {
        web_type = type;
    }

    public void setFileName(String fname)
    {
        file_name = fname;
    }

    public void run()
    {
        if(web_type.equalsIgnoreCase("WEB"))
        {
            for(int i = 0; i < KpeImage._no_web;)
            {
                try
                {
                    if(webftp[i] == null)
                    {
                        logWEBServer(i);
                    }
                    if(webftp[i] != null)
                    {
                        webftp[i].doPut(KpeImage._local_dir, file_name, file_name, true);
                        KPELog.logString("secure FTP success (to web server): ".concat(String.valueOf(String.valueOf(file_name))));
                    }
                    logoutWEBServer(i);
                    continue;
                }
                catch(Exception fe)
                {
                    logoutWEBServer(i);
                    KPELog.logString("secure FTP unsuccess (to web server): ".concat(String.valueOf(String.valueOf(file_name))));
                    KPELog.logString(fe);
                    i++;
                }
            }

        }
        if(web_type.equalsIgnoreCase("DISS"))
        {
            for(int i = 0; i < KpeImage._no_diss;)
            {
                try
                {
                    if(dissftp[i] == null)
                    {
                        logDISSServer(i);
                    }
                    if(dissftp[i] != null)
                    {
                        dissftp[i].doPut(KpeImage._local_dir, file_name, file_name, true);
                        KPELog.logString("secure FTP success (to disse server): ".concat(String.valueOf(String.valueOf(file_name))));
                    }
                    logoutDISSServer(i);
                    continue;
                }
                catch(Exception fe)
                {
                    logoutDISSServer(i);
                    KPELog.logString("secure FTP unsuccess (to disse server): ".concat(String.valueOf(String.valueOf(file_name))));
                    KPELog.logString(fe);
                    i++;
                }
            }

        }
    }

    private void logDISSServer(int i)
    {
        try
        {
            if(dissftp[i] == null)
            {
                dissftp[i] = new secureFTP((String)KpeImage._diss_server_name.elementAt(i), (String)KpeImage._diss_user_name.elementAt(i), (String)KpeImage._diss_password.elementAt(i), KpeImage._ftp_port, KpeImage._remote_diss_dir, true, KpeImage._secureFTP_timeout);
                dissftp[i].logIn();
                KPELog.logString("Login to diss server success");
            }
        }
        catch(Exception e)
        {
            dissftp[i] = null;
            KPELog.logString("Login to diss server unsuccess");
            KPELog.logString(e);
        }
    }

    private void logoutDISSServer(int i)
    {
        try
        {
            if(dissftp[i] != null)
            {
                dissftp[i].logOut();
                dissftp[i] = null;
                KPELog.logString("logout from diss server success");
            }
        }
        catch(Exception e)
        {
            dissftp[i] = null;
            KPELog.logString("logout from diss server unsuccess");
            KPELog.logString(e);
        }
    }

    private void logWEBServer(int i)
    {
        try
        {
            if(webftp[i] == null)
            {
                webftp[i] = new secureFTP((String)KpeImage._web_server_name.elementAt(i), (String)KpeImage._web_user_name.elementAt(i), (String)KpeImage._web_password.elementAt(i), KpeImage._ftp_port, KpeImage._remote_web_dir, true, KpeImage._secureFTP_timeout);
                webftp[i].logIn();
                KPELog.logString("Log in to web server success");
            }
        }
        catch(Exception e)
        {
            webftp[i] = null;
            KPELog.logString("Login to web server unsuccess");
            KPELog.logString(e);
        }
    }

    private void logoutWEBServer(int i)
    {
        try
        {
            if(webftp[i] != null)
            {
                webftp[i].logOut();
                webftp[i] = null;
                KPELog.logString("logout from web server success");
            }
        }
        catch(Exception e)
        {
            webftp[i] = null;
            KPELog.logString("logout from web server unsuccess");
            KPELog.logString(e);
        }
    }

}
