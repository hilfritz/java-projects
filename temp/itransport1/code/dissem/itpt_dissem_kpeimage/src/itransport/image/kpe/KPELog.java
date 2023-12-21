package itransport.image.kpe;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

// Referenced classes of package itransport.image.kpe:
//            KpeImage

public class KPELog
{

    private static PrintWriter _logWriter = null;
    private static SimpleDateFormat _logTime = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss");
    private static boolean _changeFileName = false;

    public KPELog()
    {
    }

    public void KPELog()
    {
    }

    public static void start()
    {
        init();
        Thread d = new Thread() {

            public void run()
            {
                do
                {
                    long sleepTime = KPELog.timeLeftToday();
                    try
                    {
                        Thread.sleep(sleepTime);
                    }
                    catch(InterruptedException interruptedexception) { }
                    KPELog._changeFileName = true;
                } while(true);
            }

        };
        d.start();
    }

    public static void logString(Object msg)
    {
        if(_changeFileName)
        {
            init();
        }
        if(KpeImage._log_flag)
        {
            if(msg instanceof String)
            {
                _logWriter.println(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(_logTime.format(new Date()))))).append(", ").append((String)msg))));
                _logWriter.flush();
                if(KpeImage._screen_output)
                {
                    System.out.println(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(_logTime.format(new Date()))))).append(", ").append((String)msg))));
                }
            } else
            if(msg instanceof Exception)
            {
                ((Exception)msg).printStackTrace(_logWriter);
                _logWriter.flush();
                if(KpeImage._screen_output)
                {
                    ((Exception)msg).printStackTrace();
                }
            }
        }
    }

    private static void init()
    {
        if(_logWriter != null)
        {
            _logWriter.close();
        }
        String fname = getFileName();
        try
        {
            _logWriter = new PrintWriter(new FileWriter(fname, true));
            _changeFileName = false;
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    private static String getFileName()
    {
        Date d = new Date();
        SimpleDateFormat df = new SimpleDateFormat("yyyy_MM_dd");
        String middle = df.format(d);
        return String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(KpeImage._local_dir)))).append("/KPEImage_").append(middle).append(".log")));
    }

    private static long timeLeftToday()
    {
        Calendar cal = Calendar.getInstance();
        int h = cal.get(11);
        int m = cal.get(12);
        int s = cal.get(13);
        int ms = cal.get(14);
        return (long)((((24 - h) * 60 - m) * 60 - s) * 1000 - ms);
    }



}
