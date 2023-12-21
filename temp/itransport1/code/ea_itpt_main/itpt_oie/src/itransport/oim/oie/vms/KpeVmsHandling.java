package itransport.oim.oie.vms;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;

public class KpeVmsHandling {
	private static final int AVMS_MAX_HEIGHT = 37;
	private static final int AVMS_MAX_WIDTH = 105;
	private static final int AVMS_MAX_CHAR = 15;

	private static final int EVMS_MAX_HEIGHT = 37;
	private static final int EVMS_MAX_WIDTH = 105;
	private static final int EVMS_MAX_CHAR = 15;

	private static final int VMS_MAX_HEIGHT = 15;
	private static final int VMS_MAX_WIDTH = 140;
	private static final int VMS_MAX_CHAR = 20;

	private static final int TID_MAX_HEIGHT = 62;
	private static final int TID_MAX_WIDTH = 167;
	private static final int TID_MAX_CHAR = 15;
	private static final int TID_PIC_CODE_WIDTH = 60;
	private static final int TID_PIC_CODE_HEIGHT = 60;

	public static String getVmsRoadName(String equipId) {
		return "Undefined";
	}

	private static String[] maintainMinimumStringArraySize(String[] array, int minimumSize) {
		String[] updatedArray = array;
		if (array.length < minimumSize) {
			updatedArray = Arrays.copyOf(array, Math.max(array.length, minimumSize));

			for (int i = array.length; i < updatedArray.length; i++) {
				updatedArray[i] = " ";
			}
		}

		return updatedArray;
	}

	private static String[] extractPagesFromText(String stringPageList) {
		return stringPageList.split("/");
	}

	private static String[] extractLinesFromPage(String stringLineList) {
		return stringLineList.split(",");
	}

	private static ArrayList<String> extractPicCodes(String picCodeList, int minimumPages) {
		ArrayList<String> result = new ArrayList<String>();

		String[] pages = maintainMinimumStringArraySize(extractPagesFromText(picCodeList), minimumPages);
		for (String page : pages) {
			if (!" ".equals(page) && !"".equals(page)) {
				result.add(page);
			} else {
				result.add("0");
			}
		}

		return result;
	}

	private static ArrayList<String> extractVmsMessages(String textList, int minimumLines) {
		ArrayList<String> result = new ArrayList<String>();

		String[] lines = maintainMinimumStringArraySize(extractLinesFromPage(textList), minimumLines);
		for (String line : lines) {
			result.add(line);
		}

		return result;
	}

	private static ArrayList<Color> populateColors(Color color, int finalSize) {
		ArrayList<Color> result = new ArrayList<Color>();
		for (int i = 0; i < finalSize; i++) {
			result.add(color);
		}
		return result;
	}

	public static byte[] generateAvmsBitmap(String textList) throws Exception {
		ArrayList<BufferedImage> images = new ArrayList<BufferedImage>();

		String[] pages = extractPagesFromText(textList);
		for (String page : pages) {
			images.add(renderText(page, AVMS_MAX_CHAR, AVMS_MAX_HEIGHT, AVMS_MAX_WIDTH, 3));
		}

		return ImageRenderer.convertToBitmapBytes(ImageRenderer.tileBitmapImagesWithWhiteHorizontalDivider(images, 1));
	}

	public static byte[] generateEvmsBitmap(String textList) throws Exception {
		ArrayList<BufferedImage> images = new ArrayList<BufferedImage>();

		String[] pages = extractPagesFromText(textList);
		for (String page : pages) {
			images.add(renderText(page, EVMS_MAX_CHAR, EVMS_MAX_HEIGHT, EVMS_MAX_WIDTH, 3));
		}

		return ImageRenderer.convertToBitmapBytes(ImageRenderer.tileBitmapImagesWithWhiteHorizontalDivider(images, 1));
	}

	public static byte[] generateVmsBitmap(String textList) throws Exception {
		ArrayList<BufferedImage> images = new ArrayList<BufferedImage>();

		String[] pages = extractPagesFromText(textList);
		for (String page : pages) {
			images.add(renderText(page, VMS_MAX_CHAR, VMS_MAX_HEIGHT, VMS_MAX_WIDTH, 1));
		}

		return ImageRenderer.convertToBitmapBytes(ImageRenderer.tileBitmapImagesWithWhiteHorizontalDivider(images, 1));
	}

	public static byte[] generateTidBitmap(String picCodeList, String textList) throws Exception {

		ArrayList<BufferedImage> images = new ArrayList<BufferedImage>();

		String[] pages = extractPagesFromText(textList);
		ArrayList<String> picCodes = extractPicCodes(picCodeList, 1);
		for (int i = 0; i < pages.length; i++) {
			images.add(renderCombination(pages[i], picCodes.get(i), TID_MAX_CHAR, TID_MAX_HEIGHT, TID_MAX_WIDTH, 3,
					TID_PIC_CODE_HEIGHT, TID_PIC_CODE_WIDTH));
		}

		return ImageRenderer.convertToBitmapBytes(ImageRenderer.tileBitmapImagesWithWhiteHorizontalDivider(images, 1));
	}

	private static BufferedImage renderText(String textList, int maxChar, int height, int width, int minimumLines) {
		ArrayList<String> vmsMessages = extractVmsMessages(textList, minimumLines);
		BufferedImage image = ImageRenderer.createImage(height, width);
		Graphics2D g = image.createGraphics();

		try {
			int y = 3;
			for (int i = 0; i < vmsMessages.size(); i++) {
				String text = vmsMessages.get(i);
				ArrayList<Color> colors = populateColors(Color.yellow, text.length());

				ImageRenderer.renderText(g, text, colors, 5, 7, 2, 1, y, maxChar);
				y += 7 + 4;
			}
		} finally {
			g.dispose();
		}

		return image;
	}

	private static BufferedImage renderCombination(String textList, String picCode, int maxChar, int height, int width,
			int minimumLines, int picHeight, int picWidth) {
		ArrayList<String> vmsMessages = extractVmsMessages(textList, minimumLines);
		BufferedImage image = ImageRenderer.createImage(height, width);
		Graphics2D g = image.createGraphics();

		try {
			int picCodeY = 1;
			if (!"0".equals(picCode)) {
				ImageRenderer.renderPicCode(g, "KPE/MCE", Integer.parseInt(picCode), picWidth, picHeight, 0, picCodeY);
			}
			picCodeY += picHeight + 1;

			int y = 3;
			for (int i = 0; i < vmsMessages.size(); i++) {
				String text = vmsMessages.get(i);

				ArrayList<Color> colors = populateColors(Color.yellow, text.length());

				ImageRenderer.renderText(g, text, colors, 5, 7, 2, picWidth + 1, y, maxChar);
				y += 7 + 4;

			}
		} finally {
			g.dispose();
		}

		return image;
	}

//	public static void main(String args[]) throws Exception {
//		// ImageRenderer.kpePicCodeGraphics.put(40,
//		// ImageRenderer.convertToBitmapBytes(ImageIO.read(new
//		// File("C:/Documents and Settings/kokkuan.ang/Desktop/40.bmp"))));
//
//		// Font loadedFont = Font.createFont(Font.TRUETYPE_FONT, new
//		// File("C:/Documents and Settings/kokkuan.ang/Desktop/5x7_pixel_monospace.ttf"));
//		// ImageRenderer.fiveBy7Font = loadedFont.deriveFont(16f);
//		// ImageRenderer.tenBy14Font = loadedFont.deriveFont(32f);
//
//		ArrayList<BufferedImage> images = new ArrayList<BufferedImage>();
//
//		String[] pages = extractPagesFromText("ON PgqlIE(CHANP,ON PZQlIE(CHANP,ON PgqlIE(CHANP/ON PgqlIE(CHANP,ON PZQlIE(CHANP,");
//		ArrayList<String> picCodes = extractPicCodes("40/40", 1);
//		for (int i = 0; i < pages.length; i++) {
//			images.add(renderCombination(pages[i],
//					picCodes.get(i),
//					TID_MAX_CHAR,
//					TID_MAX_HEIGHT,
//					TID_MAX_WIDTH,
//					3,
//					TID_PIC_CODE_HEIGHT,
//					TID_PIC_CODE_WIDTH));
//		}
//
//		ImageIO.write(ImageRenderer.tileBitmapImagesWithWhiteHorizontalDivider(images, 1),
//				"bmp",
//				new File("C:/Documents and Settings/kokkuan.ang/Desktop/akk.bmp"));
//	}
}
