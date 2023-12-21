package itransport.tpeg.server;

import itransport.tpeg.client.CallbackInterfaces;
import itransport.tpeg.client.intf.EATravelTimeCallbackInterface;
import itransport.tpeg.client.intf.IncidentCallbackInterface;
import itransport.tpeg.client.intf.PlannedRoadworkCallbackInterface;
import itransport.tpeg.client.intf.RoadworkCallbackInterface;
import itransport.tpeg.client.intf.TechnicalAlarmCallbackInterface;
import itransport.tpeg.client.intf.TrafficSpeedCallbackInterface;
import itransport.tpeg.client.intf.TravelTimeCallbackInterface;
import itransport.tpeg.util.ConfigLoader;
import itransport.tpeg.util.TpegServerUtil;

import java.io.IOException;
import java.net.InetSocketAddress;

import org.apache.http.HttpException;
import org.apache.http.impl.DefaultConnectionReuseStrategy;
import org.apache.http.impl.DefaultHttpResponseFactory;
import org.apache.http.impl.nio.DefaultServerIOEventDispatch;
import org.apache.http.impl.nio.reactor.DefaultListeningIOReactor;
import org.apache.http.nio.NHttpConnection;
import org.apache.http.nio.protocol.BufferingHttpServiceHandler;
import org.apache.http.nio.protocol.EventListener;
import org.apache.http.nio.reactor.IOEventDispatch;
import org.apache.http.nio.reactor.IOReactorExceptionHandler;
import org.apache.http.nio.reactor.ListeningIOReactor;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.CoreConnectionPNames;
import org.apache.http.params.CoreProtocolPNames;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.BasicHttpProcessor;
import org.apache.http.protocol.HttpRequestHandlerRegistry;
import org.apache.http.protocol.ResponseConnControl;
import org.apache.http.protocol.ResponseContent;
import org.apache.http.protocol.ResponseDate;
import org.apache.http.protocol.ResponseServer;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;

public class TpegPushListeningServer {
	private static Logger		log					= Logger.getLogger(TpegPushListeningServer.class);

	// Initialize with the basic callback to save to file
	private CallbackInterfaces	callbackInterfaces	= TpegServerUtil.generateDefaultCallbackInterfaces();

	public void setIncidentCallback(IncidentCallbackInterface intf) {
		callbackInterfaces.setIncidentCallback(intf);
	}

	public void setTechnicalAlarmCallback(TechnicalAlarmCallbackInterface intf) {
		callbackInterfaces.setTechnicalAlarmCallback(intf);
	}

	public void setRoadworkCallback(RoadworkCallbackInterface intf) {
		callbackInterfaces.setRoadworkCallback(intf);
	}

	public void setPlannedRoadworkCallback(PlannedRoadworkCallbackInterface intf) {
		callbackInterfaces.setPlannedRoadworkCallback(intf);
	}

	public void setTravelTimeCallback(TravelTimeCallbackInterface intf) {
		callbackInterfaces.setTravelTimeCallback(intf);
	}
	
	public void setEATravelTimeCallback(EATravelTimeCallbackInterface intf) {
		callbackInterfaces.setEATravelTimeCallback(intf);
	}

	public void setTrafficSpeedCallback(TrafficSpeedCallbackInterface intf) {
		callbackInterfaces.setTrafficSpeedCallback(intf);
	}

	public TpegPushListeningServer() {
		// This is required as there is a bug in using MTOM with Axis2 with
		// log level at debug.
		// Not a issue anymore if log level is at least info.
		if (!Logger.getRootLogger().getLevel().isGreaterOrEqual(Level.INFO)) {
			Logger.getRootLogger().setLevel(Level.INFO);
			log.info("Changing to INFO level");
		}
	}

	public void start() throws Exception {
		HttpParams params = new BasicHttpParams();
		params.setIntParameter(CoreConnectionPNames.SO_TIMEOUT, 5000)
				.setIntParameter(CoreConnectionPNames.SOCKET_BUFFER_SIZE, 8 * 1024)
				.setBooleanParameter(CoreConnectionPNames.STALE_CONNECTION_CHECK, false)
				.setBooleanParameter(CoreConnectionPNames.TCP_NODELAY, true)
				.setParameter(CoreProtocolPNames.ORIGIN_SERVER, "Jakarta-HttpComponents-NIO/1.1");

		BasicHttpProcessor httpproc = new BasicHttpProcessor();
		httpproc.addInterceptor(new ResponseDate());
		httpproc.addInterceptor(new ResponseServer());
		httpproc.addInterceptor(new ResponseContent());
		httpproc.addInterceptor(new ResponseConnControl());

		BufferingHttpServiceHandler handler = new BufferingHttpServiceHandler(	httpproc,
																				new DefaultHttpResponseFactory(),
																				new DefaultConnectionReuseStrategy(),
																				params);

		// Set up request handlers
		HttpRequestHandlerRegistry reqistry = new HttpRequestHandlerRegistry();
		reqistry.register("*", new HttpPushHandler(callbackInterfaces));

		handler.setHandlerResolver(reqistry);

		// Provide an event logger
		handler.setEventListener(new EventLogger());

		IOEventDispatch ioEventDispatch = new DefaultServerIOEventDispatch(handler, params);

		ListeningIOReactor ioReactor = new DefaultListeningIOReactor(2, params);

		((DefaultListeningIOReactor) ioReactor).setExceptionHandler(new IOReactorExceptionHandler() {

			@Override
			public boolean handle(RuntimeException arg0) {
				return true;
			}

			@Override
			public boolean handle(IOException arg0) {
				return false;
			}
		});

		new Thread(new ServerListener(ioReactor, ioEventDispatch, ConfigLoader.getClientPortNumber())).start();

		login();
		new ClientKeepAlive().startKeepAlive();
	}

	private void login() throws Exception {
		TpegServerUtil.loginToTpegServer(ConfigLoader.getUsername(), ConfigLoader.getPassword(), callbackInterfaces);
	}

	static class ServerListener implements Runnable {
		ListeningIOReactor	ioReactor		= null;
		IOEventDispatch		ioEventDispatch	= null;
		int					port			= 8080;

		public ServerListener(ListeningIOReactor ioReactor, IOEventDispatch ioEventDispatch, int port) {
			this.ioReactor = ioReactor;
			this.ioEventDispatch = ioEventDispatch;
			this.port = port;
		}

		@Override
		public void run() {
			try {
				log.info("Start server, listening on port: " + port);
				ioReactor.listen(new InetSocketAddress(port));
				ioReactor.execute(ioEventDispatch);
			} catch (IOException e) {
				log.error("Error in starting server: " + e.getMessage(), e);
			}
		}
	}

	static class EventLogger implements EventListener {

		public void connectionOpen(final NHttpConnection conn) {
			log.info("Connection open: " + conn);
		}

		public void connectionTimeout(final NHttpConnection conn) {
			log.debug("Connection timed out: " + conn);
		}

		public void connectionClosed(final NHttpConnection conn) {
			log.debug("Connection closed: " + conn);
		}

		public void fatalIOException(final IOException ex, final NHttpConnection conn) {
			log.error("I/O error: " + ex.getMessage(), ex);
		}

		public void fatalProtocolException(final HttpException ex, final NHttpConnection conn) {
			log.error("HTTP error: " + ex.getMessage(), ex);
		}

	}
}
