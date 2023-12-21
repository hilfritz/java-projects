import java.util.TimerTask;
import java.net.URL;
import java.net.HttpURLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.io.FileInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.ObjectInputStream;

public class Test
{
	public static void main(String[] args)
	{
		try
		{
			 URL url = new URL("http://localhost:8080/stm/itransport/Servlet1?filename=00000001V000000090511.txt&uploadtype=AUTO&replace=false&isexist=false");
			 HttpURLConnection con = (HttpURLConnection) url.openConnection();
			 con.setRequestMethod("POST");
             con.setDoOutput(true);
             con.setDoInput(true);
             con.setUseCaches(false);
             con.setDefaultUseCaches(false);

			 BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
			 String temp=in.readLine();
			 String status="";
			 while(temp!=null)
			 {
				if (!temp.equals(""))
				{
					System.out.println(temp);
				}
				temp = in.readLine();
			}
			in.close();

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}