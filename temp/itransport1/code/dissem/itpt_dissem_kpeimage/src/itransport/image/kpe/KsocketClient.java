package itransport.image.kpe;

import java.io.*;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class KsocketClient
{

    public KsocketClient()
    {
    }

    public static void main(String args[])
    {
        int timeoutCount = 0;
        String temp1 = null;
        String hostname = null;
        boolean first_time = true;
        try
        {
            SimpleDateFormat simpleDate = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
            Socket s = new Socket(args[0], Integer.parseInt(args[1]));
            System.out.println("socket client created");
            s.setSoTimeout(45000);
            System.out.println("after set timeout");
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            do
            {
                try
                {
                    String temp;
                    for(; first_time; first_time = false)
                    {
                        temp1 = in.readLine();
                        timeoutCount = 0;
                        System.out.println("<--".concat(String.valueOf(String.valueOf(temp1))));
                        hostname = temp1.substring(24, temp1.length() - 1);
                        String datestr = simpleDate.format(Calendar.getInstance().getTime());
                        out.println(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(datestr)))).append("|K01").append(temp1.substring(23)))));
                        System.out.println(String.valueOf(String.valueOf((new StringBuffer("-->")).append(datestr).append("|K01").append(temp1.substring(23)))));
                        datestr = simpleDate.format(Calendar.getInstance().getTime());
                        out.println(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(datestr)))).append("|K03|").append(hostname).append("|11438.jpg|"))));
                        System.out.println(String.valueOf(String.valueOf((new StringBuffer("-->")).append(datestr).append("|K03|").append(hostname).append("|11438.jpg|"))));
                        temp = in.readLine();
                        System.out.println("<--".concat(String.valueOf(String.valueOf(temp))));
                        out.println(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(datestr)))).append("|K03|").append(hostname).append("|21438.jpg|"))));
                        System.out.println(String.valueOf(String.valueOf((new StringBuffer("-->")).append(datestr).append("|K03|").append(hostname).append("|21438.jpg|"))));
                        temp = in.readLine();
                        System.out.println("<--".concat(String.valueOf(String.valueOf(temp))));
                        out.println(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(datestr)))).append("|K03|").append(hostname).append("|31438.jpg|"))));
                        System.out.println(String.valueOf(String.valueOf((new StringBuffer("-->")).append(datestr).append("|K03|").append(hostname).append("|31438.jpg|"))));
                        temp = in.readLine();
                        System.out.println("<--".concat(String.valueOf(String.valueOf(temp))));
                        out.println(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(datestr)))).append("|K03|").append(hostname).append("|41438.jpg|"))));
                        System.out.println(String.valueOf(String.valueOf((new StringBuffer("-->")).append(datestr).append("|K03|").append(hostname).append("|41438.jpg|"))));
                        temp = in.readLine();
                        System.out.println("<--".concat(String.valueOf(String.valueOf(temp))));
                        out.println(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(datestr)))).append("|K03|").append(hostname).append("|51438.jpg|"))));
                        System.out.println(String.valueOf(String.valueOf((new StringBuffer("-->")).append(datestr).append("|K03|").append(hostname).append("|51438.jpg|"))));
                        temp = in.readLine();
                        System.out.println("<--".concat(String.valueOf(String.valueOf(temp))));
                        out.println(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(datestr)))).append("|K03|").append(hostname).append("|61438.jpg|"))));
                        System.out.println(String.valueOf(String.valueOf((new StringBuffer("-->")).append(datestr).append("|K03|").append(hostname).append("|61438.jpg|"))));
                    }

                    temp = in.readLine();
                    System.out.println("<--".concat(String.valueOf(String.valueOf(temp))));
                }
                catch(Exception exception) { }
            } while(true);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
