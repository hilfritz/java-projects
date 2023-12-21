package itransport.sms.staging.server.request.handler;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/check")
public class PingRequestHandler {
	private static final String pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX";
	private static final SimpleDateFormat simpleDateFormat =
	        new SimpleDateFormat(pattern, new Locale("da", "DK"));
	
	@RequestMapping(value = "/ping", method = RequestMethod.GET)
	public String ping() {
		return "iTransport SMS Staging Server is alive! ["+simpleDateFormat.format(new Date())+"]";
	}
}
