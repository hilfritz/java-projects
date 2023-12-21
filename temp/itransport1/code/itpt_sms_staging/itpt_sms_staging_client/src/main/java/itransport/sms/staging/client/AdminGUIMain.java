package itransport.sms.staging.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import itransport.sms.staging.client.controller.ShutDownController;
import itransport.sms.staging.client.controller.listener.IShutDownListener;
import itransport.sms.staging.client.view.GUI.InitializeWindow;

public class AdminGUIMain implements IShutDownListener {
	private static final Logger logger = LoggerFactory.getLogger(AdminGUIMain.class);
	private boolean notExit = true;

	public AdminGUIMain() {
		ShutDownController.getInstance().registerShutDownListener(this);
	}

	public static void main(String[] args) throws InterruptedException {
		logger.info("Started =========== <AdminGUIMain> =============");
		AdminGUIMain main = new AdminGUIMain();
		main.run();
	}

	@Override
	public void shutdown() {
		notExit = false;
	}

	public void run() throws InterruptedException {

		final InitializeWindow window = new InitializeWindow();
		window.setVisible(true);
		window.start();

		while (notExit) {
			Thread.sleep(1000);
		}
	}
}
