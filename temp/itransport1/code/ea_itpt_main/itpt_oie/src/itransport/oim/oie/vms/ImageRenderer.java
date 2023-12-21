package itransport.oim.oie.vms;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

import javax.imageio.ImageIO;

import org.apache.log4j.Logger;

import itransport.PicCodeStruct;
import itransport.oim.oie.db.ope.DB_PicCode;
import itransport.oim.oie.util.Configs;

public class ImageRenderer {
	private static Logger log = Logger.getLogger(ImageRenderer.class);
	private static Font fiveBy7Font;
	private static Font tenBy14Font;
	private static HashMap<Integer, byte[]> eaPicCodeGraphics = new HashMap<Integer, byte[]>();
	private static HashMap<Integer, byte[]> emasPicCodeGraphics = new HashMap<Integer, byte[]>();
	private static HashMap<Integer, byte[]> emasFgPicCodeGraphics = new HashMap<Integer, byte[]>();
	private static HashMap<Integer, byte[]> kpePicCodeGraphics = new HashMap<Integer, byte[]>();
	private static HashMap<Integer, byte[]> stAvmsPicCodeGraphics = new HashMap<Integer, byte[]>();
	private static HashMap<Integer, byte[]> stEvmsPicCodeGraphics = new HashMap<Integer, byte[]>();
	private static HashMap<Integer, byte[]> stTmdPicCodeGraphics = new HashMap<Integer, byte[]>();

	public static void init() throws Exception {
		Font loadedFont = Font.createFont(Font.TRUETYPE_FONT, new File(Configs.getEaFullGraphicFontFile()));
		fiveBy7Font = loadedFont.deriveFont(16f);
		tenBy14Font = loadedFont.deriveFont(32f);

		ArrayList<PicCodeStruct> eaPicCodes = DB_PicCode.retrieveBySystem("EA", Configs.getFullGraphicEaPath());
		for (PicCodeStruct picCodeStruct : eaPicCodes) {
			eaPicCodeGraphics.put((int) picCodeStruct.CODE_ID, picCodeStruct.BITMAP);
		}

		ArrayList<PicCodeStruct> emasPicCodes = DB_PicCode.retrieveBySystemAndType("EMAS", "VMS",
				Configs.getFullGraphicEmasPath());
		for (PicCodeStruct picCodeStruct : emasPicCodes) {
			emasPicCodeGraphics.put((int) picCodeStruct.CODE_ID, picCodeStruct.BITMAP);
		}

		ArrayList<PicCodeStruct> emasFgPicCodes = DB_PicCode.retrieveBySystemAndType("EMAS", "FGVMS",
				Configs.getFullGraphicEmasPath());
		for (PicCodeStruct picCodeStruct : emasFgPicCodes) {
			emasFgPicCodeGraphics.put((int) picCodeStruct.CODE_ID, picCodeStruct.BITMAP);
		}

		ArrayList<PicCodeStruct> kpePicCodes = DB_PicCode.retrieveBySystemAndType("EMAS", "VMS",
				Configs.getFullGraphicKpePath());
		for (PicCodeStruct picCodeStruct : kpePicCodes) {
			kpePicCodeGraphics.put((int) picCodeStruct.CODE_ID, picCodeStruct.BITMAP);
		}

		ArrayList<PicCodeStruct> stAvmsPicCodes = DB_PicCode.retrieveBySystemAndType("ST", "AVMS",
				Configs.getFullGraphicStAvmsPath());
		for (PicCodeStruct picCodeStruct : stAvmsPicCodes) {
			stAvmsPicCodeGraphics.put((int) picCodeStruct.CODE_ID, picCodeStruct.BITMAP);
		}

		ArrayList<PicCodeStruct> stEvmsPicCodes = DB_PicCode.retrieveBySystemAndType("ST", "EVMS",
				Configs.getFullGraphicStEvmsPath());
		for (PicCodeStruct picCodeStruct : stEvmsPicCodes) {
			stEvmsPicCodeGraphics.put((int) picCodeStruct.CODE_ID, picCodeStruct.BITMAP);
		}

		ArrayList<PicCodeStruct> stTmdPicCodes = DB_PicCode.retrieveBySystemAndType("ST", "BVMS",
				Configs.getFullGraphicStTmdPath());
		for (PicCodeStruct picCodeStruct : stTmdPicCodes) {
			stTmdPicCodeGraphics.put((int) picCodeStruct.CODE_ID, picCodeStruct.BITMAP);
		}
	}

	public static BufferedImage createImage(int height, int width) {
		return new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
	}

	public static BufferedImage tileBitmapImagesWithWhiteHorizontalDivider(ArrayList<BufferedImage> images,
			int dividerHeight) {

		int finalHeight = 0;
		int finalWidth = 0;

		for (BufferedImage bufferedImage : images) {
			finalHeight += bufferedImage.getHeight();
			finalWidth = Math.max(bufferedImage.getWidth(), finalWidth);
		}
		finalHeight += (images.size() - 1) * dividerHeight;

		BufferedImage finalImage = new BufferedImage(finalWidth, finalHeight, BufferedImage.TYPE_INT_RGB);
		Graphics2D g = finalImage.createGraphics();

		try {
			g.setColor(Color.white);
			g.setStroke(new BasicStroke(dividerHeight));

			int y = 0;
			for (int i = 0; i < images.size(); i++) {
				BufferedImage image = images.get(i);
				g.drawImage(image, 0, y, null);
				y += image.getHeight();

				if (i < images.size()) {
					g.drawLine(0, y, finalWidth, y);
					y += dividerHeight;
				}
			}

			/*
			 * for (int i = 0; i < images.size(); i++) { BufferedImage image =
			 * images.get(i); int y = (image.getHeight() * i) + (dividerHeight * i);
			 * g.drawImage(image, 0, y, null);
			 * 
			 * if (i > 0) { int dividerY = (i * image.getHeight()) + ((i - 1) *
			 * dividerHeight); g.drawLine(0, dividerY, finalWidth, dividerY); } }
			 */
		} finally {
			g.dispose();
		}

		return finalImage;

	}

	public static void renderHorizontalDivider(Graphics2D g, int dividerHeight, Color color, int x, int y, int width) {
		g.setColor(color);
		g.setStroke(new BasicStroke(dividerHeight));
		g.drawLine(x, y, width, y);
	}

	public static byte[] convertToBitmapBytes(BufferedImage image) throws Exception {
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		ImageIO.write(image, "bmp", baos);
		return baos.toByteArray();
	}

	public static void renderText(Graphics2D g, String text, ArrayList<Color> colors, int charWidth, int charHeight,
			int charSpacing, int startX, int startY, int maxChar) {
		if (charWidth == 5) {
			g.setFont(fiveBy7Font);
		} else if (charWidth == 10) {
			g.setFont(tenBy14Font);
		} else {
			g.setFont(fiveBy7Font);
			log.warn("New font size to be supported: charWidth=" + charWidth + ", charHeight=" + charHeight);
		}

		int finalCharWidth = charWidth + charSpacing;
		int finalStartY = startY + charHeight;
		for (int i = 0; i < text.length(); i++) {
			g.setColor(colors.get(i));
			g.drawString("" + text.charAt(i), startX + (finalCharWidth * i), finalStartY);
		}
	}

	public static void renderPicCode(Graphics2D g, String system, int picCode, int width, int height, int x, int y) {
		try {
			byte[] picImage = null;
			if ("EA".equals(system)) {
				picImage = eaPicCodeGraphics.get(picCode);
			} else if ("EMAS".equals(system)) {
				picImage = emasPicCodeGraphics.get(picCode);
			} else if ("KPE/MCE".equals(system)) {
				picImage = kpePicCodeGraphics.get(picCode);
			} else {
				log.warn("Unknown system=" + system);
				return;
			}

			if (picImage != null) {
				BufferedImage image = ImageIO.read(new ByteArrayInputStream(picImage));
				g.drawImage(image, x, y, width, height, null);
			} else {
				log.warn("No Pic Code Image: picCode=" + picCode + ", system=" + system);
			}
		} catch (Exception ex) {
			log.error("Error in renderPicCode, system=" + system + ", picCode=" + picCode, ex);
		}
	}

	public static void renderEmasFgPicCode(Graphics2D g, int picCode, int width, int height, int x, int y) {
		try {
			byte[] picImage = null;
			picImage = emasFgPicCodeGraphics.get(picCode);

			if (picImage != null) {
				BufferedImage image = ImageIO.read(new ByteArrayInputStream(picImage));
				g.drawImage(image, x, y, width, height, null);
			} else {
				log.warn("No Pic Code Image: picCode=" + picCode + ", system=EMAS FG");
			}
		} catch (Exception ex) {
			log.error("Error in renderPicCode, system=EMAS FG, picCode=" + picCode, ex);
		}
	}

	public static void renderStPicCode(Graphics2D g, String type, int picCode, int width, int height, int x, int y) {
		try {
			byte[] picImage = null;
			if ("AVMS".equals(type)) {
				picImage = stAvmsPicCodeGraphics.get(picCode);
			} else if ("EVMS".equals(type)) {
				picImage = stEvmsPicCodeGraphics.get(picCode);
			} else if ("TMD".equals(type)) {
				picImage = stTmdPicCodeGraphics.get(picCode);
			} else {
				log.warn("Unknown type=" + type);
				return;
			}

			if (picImage != null) {
				BufferedImage image = ImageIO.read(new ByteArrayInputStream(picImage));
				g.drawImage(image, x, y, width, height, null);
			} else {
				log.warn("ST Pic Code not found: type=" + type + ", picCode=" + picCode);
			}
		} catch (Exception ex) {
			log.error("Error in renderStPicCode, type=" + type + ", picCode=" + picCode, ex);
		}
	}

//	public static void main(String args[]) throws Exception {
//		byte[] tempImage = convertToBitmapBytes(ImageIO.read(new File("C:/Documents and Settings/kokkuan.ang/Desktop/IW/EAicons/VMS/4310.bmp")));
//		eaPicCodeGraphics.put(1, tempImage);
//
//		BufferedImage image = new BufferedImage(128, 64, BufferedImage.TYPE_INT_RGB);
//		Graphics2D g = image.createGraphics();
//
//		renderPicCode(g, "EA", 1, 20, 40, 0, 0);
//
//		ImageIO.write(image, "bmp", new File("C:/Documents and Settings/kokkuan.ang/Desktop/finalImage.bmp"));
//
//	}
}
