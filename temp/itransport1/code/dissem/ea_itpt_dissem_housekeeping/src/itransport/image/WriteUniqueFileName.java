package itransport.image;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class WriteUniqueFileName implements Runnable {
	String _EMASFileName, _KPEFileName, _TAXIFileName, EMASImageDir, KPEImageDir, TAXIImageDir;
	String[] _EMASImagesReplicatingFolders;
	String[] _EMASUniqueFilenameFiles;

	int _interval = 0;
	int _delayDeleteTime = 0;
	PrintWriter pw = null;

	public static void main(String[] argv) {
		String efname = "abc";
		String kfname = "abc";
		String taxifname = "abc";
		String eDir = "efg";
		String kDir = "ddd";
		String taxiDir = "ddd";
		int ivl = 10;
		int delayDeleteTime = 600;
		new WriteUniqueFileName(efname, kfname, taxifname, eDir, kDir, taxiDir, ivl, null, null, delayDeleteTime).start();
	}

	/** constructor */
	public WriteUniqueFileName(String eFileName, String kFileName, String taxiFileName, String eDir, String kDir,
			String taxiDir, int interval, String[] emasImageFolders, String[] emasUniqueFilenamesFiles, int delayDeleteTime) {
		_EMASFileName = eFileName;
		_KPEFileName = kFileName;
		_TAXIFileName = taxiFileName;
		EMASImageDir = eDir;
		KPEImageDir = kDir;
		TAXIImageDir = taxiDir;
		_interval = interval;
		_EMASImagesReplicatingFolders = emasImageFolders;
		_EMASUniqueFilenameFiles = emasUniqueFilenamesFiles;
		_delayDeleteTime = delayDeleteTime;
	}

	/** thread starts here */
	public void start() {
		Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	@Override
	public void run() {
		PrintWriter pw = null;
		;

		while (true) {
			try {
				// Handle EMAS
				Map<String, String> emasLatestImagePerID = getLatestImageFilePerID(EMASImageDir);
				for (String replicatingFolder : _EMASImagesReplicatingFolders) {
					ensureImagesInDestination(EMASImageDir, emasLatestImagePerID.values(), replicatingFolder);
				}
				for (String emasUniqueFile : _EMASUniqueFilenameFiles) {
					writeNonCRC32ImageFileList(emasUniqueFile, emasLatestImagePerID);
				}
				for (String replicatingFolder : _EMASImagesReplicatingFolders) {
					removeImagesNotInUsed(EMASImageDir, emasLatestImagePerID.values(), replicatingFolder, _delayDeleteTime);
				}
			} catch (Throwable e) {
				HouseKeepingLog.logString(e);
			}

			try {
				// writeFileName(EMASImageDir, _EMASFileName);
				writeFileName(KPEImageDir, _KPEFileName);
				writeTaxiFileName(TAXIImageDir, _TAXIFileName);
			} catch (Exception e) {
				HouseKeepingLog.logString(e);
			}
			// wait till the interval
			try {
				Thread.sleep(_interval);
			} catch (Exception se) {
				// se.printStackTrace();
				HouseKeepingLog.logString(se);
				// TiHubApp._errorLog.write("TiHubTrafficSupplier.run "+se.toString());
			}
		}
	}

	private static Map<String, String> getLatestImageFilePerID(String imageFolderPath) {
		Map<String, Long> imageIDToTimeMap = new TreeMap<String, Long>();
		Map<String, String> result = new TreeMap<String, String>();
		try {
			File imageFolder = new File(imageFolderPath);
			for (String imageFilename : imageFolder.list()) {
				boolean isImageFile = imageFilename.endsWith(".jpg");
				boolean isNotIgnoringFiles = !imageFilename.startsWith("p889") && !imageFilename.startsWith("rcs");
				boolean hasNoCRC32CheckSum = imageFilename.indexOf("_") == -1;
				if (isImageFile && isNotIgnoringFiles && hasNoCRC32CheckSum) {
					File currImageFile = new File(imageFolderPath, imageFilename);
					String imageID = imageFilename.substring(0, imageFilename.length() - 8);
					Long currLastModificationTime = currImageFile.lastModified();
					Long prevLastModificationTime = imageIDToTimeMap.get(imageID);
					boolean isNewerImage = prevLastModificationTime == null
							|| currLastModificationTime > prevLastModificationTime;
					if (isNewerImage) {
						imageIDToTimeMap.put(imageID, currLastModificationTime);
						result.put(imageID, imageFilename);
					}
				}
			}
		} catch (Throwable e) {
			HouseKeepingLog.logString("Error in WriteUniqueFileName.getLatestImageFileByID()");
			HouseKeepingLog.logString(e);
		}
		return result;
	}

	private static void ensureImagesInDestination(String sourceFolderPath, Collection<String> imageFilenames,
			String destinationFolderPath) {
		boolean invalidInputs = sourceFolderPath == null || destinationFolderPath == null || imageFilenames == null;
		if (invalidInputs) {
			HouseKeepingLog.logString("WARN: invalid input for WriteUniqueFileName.ensureImagesInDestination()");
			return;
		}
		File srcFolder = new File(sourceFolderPath);
		File dstFolder = new File(destinationFolderPath);
		boolean invalidFolders = !srcFolder.exists() || !srcFolder.isDirectory() || !dstFolder.exists()
				|| !dstFolder.isDirectory();
		if (invalidFolders) {
			HouseKeepingLog.logString("WARN: invalid Folders: " + sourceFolderPath + " OR " + destinationFolderPath);
			return;
		}

		boolean isSameFolder = srcFolder.getAbsolutePath().equalsIgnoreCase(dstFolder.getAbsolutePath());
		if (isSameFolder) {
			return;
		}

		try {
			for (String imageFilename : imageFilenames) {
				File srcImageFile = new File(srcFolder, imageFilename);
				if (srcImageFile.exists()) {
					long originalFileSize = srcImageFile.length();
					File dstImageFile = new File(dstFolder, imageFilename);
					boolean needTransfer = !dstImageFile.exists() || originalFileSize != dstImageFile.length();
					if (needTransfer) {
						copyFileUsingStream(srcImageFile, dstImageFile);
					}
				}
			}
		} catch (Throwable e) {
			HouseKeepingLog.logString("Error in WriteUniqueFileName.ensureImagesInDestination()");
			HouseKeepingLog.logString(e);
		}
	}

	private static void copyFileUsingStream(File source, File dest) {
		InputStream is = null;
		OutputStream os = null;
		try {
			is = new FileInputStream(source);
			os = new FileOutputStream(dest);
			byte[] buffer = new byte[1024];
			int length;
			while ((length = is.read(buffer)) > 0) {
				os.write(buffer, 0, length);
			}
		} catch (Throwable e) {
			HouseKeepingLog
					.logString("Error: Copy file from:" + source.getAbsolutePath() + " to:" + dest.getAbsolutePath());
		} finally {
			try {
				is.close();
				is = null;
				os.close();
				os = null;
			} catch (IOException e) {
				HouseKeepingLog.logString("Error closing Stream WriteUniqueFileName.copyFileUsingStream()");
				HouseKeepingLog.logString(e);
			}
		}
	}

	private static void removeImagesNotInUsed(String sourceFolderPath, Collection<String> retainingImageFilenames,
			String destinationFolderPath, int delayDelete) {
		boolean invalidInputs = sourceFolderPath == null || destinationFolderPath == null
				|| retainingImageFilenames == null;
		if (invalidInputs) {
			HouseKeepingLog.logString("WARN: invalid input for WriteUniqueFileName.removeImagesNotInUsed()");
			return;
		}
		File srcFolder = new File(sourceFolderPath);
		File dstFolder = new File(destinationFolderPath);
		boolean invalidFolders = !srcFolder.exists() || !srcFolder.isDirectory() || !dstFolder.exists()
				|| !dstFolder.isDirectory();
		if (invalidFolders) {
			HouseKeepingLog.logString("WARN: invalid Folders: " + sourceFolderPath + " OR " + destinationFolderPath);
			return;
		}

		boolean isSameFolder = srcFolder.getAbsolutePath().equalsIgnoreCase(dstFolder.getAbsolutePath());
		if (isSameFolder) {
			return;
		}

		Set<String> retainingImageFilenameSet = new TreeSet<String>(retainingImageFilenames);
		for (String imageFilename : dstFolder.list()) {
			File imageFile = new File(destinationFolderPath, imageFilename);
			boolean isImageFile = imageFile.exists() && imageFile.isFile() && imageFile.getName().endsWith(".jpg");
			if (isImageFile) {
				//boolean shouldNotRetain = !retainingImageFilenameSet.contains(imageFilename);
				//if (shouldNotRetain) {
					long curr_lastmodified = imageFile.lastModified();
					if ((System.currentTimeMillis() - curr_lastmodified) > delayDelete) {
						if (!imageFile.delete()) {
							HouseKeepingLog.logString("WARN: Failed to delete file: " + imageFile.getAbsolutePath());
						}
					}
				//}
			}
		}
	}

	private static void writeNonCRC32ImageFileList(String uniqueTxtImageFilePath,
			Map<String, String> latestImagePerID) {
		PrintWriter pw = null;
		try {
			pw = new PrintWriter(new FileWriter(uniqueTxtImageFilePath));
			for (String latestImageFile : latestImagePerID.values()) {
				pw.println(latestImageFile);
			}
		} catch (Throwable e) {
			HouseKeepingLog.logString("Error in WriteUniqueFileName.writeNonCRC32ImageFileList()");
			HouseKeepingLog.logString(e);
		} finally {
			if (pw != null) {
				try {
					pw.close();
					pw = null;
				} catch (Throwable e) {
					HouseKeepingLog.logString(
							"Error in closing writter class for WriteUniqueFileName.writeNonCRC32ImageFileList()");
					HouseKeepingLog.logString(e);
				}
			}
		}
	}

	private void writeFileName(String dir, String fname) {
		File a_file = null, curr_file;
		Hashtable imageIDMap = new Hashtable();
		String[] file_list = null;
		String image_id, curr_image, keep_image;
		long curr_lastmodified, keep_lastmodified;

		try {
			// get the image id
			imageIDMap.clear();
			a_file = new File(dir);
			file_list = a_file.list();
			for (int i = 0; i < file_list.length; i++) {
				if (file_list[i].endsWith(".jpg") && !file_list[i].startsWith("p889")
						&& !file_list[i].startsWith("rcs")) {
					imageIDMap.put(file_list[i].substring(0, file_list[i].length() - 8), new Integer(0));
				}
			}

			// for each image id, write file name of the latest one copy to a file
			Enumeration enum1 = imageIDMap.keys();
			pw = new PrintWriter(new FileWriter(fname));
			while (enum1.hasMoreElements()) {
				image_id = (String) enum1.nextElement();
				keep_lastmodified = 0;
				keep_image = null;
				for (int i = 0; i < file_list.length; i++) {
					if (file_list[i].endsWith(".jpg")
							&& file_list[i].substring(0, file_list[i].length() - 8).equals(image_id)) {
						curr_file = new File(dir, file_list[i]);
						curr_image = file_list[i];
						curr_lastmodified = curr_file.lastModified();
						if (curr_lastmodified > keep_lastmodified) {
							keep_lastmodified = curr_lastmodified;
							keep_image = curr_image;
						}
					}
				} // end of for
				pw.println(keep_image);
				// pw.flush();
			} // end of while
			pw.close();
		} // end of try
		catch (Exception e) {
			HouseKeepingLog.logString(e);
		}
	}

	private void writeTaxiFileName(String dir, String fname) {
		File a_file = null, curr_file;
		TreeMap table = new TreeMap();
		String[] file_list = null;
		String image_id, curr_image, keep_image;
		long curr_lastmodified, keep_lastmodified;

		try {
			// get the image id
			table.clear();
			a_file = new File(dir);
			file_list = a_file.list();
			for (int i = 0; i < file_list.length; i++) {
				if (file_list[i].endsWith(".jpg")) {
					table.put(file_list[i].substring(0, 3), new Integer(0));
				}
			}

			// for each image id, write file name of the latest one copy to a file
			Iterator it = table.keySet().iterator();
			pw = new PrintWriter(new FileWriter(fname));
			while (it.hasNext()) {
				image_id = (String) it.next();
				keep_lastmodified = 0;
				keep_image = null;
				for (int i = 0; i < file_list.length; i++) {
					if (file_list[i].endsWith(".jpg") && file_list[i].substring(0, 3).equals(image_id)) {
						curr_file = new File(dir, file_list[i]);
						curr_image = file_list[i];
						curr_lastmodified = curr_file.lastModified();
						if (curr_lastmodified > keep_lastmodified) {
							keep_lastmodified = curr_lastmodified;
							keep_image = curr_image;
						}
					}
				} // end of for
				pw.println(keep_image);
				// pw.flush();
			} // end of while
			pw.close();
		} // end of try
		catch (Exception e) {
			HouseKeepingLog.logString(e);
		}
	}
}