package hn.com.tigo.core.pdfbox;

import java.awt.Color;

import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

public class Paragraph {

	private String text;
	private PDType1Font font;
	private float size;
	private Color colorFont;
	private String aling;
	//para usar cuando se cree un nuevo parrafo con una new font
	private PDType0Font font0;
	
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public PDType1Font getFont() {
		return font;
	}
	public void setFont(PDType1Font font) {
		this.font = font;
	}
	public float getSize() {
		return size;
	}
	public void setSize(float size) {
		this.size = size;
	}
	public Color getColorFont() {
		return colorFont;
	}
	public void setColorFont(Color colorFont) {
		this.colorFont = colorFont;
	}
	public String getAling() {
		return aling;
	}
	public void setAling(String aling) {
		this.aling = aling;
	}
	public PDType0Font getFont0() {
		return font0;
	}
	public void setFont0(PDType0Font font1) {
		this.font0 = font1;
	}
	
	public void setParagraph ( String text, PDType1Font font, float size, Color colorFont, String aling) {
		setText(text);
		setSize(size);
		setFont(font);
		setColorFont(colorFont);
		setAling(aling);
	}
	
	public void setParagraph0 ( String text, PDType0Font font, float size, Color colorFont, String aling) {
		setText(text);
		setSize(size);
		setFont0(font);
		setColorFont(colorFont);
		setAling(aling);
	}
	
}
