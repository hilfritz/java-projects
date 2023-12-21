package itransport.sms.staging.client.request.handler;

public class LinkCheckHandler {
	private static LinkCheckHandler instance = null;
	
	public LinkCheckHandler() {
		
	}
	
	public static LinkCheckHandler getInstance() {
		if (instance == null) {
			instance = new LinkCheckHandler();
		}
		return instance;
	}
	
	public void checkLinkStatus() {
		if(RequestSender.getInstance().pingToServer()) {
			System.out.println("Link to server is healthy");
		} else {
			System.out.println("Link to server is NOT healthy");;
		}
	}
}
