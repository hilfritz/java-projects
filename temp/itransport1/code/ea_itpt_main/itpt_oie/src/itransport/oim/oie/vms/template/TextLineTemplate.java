package itransport.oim.oie.vms.template;

public class TextLineTemplate {
	private int id;
	private int height;
	private int width;
	private int charSpacing;
	private int x;
	private int y;
	private int maxChar;
	private String align;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public int getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	public int getCharSpacing() {
		return charSpacing;
	}

	public void setCharSpacing(int charSpacing) {
		this.charSpacing = charSpacing;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getMaxChar() {
		return maxChar;
	}

	public void setMaxChar(int maxChar) {
		this.maxChar = maxChar;
	}

	public void setAlign(String align) {
		this.align = align;
	}

	public String getAlign() {
		return align;
	}

}
