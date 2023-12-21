import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

import org.twdata.enchanter.ConnectionLibrary;
import org.twdata.enchanter.impl.DefaultStreamConnection;
import org.twdata.enchanter.impl.GanymedSSHLibrary;

public class SSHConnect {
	private static int sshPort = 22;
	
	public static void printUsage() {
		System.out.println("Usage:\n\tjava -jar <this-jar-file> ip-address username password mode(P2F or F2F) [naming service port]");
		return;
	}
	
	public static void main(String[] args) throws IOException {
		if ((args.length != 4) && (args.length != 5))
		{	
			System.out.println("Wrong number of arguments.");
			printUsage();
			return;
		}
		boolean startNamingServiceinIW = (args.length == 5)?true:false;
		try {
			String ip = args[0];
			String username = args[1];
			String password = args[2]; 
			String mode = args[3];
			String nameServPort = "";
			String localHost = "";
			if (startNamingServiceinIW) {
				nameServPort = args[4]; 
				localHost = getLocalHost(ip, sshPort);
			}
			if (!mode.equals("P2F") && (!mode.equals("F2F"))) {
				System.out.println("Mode must be P2F or F2F");
				printUsage();
				return;
			}
			
				
			DefaultStreamConnection ssh = new DefaultStreamConnection();
			ConnectionLibrary conn = new GanymedSSHLibrary();
			ssh.setConnectionLibrary(conn);
			System.out.println("Attempting to connect to " + ip);
			ssh.connect(ip, username, password);
			System.out.println("Connected.");
			ssh.waitFor("$");
			ssh.sendLine("cd /usr/local/itransport/OIM/startup");
			ssh.waitFor("$");
			if (startNamingServiceinIW) {
				System.out.println("Naming Service is configured to be started in IW...");
				System.out.println("localhost = " + localHost + "; name server port = " + nameServPort);
				ssh.sendLine("nohup ./oimfb_start " + mode + " " + localHost + " " + nameServPort + " &");
			}
			else {
				System.out.println("Naming Service is configured to be started in OIE server...");
				ssh.sendLine("nohup ./oimfb_start " + mode + " &");
			}
			ssh.sendLine("tail -f nohup.out");
			System.out.println("Waiting for OIE to start...");
			String line = "";
			while (line.indexOf("Starting OIE") != -1) {
				line = ssh.getLine();
				System.out.println(line);
			}
			ssh.disconnect();
		}
		catch (Exception ex) {
			System.out.println(ex.getMessage());
		}
	}

	/**
	 * @param ip
	 * @param _sshPort
	 * @return local host ip address
	 */
	private static String getLocalHost(String ip, int _sshPort) {
		String ret = "";
		Socket s;
		try {
			//This is the only way to get the correct localhost
			//from point of view of remote ip
			//because InetAddress.getLocalHost() may return 127.0.0.1 
			s = new Socket(ip, _sshPort);
			ret = s.getLocalAddress().getHostAddress();
			s.close();
		} catch (UnknownHostException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return ret;
	}
}
