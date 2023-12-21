// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   PasswordProcess.java

package itransport.tim.diss.mysqlbean;

public class PasswordProcess
{

    private static byte shift = 60;
    private static byte mode = 120;

    public PasswordProcess()
    {
    }

    public static String encrypt(String value)
    {
        String ret = "";
        char abc = ' ';
        try
        {
            byte mCode[] = value.getBytes();
            for(int i = 0; i < mCode.length; i++)
            {
                mCode[i] = (byte)((mCode[i] + shift) % mode);
                abc = (char)mCode[i];
                ret = String.valueOf(ret) + String.valueOf(abc);
            }

            ret = String.valueOf(String.valueOf((new StringBuffer("9(&1")).append(ret).append("==")));
        }
        catch(Exception e)
        {
            ret = null;
        }
        return ret;
    }

    public static String decrypt(String value)
    {
        String ret = "";
        char abc = ' ';
        try
        {
            value = value.substring(4);
            value = value.substring(0, value.length() - 2);
            byte mCode[] = value.getBytes();
            for(int i = 0; i < mCode.length; i++)
            {
                mCode[i] = (byte)((mCode[i] + shift) % mode);
                abc = (char)mCode[i];
                ret = String.valueOf(ret) + String.valueOf(abc);
            }

        }
        catch(Exception e)
        {
            ret = null;
        }
        return ret;
    }

    public static void main(String args[])
        throws Exception
    {
        String password = args[0];
        String passwordEnc = encrypt(password);
        String passwordDec = decrypt(passwordEnc);
        System.out.println("Plain Text : ".concat(String.valueOf(String.valueOf(password))));
        System.out.println("Decrypted : ".concat(String.valueOf(String.valueOf(decrypt(args[1])))));
        System.out.println("Encrypted : ".concat(String.valueOf(String.valueOf(passwordEnc))));
        System.out.println("Decrypted : ".concat(String.valueOf(String.valueOf(passwordDec))));
    }

}