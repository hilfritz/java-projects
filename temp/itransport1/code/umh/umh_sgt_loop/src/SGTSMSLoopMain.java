public class SGTSMSLoopMain {
	public static void main(String args[]) {
		SendSMSLoopForCM cm = new SendSMSLoopForCM();
		Thread t = new Thread(cm);
		t.start();
	}
}
