package itransport.dissem;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class ImageSychronizer {

	public static void main(String[] args) {
		if(args.length!=2) {
			System.out.println("ImageSychronizer is expecting parameters <source folder> <destination folder>.");
			System.out.println("Exiting...");
			return;
		}
		
		String srcFolder = args[0];
		String dstFolder = args[1];
		
		File srcFolderFile = new File(srcFolder);
		File dstFolderFile = new File(dstFolder);

		boolean validSrcFolder = srcFolderFile.exists() && srcFolderFile.isDirectory();
		boolean validDstFolder = dstFolderFile.exists() && dstFolderFile.isDirectory();
		if(!validSrcFolder) {
			System.out.println("Source Folder parameter is invalid <" + srcFolder + ">");
			System.out.println("Exiting...");
		}
		if(!validDstFolder) {
			System.out.println("Destination Folder parameter is invalid <" + dstFolder + ">");
			System.out.println("Exiting...");
		}

		File[] srcFiles = srcFolderFile.listFiles();
		File[] dstFiles = dstFolderFile.listFiles();

		Map<String, File> srcFileNameMap = new TreeMap<String, File>();
		Map<String, File> dstFileNameMap = new TreeMap<String, File>();

		System.out.println("Recording All Files in Source Folder... ");
		for(int i=0; i<srcFiles.length; i++) {
			srcFileNameMap.put(srcFiles[i].getName(), srcFiles[i]);
		}
		System.out.println("Recorded " + srcFileNameMap.size() + " files in source folder.");

		System.out.println("Recording All Files in Destination Folder... ");
		for(int i=0; i<dstFiles.length; i++) {
			dstFileNameMap.put(dstFiles[i].getName(), dstFiles[i]);
		}
		System.out.println("Recorded " + dstFileNameMap.size() + " files in destination folder.");

		Set<String> movingFileNameSet = new TreeSet<String>();
		Set<String> removingFileNameSet = new TreeSet<String>();

		Iterator<String> iterSrcFiles = srcFileNameMap.keySet().iterator();
		Iterator<String> iterDstFiles = dstFileNameMap.keySet().iterator();
		while(iterSrcFiles.hasNext()) {
			String currSrcFileName = iterSrcFiles.next();
			if(!dstFileNameMap.containsKey(currSrcFileName)) {
				movingFileNameSet.add(currSrcFileName);
			}
		}
		System.out.println("Discover moving " + movingFileNameSet.size() + " files from Source to Destination.");
		while(iterDstFiles.hasNext()) {
			String currDstFileName = iterDstFiles.next();
			if(!srcFileNameMap.containsKey(currDstFileName)) {
				removingFileNameSet.add(currDstFileName);
			}
		}
		System.out.println("Discover removing " + removingFileNameSet.size() + " files from Destination.");
		
		System.out.println("Deleting discover to be removed Destination files.");
		Iterator<String> iterRemovingFile = removingFileNameSet.iterator();
		while(iterRemovingFile.hasNext()) {
			String removingFileName = iterRemovingFile.next();
			File removingFile = dstFileNameMap.get(removingFileName);
			if(removingFile!=null) {
				try {
					removingFile.delete();
				} catch (Exception e) {
					System.out.println("ERROR: When deleting " + removingFileName + "file from destination.");
				}
			}
		}
		System.out.println("Deleted discovered from Destination files.");
		
		System.out.println("Copying discover to be copy from Source to Destination files.");
		Iterator<String> iterMovingFile = movingFileNameSet.iterator();
		while(iterMovingFile.hasNext()) {
			String movingFileName = iterMovingFile.next();
			File movingFile = srcFileNameMap.get(movingFileName);
			File newFile = new File(dstFolder + File.separator + movingFileName);
			InputStream is = null;
			OutputStream os = null;
			try {
				is = new FileInputStream(movingFile);
				os = new FileOutputStream(newFile);
				byte[] buffer = new byte[1024];
				int length = 0;
				while((length = is.read(buffer))>0) {
					os.write(buffer, 0, length);
				}
			} catch (Exception e) {
				System.out.println("ERROR: When copying " + movingFile.getAbsolutePath() + " to " + newFile.getAbsolutePath() + ".");
				e.printStackTrace();
			} finally {
				if(is!=null) {
					try {
						is.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
				if(os!=null) {
					try {
						os.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			}
		}
		System.out.println("Copied from Source to Destination files.");
		
	}
}
