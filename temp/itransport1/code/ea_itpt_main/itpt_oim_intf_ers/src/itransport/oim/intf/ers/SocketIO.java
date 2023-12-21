package itransport.oim.intf.ers;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

import org.apache.log4j.Logger;
/**
 *
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2007</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class SocketIO {
	private static Logger log = Logger.getLogger(SocketIO.class);
	private Socket _socket = null;
	private static BufferedReader _reader = null;
	private static BufferedWriter _writer = null;
	public static boolean _ready = false;

	public SocketIO(Socket so) throws IOException {
		_socket = so;
		_writer = new BufferedWriter(
				new OutputStreamWriter(_socket.getOutputStream()));
		_reader = new BufferedReader(
				new InputStreamReader(_socket.getInputStream()));

		_ready = true;
	}

	public static void  setStatus(boolean status){
		_ready = status;
	}

	public static boolean isReady(){
		return _ready;
	}


	public static int  writeln(String s) throws IOException {
		_writer.write(s);
		_writer.flush();
		return 0;
	}

	public static String readln() throws IOException {
		return _reader.readLine();
	}

	public synchronized void close() {
		_ready = false;
		try{
			if(_socket!=null){
				_socket.shutdownInput();
				_socket=null;
			}
		}
		catch(Exception e){
			log.error(e);
		}
		try{
			if(_socket!=null){
				_socket.shutdownOutput();
				_socket=null;
			}
		}
		catch(Exception e){
			log.error(e);
		}
		try {
			if(_reader!=null){
				_reader.close();
				_reader=null;
			}
		}
		catch (IOException ex) {
			log.error(ex);
		}
		try {
			if(_writer!=null){
				_writer.close();
				_writer=null;
			}
		}
		catch (IOException ex1) {
			log.error(ex1);
		}
		try {
			if(_socket!=null){
				_socket.close();
				_socket=null;
			}
		}
		catch (IOException ex2) {
			log.error(ex2);
		}
	}


}
