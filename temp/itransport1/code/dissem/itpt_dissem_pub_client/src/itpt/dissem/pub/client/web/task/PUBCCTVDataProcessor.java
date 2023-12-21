package itpt.dissem.pub.client.web.task;

import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.imageio.ImageIO;

import itpt.dissem.pub.client.data.CCTVData;
import itpt.dissem.pub.client.util.Configs;
import itpt.dissem.pub.client.util.CoordinateConvertor;
import itpt.dissem.pub.client.util.PUBIntfConstant;
import itpt.dissem.pub.client.util.PasswordProcess;

import org.apache.log4j.Logger;

public class PUBCCTVDataProcessor implements Runnable {
	private static Logger log = Logger.getLogger(PUBCCTVDataProcessor.class);
	private CCTVData data;
	private static String imgPath;
	private static double heightRatio;
	private static double widthRatio;

	private Image image = null;
	private Image imageTN = null;
	private static Image defaultImage = null;
	private InputStream imageStream = null;
	private InputStream imageTNStream = null;

	private ByteArrayOutputStream os;

	private Connection conn;
	private static String dbHostname;
	private static String dbPort;
	private static String dbName;
	private static String dbUsername;
	private static String dbPassword;
	private static String dbConnStr;

	private static String deleteTxt;
	private static String insertTxt;
	private static String defaultImgSTr;

	private PreparedStatement deletePS;
	private PreparedStatement insertPS;

	private static String timeFormatStr;

	private CoordinateConvertor convertor = new CoordinateConvertor();

	private static DateFormat df;

	static {
		readDBConfigs();
		readPropertiesConfigs();
		readDefaultImage();
	}

	private static void readDBConfigs() {
		dbHostname = Configs
				.getStringProperty(PUBIntfConstant.CONST_KEY_MYSQL_HOSTNAME);
		dbPort = Configs
				.getStringProperty(PUBIntfConstant.CONST_KEY_MYSQL_PORT);
		dbName = Configs
				.getStringProperty(PUBIntfConstant.CONST_KEY_MYSQL_DB_NAME);
		dbUsername = Configs
				.getStringProperty(PUBIntfConstant.CONST_KEY_MYSQL_USERNAME);
		dbPassword = PasswordProcess.decrypt(Configs
				.getStringProperty(PUBIntfConstant.CONST_KEY_MYSQL_PASSWORD));

		dbConnStr = String.valueOf(String.valueOf((new StringBuffer(
				"jdbc:mysql://")).append(dbHostname).append(":").append(dbPort)
				.append("/").append(dbName).append("?user=").append(dbUsername)
				.append("&password=").append(dbPassword)));

		deleteTxt = "DELETE FROM PUB_CCTV_INFO WHERE ID=?";
		insertTxt = "INSERT INTO PUB_CCTV_INFO (ID, RD_NAME, PUB_X, "
				+ "PUB_Y, ITPT_X, ITPT_Y, DIST, LAT, LON, URL_SOURCE, URL_BIG, URL_SMALL, "
				+ "IMG, IMG_SMALL, PUB_DATE, RETRIEVAL_DATE) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

		timeFormatStr = Configs
				.getStringProperty(PUBIntfConstant.CONST_KEY_FORAMT_CCTV_ACTIVATE_DATE);

		df = new SimpleDateFormat(timeFormatStr);
	}

	public static void readPropertiesConfigs() {
		imgPath = Configs
				.getStringProperty(PUBIntfConstant.CONST_KEY_CCTV_IMG_LOC_PATH);

		heightRatio = Configs.getImgHeightRatio();
		widthRatio = Configs.getImgWidthRatio();

		log.info("path: " + imgPath);
		log.info("heightRatio: " + heightRatio);
		log.info("widthRatio: " + widthRatio);
	}

	private static void readDefaultImage() {
		defaultImgSTr = Configs
				.getStringProperty(PUBIntfConstant.CONST_KEY_ITPT_NOTAVAILABLE_IMG);

		try {
			defaultImage = ImageIO.read(new File(defaultImgSTr));
		} catch (Exception e) {
			log.error("Failed to load default image:", e);
		}
	}

	public PUBCCTVDataProcessor(CCTVData data) {
		this.data = data;
	}

	@Override
	public void run() {
		try {
			convertCoor();

			processImgs();

			storeData();
			log.info("Job finished");
		} catch (Exception e) {
			log.error("Error while processing pub cctv data", e);
		} finally {
			closeAllStream();
		}
	}

	private void convertCoor() {
		try {
			double tmpLat = data.getCctvLat();
			double tmpLon = data.getCctvLon();

			convertor.convert(tmpLat, tmpLon);

			data.setCctvITPTX(convertor.getTlon());
			data.setCctvITPTY(convertor.getTlat());

			double dist = Math.sqrt(Math.pow(
					(data.getCctvX() - data.getCctvITPTX()), 2.0)
					+ Math.pow((data.getCctvY() - data.getCctvITPTY()), 2.0));
			data.setDist(dist);

			log.debug("ID: " + data.getCctvID());
			log.debug("X|ITPT_X: " + data.getCctvX() + " | "
					+ data.getCctvITPTX());
			log.debug("Y|ITPT_Y: " + data.getCctvY() + " | "
					+ data.getCctvITPTY());
			log.debug("Dist: " + data.getDist());
			log.debug("-----------------");

		} catch (Exception e) {
			log.error("Error when covert coordinates:", e);
		}
	}

	private void processImgs() {
		getImg();
		getImgStream();

	}

	private void getImg() {
		String imgName = imgPath + data.getCctvID() + ".jpg";
		String resizedImgName = imgPath + data.getCctvID() + "_tn.jpg";

		try {
			URL url = new URL(data.getCctvURL());
			image = ImageIO.read(url);
		} catch (Exception e) {
			log.error("Failed to get pub image. Default image will be used: ",
					e);
			image = defaultImage;
		}

		int resizedWidth = (int) (image.getWidth(null) * widthRatio);
		int resizedHeight = (int) (image.getHeight(null) * heightRatio);

		imageTN = createResizedImg(image, resizedWidth, resizedHeight, true);

		try {
			ImageIO.write((RenderedImage) image, "jpg", new File(imgName));
			ImageIO.write((RenderedImage) imageTN, "jpg", new File(
					resizedImgName));
		} catch (Exception e) {
			log.error("Failed to save image locally:", e);
		}
	}

	private void getImgStream() {
		try {
			os = new ByteArrayOutputStream();

			ImageIO.write((RenderedImage) image, "jpg", os);
			imageStream = new ByteArrayInputStream(os.toByteArray());

			os.flush();
			os.reset();

			ImageIO.write((RenderedImage) imageTN, "jpg", os);
			imageTNStream = new ByteArrayInputStream(os.toByteArray());
		} catch (Exception e) {

		}
	}

	private void storeData() throws Exception {
		try {
			if (initDBConnection()) {
				saveDataToDB();
				log.debug("DB connected");
			} else {
				log.warn("Failed to get db connection");
			}
		} catch (Exception e) {
			log.error("Error while storing data to db");
		} finally {
			closeDBConnection();
		}
	}

	private boolean initDBConnection() {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			DriverManager.setLoginTimeout(120);

			conn = DriverManager.getConnection(dbConnStr);

		} catch (Exception e) {
			log.error("Error while getting db connection", e);
			return false;
		}

		return true;
	}

	private void closeDBConnection() {
		try {
			if (deletePS != null) {
				deletePS.close();
				deletePS = null;
			}
		} catch (Exception e) {
			log.error("Error while closing db deletePS:", e);
		}

		try {
			if (insertPS != null) {
				insertPS.close();
				insertPS = null;
			}
		} catch (Exception e) {
			log.error("Error while closing db insertPS:", e);
		}

		try {
			if (conn != null) {
				conn.close();
				conn = null;
			}
		} catch (Exception e) {
			log.error("Error while closing db connetion:", e);
		}
	}

	private void closeAllStream() {
		try {
			if (os != null) {
				os.close();
				os = null;
			}
		} catch (Exception e) {
			log.error("Error while closing ByteArrayOutputStream:", e);
		}

		try {
			if (imageStream != null) {
				imageStream.close();
				imageStream = null;
			}
		} catch (Exception e) {
			log.error("Error while closing imageStream:", e);
		}

		try {
			if (imageTNStream != null) {
				imageTNStream.close();
				imageTNStream = null;
			}
		} catch (Exception e) {
			log.error("Error while closing imageTNStream:", e);
		}
	}

	private void saveDataToDB() {
		try {
			conn.setAutoCommit(false);

			deletePS = conn.prepareStatement(deleteTxt);
			insertPS = conn.prepareStatement(insertTxt);

			// Delete the old record
			deletePS.setString(1, data.getCctvID());
			deletePS.executeUpdate();

			// Prepare pub_date and retrieval_date
			Date activateDate, reterivalDate;
			String activateDTStr = data.getCctvDate().substring(0,
					data.getCctvDate().length() - 5);
			try {
				if (activateDTStr != null
						&& activateDTStr.compareToIgnoreCase("") != 0) {
					activateDate = df.parse(activateDTStr);
				} else {
					log.warn("Using sys date for pub date: "
							+ data.getCctvDate());
					activateDate = new Date();
				}
			} catch (Exception e) {
				log.error("Using sys date for pub date: " + data.getCctvDate());
				activateDate = new Date();
			}

			reterivalDate = new Date();

			// Prepare internal URL
			String bigImgURL = "";
			String tnImgURL = "";

			String bigImgURLFormat = Configs
					.getStringProperty(PUBIntfConstant.CONST_KEY_ITPT_BIG_IMG_URL_FORMAT);
			String tnImgURLFormat = Configs
					.getStringProperty(PUBIntfConstant.CONST_KEY_ITPT_TN_IMG_URL_FORMAT);

			if (bigImgURLFormat != null) {
				bigImgURL = String.format(bigImgURLFormat, data.getCctvID());
			}

			if (tnImgURLFormat != null) {
				tnImgURL = String.format(tnImgURLFormat, data.getCctvID());
			}

			// Insert new record into db
			insertPS.setString(1, data.getCctvID());
			insertPS.setString(2, data.getCctvName());
			insertPS.setDouble(3, Double.valueOf(data.getCctvX()));
			insertPS.setDouble(4, Double.valueOf(data.getCctvY()));
			insertPS.setDouble(5, Double.valueOf(data.getCctvITPTX()));
			insertPS.setDouble(6, Double.valueOf(data.getCctvITPTY()));
			insertPS.setDouble(7, Double.valueOf(data.getDist()));
			insertPS.setDouble(8, Double.valueOf(data.getCctvLat()));
			insertPS.setDouble(9, Double.valueOf(data.getCctvLon()));
			insertPS.setString(10, data.getCctvURL());
			insertPS.setString(11, bigImgURL);
			insertPS.setString(12, tnImgURL);
			insertPS.setBinaryStream(13, imageStream);
			insertPS.setBinaryStream(14, imageTNStream);
			insertPS.setTimestamp(15, new Timestamp(activateDate.getTime()));
			insertPS.setTimestamp(16, new Timestamp(reterivalDate.getTime()));

			insertPS.executeUpdate();

			conn.commit();

		} catch (Exception e) {
			log.error("Error while saving data to db:", e);

			try {
				log.info("Roll back changes!");
				conn.rollback();
			} catch (SQLException sqle) {
				log.error("Error while rolling back db changes", sqle);
			}
		}
	}

	private Image createResizedImg(Image originalImage, int scaledWidth,
			int scaledHeight, boolean preserveAlpha) {
		int imageType = preserveAlpha ? BufferedImage.TYPE_INT_RGB
				: BufferedImage.TYPE_INT_ARGB;
		BufferedImage scaledBI = new BufferedImage(scaledWidth, scaledHeight,
				imageType);
		Graphics2D g = scaledBI.createGraphics();
		if (preserveAlpha) {
			g.setComposite(AlphaComposite.Src);
		}
		g.drawImage(originalImage, 0, 0, scaledWidth, scaledHeight, null);
		g.dispose();
		return scaledBI;
	}

}
