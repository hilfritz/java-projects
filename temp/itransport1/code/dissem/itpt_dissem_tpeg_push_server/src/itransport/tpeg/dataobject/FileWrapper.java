package itransport.tpeg.dataobject;

import java.io.Serializable;

import javax.activation.DataHandler;

/**
 * This class is used to wrap the filename and content of file before sending
 * across to client
 * 
 * @author kokkuan.ang
 * 
 */
public class FileWrapper implements Serializable{
	private DataHandler	file		= null;
	private String		filename	= null;

	public DataHandler getFile() {
		return file;
	}

	public void setFile(DataHandler file) {
		this.file = file;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}
}
