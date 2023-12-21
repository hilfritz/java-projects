package itransport.oim.intf.umh;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * <p>Title: UMH Interface - SendText</p>
 * <p>Description: Application for sending text messages over TCP socket connection to specified host & port</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 3.2
 */

public class SendText {
	
	private static ULogger _log = ULogger.getLogger(SendText.class);
	
    private String _host = "";
    private int _port = 0;
    private ULocator _locator= null;
    private UClientSocketWrapper _clientSocketWrapper = null;

    private static final long _delayBeforeExit = 3000; // 3 secs to complete sending message through client socket thread before exiting process

    private static final String TIMESTAMP_FORMAT = "dd/MM/yyyy, HH:mm:ss";

    private static final String ERRDESC_WRONG_ARGS   = "Wrong arguments. Usage: java -cp <Classpath> umhinterface.SendText -h host -p port -m message";
    private static final String ERRDESC_INVALID_PORT = "Invalid port number";

    public static final String PARAMSPEC_HOST = "-h";
    public static final String PARAMSPEC_PORT = "-p";
    public static final String PARAMSPEC_MSG  = "-m";

    public SendText(ULocator locator, String host, int port) {
        _locator = locator;
        _host = host;
        _port = port;
        _clientSocketWrapper = new UClientSocketWrapper(_locator, _host, _port);
    }

    public void send(String msg) throws IOException {
        // declared public to allow access to instantiated version of SendText
        getClientSocketWrapper().sendMessage(msg);
    }

    public static long getDelayBeforeCloseConn() {
        return _delayBeforeExit;
    }

    private UClientSocketWrapper getClientSocketWrapper() {
        if (_clientSocketWrapper == null)
            _clientSocketWrapper = new UClientSocketWrapper(_locator, _host, _port);
        return _clientSocketWrapper;
    }

    private static String getParam(String[] params, String paramSpec) {
        String param = "";
        if ((params != null) && (params.length > 1) && (paramSpec != null) && (paramSpec.length() > 0)) {
            for (int i = 0; i < params.length; i++) {
                if ((params[i].compareToIgnoreCase(paramSpec) == 0) && (i < params.length - 1)) {
                    if ((params[i + 1] != null) && (params[i + 1].length() > 0)) {
                        param = params[i + 1];
                        break;
                    }
                }
            }
        }
        return param;
    }

    private static void output(String msg) {
        SimpleDateFormat timestampFormatter = new SimpleDateFormat(TIMESTAMP_FORMAT);
        String timestamp = "[" + timestampFormatter.format(new Date()) + "]";
        String outputStr = timestamp + "\t" + msg + "\n";
        _log.info(outputStr);
    }

    public static void main(String args[]) {
        String argStr = "";
        try {
            for (int i = 0; i < args.length; i++) {
                if (i == 0)
                    argStr = args[i];
                else
                    argStr = argStr + "|" + args[i];
            }
            output("arguments: " + argStr);

            // Get host, port, msg
            String host = getParam(args, PARAMSPEC_HOST);
            int port = Integer.parseInt(getParam(args, PARAMSPEC_PORT));
            String msg = getParam(args, PARAMSPEC_MSG);

            output("host: " + host);
            output("port: " + Integer.toString(port));
            output("message: " + msg);

            // Check validity
            if ((host == null) || (host.length() == 0) || (msg == null) || (msg.length() == 0)) {
                output(ERRDESC_WRONG_ARGS + " " + argStr);
                System.exit(UConsts.RES_FAILURE);
            }

            if ((port < UConsts.PORT_MIN) || (port > UConsts.PORT_MAX)) {
                output(ERRDESC_INVALID_PORT + " " + argStr);
                System.exit(UConsts.RES_FAILURE);
            }

            SendText sender = new SendText(null, host, port);
            sender.send(msg);
            Thread.currentThread();
			Thread.sleep(_delayBeforeExit);
            System.exit(UConsts.RES_SUCCESS);
        }
        catch (Exception ex) {
            output(ex.toString() + " " + argStr);
            System.exit(UConsts.RES_FAILURE);
        }
    }
}