package itransport.oim.oie.vms.template;

import java.util.HashMap;

public class EmasFgVmsTemplate {
	private int id;
	private String name;
	private int height;
	private int width;
	private int background;
	private HashMap<Integer, TextLineTemplate> textLines = new HashMap<Integer, TextLineTemplate>();
	private HashMap<Integer, PictureTemplate> pictures = new HashMap<Integer, PictureTemplate>();

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public int getBackground() {
		return background;
	}

	public void setBackground(int background) {
		this.background = background;
	}

	public HashMap<Integer, TextLineTemplate> getTextLines() {
		return textLines;
	}

	public void setTextLines(HashMap<Integer, TextLineTemplate> textLines) {
		this.textLines = textLines;
	}

	public HashMap<Integer, PictureTemplate> getPictures() {
		return pictures;
	}

	public void setPictures(HashMap<Integer, PictureTemplate> pictures) {
		this.pictures = pictures;
	}

}
