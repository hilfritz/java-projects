package itransport.diss.push.server;

import itransport.diss.push.client.CallbackInterfaces;
import itransport.diss.push.util.PushHelper;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.Locale;

import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpStatus;
import org.apache.http.entity.ContentProducer;
import org.apache.http.entity.EntityTemplate;
import org.apache.http.entity.StringEntity;
import org.apache.http.protocol.HttpContext;
import org.apache.http.protocol.HttpRequestHandler;
import org.apache.http.util.EntityUtils;
import org.apache.log4j.Logger;

public class HttpPushHandler implements HttpRequestHandler {
	private static Logger		log					= Logger.getLogger(HttpPushHandler.class);

	private CallbackInterfaces	callbackInterfaces	= null;

	private static final String	VALID_TARGET		= "/itpt_push";

	public HttpPushHandler(CallbackInterfaces callbackInterfaces) {
		this.callbackInterfaces = callbackInterfaces;
	}

	public
			void
			handle(final HttpRequest request, final HttpResponse response, final HttpContext context)
																										throws HttpException,
																										IOException {

		String method = request.getRequestLine().getMethod().toUpperCase(Locale.ENGLISH);
		String target = request.getRequestLine().getUri();
		String postData = "";

		if (request instanceof HttpEntityEnclosingRequest) {
			HttpEntity entity = ((HttpEntityEnclosingRequest) request).getEntity();
			postData = EntityUtils.toString(entity);
			log.info("Incoming postData: " + postData);
		}

		// If not form posted or wrong target is being specified or no post data
		// sent over
		if (!method.equals("POST") || !target.equals(VALID_TARGET) || postData.length() == 0) {
			replyAccessDenied(response, method, target, postData);
		} else {
			processPush(response, method, target, postData);
		}
	}

	private void processPush(HttpResponse response, String method, String target, String postData) throws IOException {
		HashMap<String, String> parameters = processPostData(postData);

		// If parameters passed in is not exactly 2 or does not contains
		// trafficData or does not contains userName
		if (parameters.size() != 2 || !parameters.containsKey("trafficData") || !parameters.containsKey("userName")) {
			// Reject the push
			replyAccessDenied(response, method, target, postData);
			return;
		}

		String trafficData = parameters.get("trafficData");
		String userName = parameters.get("userName");

		// Try to trigger web service based on trafficData
		boolean status = PushHelper.triggerWebServiceBasedOnService(callbackInterfaces, trafficData, userName);

		if (status == true) {
			response.setStatusCode(HttpStatus.SC_OK);
			response.setEntity(new StringEntity("Done"));
		} else {
			// If trafficData not recognized
			replyAccessDenied(response, method, target, postData);
		}

	}

	// Process postData and set contents into HashMap
	private HashMap<String, String> processPostData(String postData) {
		HashMap<String, String> contents = new HashMap<String, String>();

		String[] parameters = postData.split("&");
		for (int i = 0; i < parameters.length; i++) {
			String[] keyValuePair = parameters[i].split("=");
			if (keyValuePair.length == 2) {
				contents.put(keyValuePair[0], keyValuePair[1]);
			}
		}

		return contents;
	}

	private void replyAccessDenied(final HttpResponse response, String method, String target, String postData) {
		response.setStatusCode(HttpStatus.SC_FORBIDDEN);
		EntityTemplate body = new EntityTemplate(new ContentProducer() {

			public void writeTo(final OutputStream outstream) throws IOException {
				OutputStreamWriter writer = new OutputStreamWriter(outstream, "UTF-8");
				writer.write("<html><body><h1>");
				writer.write("Access denied");
				writer.write("</h1></body></html>");
				writer.flush();
			}
		});
		body.setContentType("text/html; charset=UTF-8");
		response.setEntity(body);

		String logMessage = "Access Denied for: method=METHOD, target=TARGET, postData=POSTDATA";
		logMessage = logMessage.replace("METHOD", method).replace("TARGET", target).replace("POSTDATA", postData);
		log.warn(logMessage);
	}

}