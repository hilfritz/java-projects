// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:26 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   ImageSvc.java

package itransport.tim.diss.imagebean;

import java.io.*;
import java.util.*;

// Referenced classes of package itransport.tim.diss.imagebean:
//            EMASCamera, ImageInfo

public class ImageSvc
{

    private EMASCamera mCamera_[];
    private int mNoAYECamera_;
    private int mNoBKECamera_;
    private int mNoCTECamera_;
    private int mNoECPCamera_;
    private int mNoKJECamera_;
    private int mNoPIECamera_;
    private int mNoSLECamera_;
    private int mNoTPECamera_;
    private int mNoCKPTCamera_;
    private ImageInfo mImages_[];
    private int mNoImageAvailable_;
    private String mExpressway_;

    public ImageSvc()
    {
        mNoAYECamera_ = 0;
        mNoBKECamera_ = 0;
        mNoCTECamera_ = 0;
        mNoECPCamera_ = 0;
        mNoKJECamera_ = 0;
        mNoPIECamera_ = 0;
        mNoSLECamera_ = 0;
        mNoTPECamera_ = 0;
        mNoCKPTCamera_ = 0;
        mNoImageAvailable_ = 0;
        mExpressway_ = "";
    }

    public void setExpressway(String road)
    {
        mExpressway_ = road;
    }

    public ImageInfo[] getImages()
    {
        return mImages_;
    }

    public int getNoImageAvailable()
    {
        return mNoImageAvailable_;
    }

    public void setNoImageAvailable(int number)
    {
        mNoImageAvailable_ = number;
    }

    public void loadConfiguration(String cfgFile)
    {
        int nSize = 0;
        String loc = "";
        String id = "";
        String input = "";
        String token = "";
        try
        {
            BufferedReader br = new BufferedReader(new FileReader(cfgFile));
            input = br.readLine();
            StringTokenizer stoken = new StringTokenizer(input, "|");
            token = stoken.nextToken();
            nSize = Integer.parseInt(token);
            mCamera_ = new EMASCamera[nSize];
            mNoAYECamera_ = Integer.parseInt(stoken.nextToken());
            mNoBKECamera_ = Integer.parseInt(stoken.nextToken());
            mNoCTECamera_ = Integer.parseInt(stoken.nextToken());
            mNoECPCamera_ = Integer.parseInt(stoken.nextToken());
            mNoKJECamera_ = Integer.parseInt(stoken.nextToken());
            mNoPIECamera_ = Integer.parseInt(stoken.nextToken());
            mNoSLECamera_ = Integer.parseInt(stoken.nextToken());
            mNoTPECamera_ = Integer.parseInt(stoken.nextToken());
            mNoCKPTCamera_ = Integer.parseInt(stoken.nextToken());
            int i = 0;
            do
            {
                if(i >= nSize)
                    break;
                input = br.readLine();
                if(input == null || input.equals(""))
                    break;
                stoken = new StringTokenizer(input, "|");
                loc = stoken.nextToken();
                id = stoken.nextToken();
                mCamera_[i] = new EMASCamera(loc, id);
                i++;
            } while(true);
            br.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
            System.exit(1);
        }
        System.out.println("ImageInfo: Loading configuration data file completed");
    }

    public void searchFile(String directory)
    {
        int nSize = 0;
        int startpt = 0;
        int newTime = 0;
        int oldTime = 0;
        int newHour = 0;
        int oldHour = 0;
        int tmp = 0;
        boolean existF = false;
        File localFileList = new File(directory);
        String filenames[] = localFileList.list();
        if(mExpressway_.equals("AYE"))
        {
            startpt = 0;
            nSize = mNoAYECamera_;
        } else
        if(mExpressway_.equals("BKE"))
        {
            startpt = mNoAYECamera_;
            nSize = mNoBKECamera_;
        } else
        if(mExpressway_.equals("CTE"))
        {
            startpt = mNoAYECamera_ + mNoBKECamera_;
            nSize = mNoCTECamera_;
        } else
        if(mExpressway_.equals("ECP"))
        {
            startpt = mNoAYECamera_ + mNoBKECamera_ + mNoCTECamera_;
            nSize = mNoECPCamera_;
        } else
        if(mExpressway_.equals("KJE"))
        {
            startpt = mNoAYECamera_ + mNoBKECamera_ + mNoCTECamera_ + mNoECPCamera_;
            nSize = mNoKJECamera_;
        } else
        if(mExpressway_.equals("PIE"))
        {
            startpt = mNoAYECamera_ + mNoBKECamera_ + mNoCTECamera_ + mNoECPCamera_ + mNoKJECamera_;
            nSize = mNoPIECamera_;
        } else
        if(mExpressway_.equals("SLE"))
        {
            startpt = mNoAYECamera_ + mNoBKECamera_ + mNoCTECamera_ + mNoECPCamera_ + mNoKJECamera_ + mNoPIECamera_;
            nSize = mNoSLECamera_;
        } else
        if(mExpressway_.equals("TPE"))
        {
            startpt = mNoAYECamera_ + mNoBKECamera_ + mNoCTECamera_ + mNoECPCamera_ + mNoKJECamera_ + mNoPIECamera_ + mNoSLECamera_;
            nSize = mNoTPECamera_;
        } else
        if(mExpressway_.equals("Checkpoint"))
        {
            startpt = mNoAYECamera_ + mNoBKECamera_ + mNoCTECamera_ + mNoECPCamera_ + mNoKJECamera_ + mNoPIECamera_ + mNoSLECamera_ + mNoTPECamera_;
            nSize = mNoCKPTCamera_;
        }
        if(nSize == 0)
        {
            mImages_ = null;
            return;
        }
        mImages_ = new ImageInfo[nSize];
        int i = 0;
        int j = 0;
        for(; i < filenames.length; i++)
        {
            if(!filenames[i].endsWith(".jpg"))
                continue;
            for(int index = startpt; index < startpt + nSize; index++)
            {
                if(!filenames[i].substring(0, 4).equals(mCamera_[index].getCameraID()))
                    continue;
                for(int k = 0; k < mNoImageAvailable_; k++)
                {
                    if(!mImages_[k].getCameraID().equals(mCamera_[index].getCameraID()))
                        continue;
                    existF = true;
                    oldTime = newTime = oldHour = newHour = 0;
                    oldTime = Integer.parseInt(mImages_[k].getTimeStamp());
                    newTime = Integer.parseInt(filenames[i].substring(4, 8));
                    oldHour = oldTime / 100;
                    newHour = newTime / 100;
                    if(oldHour == 23 && newHour == 0)
                        newTime += 2400;
                    if(oldTime >= newTime)
                        continue;
                    System.out.println(String.valueOf(String.valueOf((new StringBuffer("duplicate Camera image found. New image time:")).append(newTime).append(" old imagetime: ").append(oldTime))));
                    if(oldHour == 0 && newHour == 23)
                        continue;
                    mImages_[k] = new ImageInfo(mCamera_[index].getCameraID(), mCamera_[index].getLocation(), filenames[i].substring(4, 8), filenames[i]);
                    break;
                }

                if(!existF)
                {
                    System.out.println("new Camera found");
                    mImages_[j] = new ImageInfo(mCamera_[index].getCameraID(), mCamera_[index].getLocation(), filenames[i].substring(4, 8), filenames[i]);
                    System.out.println("ImageInfo: Image filename:".concat(String.valueOf(String.valueOf(mImages_[j].getFilename()))));
                    mNoImageAvailable_++;
                    j++;
                    break;
                }
                existF = false;
            }

        }

        System.out.println("ImageInfo: Loading image files completed");
    }

    public static void main(String args[])
    {
        String mExpressway_ = args[0];
        System.out.println("Expressway: ".concat(String.valueOf(String.valueOf(mExpressway_))));
        SimpleTimeZone stz = new SimpleTimeZone(0x1b77400, "SGT");
        TimeZone.setDefault(stz);
        ImageSvc cam = new ImageSvc();
        cam.setExpressway(mExpressway_);
        cam.loadConfiguration("/usr/local/tomcat4124/webapps/Dissem/EMASCamera.dat");
        cam.searchFile("/usr/local/tomcat4124/webapps/Dissem/images");
        ImageInfo temp[] = cam.getImages();
        try
        {
            System.out.println("First Image timestamp: ".concat(String.valueOf(String.valueOf(temp[0].getTimeStamp()))));
        }
        catch(NullPointerException nullptE)
        {
            temp = null;
        }
        catch(Exception E)
        {
            temp = null;
        }
        if(temp == null)
            return;
        System.out.println("image length:".concat(String.valueOf(String.valueOf(temp.length))));
        if(temp.length != 0)
        {
            for(int k = 0; k < cam.getNoImageAvailable(); k++)
            {
                System.out.println("image getFilename():".concat(String.valueOf(String.valueOf(temp[k].getFilename()))));
                System.out.println("image location():".concat(String.valueOf(String.valueOf(temp[k].getLocation()))));
                System.out.println("image time():".concat(String.valueOf(String.valueOf(temp[k].getTimeStamp()))));
            }

        }
    }
}