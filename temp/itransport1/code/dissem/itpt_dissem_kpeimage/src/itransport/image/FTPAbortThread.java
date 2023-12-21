package itransport.image;

import com.glub.secureftp.bean.*;

class FTPAbortThread extends Thread
{

    private FTP ftp;
    private FTPAbortableTransfer abortTransfer;
    private int timeout;
    private boolean flag;

    public FTPAbortThread(FTP ftp, FTPAbortableTransfer abortTransfer, int timeout)
    {
        this.ftp = null;
        this.abortTransfer = null;
        flag = true;
        this.ftp = ftp;
        this.abortTransfer = abortTransfer;
        this.timeout = timeout;
    }

    public void setFlag(boolean flag)
    {
        this.flag = flag;
    }

    public void run()
    {
        for(int i = 0; i < timeout; i++)
        {
            try
            {
                Thread.sleep(1000L);
            }
            catch(Exception exception) { }
            if(!flag)
            {
                i = timeout;
            }
        }

        try
        {
            if(flag)
            {
                ftp.abort(abortTransfer);
            }
        }
        catch(FTPException fe)
        {
            fe.printStackTrace();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
