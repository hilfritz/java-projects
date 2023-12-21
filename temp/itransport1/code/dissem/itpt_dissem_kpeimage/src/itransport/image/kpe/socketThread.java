package itransport.image.kpe;

import itransport.image.deleteFile;
import itransport.image.pasvFTP;
import java.io.*;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Calendar;

// Referenced classes of package itransport.image.kpe:
//            SecureFTPThread, KPELog, KpeImage

public class socketThread
    implements Runnable
{

    private Socket _client;
    private String _hostName;
    private BufferedReader _in;
    private PrintWriter _out;
    private int _timeOutCount;
    private boolean _flag;
    private int _noWeb;
    private int _noDiss;
    private int noClident;

    public socketThread(Socket so, String hostname, int no_web, int no_diss, int no_of_client)
    {
        _timeOutCount = 0;
        _flag = true;
        _noWeb = 0;
        _noDiss = 0;
        noClident = 0;
        _client = so;
        _hostName = hostname;
        _noWeb = no_web;
        _noDiss = no_diss;
        noClident = no_of_client;
        try
        {
            _in = new BufferedReader(new InputStreamReader(_client.getInputStream()));
            _out = new PrintWriter(_client.getOutputStream());
            KPELog.logString("new thread is ready to start");
        }
        catch(Exception e)
        {
            KPELog.logString(e);
            close();
        }
    }

    public void start()
    {
        Thread d = new Thread(this);
        d.start();
    }

    public void run()
    {
        String inLine = null;
        String temp = null;
        KPELog.logString(String.valueOf(String.valueOf((new StringBuffer("socket for ")).append(_hostName).append(" is ready"))));
        temp = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(getTime())))).append("|I01|").append(_hostName).append("|\n")));
        _out.print(temp);
        if(_out.checkError())
        {
            close();
        } else
        {
            KPELog.logString("<--".concat(String.valueOf(String.valueOf(temp))));
        }
        while(_flag) 
        {
            try
            {
                inLine = _in.readLine();
                KPELog.logString("-->".concat(String.valueOf(String.valueOf(inLine))));
                if(inLine == null)
                {
                    close();
                } else
                {
                    _timeOutCount = 0;
                    process(inLine);
                }
            }
            catch(InterruptedIOException tm)
            {
                if(_timeOutCount == 0)
                {
                    temp = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(getTime())))).append("|I01|").append(_hostName).append("|\n")));
                    _out.print(temp);
                    if(_out.checkError())
                    {
                        close();
                    } else
                    {
                        KPELog.logString("<--".concat(String.valueOf(String.valueOf(temp))));
                    }
                    _timeOutCount++;
                } else
                {
                    close();
                }
            }
            catch(Exception e)
            {
                KPELog.logString(e);
                close();
            }
        }
    }

    private void process(String str)
    {
        String temp = str.substring(20, 23);
        if(str.length() < 23)
        {
            return;
        }
        if(!temp.equals("K01"))
        {
            if(temp.equals("K02"))
            {
                processK02(str);
            } else
            if(temp.equals("K03"))
            {
                processK03(str);
            }
        }
    }

    private void processK02(String str)
    {
        String temp = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(str.substring(0, 20))))).append("I02").append(str.substring(23)).append("\n")));
        _out.print(temp);
        if(_out.checkError())
        {
            close();
        } else
        {
            KPELog.logString("<--".concat(String.valueOf(String.valueOf(temp))));
        }
    }

    private void processK03(String str)
    {
        pasvFTP ftpapp = null;
        try
        {
            String file_name = str.substring(str.indexOf("|", str.indexOf(_hostName)) + 1, str.length() - 1);
            int camId = 1000 + Integer.parseInt(file_name.substring(0, file_name.indexOf(".") - 4));
            String new_file_name = String.valueOf(String.valueOf((new StringBuffer("")).append(camId).append(file_name.substring(file_name.indexOf(".") - 4))));
            ftpapp = new pasvFTP();
            ftpapp.doFTP(_hostName, KpeImage._user_name, KpeImage._password, KpeImage._local_dir, KpeImage._remote_dir, "binary", file_name, new_file_name, KpeImage._passiveFTP_timeout);
            KPELog.logString("finished FTP file ".concat(String.valueOf(String.valueOf(new_file_name))));
            file_name = new_file_name;
            String temp = String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(getTime())))).append("|I03").append(str.substring(23)).append("\n")));
            _out.print(temp);
            if(_out.checkError())
            {
                close();
            } else
            {
                KPELog.logString("<--".concat(String.valueOf(String.valueOf(temp))));
            }
            boolean flag = deleteFile.deleteImage(KpeImage._local_dir, file_name);
            if(flag)
            {
                KPELog.logString("pasiveFTP success: ".concat(String.valueOf(String.valueOf(file_name))));
                if(KpeImage._no_web > 0)
                {
                    SecureFTPThread t = new SecureFTPThread(file_name.substring(0, file_name.indexOf(".")));
                    t.setType("WEB");
                    t.setFileName(file_name);
                    t.start();
                }
                if(KpeImage._no_diss > 0)
                {
                    SecureFTPThread t = new SecureFTPThread(file_name.substring(0, file_name.indexOf(".")));
                    t.setType("DISS");
                    t.setFileName(file_name);
                    t.start();
                }
            }
        }
        catch(Exception e)
        {
            KPELog.logString(e);
        }
    }

    private String getTime()
    {
        SimpleDateFormat simpleDate = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        return simpleDate.format(Calendar.getInstance().getTime());
    }

    private void close()
    {
        if(_in != null)
        {
            try
            {
                _in.close();
            }
            catch(Exception exception) { }
            _in = null;
        }
        if(_out != null)
        {
            try
            {
                _out.close();
            }
            catch(Exception exception1) { }
            _out = null;
        }
        try
        {
            _client.close();
        }
        catch(Exception exception2) { }
        KPELog.logString(String.valueOf(String.valueOf((new StringBuffer("socket ")).append(_hostName).append(" is closed"))));
        if(noClident == 1)
        {
            KpeImage._Client1_status = false;
        } else
        if(noClident == 2)
        {
            KpeImage._Client2_status = false;
        }
        _flag = false;
    }
}
