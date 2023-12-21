package itransport.diss.push.server;

import itransport.diss.push.client.CallbackInterfaces;
import itransport.diss.push.client.intf.ERPRateCallbackInterface;
import itransport.diss.push.client.intf.FullGraphicVMSCallbackInterface;
import itransport.diss.push.client.intf.IncidentCallbackInterface;
import itransport.diss.push.client.intf.PGSCallbackInterface;
import itransport.diss.push.client.intf.PlannedRoadOpeningCallbackInterface;
import itransport.diss.push.client.intf.RoadOpeningCallbackInterface;
import itransport.diss.push.client.intf.StaticFileCallbackInterface;
import itransport.diss.push.client.intf.StaticImageCallbackInterface;
import itransport.diss.push.client.intf.TechnicalAlarmCallbackInterface;
import itransport.diss.push.client.intf.TrafficDataCallbackInterface;
import itransport.diss.push.client.intf.TrafficDataSpdBandCallbackInterface;
import itransport.diss.push.client.intf.TrafficDataSpdCallbackInterface;
import itransport.diss.push.client.intf.TrafficDataTimeCallbackInterface;
import itransport.diss.push.client.intf.TrafficDataVolCallbackInterface;
import itransport.diss.push.client.intf.TravelTimeCallbackInterface;
import itransport.diss.push.client.intf.TravelTimeEaCallbackInterface;
import itransport.diss.push.client.intf.VMSCallbackInterface;
import itransport.diss.push.util.ConfigLoader;
import itransport.diss.push.util.DissemServerUtil;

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

public class DissemPushListeningServer {
	private static Logger		log					= Logger.getLogger(DissemPushListeningServer.class);

	// Initialize with the basic callback to save to file
	private CallbackInterfaces	callbackInterfaces	= DissemServerUtil.generateDefaultCallbackInterfaces();

	private String				userName			= null;

	public void setIncidentCallBack(IncidentCallbackInterface incidentCallback) {
		callbackInterfaces.setIncidentCallback(incidentCallback);
	}

	public void setTrafficDataCallBack(TrafficDataCallbackInterface trafficDataCallback) {
		callbackInterfaces.setTrafficDataCallback(trafficDataCallback);
	}

	public void setTrafficDataTimeCallBack(TrafficDataTimeCallbackInterface trafficDataTimeCallback) {
		callbackInterfaces.setTrafficDataTimeCallback(trafficDataTimeCallback);
	}

	public void setTrafficDataSpdCallBack(TrafficDataSpdCallbackInterface trafficDataSpdCallback) {
		callbackInterfaces.setTrafficDataSpdCallback(trafficDataSpdCallback);
	}

	public void setTrafficDataSpdBandCallBack(TrafficDataSpdBandCallbackInterface trafficDataSpdBandCallback) {
		callbackInterfaces.setTrafficDataSpdBandCallback(trafficDataSpdBandCallback);
	}

	public void setTrafficDataVolCallBack(TrafficDataVolCallbackInterface trafficDataVolCallback) {
		callbackInterfaces.setTrafficDataVolCallback(trafficDataVolCallback);
	}

	public void setVMSCallback(VMSCallbackInterface vmsCallbackInterface) {
		callbackInterfaces.setVmsCallback(vmsCallbackInterface);
	}

	/**
	 * @author dwang
	 * @param fgvmsCallbackInterface
	 */
	public void setFullGraphicVMSCallback(FullGraphicVMSCallbackInterface fgvmsCallbackInterface) {
		callbackInterfaces.setFgvmsCallback(fgvmsCallbackInterface);
	}
	
	public void setTechnicalAlarmCallback(TechnicalAlarmCallbackInterface technicalAlarmCallback) {
		callbackInterfaces.setTechnicalAlarmCallback(technicalAlarmCallback);
	}

	public void setTravelTimeCallback(TravelTimeCallbackInterface travelTimeCallback) {
		callbackInterfaces.setTravelTimeCallback(travelTimeCallback);
	}

	public void setRoadOpeningCallback(RoadOpeningCallbackInterface roadOpeningCallback) {
		callbackInterfaces.setRoadOpeningCallback(roadOpeningCallback);
	}

	public void setPlannedRoadOpeningCallback(PlannedRoadOpeningCallbackInterface plannedRoadOpeningCallback) {
		callbackInterfaces.setPlannedRoadOpeningCallback(plannedRoadOpeningCallback);
	}

	public void setErpRateCallback(ERPRateCallbackInterface erpRateCallback) {
		callbackInterfaces.setErpRateCallback(erpRateCallback);
	}

	public void setPgsCallback(PGSCallbackInterface pgsCallbackInterface) {
		callbackInterfaces.setPgsCallbackInterface(pgsCallbackInterface);
	}

	public void setStaticImageCallback(StaticImageCallbackInterface staticImageCallback) {
		callbackInterfaces.setStaticImageCallback(staticImageCallback);
	}

	public void setStaticFileCallback(StaticFileCallbackInterface staticFileCallback) {
		callbackInterfaces.setStaticFileCallback(staticFileCallback);
	}

	public void setTravelTimeEaCallback(TravelTimeEaCallbackInterface travelTimeEaCallback) {
		callbackInterfaces.setTravelTimeEaCallback(travelTimeEaCallback);
	}

	public DissemPushListeningServer() {
		// This is required as there is a bug in using MTOM with Axis2 with
		// log level at debug.
		// Not a issue anymore if log level is at least info.
		if (!Logger.getRootLogger().getLevel().isGreaterOrEqual(Level.INFO)) {
			Logger.getRootLogger().setLevel(Level.INFO);
			log.info("Changing to INFO level");
		}

		userName = ConfigLoader.getUsername();
	}

	private void login() throws Exception {
		DissemServerUtil.loginToDissemServer(userName, ConfigLoader.getPassword(), callbackInterfaces);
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
