package hn.com.tigo.core.pdfbox;

import java.awt.Color;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

public class StructureText {
	private PDPageContentStream contentStream;
	private PDPage page;
	
	public StructureText(PDPageContentStream contentStream, PDPage page) {
		this.contentStream = contentStream;
		this.page = page;

	}

	/*
	 * llamar antes de escribir el texto para centrar retorna un x para escribirlo
	 */
	public float centerX(String text, PDType1Font font, float fontSize, float x, float width) throws IOException {
		float widthCell = width == 0 ? this.page.getMediaBox().getWidth() - x : width;
		float textSize = stringLenght(text, fontSize, font);
		float centerX = 0;
		// obtener el ancho del text
		textSize = stringLenght(text, fontSize, font);
		// Calcular la posición X centrada
		centerX = x + (widthCell - textSize) / 2;
		return centerX < x ? x : centerX;
	}
	
	public void textoFinal(String text, PDType1Font font, Color colorFont, float fontSize, float x, float y, String aling, float width) {
		try {
			contentStream.setFont(font, fontSize);
			contentStream.beginText();
			contentStream.setNonStrokingColor(colorFont);
			if (aling.contentEquals("CENTER")) {
				x = centerX(text, font, fontSize, x, width);
			}
			contentStream.newLineAtOffset(x, y);
			contentStream.showText(text == null ? "" : text);
			contentStream.endText();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public void textoFinal0(String text, PDType0Font font, Color colorFont, float fontSize, float x, float y, String aling, float width) {
		try {
			contentStream.setFont(font, fontSize);
			contentStream.beginText();
			contentStream.setNonStrokingColor(colorFont);
			if (aling.contentEquals("CENTER")) {
				x = centerX0(text, font, fontSize, x, width);
			}
			contentStream.newLineAtOffset(x, y);
			contentStream.showText(text == null ? "" : text);
			contentStream.endText();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public float centerX2(String text, PDType1Font font, float fontSize, float x, float width) throws IOException {
		float widthCell = width == 0 ? this.page.getMediaBox().getWidth() - x : width;
		float textSize = stringLenght(text, fontSize, font);
		float centerX = 0;
		// obtener el ancho del text
		textSize = stringLenght(text, fontSize, font);
		// Calcular la posición X centrada
		centerX = x + (widthCell - textSize) / 2;
		return centerX;
	}
	public float centerX0(String text, PDType0Font font, float fontSize, float x, float xf) throws IOException {
		float widthCell = xf == 0 ? this.page.getMediaBox().getWidth() - x : xf;

		float textSize = stringLenght0(text, fontSize, font);
		float centerX = 0;
		// obtener el ancho del text
		textSize = stringLenght0(text, fontSize, font);
		// Calcular la posición X centrada
		centerX = x + (widthCell - textSize) / 2;
		return centerX < x ? x : centerX;
	}
	
	/*
	 * separa el texto, aling lefth
	 */
	public int splitText(String text, PDType1Font font, Color colorFont, float fontSize, float x, float widthAvailable,
			float y) throws IOException {
		int saltos = 0;
		text = text == null ? "" : text;
		String[] token = text.split(" ");
		String temp = "";
		String temp2 = "";
		for (int i = 0; i < token.length; i++) {
			temp2 = temp;
			temp = temp + " " + token[i];

			if (stringLenght(temp, fontSize, font) > widthAvailable) {
				String palabra = " ";
				String palabraTemp = " ";
				float sobrante = widthAvailable - stringLenght(temp2, fontSize, font);
				if (stringLenght(token[i], fontSize, font) > widthAvailable) {
					for (int k = 0; k < token[i].length(); k++) {
						palabraTemp = palabra;
						palabra = palabra + token[i].charAt(k);

						if (stringLenght(palabra + "- ", fontSize, font) > sobrante) {
							texto(temp2 + palabraTemp + "- ", font, colorFont, fontSize, x, y, "");
							palabra = token[i].substring(k);
							break;
						}
					}
					temp = " " + palabra;
				} else {
					texto(temp2, font, colorFont, fontSize, x, y, "");
					temp = " " + token[i];
				}
				y = y - fontSize - 2;
				saltos++;
			}
		}
		if (!temp.trim().contentEquals(" ")) {
			texto(temp, font, colorFont, fontSize, x, y, "");
		}

		return saltos;
	}
	
	public int splitText1(Paragraph paragraph, float widthAvailable,  float x, float y) throws IOException {
		int saltos = 0;
		String text = paragraph.getText() == null ? "" : paragraph.getText();
		String[] token = text.split(" ");
		String temp = "";
		String temp2 = "";
		for (int i = 0; i < token.length; i++) {
			temp2 = temp;
			temp = temp + " " + token[i];

			if (stringLenght(temp, paragraph.getSize(), paragraph.getFont()) > widthAvailable) {
				String palabra = " ";
				String palabraTemp = " ";
				float sobrante = widthAvailable - stringLenght(temp2, paragraph.getSize(), paragraph.getFont());
				if (stringLenght(token[i], paragraph.getSize(), paragraph.getFont()) > widthAvailable) {
					for (int k = 0; k < token[i].length(); k++) {
						palabraTemp = palabra;
						palabra = palabra + token[i].charAt(k);

						if (stringLenght(palabra + "- ", paragraph.getSize(), paragraph.getFont()) > sobrante) {
							texto(temp2 + palabraTemp + "- ", paragraph.getFont(), paragraph.getColorFont(), paragraph.getSize(), x, y, "");
							palabra = token[i].substring(k);
							break;
						}
					}
					temp = " " + palabra;
				} else {
					texto(temp2, paragraph.getFont(), paragraph.getColorFont(), paragraph.getSize(), x, y, "");
					temp = " " + token[i];
				}
				y = y - paragraph.getSize() - 2;
				saltos++;
			}
		}
		if (!temp.trim().contentEquals(" ")) {
			texto(temp, paragraph.getFont(), paragraph.getColorFont(), paragraph.getSize(), x, y, "");
		}

		return saltos;
	}

	/*
	 * escribe el texto en un pdf
	 */
	public void texto(String text, PDType1Font font, Color colorFont, float fontSize, float x, float y, String aling) {
		try {
			contentStream.setFont(font, fontSize);
			contentStream.beginText();
			contentStream.setNonStrokingColor(colorFont);
			if (aling.contentEquals("CENTER")) {
				x = centerX(text, font, fontSize, x, 0);
			}
			contentStream.newLineAtOffset(x, y);
			contentStream.showText(text == null ? "" : text);
			contentStream.endText();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	public void texto0(String text, PDType0Font font, Color colorFont, float fontSize, float x, float y, String aling) {
		try {
			contentStream.setFont(font, fontSize);
			contentStream.beginText();
			contentStream.setNonStrokingColor(colorFont);
			if (aling.contentEquals("CENTER")) {
				x = centerX0(text, font, fontSize, x, 0);
			}
			contentStream.newLineAtOffset(x, y);
			contentStream.showText(text == null ? "" : text);
			contentStream.endText();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/*
	 * retorna el tamaño que ocupa una cadena en una hoja pdf
	 */
	public float stringLenght(String text, float fontSize, PDType1Font font) {
		float size = 0;
		try {
			size = font.getStringWidth(text) / 1000f * fontSize;
		} catch (IOException e) {
			e.printStackTrace();
			return size;
		}
		return size;
	}
	public float stringLenght0(String text, float fontSize, PDType0Font font) {
		float size = 0;
		try {
			size = font.getStringWidth(text) / 1000f * fontSize;
		} catch (IOException e) {
			e.printStackTrace();
			return size;
		}
		return size;
	}
	
	/*
	 * retorna el altura que ocupa tipo de letra en una hoja pdf
	 */
	public float stringLenghtHight(float fontSize, PDType1Font font) {
		float size = 0;
		size = font.getFontDescriptor().getFontBoundingBox().getHeight() / 1000f * fontSize;
		return size;
	}
	public float stringLenghtHight0(float fontSize, PDType0Font font) {
		float size = 0;
		size = font.getFontDescriptor().getFontBoundingBox().getHeight() / 1000f * fontSize;
		return size;
	}
	
	/*
	 * separa el texto, aling lefth
	 */
	public int splitTextRight(String text, PDType1Font font, float size, Color colorFont, float width, float x, float y)
			throws IOException {
		int saltos = 0;
		String[] token = text.split(" ");
		String temp = "";
		String temp2 = "";
		float rightText = 0;
		for (int i = 0; i < token.length; i++) {
			temp2 = temp;
			temp = temp + " " + token[i];

			if (stringLenght(temp + " ", size, font) > width) {
				String palabra = " ";
				String palabraTemp = " ";
				float sobrante = width - stringLenght(temp2 + " ", size, font);
				if (stringLenght(token[i], size, font) > width) {
					for (int k = 0; k < token[i].length(); k++) {
						palabraTemp = palabra;
						palabra = palabra + token[i].charAt(k);

						if (stringLenght(palabra + "- ", size, font) > sobrante) {
							rightText = width - stringLenght(temp2 + palabraTemp + "- ", size, font);
							texto(temp2 + palabraTemp + "- ", font, colorFont, size, x + rightText - 2, y, "");
							palabra = token[i].substring(k);
							break;
						}
					}
					temp = " " + palabra;
				} else {
					rightText = width - stringLenght(temp2, size, font);
					texto(temp2 + " ", font, colorFont, size, x + rightText - 2, y, "");
					temp = " " + token[i];
				}
				y = y - size - 2;
				saltos++;
			}
		}
		if (!temp.trim().contentEquals(" ")) {
			rightText = width - stringLenght(temp, size, font);
			texto(temp + " ", font, colorFont, size, x + rightText - 2, y, "");
		}
		return saltos;
	}

	/*
	 * 
	 */
	public int writerTable(String text, PDType1Font font, float size, Color colorFont, String aling, float width,
			float x, float y) throws IOException {
		int saltos = 0;
		
		String[] token = text.split(" ");
		String temp = "";
		String temp2 = "";
		float rightText = 0;
		float highText = stringLenghtHight(size, font);
		for (int i = 0; i < token.length; i++) {
			temp2 = temp;
			temp = temp + " " + token[i];
			if (stringLenght(temp + " ", size, font) > width) {
				String palabra = " ";
				String palabraTemp = " ";
				float sobrante = width - stringLenght(temp2 + " ", size, font);
				if (stringLenght(token[i], size, font) > width) {
					for (int k = 0; k < token[i].length(); k++) {
						palabraTemp = palabra;
						palabra = palabra + token[i].charAt(k);
						if (stringLenght(palabra + "- ", size, font) > sobrante) {
							switch (aling) {
							case "RIGHT":
								rightText = width - stringLenght(temp2 + palabraTemp + "- ", size, font);
								texto(temp2 + palabraTemp + "- ", font, colorFont, size, x + rightText - 2, y, "");
								break;
							default:
								texto(temp2 + palabraTemp + "- ", font, colorFont, size, x, y, "");
							}
							palabra = token[i].substring(k);
							break;
						}
					}
					temp = " " + palabra;
				} else {
					switch (aling) {
					case "RIGHT":
						rightText = width - stringLenght(temp2, size, font);
						texto(temp2 + " ", font, colorFont, size, x + rightText - 2, y, "");
						break;	
					default:
						texto(temp2 + " ", font, colorFont, size, x, y, "");
					}
					temp = " " + token[i];
				}
				// y = y - size - 2;
				y = y - highText;
				saltos++;
			}
			rightText = 0;
		}
		if (!temp.trim().contentEquals(" ")) {
			switch (aling) {
			case "RIGHT":
				rightText = width - stringLenght(temp, size, font);
				texto(temp + " ", font, colorFont, size, x + rightText - 2, y, "");
				break;
			default:
				texto(temp + " ", font, colorFont, size, x, y, "");
			}
		}
		return saltos;
	}

	/*
	 * escribe el texto  de un parrafo en un pdf
	 */
	public void paragraphWrite(Paragraph paragraph, float x, float y, float width) {
		try {
			contentStream.setFont(paragraph.getFont(), paragraph.getSize());
			contentStream.beginText();
			contentStream.setNonStrokingColor(paragraph.getColorFont());
			if( paragraph.getAling().contentEquals("CENTER")) {
				x = centerX(paragraph.getText().trim(), paragraph.getFont(), paragraph.getSize(), x, width);
			} 
			contentStream.newLineAtOffset(x, y);
			contentStream.showText(paragraph.getText().trim() == null ? "" : paragraph.getText().trim());
			contentStream.endText();
		} catch (IOException e) {
			e.printStackTrace();
			
		}
	}
	
	public void paragraphWrite0(Paragraph paragraph, float width, float x, float y) {
		try {
			
			contentStream.setFont(paragraph.getFont0(), paragraph.getSize());
			contentStream.beginText();
			contentStream.setNonStrokingColor(paragraph.getColorFont());
			if( paragraph.getAling().contentEquals("CENTER")) {
				x = centerX0(paragraph.getText(), paragraph.getFont0(), paragraph.getSize(), x, width);
			} 
			contentStream.newLineAtOffset(x, y);
			contentStream.showText(paragraph.getText() == null ? "" : paragraph.getText());
			contentStream.endText();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	/*
	 * separa el parrafo, aling lefth
	 */
	public int splitParagraphRight(Paragraph text, float width, float x, float y)
			throws IOException {
		int saltos = 0;
		String[] token = text.getText().split(" ");
		String temp = "";
		String temp2 = "";
		float rightText = 0;
		for (int i = 0; i < token.length; i++) {
			temp2 = temp;
			temp = temp + " " + token[i];

			if (stringLenght(temp + " ", text.getSize(), text.getFont()) > width) {
				String palabra = " ";
				String palabraTemp = " ";
				float sobrante = width - stringLenght(temp2 + " ", text.getSize(), text.getFont());
				if (stringLenght(token[i], text.getSize(), text.getFont()) > width) {
					for (int k = 0; k < token[i].length(); k++) {
						palabraTemp = palabra;
						palabra = palabra + token[i].charAt(k);

						if (stringLenght(palabra + "- ", text.getSize(), text.getFont()) > sobrante) {
							rightText = width - stringLenght(temp2 + palabraTemp + "- ", text.getSize(), text.getFont());
							texto(temp2 + palabraTemp + "- ", text.getFont(), text.getColorFont(), text.getSize(), x + rightText - 2, y, "");
							palabra = token[i].substring(k);
							break;
						}
					}
					temp = " " + palabra;
				} else {
					rightText = width - stringLenght(temp2, text.getSize(), text.getFont());
					texto(temp2 + " ", text.getFont(), text.getColorFont(), text.getSize(), x + rightText - 2, y, "");
					temp = " " + token[i];
				}
				y = y - text.getSize() - 2;
				saltos++;
			}
		}
		if (!temp.trim().contentEquals(" ")) {
			rightText = width - stringLenght(temp, text.getSize(), text.getFont());
			texto(temp + " ", text.getFont(), text.getColorFont(), text.getSize(), x + rightText - 2, y, "");
		}
		return saltos;
	}
	
	/*
	 * separa el parrafo, aling lefth
	 */
	public int splitParagraphRight0(Paragraph text, float width, float x, float y)
			throws IOException {
		int saltos = 0;
		String[] token = text.getText().split(" ");
		String temp = "";
		String temp2 = "";
		float rightText = 0;
		for (int i = 0; i < token.length; i++) {
			temp2 = temp;
			temp = temp + " " + token[i];

			if (stringLenght0(temp + " ", text.getSize(), text.getFont0()) > width) {
				String palabra = " ";
				String palabraTemp = " ";
				float sobrante = width - stringLenght0(temp2 + " ", text.getSize(), text.getFont0());
				if (stringLenght0(token[i], text.getSize(), text.getFont0()) > width) {
					for (int k = 0; k < token[i].length(); k++) {
						palabraTemp = palabra;
						palabra = palabra + token[i].charAt(k);

						if (stringLenght0(palabra + "- ", text.getSize(), text.getFont0()) > sobrante) {
							rightText = width - stringLenght0(temp2 + palabraTemp + "- ", text.getSize(), text.getFont0());
							texto0(temp2 + palabraTemp + "- ", text.getFont0(), text.getColorFont(), text.getSize(), x + rightText - 2, y, "");
							palabra = token[i].substring(k);
							break;
						}
					}
					temp = " " + palabra;
				} else {
					rightText = width - stringLenght0(temp2, text.getSize(), text.getFont0());
					texto0(temp2 + " ", text.getFont0(), text.getColorFont(), text.getSize(), x + rightText - 2, y, "");
					temp = " " + token[i];
				}
				y = y - text.getSize() - 2;
				saltos++;
			}
		}
		if (!temp.trim().contentEquals(" ")) {
			rightText = width - stringLenght0(temp, text.getSize(), text.getFont0());
			texto0(temp + " ", text.getFont0(), text.getColorFont(), text.getSize(), x + rightText - 2, y, "");
		}
		return saltos;
	}
	
	public int writerTableAll(Paragraph text, float width, float x, float y) throws IOException {
		int saltos = 0;
		
		String[] token = text.getText().split(" ");
		String temp = "";
		String temp2 = "";
		float rightText = 0;
		float highText = stringLenghtHight(text.getSize(), text.getFont());
		for (int i = 0; i < token.length; i++) {
			temp2 = temp;
			temp = temp + " " + token[i];
			if (stringLenght(temp + " ", text.getSize(), text.getFont()) > width) {
				String palabra = " ";
				String palabraTemp = " ";
				float sobrante = width - stringLenght(temp2 + " ", text.getSize(), text.getFont());
				if (stringLenght(token[i], text.getSize(), text.getFont()) > width) {
					for (int k = 0; k < token[i].length(); k++) {
						palabraTemp = palabra;
						palabra = palabra + token[i].charAt(k);
						if (stringLenght(palabra + "- ", text.getSize(), text.getFont()) > sobrante) {
							switch (text.getAling()) {
							case "CENTER":
								//rightText = width - stringLenght(temp2 + palabraTemp + "- ", text.getSize(), text.getFont());
								textoFinal(text.getText(), text.getFont(), text.getColorFont(), text.getSize(), x, y, "CENTER", width);
								break;
							case "RIGHT":
								rightText = width - stringLenght(temp2 + palabraTemp + "- ", text.getSize(), text.getFont());
								texto(temp2 + palabraTemp + "- ", text.getFont(), text.getColorFont(), text.getSize(), x + rightText - 2, y, "");
								break;
							default:
								texto(temp2 + palabraTemp + "- ", text.getFont(), text.getColorFont(), text.getSize(), x, y, "");
							}
							palabra = token[i].substring(k);
							break;
						}
					}
					temp = " " + palabra;
				} else {
					switch (text.getAling()) {
					case "CENTER":
						//rightText = width - stringLenght(temp2 + palabraTemp + "- ", text.getSize(), text.getFont());
						textoFinal(text.getText(), text.getFont(), text.getColorFont(), text.getSize(), x, y, "CENTER", width);
						break;
					case "RIGHT":
						rightText = width - stringLenght(temp2, text.getSize(), text.getFont());
						texto(temp2 + " ", text.getFont(), text.getColorFont(), text.getSize(), x + rightText - 2, y, "");
						break;	
					default:
						texto(temp2 + " ", text.getFont(), text.getColorFont(), text.getSize(), x, y, "");
					}
					temp = " " + token[i];
				}
				// y = y - size - 2;
				y = y - highText;
				saltos++;
			}
			rightText = 0;
		}
		if (!temp.trim().contentEquals(" ")) {
			switch (text.getAling()) {
			case "CENTER":
				//rightText = width - stringLenght(temp2 + palabraTemp + "- ", text.getSize(), text.getFont());
				textoFinal(text.getText(), text.getFont(), text.getColorFont(), text.getSize(), x, y, "CENTER",width);
				break;
			case "RIGHT":
				rightText = width - stringLenght(temp, text.getSize(), text.getFont());
				texto(temp + " ", text.getFont(), text.getColorFont(), text.getSize(), x + rightText - 2, y, "");
				break;
			default:
				texto(temp + " ", text.getFont(), text.getColorFont(), text.getSize(), x, y, "");
			}
		}
		return saltos;
	}
	
	public float alignRight0(Paragraph paragraph, StructureText structureText, float stringWidth, float cellWidth, float x, float y) {
		float yTemp = y;
		float xTemp = x;
		float cellWidthTemp = cellWidth;
		float hight = stringLenghtHight0(paragraph.getSize(), paragraph.getFont0()) - 2;
		//ocupo mas espacio? 
		
		ArrayList<String> retorno = new ArrayList<String>();
		if(stringWidth > cellWidth) {
			// contiene espacios?
			if (paragraph.getText().contains(" ")) {
				String[] token = paragraph.getText().split(" ");
				String texto = "" ;
				String temp = "" ;
				for (int i = 0; i < token.length; i++) {
					// ocupo mas espacio para una palabra?
					texto = (i==0)? token[i]:temp + " " + token[i];
					if ( structureText.stringLenght0(texto, paragraph.getSize(), paragraph.getFont0()) >= cellWidthTemp - 2 ) { 
						
						
					}
					
					if (structureText.stringLenght0(texto,paragraph.getSize(), paragraph.getFont0()) > cellWidthTemp) {
						retorno = bigLetterRight (paragraph, structureText, texto, cellWidth, x, y);
						temp = retorno.get(1);
						yTemp = Float.valueOf( retorno.get(0));
						texto += temp;
						xTemp = x;
						cellWidthTemp = x ;
					
					} else {
						
						
					}
					texto = "";
					// puedo añadir otra palabra
					if ( stringLenghtHight0(paragraph.getSize(), paragraph.getFont0()) > 0) {
						
					}
					
				}
			} else {
				
			}
			float ocupo = cellWidth - cellWidth;
		}
		
		return 3;
	}
	
	public ArrayList<String> bigLetterRight (Paragraph paragraph, StructureText structureText, String bigText,float cellWidth, float x, float y) {
		/*
		 * 0 valor de y
		 * 1 cadena sobrante
		 */
		ArrayList<String> retorno = new ArrayList<String>();
		
		//cuantas veces cabe?
		//cuanto mide una letra?
		Double lines = Math.ceil(structureText.stringLenght0(bigText, paragraph.getSize(), paragraph.getFont0()) / cellWidth);
		Double letterSize = Math.ceil(structureText.stringLenght0("A", paragraph.getSize(), paragraph.getFont0()) / cellWidth);
		String temp = "" ;
		int ind = 0;
		for (int j = 0; j < bigText.length(); j++) {
			//while (structureText.stringLenght0(temp, paragraph.getSize(), paragraph.getFont0()) < (cellWidth -1)) {
			temp = bigText.substring(ind, j);
			
			if(structureText.stringLenght0(bigText.substring(0,j),paragraph.getSize(), paragraph.getFont0()) > cellWidth - 1) {
				ind = j;
				x = x + (cellWidth - structureText.stringLenght0(temp, paragraph.getSize(), paragraph.getFont0()));
				textoFinal0(temp, paragraph.getFont0(), paragraph.getColorFont(), paragraph.getSize(), x, y, paragraph.getAling(), cellWidth);
				y = y - stringLenghtHight0(paragraph.getSize(), paragraph.getFont0()) - 2;
				temp = "";
			}
		}
		
		retorno.add(String.valueOf(y));
		retorno.add(temp);
		
		return retorno;
	}
	

	
}
