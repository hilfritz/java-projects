package itransport.image;

import java.io.PrintStream;

public class pasvFTP
{

    public static void main(String args[])
    {
        if(args.length < 7)
        {
            System.out.println("Usage error");
            System.out.println("Usage: itransport.image.pasvFTP host_name, user_id, pass_word, local_dir, remote" +
"_dir, file_type, file_name, passiveFTP_timeout"
);
            System.exit(1);
        }
        pasvFTP app = new pasvFTP();
        app.doFTP(args[0], args[1], args[2], args[3], args[4], args[5], args[6], Integer.parseInt(args[7]));
    }

    public pasvFTP()
    {
    }

    public void doFTP(String hostname, String userid, String passwd, String local_dir, String remote_dir, String file_type, String file_name, 
            int passiveFTP_timeout)
    {
        doFTP(hostname, userid, passwd, local_dir, remote_dir, file_type, file_name, file_name, passiveFTP_timeout);
    }

    public void doFTP(String hostname, String userid, String passwd, String local_dir, String remote_dir, String file_type, String file_name, 
            String new_file_name, int passiveFTP_timeout)
    {
        Runtime rt = null;
        Process pro = null;
        try
        {
            rt = Runtime.getRuntime();
            String cm[] = new String[10];
            cm[0] = "perl";
            cm[1] = "c:/project/itransport/jar/pasvftp.pl";
            cm[2] = hostname;
            cm[3] = userid;
            cm[4] = passwd;
            cm[5] = local_dir;
            cm[6] = remote_dir;
            cm[7] = file_type;
            cm[8] = file_name;
            cm[9] = new_file_name;
            pro = rt.exec(cm);
            Thread.sleep(passiveFTP_timeout);
            pro.destroy();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            pro = null;
            rt = null;
        }
    }
}
