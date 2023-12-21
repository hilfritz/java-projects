package itransport.image;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to delete old images (timestamp old) or
 * outdated images (as the configuration file changed) for the Dissemination server.
 * The image files include EMAS, JEYE-II and KPE.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dongyun
 * @version 1.0
 */

import java.util.Properties;
import java.util.TreeMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Vector;
import java.util.zip.CRC32;
import java.util.Enumeration;
import java.util.Vector;
import java.util.ArrayList;
import java.util.Date;
import java.io.FileInputStream;
import java.io.File;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.SimpleDateFormat;

public class HouseKeeping {
	protected static boolean _logFlag = false;
	protected String _EMAS_housekeeping_dir = null;
	protected String _JEYE2_housekeeping_dir = null;
	protected String _KPE_housekeeping_dir = null;
	protected String _TAXI_housekeeping_dir = null;
	// added for MJR#136
	protected String _PGS_housekeeping_dir = null;
	//
	protected static String _log_dir = null;
	protected final int _EMAS_IMAGE_FILE_LENGTH = 12;
	protected final int _JEYE2_IMAGE_FILE_LENGTH = 16;
	protected final int _KPE_IMAGE_FILE_LENGTH = 12;
	protected final String _JEYE2_CONFIG_FILE_NAME = "config.txt";
	int _interval = 0;
	int _keepTime = 0;
	int _delayDeleteTime = 0;
	// added for MJR#136
	int _PGS_keepTime = 0;
	//

	// added for Dissem enhancement
	protected String _GEN_XML_dir = null;
	int _GEN_XML_NO_PATTERN = 0;
	int[] _GEN_XML_keepTime;
	String[] _GEN_XML_PATTERN;

  /*
  String _GEN_PGS_PATTERN = null, _PGS_COMPANYINFO_FILE = null;
  int _GEN_PGS_keepTime = 0;
  Vector _GEN_PGS_COMPANYINFO = new Vector();
  */
 String _GEN_PGS_PATTERN = null;
 int _GEN_PGS_keepTime = 0;

	protected String _GEN_IMAGE_dir = null;
	int _GEN_IMAGE_keepTime = 0;

	protected String _GEN_STATIC_dir = null;
	int _GEN_STATIC_FILE_NO = 0, _GEN_STATIC_keepTime = 0;
	String[] _GEN_STATIC_PATTERN;

	//
	int _writeFileInterval = 0;
	String _EMASUniqueFileName = null, _KPEUniqueFileName = null, _TAXIUniqueFileName = null;
	int imageCount = 0;

	String[] _EMASImagesReplicatingFolders;

	String[] _EMASUniqueFilenameFiles;

  //application start here
  public static void main(String[] args)
  {
    if (args.length < 1)
    {
      System.err.println("Usage Error");
      System.err.println("Usage: java itransport.image.HouseKeeping parameter_file_name");
      System.exit(1);
    }

		// get the house keeping directory name
		HouseKeeping client = new HouseKeeping(args[0]);
		client.toRun();
		//HouseKeeping.renameValidImageWithCRC32("C:\\Users\\tphang\\Documents\\Code\\RP147\\dissem\\ea_itpt_dissem_housekeeping\\testFolder\\emas");
	}

 /** constructor, read property file */
  public HouseKeeping(String filename)
  {
    try
    {
      Properties pp = new Properties();
      FileInputStream fis = new FileInputStream(filename);
      pp.load(fis);
      fis.close();
      //log flag
      _EMAS_housekeeping_dir = pp.getProperty("EMAS_housekeeping_dir");
      _JEYE2_housekeeping_dir = pp.getProperty("JEYE2_housekeeping_dir");
      _KPE_housekeeping_dir = pp.getProperty("KPE_housekeeping_dir");
      _TAXI_housekeeping_dir = pp.getProperty("TAXI_housekeeping_dir");
      //added for MJR#136
      _PGS_housekeeping_dir = pp.getProperty("PGS_housekeeping_dir");
      //
      _log_dir = pp.getProperty("log_dir");
      _interval = Integer.parseInt(pp.getProperty("interval"))*1000;
      _keepTime = Integer.parseInt(pp.getProperty("Keep_time"))*1000;
      _delayDeleteTime = Integer.parseInt(pp.getProperty("Delay_delete_time"))*1000;
      //added for MJR#136
      _PGS_keepTime = Integer.parseInt(pp.getProperty("PGS_file_keep_time"))*1000;
      //
      //added for Dissem enhancement
      _GEN_XML_dir = pp.getProperty("GEN_XML_dir");
      _GEN_XML_NO_PATTERN = Integer.parseInt(pp.getProperty("GEN_XML_NO_PATTERN"));
      _GEN_XML_PATTERN = new String[_GEN_XML_NO_PATTERN];
      _GEN_XML_keepTime = new int[_GEN_XML_NO_PATTERN];
      for (int i=0; i<_GEN_XML_NO_PATTERN; i++)
      {
        _GEN_XML_PATTERN[i] = pp.getProperty("GEN_XML_PATTERN_"+i);
        _GEN_XML_keepTime[i] = Integer.parseInt(pp.getProperty("GEN_XML_KEEP_TIME_"+i))*1000;
      }

      _GEN_PGS_PATTERN = pp.getProperty("GEN_PGS_PATTERN");
      _GEN_PGS_keepTime = Integer.parseInt(pp.getProperty("GEN_PGS_KPPE_TIME"))*1000;
     // _PGS_COMPANYINFO_FILE = pp.getProperty("PGS_CONMANYINFO_FILE");
      /*
      BufferedReader br = new BufferedReader(new FileReader(_PGS_COMPANYINFO_FILE));
      String inLine = null;
      while ((inLine = br.readLine())!=null)
      {
        _GEN_PGS_COMPANYINFO.add(inLine.substring(0,inLine.indexOf("=")));
      }
      */

			_GEN_IMAGE_dir = pp.getProperty("GEN_IMAGE_dir");
			_GEN_IMAGE_keepTime = Integer.parseInt(pp.getProperty("GEN_IMAGE_KEEP_TIME")) * 1000;

      _GEN_STATIC_FILE_NO = Integer.parseInt(pp.getProperty("GEN_STATIC_FILE_NO"));
      _GEN_STATIC_PATTERN = new String[_GEN_STATIC_FILE_NO];
      for (int i=0; i<_GEN_STATIC_FILE_NO; i++)
      {
        _GEN_STATIC_PATTERN[i] = pp.getProperty("GEN_STATIC_PATTERN_"+i);
      }
      _GEN_STATIC_dir = pp.getProperty("GEN_STATIC_dir");
      _GEN_STATIC_keepTime = Integer.parseInt(pp.getProperty("GEN_STATIC_KEEP_TIME"))*1000;
      //
      _EMASUniqueFileName = pp.getProperty("EMASUnique_file_name");
      _KPEUniqueFileName = pp.getProperty("KPEUnique_file_name");
      _TAXIUniqueFileName = pp.getProperty("TAXIUnique_file_name");
      _writeFileInterval = Integer.parseInt(pp.getProperty("Write_file_interval"))*1000;
      
      _EMASImagesReplicatingFolders = pp.getProperty("EMAS_IMAGE_MUST_EXIST_FOLDER").split(";");
      _EMASUniqueFilenameFiles = pp.getProperty("EMAS_UNIQUE_FILENAMES_FILE").split(";");

      if (pp.getProperty("log_flag").equalsIgnoreCase("Y"))
      {
        _logFlag = true;
      }
      else
      {
        _logFlag = false;
      }
      HouseKeepingLog.start();
      new WriteUniqueFileName(
    		  _EMASUniqueFileName,
    		  _KPEUniqueFileName,
    		  _TAXIUniqueFileName,
    		  _EMAS_housekeeping_dir,
    		  _KPE_housekeeping_dir,
    		  _TAXI_housekeeping_dir,
    		  _writeFileInterval,
    		  _EMASImagesReplicatingFolders,
    		  _EMASUniqueFilenameFiles,
    		  _delayDeleteTime
    		  ).start();
      try
      {
        Thread.sleep(1000);//sleep for 1 second to let HouseKeepingLog thread ready
      }
      catch(Exception te)
      {
        te.printStackTrace();
      }
      HouseKeepingLog.logString("HouseKeeping restarted");
    }
    catch (Exception e)
    {
      System.err.println("failure during constructor");
      e.printStackTrace();
      System.exit(1);
    }
  }

	// ture loop to delete old image files
	private void toRun() {
		while (true) {
			// delete EMAS static image
			renameValidImageWithCRC32(_EMAS_housekeeping_dir);
			deleteImage(_EMAS_housekeeping_dir);
			// deleteImageForWrongCRCFormat(_EMAS_housekeeping_dir);

			// delete JEYE-II static image
			deleteImage(_JEYE2_housekeeping_dir, _JEYE2_IMAGE_FILE_LENGTH, true);
			// delete KPE satic image
			// deleteImage(_KPE_housekeeping_dir, _KPE_IMAGE_FILE_LENGTH, false);
			deleteImage(_KPE_housekeeping_dir);
			// delete TAXI static image
			deleteTaxiImage(_TAXI_housekeeping_dir);
			// added for MJR#136
			deletePGSFile(_PGS_housekeeping_dir);
			//
			// added for Dissem enhancement
			// delete generated XML files
			for (int i = 0; i < _GEN_XML_NO_PATTERN; i++) {
				deleteGENXML_IMAGEFile(_GEN_XML_dir, _GEN_XML_PATTERN[i], _GEN_XML_keepTime[i]);
			}
			// delete generated PGS XML files
			// for (int i=0; i<_GEN_PGS_COMPANYINFO.size(); i++)
			// {
			// deleteGENXML_IMAGEFile(_GEN_XML_dir,
			// _GEN_PGS_PATTERN+"_"+(String)_GEN_PGS_COMPANYINFO.get(i), _GEN_PGS_keepTime);
			deleteGENXML_IMAGEFile(_GEN_XML_dir, _GEN_PGS_PATTERN, _GEN_PGS_keepTime);
			// }
			// delete generated image files
			deleteGENXML_IMAGEFile(_GEN_IMAGE_dir);
			// delete generated static files
			for (int i = 0; i < _GEN_STATIC_FILE_NO; i++) {
				deleteGENXML_IMAGEFile(_GEN_STATIC_dir, _GEN_STATIC_PATTERN[i], _GEN_STATIC_keepTime);
			}
			//
			try {
				Thread.sleep(_interval);
			} catch (Exception te) {
				HouseKeepingLog.logString(te);
			}
		}
	}

	public static void renameValidImageWithCRC32(String imageFolder) {
		File imageFolderFile = null;
		try {
			imageFolderFile = new File(imageFolder);
			int count = 0;
			for (String imageFileName : imageFolderFile.list()) {
				int jpgPosition = imageFileName.indexOf(".jpg");
				int CRC32SepratorPosition = imageFileName.indexOf("_");
				
				boolean isJPGImage = jpgPosition != -1;
				boolean hasCRC32 = CRC32SepratorPosition != -1;
				boolean validFileNameStructure = jpgPosition > CRC32SepratorPosition;
				if (isJPGImage && hasCRC32 && validFileNameStructure) {
					String originalImageFilePath = imageFolder + File.separator + imageFileName;
					String fileNameWithoutCRC32 = imageFileName.substring(0, CRC32SepratorPosition);
					String CRC32 = imageFileName.substring(CRC32SepratorPosition + 1, jpgPosition);
					String calculatedCRC32 = getCRC32Hex(originalImageFilePath);

					boolean matchedCRC32 = calculatedCRC32.equalsIgnoreCase(CRC32);
					if (matchedCRC32) {
						// Rename the file and remove the CRC32 checksum
						String newFileName = fileNameWithoutCRC32 + ".jpg";
						String newImageFilePath = imageFolder + File.separator + newFileName;
						File originalFile = new File(originalImageFilePath);
						File newImageFile = new File(newImageFilePath);
						boolean renameSuccess = originalFile.renameTo(newImageFile);
						if(!renameSuccess) {
							HouseKeepingLog.logString("CRC32 Checksum: Cannot rename file " + imageFileName + " to " + newFileName);
						}
					} else {
						HouseKeepingLog.logString("CRC32 Checksum: WRONG CHECKSUM: " + imageFileName);
					}
				}
			}
		} catch (Throwable e) {
			System.err.println("Error during checking EMAS Image CRC32 checksum");
			e.printStackTrace();
		}
	}

	public static String getCRC32Hex(String checkingFilepath) {
		String result = "";
		InputStream inputStream = null;
		try {
			inputStream = new BufferedInputStream(new FileInputStream(checkingFilepath));
			CRC32 crc = new CRC32();
			int cnt;
			String enc = null;
			while ((cnt = inputStream.read()) != -1) {
				crc.update(cnt);
			}
			result = String.format("%08X", crc.getValue());
		} catch (Throwable e) {
			System.err.println("Error during calculating CRC32 checksum");
			e.printStackTrace();
		} finally {
			if (inputStream != null) {
				try {
					inputStream.close();
				} catch (Throwable e) {
					System.err.println("Error when closing InputStream: CRC32 checksum");
					e.printStackTrace();
				}
			}
		}
		return result;
	}
	
	// EMAS static image file format: XXXXHHMM.jpg
	// JEYE-II static image file format: JXXXXXX_HHMM.jpg
	// KPE static image file format: XXXXHHMM.jpg
	// delete old image files and outdated image files
	private void deleteImage(String deleteDir, int fileLen, boolean deleteOutdated) {
		File a_file = null, curr_file;
		Hashtable imageIDMap = new Hashtable();
		String[] file_list = null;
		String image_id, curr_image, prev_image;
		long curr_lastmodified, prev_lastmodified;
		BufferedReader br = null;

		try {
			// get the image id
			imageIDMap.clear();
			a_file = new File(deleteDir);
			file_list = a_file.list();
			for (int i = 0; i < file_list.length; i++) {
				if ((file_list[i].indexOf(".jpg") != -1) && (file_list[i].length() == fileLen)) {
					imageIDMap.put(file_list[i].substring(0, fileLen - 8), new Integer(0));
				}
			}
			// for each image id, delete the old ones, only keep the latest one copy
			Enumeration enum1 = imageIDMap.keys();
			while (enum1.hasMoreElements()) {
				image_id = (String) enum1.nextElement();
				prev_lastmodified = 0;
				prev_image = null;
				for (int i = 0; i < file_list.length; i++) {
					if ((file_list[i].indexOf(".jpg") != -1) && (file_list[i].length() == fileLen)
							&& (file_list[i].substring(0, fileLen - 8).equals(image_id))) {
						curr_file = new File(deleteDir, file_list[i]);
						curr_image = file_list[i];
						curr_lastmodified = curr_file.lastModified();
						if (curr_lastmodified > prev_lastmodified) {
							if (prev_image != null) {
								new File(deleteDir, prev_image).delete();
								HouseKeepingLog.logString(deleteDir + "/" + prev_image);
							}
							prev_image = curr_image;
							prev_lastmodified = curr_lastmodified;
						} else {
							curr_file.delete();
							HouseKeepingLog.logString(deleteDir + "/" + curr_image);
						}
					}
				}
			}
			// delete outdated image files (currently only apply for JEYE-II
			if (deleteOutdated) {
				try {
					String str = null;
					imageIDMap.clear();
					br = new BufferedReader(new FileReader(deleteDir + "/" + _JEYE2_CONFIG_FILE_NAME));
					str = br.readLine();
					while (str != null) {
						imageIDMap.put(str.substring(0, str.indexOf(",")) + "_", new Integer(0));
						str = br.readLine();
					}
					br.close();
					a_file = new File(deleteDir);
					file_list = a_file.list();
					for (int i = 0; i < file_list.length; i++) {
						if ((file_list[i].indexOf("jpg") != -1) && (file_list[i].length() == fileLen)) {
							if (!imageIDMap.containsKey(file_list[i].substring(0, fileLen - 8))) {
								new File(deleteDir, file_list[i]).delete();
								HouseKeepingLog.logString(deleteDir + "/" + file_list[i]);
							}
						}
					}
				} catch (Exception je) {
				}
			}
		} catch (Exception e) {
			HouseKeepingLog.logString(e);
		} finally {
			a_file = null;
			curr_file = null;
			file_list = null;
			br = null;
		}
	}
	
	private void deleteImageForWrongCRCFormat(String deleteDir) {
		
		File a_file = null, curr_file, prev_file;
		Hashtable imageIDMap = new Hashtable();
		String[] file_list = null;
		String image_id, curr_image, prev_image;
		long cur_lastcreated, prev_lastmodified, cur_time;

		try {
			long timeToPurge = _keepTime*60*1000;
			// get the image id
			imageIDMap.clear();
			a_file = new File(deleteDir);
			file_list = a_file.list();
			for (int i = 0; i < file_list.length; i++) {
				if (file_list[i].indexOf(".jpg") != -1) {
					imageIDMap.put(file_list[i].substring(0, file_list[i].length() - 8), new Integer(0));
				}
			}
			// for each image id, delete the old ones which has modify date older than the
			// keep time
			Enumeration enum1 = imageIDMap.keys();
			while (enum1.hasMoreElements()) {
				prev_lastmodified = 0;
				prev_file = null;
				prev_image = null;
				image_id = (String) enum1.nextElement();
				for (int i = 0; i < file_list.length; i++) {
					if ((file_list[i].indexOf(".jpg") != -1)
							//&& (file_list[i].substring(0, file_list[i].length() - 8).equals(image_id))
							) {
						curr_image = file_list[i];
						curr_file = new File(deleteDir, file_list[i]);
						BasicFileAttributes attr = Files.readAttributes(Paths.get(curr_file.toURI()), BasicFileAttributes.class);
						cur_time = new Date().getTime();
						cur_lastcreated= attr.creationTime().toMillis();

						if (cur_time - cur_lastcreated > timeToPurge) {
							curr_file.delete();
							HouseKeepingLog.logString(deleteDir + "/" + curr_image);
							
						}
					}
				}
			}
		} catch (Exception e) {
			HouseKeepingLog.logString(e);
		} finally {
			a_file = null;
			curr_file = null;
			file_list = null;
		}
	}

	private void deleteImage(String deleteDir) {
		File a_file = null, curr_file, prev_file;
		Hashtable imageIDMap = new Hashtable();
		String[] file_list = null;
		String image_id, curr_image, prev_image;
		long curr_lastmodified, prev_lastmodified;

		try {
			// get the image id
			imageIDMap.clear();
			a_file = new File(deleteDir);
			file_list = a_file.list();
			for (int i = 0; i < file_list.length; i++) {
				if (file_list[i].indexOf(".jpg") != -1) {
					imageIDMap.put(file_list[i].substring(0, file_list[i].length() - 8), new Integer(0));
				}
			}
			// for each image id, delete the old ones which has modify date older than the
			// keep time
			Enumeration enum1 = imageIDMap.keys();
			while (enum1.hasMoreElements()) {
				prev_lastmodified = 0;
				prev_file = null;
				prev_image = null;
				image_id = (String) enum1.nextElement();
				for (int i = 0; i < file_list.length; i++) {
					if ((file_list[i].indexOf(".jpg") != -1)
							&& (file_list[i].substring(0, file_list[i].length() - 8).equals(image_id))
							) {
						curr_image = file_list[i];
						curr_file = new File(deleteDir, file_list[i]);
						curr_lastmodified = curr_file.lastModified();
						if (curr_lastmodified > prev_lastmodified) {
							if (prev_image != null && (System.currentTimeMillis() - prev_lastmodified) > _keepTime) {
								new File(deleteDir, prev_image).delete();
								HouseKeepingLog.logString(deleteDir + "/" + prev_image);
							}
							prev_image = curr_image;
							prev_lastmodified = curr_lastmodified;
						} else {
							if ((System.currentTimeMillis() - curr_lastmodified) > _keepTime) {
								curr_file.delete();
								HouseKeepingLog.logString(deleteDir + "/" + curr_image);
							}
						}
					}
				}
			}
		} catch (Exception e) {
			HouseKeepingLog.logString(e);
		} finally {
			a_file = null;
			curr_file = null;
			file_list = null;
		}
	}

	// TAXI static image file format: xxx-yymmddhhmm-zzz.jpg
	private void deleteTaxiImage(String deleteDir) {
		File a_file = null, curr_file, prev_file;
		Hashtable table = new Hashtable();
		String[] file_list = null;
		String image_id, curr_image, prev_image;
		long curr_lastmodified, prev_lastmodified;

		try {
			// get the image id
			table.clear();
			a_file = new File(deleteDir);
			file_list = a_file.list();
			for (int i = 0; i < file_list.length; i++) {
				if (file_list[i].indexOf(".jpg") != -1) {
					table.put(file_list[i].substring(0, 3), new Integer(0));
				}
			}
			// for each image id, delete the old ones which has modify date older than the
			// keep time
			Enumeration enum1 = table.keys();
			while (enum1.hasMoreElements()) {
				prev_lastmodified = 0;
				prev_file = null;
				prev_image = null;
				image_id = (String) enum1.nextElement();
				for (int i = 0; i < file_list.length; i++) {
					if ((file_list[i].indexOf(".jpg") != -1) && (file_list[i].substring(0, 3).equals(image_id))) {
						curr_image = file_list[i];
						curr_file = new File(deleteDir, file_list[i]);
						curr_lastmodified = curr_file.lastModified();
						if (curr_lastmodified > prev_lastmodified) {
							if (prev_image != null && (System.currentTimeMillis() - prev_lastmodified) > _keepTime) {
								new File(deleteDir, prev_image).delete();
								HouseKeepingLog.logString(deleteDir + "/" + prev_image);
							}
							prev_image = curr_image;
							prev_lastmodified = curr_lastmodified;
						} else {
							if ((System.currentTimeMillis() - curr_lastmodified) > _keepTime) {
								curr_file.delete();
								HouseKeepingLog.logString(deleteDir + "/" + curr_image);
							}
						}
					}
				}
			}
		} catch (Exception e) {
			HouseKeepingLog.logString(e);
		} finally {
			a_file = null;
			curr_file = null;
			file_list = null;
		}
	}

	// added for MJR#136
	private void deletePGSFile(String deleteDir) {
		File a_file = null, curr_file, prev_file;
		String[] file_list = null;
		String curr_file_name, prev_file_name;
		long curr_lastmodified, prev_lastmodified;

		try {
			prev_lastmodified = 0;
			prev_file_name = null;

			a_file = new File(deleteDir);
			file_list = a_file.list();
			for (int i = 0; i < file_list.length; i++) {
				if (file_list[i].startsWith("PGS") && file_list[i].endsWith("txt") && file_list[i].length() == 22) {
					curr_file_name = file_list[i];
					curr_file = new File(deleteDir, file_list[i]);
					curr_lastmodified = curr_file.lastModified();
					if (curr_lastmodified > prev_lastmodified) {
						// System.out.println("timeDiff:"+(System.currentTimeMillis() -
						// prev_lastmodified));
						if (prev_file_name != null
								&& (System.currentTimeMillis() - prev_lastmodified) > _PGS_keepTime) {
							new File(deleteDir, prev_file_name).delete();
							HouseKeepingLog.logString(deleteDir + "/" + prev_file_name);
						}
						prev_file_name = curr_file_name;
						prev_lastmodified = curr_lastmodified;
					} else {
						if ((System.currentTimeMillis() - curr_lastmodified) > _keepTime) {
							curr_file.delete();
							HouseKeepingLog.logString(deleteDir + "/" + curr_file_name);
						}
					}
				}
			}
		} catch (Exception e) {
			HouseKeepingLog.logString(e);
		} finally {
			a_file = null;
			curr_file = null;
			file_list = null;
		}
	}
//

	// added for Dissem enhancement
	private void deleteGENXML_IMAGEFile(String deleteDir, String pattern, int keepTime) {
		File a_file = null, curr_file, prev_file = null;
		String[] file_list = null;
		String image_id, curr_image, prev_image = null;
		long curr_lastmodified, prev_lastmodified = 0;

		try {
			a_file = new File(deleteDir);
			file_list = a_file.list();
			if(file_list != null) {
				for (int i = 0; i < file_list.length; i++) {
					curr_image = file_list[i];
					if (curr_image.startsWith(pattern)) {
						curr_file = new File(deleteDir, file_list[i]);
						curr_lastmodified = curr_file.lastModified();
						if (curr_lastmodified > prev_lastmodified) {
							if (prev_image != null && (System.currentTimeMillis() - prev_lastmodified) > keepTime) {
								new File(deleteDir, prev_image).delete();
								HouseKeepingLog.logString(deleteDir + "/" + prev_image);
							}
							prev_image = curr_image;
							prev_lastmodified = curr_lastmodified;
						} else {
							if ((System.currentTimeMillis() - curr_lastmodified) > keepTime) {
								curr_file.delete();
								HouseKeepingLog.logString(deleteDir + "/" + curr_image);
							}
						}
					}
				}
			}
		} catch (Exception e) {
			HouseKeepingLog.logString(e);
		} finally {
			a_file = null;
			curr_file = null;
			file_list = null;
		}
	}

	private void deleteGENXML_IMAGEFile(String deleteDir) {
		File a_file = null, curr_file, prev_file;
		Hashtable table = new Hashtable();
		String[] file_list = null;
		String image_id, curr_image, prev_image;
		long curr_lastmodified, prev_lastmodified;

		try {
			// get the image id
			table.clear();
			a_file = new File(deleteDir);
			file_list = a_file.list();
			for (int i = 0; i < file_list.length; i++) {
				if (file_list[i].indexOf(".jpg") != -1) {
					table.put(file_list[i].substring(0, file_list[i].indexOf("_")), new Integer(0));
				}
			}
			// for each image id, delete the old ones which has modify date older than the
			// keep time
			Enumeration enum1 = table.keys();
			while (enum1.hasMoreElements()) {
				prev_lastmodified = 0;
				prev_file = null;
				prev_image = null;
				image_id = (String) enum1.nextElement();
				for (int i = 0; i < file_list.length; i++) {
					if ((file_list[i].indexOf(".jpg") != -1)
							&& (file_list[i].substring(0, file_list[i].indexOf("_")).equals(image_id))) {
						curr_image = file_list[i];
						curr_file = new File(deleteDir, file_list[i]);
						curr_lastmodified = curr_file.lastModified();
						if (curr_lastmodified > prev_lastmodified) {
							if (prev_image != null
									&& (System.currentTimeMillis() - prev_lastmodified) > _GEN_IMAGE_keepTime) {
								new File(deleteDir, prev_image).delete();
								HouseKeepingLog.logString(deleteDir + "/" + prev_image);
							}
							prev_image = curr_image;
							prev_lastmodified = curr_lastmodified;
						} else {
							if ((System.currentTimeMillis() - curr_lastmodified) > _GEN_IMAGE_keepTime) {
								curr_file.delete();
								HouseKeepingLog.logString(deleteDir + "/" + curr_image);
							}
						}
					}
				}
			}
		} catch (Exception e) {
			HouseKeepingLog.logString(e);
		} finally {
			a_file = null;
			curr_file = null;
			file_list = null;
		}

	}
	//
}