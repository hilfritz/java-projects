package itransport;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Random;

import itransport.AxisPushWsStub.FileWrapper;

import org.apache.log4j.Logger;

public class ImageThread implements Runnable {
	private static final Logger	log		= Logger.getLogger(ImageThread.class);
	private AxisPushWsStub		stub	= null;

	public ImageThread(AxisPushWsStub stub) {
		this.stub = stub;
	}

	@Override
	public void run() {
		try {
			FileWrapper fileWrapper = stub.getImage().get_return();

			String filename = fileWrapper.getFilename();
			filename = filename.replace(".", System.currentTimeMillis() + "-" + new Random().nextInt(65535) + ".");
			filename = "./images/"+ filename;

			InputStream in = fileWrapper.getFile().getInputStream();
			BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(filename));
			
			byte[] buffer = new byte[4096];
			int count = -1;
			
			while((count = in.read(buffer)) != -1) {
				out.write(buffer, 0, count);
			}
			
			out.flush();
			out.close();
			in.close();
			
		} catch (Exception ex) {
			log.error("Error in ImageThread!", ex);
		}
	}

}
