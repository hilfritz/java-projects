package itransport.image.kpe;

import com.glub.secureftp.bean.SSLFTP;
import java.io.FileInputStream;
import java.io.PrintStream;
import java.net.*;
import java.util.*;

// Referenced classes of package itransport.image.kpe:
//            JCU, socketThread, KPELog

public class KpeImage
{

    private int _port;
    private String _client1_name;
    private String _client2_name;
    protected static String _user_name;
    protected static String _password;
    protected static int _time_out;
    protected static int _no_web;
    protected static int _no_diss;
    protected static Vector _web_server_name = new Vector();
    protected static Vector _web_user_name = new Vector();
    protected static Vector _web_password = new Vector();
    protected static Vector _diss_server_name = new Vector();
    protected static Vector _diss_user_name = new Vector();
    protected static Vector _diss_password = new Vector();
    protected static int _ftp_port;
    protected static String _remote_dir;
    protected static String _remote_web_dir;
    protected static String _remote_diss_dir;
    protected static String _local_dir;
    protected static String _log_dir;
    protected static boolean _log_flag;
    protected static int _passiveFTP_timeout;
    protected static int _secureFTP_timeout;
    protected static boolean _screen_output;
    protected static boolean _Client1_status = false;
    protected static boolean _Client2_status = false;

    public static void main(String args[])
    {
//        if(args.length < 1)
//        {
//            System.err.println("Usage Error");
//            System.err.println("Usage: java itransport.image.kpe.KpeImage kpe_webcam.properties");
//            System.exit(1);
//        }
        SimpleTimeZone stz = new SimpleTimeZone(0x1b77400, "SGT");
        TimeZone.setDefault(stz);
        KpeImage imgServer = new KpeImage("C:/workspaces/lta.rp147/itpt_rims_KPEImage/data/kpe_webcam.properties");
        KPELog.start();
        KPELog.logString("Restarted");
        KPELog.logString("Waiting for socket client to connect");
        imgServer.toRun();
    }

    public KpeImage(String file_name)
    {
        try
        {
            Properties pp = new Properties();
            FileInputStream fis = new FileInputStream(file_name);
            pp.load(fis);
            fis.close();
            JCU mJcu = new JCU();
            _client1_name = pp.getProperty("client1_name");
            System.out.println("Client1 name:".concat(String.valueOf(String.valueOf(_client1_name))));
            _client2_name = pp.getProperty("client2_name");
            System.out.println("Client2 name:".concat(String.valueOf(String.valueOf(_client2_name))));
            _port = Integer.parseInt(pp.getProperty("port"));
            System.out.println("Socket port:".concat(String.valueOf(String.valueOf(_port))));
            _user_name = pp.getProperty("user_name");
            System.out.println("FPT user name:".concat(String.valueOf(String.valueOf(_user_name))));
            _password = mJcu.decrypt(pp.getProperty("password"));
            _no_web = Integer.parseInt(pp.getProperty("no_web"));
            for(int i = 0; i < _no_web; i++)
            {
                _web_server_name.add(pp.getProperty(String.valueOf(String.valueOf((new StringBuffer("web")).append(i).append("_server_name")))));
                _web_user_name.add(pp.getProperty(String.valueOf(String.valueOf((new StringBuffer("web")).append(i).append("_user_name")))));
                _web_password.add(mJcu.decrypt(pp.getProperty(String.valueOf(String.valueOf((new StringBuffer("web")).append(i).append("_password"))))));
            }

            _no_diss = Integer.parseInt(pp.getProperty("no_diss"));
            for(int i = 0; i < _no_diss; i++)
            {
                _diss_server_name.add(pp.getProperty(String.valueOf(String.valueOf((new StringBuffer("diss")).append(i).append("_server_name")))));
                _diss_user_name.add(pp.getProperty(String.valueOf(String.valueOf((new StringBuffer("diss")).append(i).append("_user_name")))));
                _diss_password.add(mJcu.decrypt(pp.getProperty(String.valueOf(String.valueOf((new StringBuffer("diss")).append(i).append("_password"))))));
            }

            _time_out = Integer.parseInt(pp.getProperty("time_out")) * 1000;
            _ftp_port = Integer.parseInt(pp.getProperty("ftp_port"));
            _remote_dir = pp.getProperty("webcam_dir");
            _remote_web_dir = pp.getProperty("web_dir");
            _remote_diss_dir = pp.getProperty("diss_dir");
            _local_dir = pp.getProperty("local_dir");
            _log_dir = pp.getProperty("log_dir");
            String temp = pp.getProperty("log_flag");
            if(temp.equalsIgnoreCase("Y") || temp.equalsIgnoreCase("TRUE"))
            {
                _log_flag = true;
            } else
            {
                _log_flag = false;
            }
            temp = pp.getProperty("screen_output");
            if(temp.equalsIgnoreCase("Y") || temp.equalsIgnoreCase("TRUE"))
            {
                _screen_output = true;
            } else
            {
                _screen_output = false;
            }
            _passiveFTP_timeout = Integer.parseInt(pp.getProperty("passive_ftp_timeout")) * 1000;
            System.out.println("passive FTP timeout in milli-seconds: ".concat(String.valueOf(String.valueOf(_passiveFTP_timeout))));
            _secureFTP_timeout = Integer.parseInt(pp.getProperty("secure_ftp_timeout"));
            System.out.println("secure FTP timeot in seconds: ".concat(String.valueOf(String.valueOf(_secureFTP_timeout))));
            SSLFTP.preSeed();
        }
        catch(Exception e)
        {
            System.err.println("failure during EMASClientThread constructor");
            e.printStackTrace();
            System.exit(1);
        }
    }

    public void toRun()
    {
        String hostName = null;
        try
        {
            ServerSocket s = new ServerSocket(_port);
            do
            {
                KPELog.logString("in while loop");
                Socket imgClient = s.accept();
                hostName = imgClient.getInetAddress().toString();
                KPELog.logString("Connected host name:".concat(String.valueOf(String.valueOf(hostName))));
                hostName = hostName.substring(hostName.indexOf("/") + 1);
                KPELog.logString("Processed host name:".concat(String.valueOf(String.valueOf(hostName))));
                if(hostName.equals(_client1_name))
                {
                    if(!_Client1_status)
                    {
                        _Client1_status = true;
                        imgClient.setSoTimeout(_time_out);
                        KPELog.logString("will start a new thread");
                        KPELog.logString("client host name:".concat(String.valueOf(String.valueOf(hostName))));
                        socketThread t = new socketThread(imgClient, hostName, _no_web, _no_diss, 1);
                        t.start();
                    } else
                    {
                        KPELog.logString(String.valueOf(String.valueOf(hostName)).concat(" already connected"));
                    }
                } else
                if(hostName.equals(_client2_name))
                {
                    if(!_Client2_status)
                    {
                        _Client2_status = true;
                        imgClient.setSoTimeout(_time_out);
                        KPELog.logString("will start a new thread");
                        KPELog.logString("client host name:".concat(String.valueOf(String.valueOf(hostName))));
                        socketThread t = new socketThread(imgClient, hostName, _no_web, _no_diss, 2);
                        t.start();
                    } else
                    {
                        KPELog.logString(String.valueOf(String.valueOf(hostName)).concat(" already connected"));
                    }
                }
            } while(true);
        }
        catch(Exception e)
        {
            KPELog.logString(e);
        }
    }

}
