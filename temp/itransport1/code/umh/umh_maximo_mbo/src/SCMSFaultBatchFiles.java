import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;
import java.util.Properties;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;
import org.apache.regexp.RE;

import sun.misc.BASE64Decoder;

public class SCMSFaultBatchFiles {
	// Log4J Logger
	private static final Logger logger = Logger.getLogger(SCMSFaultBatchFiles.class);

	private static String LINE_FAULT = "LF";
	private static String BLACKOUT = "BO";
	private static String WATCH_DOG = "WD";
	private static String FLASHING_YELLOW = "FY";
	private static String LF0 = "LF:0";

	public static void main(String[] args) {
		if (args != null && args.length > 0) {
			String filename = args[0];

			SCMSFaultBatchFiles scmsFaultBatch = new SCMSFaultBatchFiles();
			scmsFaultBatch.processSCATSFile(filename);
		}
	}

	public void SCMSFaultBatchFilesCheck() {
		Connection connection;
		Statement statement;
		String serverName;
		String portNumber;
		String sid;
		String DBusername;
		String decDbPassword;
		String scmsDate;
		String filename;

		logger.info("(SCMSFaultBatchFiles) Start retrieving from the file : " + new Date());

		connection = null;
		statement = null;
		serverName = new String();
		portNumber = new String();
		sid = new String();
		DBusername = new String();
		String encDbPassword = new String();
		decDbPassword = new String();
		Properties pt = new Properties();
		scmsDate = "";
		filename = "";

		try {
			final InputStream configStream = new FileInputStream("umh.properties");		
			//InputStream configStream = new FileInputStream("C:\\Users\\ssusu\\workspace_UMH_maximo\\config\\umh.properties");
			
			pt.load(configStream);
			serverName = pt.getProperty("PTY_DBSERVERNAME");
			portNumber = pt.getProperty("PTY_DBPORTNUMBER");
			sid = pt.getProperty("PTY_DBSID");
			DBusername = pt.getProperty("PTY_DBUSERNAME");
			encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
			final byte dec[] = (new BASE64Decoder()).decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");
			configStream.close();
		} catch (IOException ioe) {
			ioe.printStackTrace();
			logger.error("IO Exception :", ioe);
		}

		try {
			final String driverName = "oracle.jdbc.driver.OracleDriver";
			Class.forName(driverName);

			final String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
			connection = DriverManager.getConnection(url, DBusername, decDbPassword);

			final StringBuffer SQLstatement = new StringBuffer(
					"SELECT LOGDATETIME, TO_CHAR(TO_DATE(SUBSTR(filename,5,8),'YYYYMMDD'),'DD-MON-YYYY') scmsdate, filename ");
			SQLstatement.append("FROM ( ");
			SQLstatement.append("  SELECT * FROM UMHINTERFACE.ITPT_FTPDONE_TEMP_T ");
			SQLstatement.append("  WHERE UPPER(FILENAME) LIKE 'SCMS%' ");
			SQLstatement.append("  AND PROCESSEDALREADY='true' ");
			SQLstatement.append("  AND PROCESSEDOK='true' ");
			SQLstatement.append("  ORDER BY LOGDATETIME DESC ");
			SQLstatement.append(") ");
			SQLstatement.append("WHERE ROWNUM <= 1 ");

			statement = connection.createStatement();
			final ResultSet rs = statement.executeQuery(SQLstatement.toString());
			if (rs.next()) {
				scmsDate = rs.getString(2);
				filename = rs.getString(3);
			}

			if (rs != null) {
				rs.close();
			}

			if (statement != null) {
				statement.close();
			}

			logger.info("SCMSDate = " + scmsDate);

			if (scmsDate != null && scmsDate.trim().length() > 0) {
				String SQLstatement2 = "SELECT COUNT(*) FROM UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T WHERE SCMS_FAULTDATE = '"
						+ scmsDate + "' ";
				statement = connection.createStatement();
				ResultSet rs1 = statement.executeQuery(SQLstatement2);
				if (rs1.next()) {
					int total = rs1.getInt(1);
					if (total > 0) {
						logger.info("SCMS records already exists in database.");
						filename = "";
					}
				}
				if (rs1 != null) {
					rs1.close();
				}

				if (statement != null) {
					statement.close();
				}
			}
		} catch (Exception e) {
			filename = "";
			e.printStackTrace();
			logger.error("Encountered exception = ", e);
		}

		try {
			if (statement != null) {
				statement.close();
			}
			if (connection != null) {
				connection.close();
			}
		} catch (SQLException e) {
			e.printStackTrace();
			logger.error("Encountered SQLException upon closing the statement = ", e);
		}

		logger.info("Filename = " + filename);

		if (filename != null && filename.trim().length() > 0) {
			processSCATSFile(filename);
		}

		return;
	}

	public void processSCATSFile(String filename) {
		Connection connection = null;
		Statement statement = null;

		String serverName = new String();
		String portNumber = new String();
		String sid = new String();
		String DBusername = new String();
		String encDbPassword = new String();
		String decDbPassword = new String();
		String dirLog = new String();
		Properties pt = new Properties();

		final String faultTypes = "PL,LF";
		FileReader file = null;
		BufferedReader fileInput = null;
		Hashtable sites = new Hashtable();

		int lineNo = 0;		

		try {
			InputStream configStream = new FileInputStream("umh.properties");
			//InputStream configStream = new FileInputStream("C:\\Users\\ssusu\\workspace_UMH_maximo\\config\\umh.properties");
			pt.load(configStream);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
			portNumber = pt.getProperty("PTY_DBPORTNUMBER");
			sid = pt.getProperty("PTY_DBSID");
			DBusername = pt.getProperty("PTY_DBUSERNAME");
			encDbPassword = pt.getProperty("PTY_ENCUMHDBLOGIN");
			dirLog = pt.getProperty("PTY_DIR_LOG");

			// just for test			
			//dirLog = "C:\\Users\\ssusu\\Documents\\TEMWorkspace\\ftp_log\\";

			final byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encDbPassword);
			decDbPassword = new String(dec, "UTF8");

			configStream.close();
		} catch (IOException ioe) {
			ioe.printStackTrace();
			logger.error("IO Exception :", ioe);
		}

		try {
			// Get current time
			long start = System.currentTimeMillis();

			final SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			final java.util.Date now = new java.util.Date();
			final String dailylogDate = simpledateformat.format(now);
			final FileWriter fileScms = new FileWriter(dirLog + "SCMSFaultBatch" + dailylogDate + ".txt", true);
			final PrintWriter fileOutput = new PrintWriter(fileScms);

			final SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			String currentDate = sdf.format(new Date());

			final String foldername = ".//ITPT_FTP_LOG/";
			String folderfilename = filename;
			folderfilename = foldername.concat(filename);

			// just for testing			
			//folderfilename = "C:\\Users\\ssusu\\Documents\\TEMWorkspace\\ftp_log\\SCMS20170716.txt";

			// Open the file
			file = new FileReader(folderfilename);
			fileInput = new BufferedReader(file);

			// Connect to ITPT_FTP_SCMS_FAULT_TEMP_T database table
			// Load the JDBC driver
			final String driverName = "oracle.jdbc.driver.OracleDriver";
			Class.forName(driverName);

			// set transaction levels on JDBC rose an error
			// READ_COMMITTED and SERIALIZABLE are the only valid transaction levels

			// Create a connection to the database
			final String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
			connection = DriverManager.getConnection(url, DBusername, decDbPassword);
			connection.setAutoCommit(true);

			StringBuffer SQLstatement = new StringBuffer("ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY-MM-DD HH24:MI:SS'");
			statement = connection.createStatement();
			statement.executeUpdate(SQLstatement.toString());
			statement.close();

			if ("".equalsIgnoreCase(filename) || filename == null) {
				fileOutput.println("There is no SCMS file found to be processed on " + currentDate + ".");
				return;
			}
			fileOutput.println("SCMSFaultBatchFiles code's last modified date : 20170727.");
			fileOutput.println("Processing " + filename + " file starts on " + currentDate + ".");

			final List alarmCloses = new ArrayList();
			final List alarmOpens = new ArrayList();
			String text = new String();
			StringBuffer debugMessage = null;
			final RE r = new RE("RC([:digit:]*)[:space:]*([:digit:][:digit:]+) ");
			while ((text = fileInput.readLine()) != null) {
				lineNo++;
				debugMessage = new StringBuffer();

				final boolean matched = r.match(text.trim());
				if (matched) {
					String sourceName = "";
					String siteName = "";
					String faultDate = "";
					String faultTime = "";
					String scmsMessage = "";
					final StringBuffer sb = new StringBuffer();

					// Iterate with spaces
					int tokenIdx = 1;
					final StringTokenizer stspace = new StringTokenizer(text, " ");
					while (stspace.hasMoreTokens()) {
						// Date
						if (tokenIdx == 1) {
							faultDate = stspace.nextToken();
							tokenIdx++;

							System.out.print("Date[" + faultDate + "] ");
							debugMessage.append("Date[" + faultDate + "] ");
						}
						// Time
						else if (tokenIdx == 2) {
							faultTime = stspace.nextToken();
							tokenIdx++;

							System.out.print("Time[" + faultTime + "] ");
							debugMessage.append("Time[" + faultTime + "] ");
						}
						// Source
						else if (tokenIdx == 3) {
							sourceName = stspace.nextToken();
							tokenIdx++;

							String regionNo = "";
							final StringTokenizer st1 = new StringTokenizer(sourceName, "C");
							while (st1.hasMoreTokens()) {
								regionNo = regionNo.concat(st1.nextToken());
							}
							sourceName = regionNo;

							System.out.print("Source[" + sourceName + "] ");
							debugMessage.append("Source[" + sourceName + "] ");
						}
						// Site
						else if (tokenIdx == 4) {
							siteName = stspace.nextToken();
							tokenIdx++;

							System.out.print("Site[" + siteName + "] ");
							debugMessage.append("Site[" + siteName + "] ");
						} else {
							if (sb.length() > 0) {
								sb.append(" ");
							}
							sb.append(stspace.nextToken());
						}
					}

					final String lastLine = sb.toString();
					System.out.print("LastLine[" + lastLine + "] ");
					System.out.println("");
					scmsMessage = lastLine;

					fileOutput.println(debugMessage);
					fileOutput.println("LastLine[" + lastLine + "] ");

					String strCode = "";
					int lastFoundSpaceIdx = lastLine.lastIndexOf(" ");
					if (lastLine != null && lastFoundSpaceIdx != -1) {
						strCode = lastLine.substring(lastFoundSpaceIdx + 1, lastLine.length());
						System.out.println("found String = " + strCode);
						fileOutput.println("found String = " + strCode);
					}

					final List faultTypeList = new ArrayList();
					final StringTokenizer faultToken = new StringTokenizer(faultTypes, ",");
					while (faultToken.hasMoreTokens()) {
						faultTypeList.add(faultToken.nextToken().trim());
					}

					boolean faultTypePattern = false;
					for (int i = 0; i < faultTypeList.size(); i++) {
						if (lastLine.startsWith(faultTypeList.get(i).toString()))
							faultTypePattern = true;
					}

					if (faultTypePattern) {
						System.out.println("sourceName = " + (sourceName + siteName));
						fileOutput.println("sourceName = " + (sourceName + siteName));						

						if (!sites.containsKey(sourceName + siteName)) {
							sites.put(sourceName + siteName, new TLSStatus());
						}

						TLSStatus tlsStatus = (TLSStatus) sites.get(sourceName + siteName);

						if (lastLine.startsWith(LINE_FAULT)) {
							scmsMessage = lastLine;

							Hashtable lfTbl = getLFStatusAndSeq(connection, sourceName, siteName, faultDate,
									fileOutput);
							boolean canUpdate = ((Boolean) lfTbl.get("CAN_UPDATE")).booleanValue();
							int scms_seq = ((Integer) lfTbl.get("SEQ")).intValue();
							if (canUpdate && !LF0.equals(scmsMessage)) {

								int success = 0;
								System.out.print(
										"seqNo[" + tlsStatus.getLFSeqNo() + "] scmsMessage[" + scmsMessage + "] ");

								SQLstatement = new StringBuffer(
										"UPDATE UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T SET SCMS_MESSAGE = '"
												+ scmsMessage + "' ");
								SQLstatement.append("WHERE SCMS_SEQ = ");
								SQLstatement.append(scms_seq);

								statement = connection.createStatement();
								success = statement.executeUpdate(SQLstatement.toString());
								statement.close();
								fileOutput.println("startsWith(LINE_FAULT) => " + SQLstatement.toString()
										+ "=> no. of row updated = " + success);
							}

						}				

						if (lastLine.startsWith("PL")) {
							boolean canInsert = false;
							boolean canUpdate = false;
							long seqNo = 0;

							// Alarm Open
							alarmOpens.clear();
							if (!tlsStatus.getLFStatus() && strCode.indexOf(LINE_FAULT) != -1) {
								//seqNo = getSeqNo(connection);
								//tlsStatus.setLFSeqNo(seqNo);

								alarmOpens.add(LINE_FAULT);

								tlsStatus.setLFStatus(true);

								System.out.println("----> Alarm Open for LF");
								fileOutput.println("Alarm Open for LF");
							}
							if (!tlsStatus.getWDStatus() && strCode.indexOf(WATCH_DOG) != -1) {
								//seqNo = getSeqNo(connection);
								//tlsStatus.setWDSeqNo(seqNo);

								alarmOpens.add(WATCH_DOG);

								tlsStatus.setWDStatus(true);

								System.out.println("----> Alarm Open for WD");
								fileOutput.println("Alarm Open for WD");
							}
							if (!tlsStatus.getBOStatus() && strCode.indexOf(BLACKOUT) != -1) {
								//seqNo = getSeqNo(connection);
								//tlsStatus.setBOSeqNo(seqNo);

								alarmOpens.add(BLACKOUT);

								tlsStatus.setBOStatus(true);

								System.out.println("----> Alarm Open for BO");
								fileOutput.println("Alarm Open for BO");
							}
							if (!tlsStatus.getFYStatus() && strCode.indexOf(FLASHING_YELLOW) != -1) {
								//seqNo = getSeqNo(connection);
								//tlsStatus.setFYSeqNo(seqNo);

								alarmOpens.add(FLASHING_YELLOW);

								tlsStatus.setFYStatus(true);

								System.out.println("----> Alarm Open for FY");
								fileOutput.println("Alarm Open for FY");
							}

							for (int i = 0; alarmOpens != null && i < alarmOpens.size(); i++) {
								canInsert = true;
								seqNo = 0;

								final String faultType = (String) alarmOpens.get(i);
//								if (LINE_FAULT.equalsIgnoreCase(faultType)) {
//									seqNo = tlsStatus.getLFSeqNo();
//								} else if (BLACKOUT.equalsIgnoreCase(faultType)) {
//									seqNo = tlsStatus.getBOSeqNo();
//								} else if (FLASHING_YELLOW.equalsIgnoreCase(faultType)) {
//									seqNo = tlsStatus.getFYSeqNo();
//								} else if (WATCH_DOG.equalsIgnoreCase(faultType)) {
//									seqNo = tlsStatus.getWDSeqNo();
//								}

								// Search for the previous record with the same region and source, if there is an open
								// alarm
								// then no need to insert into database
								final StringBuffer SQLstatement1 = new StringBuffer();
								SQLstatement1.append("SELECT SCMS_FAULTDATE, SCMS_FAULTTIME, SCMS_SEQ, SCMS_STATUS ");
								SQLstatement1.append("FROM UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T ");
								SQLstatement1.append("WHERE SCMS_FAULTTYPE='" + faultType + "' ");
								SQLstatement1.append("AND SCMS_REGION='" + sourceName + "' ");
								SQLstatement1.append("AND SCMS_SOURCE='" + siteName + "' ");
								// SQLstatement1.append("ORDER BY
								// TO_CHAR(TO_DATE(SCMS_FAULTDATE),'YYYY/MM/DD')||SCMS_FAULTTIME DESC ");
								SQLstatement1.append("ORDER BY SCMS_SEQ DESC ");

								final PreparedStatement pstmt = connection.prepareStatement(SQLstatement1.toString());
								final ResultSet rs = pstmt.executeQuery();
								if (rs.next()) {
									final String faultDateStr = rs.getString(1);
									final String faultTimeStr = rs.getString(2);
									final int scms_seq = rs.getInt(3);
									final String status = rs.getString(4);

									if ("OPEN".equalsIgnoreCase(status)) {
										System.out.println("Found opening alarm for SCMS_SEQ [" + faultDateStr + " "
												+ faultTimeStr + "] = " + scms_seq);
										fileOutput.println("Found opening alarm for SCMS_SEQ [" + faultDateStr + " "
												+ faultTimeStr + "] = " + scms_seq);

										canInsert = false;
									}
								}

								rs.close();
								pstmt.close();

								if (canInsert) {
									
									//once system can really need to insert the record then new seqNo should be created 
									//Added by Su 20170706
									seqNo = getSeqNo(connection);
									if (LINE_FAULT.equalsIgnoreCase(faultType)) {										
										tlsStatus.setLFSeqNo(seqNo);
									} else if (BLACKOUT.equalsIgnoreCase(faultType)) {
										tlsStatus.setBOSeqNo(seqNo);
									} else if (FLASHING_YELLOW.equalsIgnoreCase(faultType)) {
										tlsStatus.setFYSeqNo(seqNo);
									} else if (WATCH_DOG.equalsIgnoreCase(faultType)) {
										tlsStatus.setWDSeqNo(seqNo);
									}
									
									SQLstatement = new StringBuffer(
											"INSERT INTO UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T (SCMS_SEQ, SCMS_FAULTDATE, SCMS_FAULTTIME, SCMS_REGION, SCMS_SOURCE, SCMS_FAULTTYPE, SCMS_STATUS, SCMS_RESOLVEDATE, SCMS_RESOLVETIME, SCMS_MESSAGE, WONUM, PROCESSEDOK) ");
									SQLstatement.append("VALUES(" + seqNo + ",'" + faultDate + "','" + faultTime + "','"
											+ sourceName + "','" + siteName + "','" + faultType + "','OPEN','','','"
											+ scmsMessage + "','', 'false')");

									System.out.println("SQL Alarm Open = " + SQLstatement);
									fileOutput.println("SQL Alarm Open = " + SQLstatement);

									statement = connection.createStatement();
									statement.executeUpdate(SQLstatement.toString());
									statement.close();
								}
							} // end for

							// Alarm Close
							alarmCloses.clear();
							if (tlsStatus.getLFStatus() && strCode.indexOf(LINE_FAULT) == -1) {
								// seqNo = tlsStatus.getWDSeqNo();
								alarmCloses.add(LINE_FAULT);

								tlsStatus.setLFStatus(false);

								System.out.println("----> Alarm Close for LF");
								fileOutput.println("Alarm Close for LF");
							}
							if (tlsStatus.getWDStatus() && strCode.indexOf(WATCH_DOG) == -1) {
								// seqNo = tlsStatus.getWDSeqNo();
								alarmCloses.add(WATCH_DOG);

								tlsStatus.setWDStatus(false);

								System.out.println("----> Alarm Close for WD");
								fileOutput.println("Alarm Close for WD");
							}
							if (tlsStatus.getBOStatus() && strCode.indexOf(BLACKOUT) == -1) {
								// seqNo = tlsStatus.getBOSeqNo();
								alarmCloses.add(BLACKOUT);

								tlsStatus.setBOStatus(false);

								System.out.println("----> Alarm Close for BO");
								fileOutput.println("Alarm Close for BO");
							}
							if (tlsStatus.getFYStatus() && strCode.indexOf(FLASHING_YELLOW) == -1) {
								// seqNo = tlsStatus.getFYSeqNo();
								alarmCloses.add(FLASHING_YELLOW);

								tlsStatus.setFYStatus(false);

								System.out.println("----> Alarm Close for FY");
								fileOutput.println("Alarm Close for FY");
							}

							for (int i = 0; alarmCloses != null && i < alarmCloses.size(); i++) {
								seqNo = 0;
								canUpdate = false;								

								String faultType = (String) alarmCloses.get(i);

								final StringBuffer SQLstatement1 = new StringBuffer(
										"SELECT SCMS_FAULTDATE, SCMS_FAULTTIME, SCMS_SEQ, SCMS_STATUS ");
								SQLstatement1.append("FROM UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T ");
								SQLstatement1.append("WHERE SCMS_FAULTTYPE='" + faultType + "' ");
								SQLstatement1.append("AND SCMS_REGION='" + sourceName + "' ");
								SQLstatement1.append("AND SCMS_SOURCE='" + siteName + "' ");
								SQLstatement1.append("ORDER BY SCMS_SEQ DESC ");
								// SQLstatement1.append("ORDER BY
								// TO_CHAR(TO_DATE(SCMS_FAULTDATE),'YYYY/MM/DD')||SCMS_FAULTTIME DESC ");

								final PreparedStatement pstmt = connection.prepareStatement(SQLstatement1.toString());
								final ResultSet rs = pstmt.executeQuery();
								if (rs.next()) {
									final String faultDateStr = rs.getString(1);
									final String faultTimeStr = rs.getString(2);
									int scms_seq = rs.getInt(3);
									final String status = rs.getString(4);

									System.out.println(
											"SCMS_SEQ [" + faultDateStr + " " + faultTimeStr + "] = " + scms_seq);
									fileOutput.println(
											"SCMS_SEQ [" + faultDateStr + " " + faultTimeStr + "] = " + scms_seq);
									if ("OPEN".equalsIgnoreCase(status)) {
										System.out.println("Found an opening alarm and need to be close for SCMS_SEQ ["
												+ faultDateStr + " " + faultTimeStr + "] = " + scms_seq);
										fileOutput.println("Found an opening alarm and need to be close for SCMS_SEQ ["
												+ faultDateStr + " " + faultTimeStr + "] = " + scms_seq);

										seqNo = scms_seq;
										canUpdate = true;										
									}
								}

								rs.close();
								pstmt.close();

								if (canUpdate) {
									int success = 0;
									SQLstatement = new StringBuffer(
											"UPDATE UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T SET SCMS_STATUS = 'CLOSE', SCMS_RESOLVEDATE = '"
													+ faultDate + "', SCMS_RESOLVETIME = '" + faultTime + "' ");
									SQLstatement.append("WHERE SCMS_SEQ = ");
									SQLstatement.append(seqNo);

									System.out.println("SQL Alarm Close = " + SQLstatement);
									//fileOutput.println("SQL Alarm Close = " + SQLstatement);

									statement = connection.createStatement();
									success = statement.executeUpdate(SQLstatement.toString());									
									statement.close();
									fileOutput.println("sourceName = " +(sourceName + siteName)+ "=>SQL Alarm Close = " + SQLstatement+"=> no. of row updated = " + success);
								}
							} // end for alarmCloses

							//if remove here the next line will add again, that's why no use to remove here
							// remove the close alarm to save up the memory heap
							//if (sites.containsKey(sourceName + siteName)) {
								//sites.remove(sourceName + siteName);
								//fileOutput.println("SQL Alarm Close =sites.remove= " + sites.size());
							//}
							
						} // end starts with 'PL'								
						
						sites.put(sourceName + siteName, tlsStatus);
					} // start with PL or LF
					System.out.println("===========================================================");
					fileOutput.println("===========================================================");
				} // match
				
			}

			// Get elapsed time in milliseconds
			long elapsedTimeMillis = System.currentTimeMillis() - start;
			fileOutput.println("File processing end on " + currentDate + ", and it took " + (elapsedTimeMillis / 1000F)
					+ " seconds.");
			sites.clear();
			fileOutput.println("sites.size()"+sites.size());

			fileOutput.println();
			fileOutput.close();

			// commit
			//connection.commit();
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered Exception = ", e);

			// rollback
			/*
			 * try
			 * {
			 * connection.rollback();
			 * }
			 * catch (SQLException e1)
			 * {
			 * e1.printStackTrace();
			 * }
			 */

			try {
				final SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				final java.util.Date now = new java.util.Date();
				final String dailylogDate = simpledateformat.format(now);
				final FileWriter file2 = new FileWriter(
						".//ERRORLOG//SCMSFaultBatchFilesErrorLog" + dailylogDate + ".txt", true);
				final PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Line[" + lineNo + "] - Date[" + new java.util.Date() + "] - Exception Error :"
						+ getStackTrace(e));
				fileOutput.println();
				fileOutput.close();
			} catch (IOException ioe) {
				ioe.printStackTrace();
				logger.error("(SCMSFaultBatchFiles) IOException error = ", ioe);
			}
		} finally {
			try {
				if (statement != null) {
					statement.close();
				}

				if (connection != null) {
					connection.close();
				}

				if (file != null) {
					file.close();
				}

				if (fileInput != null) {
					fileInput.close();
				}
			} catch (IOException e) {
				e.printStackTrace();
				logger.error("Encountered IOException upon closing the file = ", e);
			} catch (SQLException e) {
				e.printStackTrace();
				logger.error("Encountered SQLException upon closing the statement = ", e);
			}
		}
	}

	private final int getSeqNo(Connection conn) throws SQLException {
		final PreparedStatement pstmt = conn.prepareStatement("SELECT SCMSFAULTSEQ.NEXTVAL FROM DUAL");
		final ResultSet rset = pstmt.executeQuery();
		rset.next();

		final int result = rset.getInt(1);

		rset.close();
		pstmt.close();

		return result;
	}
	
	//Added by Su 20170726
	private final Hashtable getLFStatusAndSeq(Connection conn, String sourceName, String siteName, String faultDate,
			PrintWriter fileOutput) throws SQLException {

		final StringBuffer SQLstatementLF = new StringBuffer();
		SQLstatementLF.append("SELECT SCMS_FAULTDATE, SCMS_FAULTTIME, SCMS_SEQ, SCMS_STATUS,SCMS_MESSAGE ");
		SQLstatementLF.append("FROM UMHINTERFACE.ITPT_FTP_SCMS_FAULT_TEMP_T ");
		SQLstatementLF.append("WHERE SCMS_FAULTTYPE='LF' ");
		SQLstatementLF.append("AND SCMS_REGION='" + sourceName + "' ");
		SQLstatementLF.append("AND SCMS_SOURCE='" + siteName + "' ");
		SQLstatementLF.append("AND SCMS_FAULTDATE='" + faultDate + "' ");
		SQLstatementLF.append("ORDER BY SCMS_SEQ DESC ");

		final PreparedStatement pstmt = conn.prepareStatement(SQLstatementLF.toString());
		final ResultSet rs = pstmt.executeQuery();
		String faultDateStr = "";
		String faultTimeStr = "";
		int scms_seq = 0;
		String status = "";
		String message = "";
	    boolean canUpdate = false;
		Hashtable lfTbl = new Hashtable();

		if (rs.next()) {
			faultDateStr = rs.getString(1);
			faultTimeStr = rs.getString(2);
			scms_seq = rs.getInt(3);
			status = rs.getString(4);
			message = rs.getString(5);
			fileOutput
					.println("Last line of LF => sourceName:[" + sourceName + "], siteName:[" + siteName + "], SCMS_SEQ ["
							+ faultDateStr + " " + faultTimeStr + "] = " + scms_seq + ", status:[" + status + "], SCMS_MESSAGE:["+message+"]");
		}
		rs.close();
		pstmt.close();
		if ("OPEN".equals(status) && !message.startsWith(LINE_FAULT)){
			canUpdate = true;
		}
		lfTbl.put("CAN_UPDATE", new Boolean(canUpdate));
		lfTbl.put("SEQ", new Integer(scms_seq));
		return lfTbl;
	}

	private class TLSStatus {
		private boolean LFStatus = false;
		private boolean WDStatus = false;
		private boolean BOStatus = false;
		private boolean FYStatus = false;
		private String LFCode = "@@";

		private long LFSeqNo = 0;
		private long WDSeqNo = 0;
		private long BOSeqNo = 0;
		private long FYSeqNo = 0;

		public boolean getLFStatus() {
			return this.LFStatus;
		}

		public void setLFStatus(boolean lFStatus) {
			this.LFStatus = lFStatus;
		}

		public boolean getWDStatus() {
			return this.WDStatus;
		}

		public void setWDStatus(boolean wDStatus) {
			this.WDStatus = wDStatus;
		}

		public boolean getBOStatus() {
			return this.BOStatus;
		}

		public void setBOStatus(boolean bOStatus) {
			this.BOStatus = bOStatus;
		}

		public boolean getFYStatus() {
			return this.FYStatus;
		}

		public void setFYStatus(boolean fYStatus) {
			this.FYStatus = fYStatus;
		}

		public String getLFCode() {
			return this.LFCode;
		}

		public void setLFCode(String lFCode) {
			this.LFCode = lFCode;
		}

		public long getLFSeqNo() {
			return this.LFSeqNo;
		}

		public void setLFSeqNo(long lFSeqNo) {
			this.LFSeqNo = lFSeqNo;
		}

		public long getWDSeqNo() {
			return this.WDSeqNo;
		}

		public void setWDSeqNo(long wDSeqNo) {
			this.WDSeqNo = wDSeqNo;
		}

		public long getBOSeqNo() {
			return this.BOSeqNo;
		}

		public void setBOSeqNo(long bOSeqNo) {
			this.BOSeqNo = bOSeqNo;
		}

		public long getFYSeqNo() {
			return this.FYSeqNo;
		}

		public void setFYSeqNo(long fYSeqNo) {
			this.FYSeqNo = fYSeqNo;
		}
	}

	private static String getStackTrace(Exception ex) {
		final StringWriter sw = new StringWriter();
		ex.printStackTrace(new PrintWriter(sw));
		final String stacktrace = sw.toString();

		return stacktrace;
	}
}
