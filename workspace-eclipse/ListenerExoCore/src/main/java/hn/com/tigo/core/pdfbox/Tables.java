package hn.com.tigo.core.pdfbox;

import java.awt.Color;
import java.awt.geom.Point2D;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.util.Matrix;

public class Tables {

	public static void cellTextBorder(PDPageContentStream contentStream, float hmargin, float hyPosition,
			float htableWidth, float hrowHeight, int hcols, float hcolWidth, float hcellMargin, int hrow,
			ArrayList<String> title, Color hcolorFont, PDType1Font hfont, float hfontSize, Color hborderColor,
			float hborderBottom, float hborderSize) throws IOException {

		float tableTopY = hyPosition;
		float tableBottomY = hyPosition - hrowHeight;
		float xPosition = hmargin;

//		contentStream.setLineWidth(1f);
		contentStream.setFont(hfont, hfontSize);

		for (int i = 0; i < hrow; i++) {
			float hrowHeightTemp = hrowHeight;
			if (title.get(i).length() >= 25) {
				contentStream.beginText();
				contentStream.setNonStrokingColor(hcolorFont);
				// contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition -
				// hrowHeight + 4f);
				contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition - hrowHeight + 12f);
				contentStream.showText(title.get(i).substring(0, 25));
				contentStream.endText();
				///////////////////////////////////////////
				// hrowHeightTemp = hrowHeightTemp * 2;
				///////////////////////////////////////////
				contentStream.beginText();
				contentStream.setNonStrokingColor(hcolorFont);
				contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition - hrowHeight + 4);
				// contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition -
				// hrowHeight + 4f);
				contentStream.showText(title.get(i).substring(25));
				contentStream.endText();

			} else {
				contentStream.beginText();
				contentStream.setNonStrokingColor(hcolorFont);
				// contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition -
				// hrowHeight + 4f);
				contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition - hrowHeight + 12f);
				contentStream.showText(title.get(i));
				contentStream.endText();
			}

			// dibuja los cuatro bordes
			contentStream.setLineWidth(hborderSize);// grosor de los bordes
			contentStream.setStrokingColor(hborderColor);
			contentStream.drawLine(hmargin, hyPosition, hmargin + htableWidth, hyPosition);// Lineas horizontales
			contentStream.drawLine(xPosition, hyPosition, xPosition, hyPosition - hrowHeightTemp);// vertical izquierda
			contentStream.drawLine(hmargin + htableWidth, hyPosition, hmargin + htableWidth,
					hyPosition - hrowHeightTemp);// vertical derecha
			hyPosition = hyPosition - hrowHeightTemp;
			tableBottomY = hyPosition;
		}
//		contentStream.setLineWidth(hborderBottom);//grosor de los bordes
		contentStream.drawLine(hmargin, tableBottomY, hmargin + htableWidth, tableBottomY);// linea horizontal final
	}

	public static void cellTextBorderUnbounden(PDPageContentStream contentStream, ArrayList<String> stuffed,
			float hmargin, float hyPosition, float htableWidth, float hrowHeight, int hcols, float hcolWidth,
			float hcellMargin, int hrow, ArrayList<String> title, Color hcolorFont, PDType1Font hfont, float hfontSize,
			Color hborderColor, float hborderBottom, float hborderSize) throws IOException {

		float tableTopY = hyPosition;
		float tableBottomY = hyPosition - (hrowHeight * hrow);
		float xPosition = hmargin;

//		contentStream.setLineWidth(1f);
		contentStream.setFont(hfont, hfontSize);
		contentStream.setLineWidth(hborderSize);// grosor de los bordes
		contentStream.setStrokingColor(hborderColor);

		int count = 0;
		float hrowWithgTemp = hcolWidth;
		for (int j = 0; j < hcols; j++) {
			tableTopY = hyPosition;
			float hrowHeightTemp = hrowHeight;

			for (int i = 0; i < hrow; i++) {

				contentStream.setStrokingColor(hborderColor);
				contentStream.setLineWidth(0.5f);// grosor de los bordes
				contentStream.drawLine(hmargin + ((hcolWidth + hcellMargin) * j), tableTopY,
						hmargin + ((hcolWidth + hcellMargin) * (j + 1)), tableTopY);// Lineas horizontales

				if (title.get(count).length() >= 25) {
					contentStream.beginText();
					contentStream.setNonStrokingColor(hcolorFont);
					// contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition -
					// hrowHeight + 4f);
					contentStream.newLineAtOffset(xPosition + hcellMargin, tableTopY - hrowHeight + 12f);
					contentStream.showText(title.get(count).substring(0, 25));
					contentStream.endText();
					///////////////////////////////////////////
					// hrowHeightTemp = hrowHeightTemp * 2;
					///////////////////////////////////////////
					contentStream.beginText();
					contentStream.setNonStrokingColor(hcolorFont);
					contentStream.newLineAtOffset(xPosition + hcellMargin, tableTopY - hrowHeight + 4);
					// contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition -
					// hrowHeight + 4f);
					contentStream.showText(title.get(count).substring(25));
					contentStream.endText();

				} else {
					contentStream.beginText();
					contentStream.setNonStrokingColor(hcolorFont);
					// contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition -
					// hrowHeight + 4f);
					contentStream.newLineAtOffset(xPosition + hcellMargin, tableTopY - hrowHeight + 12f);
					contentStream.showText(title.get(count));
					contentStream.endText();
				}

				contentStream.drawLine(xPosition, tableTopY, xPosition, tableTopY - hrowHeightTemp);// vertical
																									// izquierda
				if (i == (hrow - 1) && j == (hcols - 1)) {
					contentStream.drawLine(hmargin + htableWidth + (hcellMargin * 4), hyPosition,
							hmargin + (hcolWidth * (hcols)) + (hcellMargin * 4), tableBottomY);// vertical derecha
				}
				count++;
				tableTopY = tableTopY - hrowHeightTemp;
			}
			xPosition = xPosition + hcolWidth + hcellMargin;
		}
		contentStream.setLineWidth(0.5f);
		contentStream.drawLine(hmargin, tableBottomY, hmargin + (hcolWidth * hcols) + (hcellMargin * 4), tableBottomY);// linea
																														// horizontal
																														// final
	}

	@SuppressWarnings("deprecation")
	public void tableClient(PDPageContentStream contentStream, ArrayList<String> stuffed, float hmargin,
			float hyPosition, float htableWidth, float hrowHeight, int hcols, float hcolWidth, float hcellMargin,
			int hrow, ArrayList<String> title, Color hcolorFont, PDType1Font hfont, float hfontSize, Color hborderColor,
			float hborderBottom, float hborderSize, boolean fin) {

		float tableTopY = hyPosition;
		float tableBottomY = hyPosition - (hrowHeight * hrow);
		float xPosition = hmargin;

		try {
			contentStream.setFont(hfont, hfontSize);
			contentStream.setLineWidth(hborderSize);
			contentStream.setStrokingColor(hborderColor);

			int count = 0;
			float hrowWithgTemp = hcolWidth;
			for (int j = 0; j < hcols; j++) {
				tableTopY = hyPosition;
				float hrowHeightTemp = hrowHeight;

				for (int i = 0; i < hrow; i++) {

					contentStream.setStrokingColor(hborderColor);
					contentStream.setLineWidth(0.5f);// grosor de los bordes
					contentStream.drawLine(hmargin + ((hcolWidth + hcellMargin) * j), tableTopY,
							hmargin + ((hcolWidth + hcellMargin) * (j + 1)) + hcellMargin + 6, tableTopY);// Lineas
																											// horizontales

					if (title.get(count).length() > 25) {
						contentStream.beginText();
						contentStream.setNonStrokingColor(hcolorFont);
						// contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition -
						// hrowHeight + 4f);
						Point2D.Float center = new Point2D.Float(0, 0);

						contentStream.newLineAtOffset(xPosition + hcellMargin, tableTopY - hrowHeight + 12f);
						contentStream.showText(title.get(count).substring(0, 24));
						contentStream.endText();
						///////////////////////////////////////////
						// hrowHeightTemp = hrowHeightTemp * 2;
						///////////////////////////////////////////
						contentStream.beginText();
						contentStream.setNonStrokingColor(hcolorFont);
						contentStream.newLineAtOffset(xPosition + hcellMargin, tableTopY - hrowHeight + 4);
						// contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition -
						// hrowHeight + 4f);
						contentStream.showText(title.get(count).substring(24));
						contentStream.endText();

					} else {
						contentStream.beginText();
						contentStream.setNonStrokingColor(hcolorFont);
						// contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition -
						// hrowHeight + 4f);
						contentStream.newLineAtOffset(xPosition + hcellMargin, tableTopY - hrowHeight + 12f);
						contentStream.showText(title.get(count));
						contentStream.endText();
					}

					contentStream.drawLine(xPosition, tableTopY, xPosition, tableTopY - hrowHeightTemp);// vertical
																										// izquierda
					if (i == (hrow - 1) && j == (hcols - 1) && fin) {
						contentStream.drawLine(hmargin + (hcolWidth * (hcols)) + (hcellMargin * 4), hyPosition,
								hmargin + (hcolWidth * (hcols)) + (hcellMargin * 4), tableBottomY);// vertical derecha
					}

					count++;

					tableTopY = tableTopY - hrowHeightTemp;

				}
				xPosition = xPosition + hcolWidth + hcellMargin;

			}
			contentStream.setLineWidth(0.5f);

			contentStream.drawLine(hmargin, tableBottomY, hmargin + (hcolWidth * hcols) + (hcellMargin * 4),
					tableBottomY);// linea
									// horizontal
									// final

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // grosor de los bordes

	}

	public void tableTitleBig(PDPageContentStream contentStream, ArrayList<String> stuffed, float hmargin,
			float hyPosition, float htableWidth, float hrowHeight, int hcols, float hcolWidth, float hcellMargin,
			int hrow, ArrayList<String> title, Color hcolorFont, PDType1Font hfont, float hfontSize, Color hborderColor,
			float hborderBottom, float hborderSize, boolean fin, boolean token) {

		float tableTopY = hyPosition;
		float tableBottomY = hyPosition - (hrowHeight * hrow);
		float xPosition = hmargin;

		try {
			contentStream.setFont(hfont, hfontSize);
			contentStream.setLineWidth(hborderSize);
			contentStream.setStrokingColor(hborderColor);

			int count = 0;
			float hrowWithgTemp = hcolWidth;
			for (int j = 0; j < hcols; j++) {
				tableTopY = hyPosition;
				float hrowHeightTemp = hrowHeight;

				for (int i = 0; i < hrow; i++) {

					contentStream.setStrokingColor(hborderColor);
					contentStream.setLineWidth(0.5f);// grosor de los bordes
					contentStream.drawLine(hmargin + ((hcolWidth + hcellMargin) * j), tableTopY,
							hmargin + ((hcolWidth + hcellMargin) * (j + 1)) + hcellMargin + 6, tableTopY);// Lineas
																											// horizontales

					if (token) {
						String[] tokens = title.get(count).split(" ");
						contentStream.beginText();
						contentStream.setNonStrokingColor(hcolorFont);
						// contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition -
						// hrowHeight + 4f);
						contentStream.newLineAtOffset(xPosition + hcellMargin, tableTopY - hrowHeight + 16f);
						contentStream.showText(tokens[0]);
						contentStream.endText();
						///////////////////////////////////////////
						// hrowHeightTemp = hrowHeightTemp * 2;
						///////////////////////////////////////////
						contentStream.beginText();
						contentStream.setNonStrokingColor(hcolorFont);
						contentStream.newLineAtOffset(xPosition + hcellMargin, tableTopY - hrowHeight + 4);
						// contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition -
						// hrowHeight + 4f);
						contentStream.showText(tokens[1]);
						contentStream.endText();

					} else {
						contentStream.beginText();
						contentStream.setNonStrokingColor(hcolorFont);
						// contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition -
						// hrowHeight + 4f);
						contentStream.newLineAtOffset(xPosition + hcellMargin, tableTopY - hrowHeight + 16f);
						contentStream.showText(title.get(count));
						contentStream.endText();
					}

					contentStream.drawLine(xPosition, tableTopY, xPosition, tableTopY - hrowHeightTemp);// vertical
																										// izquierda
					if (i == (hrow - 1) && j == (hcols - 1) && fin) {
						contentStream.drawLine(hmargin + (hcolWidth * (hcols)) + (hcellMargin * 4), hyPosition,
								hmargin + (hcolWidth * (hcols)) + (hcellMargin * 4), tableBottomY);// vertical derecha
					}
					count++;
					tableTopY = tableTopY - hrowHeightTemp;
				}
				xPosition = xPosition + hcolWidth + hcellMargin;
			}
			contentStream.setLineWidth(0.5f);
			contentStream.drawLine(hmargin, tableBottomY, hmargin + (hcolWidth * hcols) + (hcellMargin * 4),
					tableBottomY);// linea
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // grosor de los bordes
	}

	/*
	 * tabla sin bordes
	 */
	public float tableNoBorder(StructureText structureText, ArrayList<ArrayList<String>> matriz, float tablewidth,
			float[] colwidth, float fontsize, float x, float y, int cols, int rows, Color tigo,
			PDPageContentStream contentStream, boolean colorMixed) {
		float yCell = y;
		float collSize = tablewidth / cols;
		float total = 0;
		for (int i = 0; i < cols; i++) {
			int saltos = 0;
			// for text
			for (int j = 0; j < rows; j++) {
				collSize = colwidth[j];

				try {
					int saltosTem = structureText.splitText(matriz.get(j).get(i), PDType1Font.HELVETICA, tigo, fontsize,
							x, collSize, y);
					saltos = (saltos <= saltosTem) ? saltosTem : saltos;
				} catch (IOException e) {
					e.printStackTrace();
				}
				x = x + collSize;
			}
			y = y - (saltos * 8) - 15;
			yCell = y;
			x = 50;
		}
		return y;
	}

	public float tableNoBorder1(PDPageContentStream contentStream, StructureText structureText,
			ArrayList<ArrayList<Paragraph>> matriz, float[] colwidth, float x, float y, int cols, int rows,
			float espaciado) {
		float xCell = x;
		float yCell = y;
		float colSize = 0;

		for (int j = 0; j < rows; j++) {
			int saltos = 0;
			// for text
			for (int i = 0; i < cols; i++) {
				colSize = colwidth[i];
				try {
					int saltosTem = structureText.splitText1(matriz.get(i).get(j), colSize, x, y);
					saltos = (saltos <= saltosTem) ? saltosTem : saltos;
				} catch (IOException e) {
					e.printStackTrace();
				}
				x = x + colSize;
			}
			y = y - (saltos * 8) - espaciado;
			yCell = y;
			x = xCell;
		}
		return y;
	}

	/*
	 * tablas para celdas con border
	 */
	public float tableWithBorder(StructureText structureText, ArrayList<ArrayList<String>> matriz, float tablewidth,
			float[] colwidth, float fontsize, float x, float y, int cols, int rows, Color tigo,
			PDPageContentStream contentStream, PDType1Font font, boolean colorMixed, String aling) {
		float yCell = y;
		float xIni = x;
		float collSize = 0;
		Color colorText = tigo;
		for (int i = 0; i < cols; i++) {
			int saltos = 0;
			// for text
			for (int j = 0; j < rows; j++) {
				collSize = colwidth[j];
				if (colorMixed) {
					colorText = (j % 2 == 0) ? tigo : Color.black;
				}

				try {
					int saltosTem = 0;
					switch (aling) {
					case "CENTER":
						saltosTem = structureText.splitText(matriz.get(j).get(i), font, colorText, fontsize, x,
								collSize, y);
						break;
					case "RIGHT":
						saltosTem = structureText.splitTextRight(matriz.get(j).get(i), font, fontsize, colorText,
								collSize, x, y);

						break;
					default:
						saltosTem = structureText.splitText(matriz.get(j).get(i), font, colorText, fontsize, x,
								collSize, y);
					}
					saltos = (saltos <= saltosTem) ? saltosTem : saltos;
				} catch (IOException e) {
					e.printStackTrace();
				}
				x = x + collSize;
			}

			x = xIni;
			// for cell
			for (int j = 0; j < rows; j++) {
				collSize = colwidth[j];
				try {
					contentStream.setStrokingColor(Color.black);
					contentStream.setLineWidth(0.5f);// grosor de los bordes

					if (saltos == 0) {
						contentStream.drawLine(x, y + fontsize + 3, x + collSize, (y + fontsize + 3));// Lineashorizontales
						contentStream.drawLine(x, (y + fontsize + 3), x, y - fontsize + 2); // Lineas vertical
						// cerrar la horizontal
						if (i == cols - 1) {
							contentStream.drawLine(x, y - fontsize + 2, x + collSize, y - fontsize + 2);
						}
						// cerrar la vertical
						if (j == rows - 1) {
							contentStream.drawLine(x + collSize, (y + fontsize + 3), x + collSize, y - fontsize + 2);
						}

					} else {
						contentStream.drawLine(x, y + fontsize + 3, x + collSize, (y + fontsize + 3));// Lineas
																										// horizontales
						contentStream.drawLine(x, (y + fontsize + 3), x, y - fontsize - (saltos * 8)); // Lineas
																										// vertical
						// cerrar la horizontal
						if (i == cols - 1) {
							contentStream.drawLine(x, y - fontsize - (saltos * 8) + 2, x + collSize,
									y - fontsize - (saltos * 8) + 2);
						}
						// cerrar la vertical
						if (j == rows - 1) {
							contentStream.drawLine(x + collSize, (y + fontsize + 3), x + collSize, y - fontsize - (saltos * 8));
						}
					}

				} catch (IOException e) {
					e.printStackTrace();
				}
				x = x + collSize;
			}
			y = y - (saltos * 8) - 15;
			yCell = y;
			x = xIni;
		}
		return y;
	}

	public void addCenteredText(String text, PDFont font, int fontSize, PDPageContentStream content, PDPage page,
			Point2D.Float offset) throws IOException {
		content.setFont(font, fontSize);
		content.beginText();

		// Rotate the text according to the page orientation
		boolean pageIsLandscape = isLandscape(page);
		Point2D.Float pageCenter = getCenter(page);

		// We use the text's width to place it at the center of the page
		float stringWidth = getStringWidth(text, font, fontSize);
		if (pageIsLandscape) {
			float textX = pageCenter.x - stringWidth / 2F + offset.x;
			float textY = pageCenter.y - offset.y;
			// Swap X and Y due to the rotation
			content.setTextMatrix(Matrix.getRotateInstance(Math.PI / 2, textY, textX));
		} else {
			float textX = pageCenter.x - stringWidth / 2F + offset.x;
			float textY = pageCenter.y + offset.y;
			content.setTextMatrix(Matrix.getTranslateInstance(textX, textY));
		}

		content.showText(text);
		content.endText();
	}

	boolean isLandscape(PDPage page) {
		int rotation = page.getRotation();
		final boolean isLandscape;
		if (rotation == 90 || rotation == 270) {
			isLandscape = true;
		} else if (rotation == 0 || rotation == 360 || rotation == 180) {
			isLandscape = false;
		} else {
			// LOG.warn("Can only handle pages that are rotated in 90 degree steps. This
			// page is rotated {} degrees. Will treat the page as in portrait format",
			// rotation);
			isLandscape = false;
		}
		return isLandscape;
	}

	Point2D.Float getCenter(PDPage page) {
		PDRectangle pageSize = page.getMediaBox();
		boolean rotated = isLandscape(page);
		float pageWidth = rotated ? pageSize.getHeight() : pageSize.getWidth();
		float pageHeight = rotated ? pageSize.getWidth() : pageSize.getHeight();

		return new Point2D.Float(pageWidth / 2F, pageHeight / 2F);
	}

	float getStringWidth(String text, PDFont font, int fontSize) throws IOException {
		return font.getStringWidth(text) * fontSize / 1000F;
	}

	/*
	 * tabla especial para el page3
	 */
	public float tableBorder3(StructureText structureText, ArrayList<ArrayList<Paragraph>> matriz, float tablewidth,
			float[] colwidth, float fontsize, float x, float y, int cols, int rows, Color tigo,
			PDPageContentStream contentStream, PDType1Font font) {
		float yCell = 0;
		float xIni = x;
		float collSize = 0;
		for (int i = 0; i < cols; i++) {
			int saltos = 0;
			// for text
			for (int j = 0; j < rows; j++) {
				collSize = colwidth[j];
				int saltosTem = 0;
				try {
					saltosTem = structureText.writerTableAll(matriz.get(j).get(i), collSize, x, y) ;
//					saltosTem = structureText.writerTable(matriz.get(j).get(i).getText().trim(),
//							matriz.get(j).get(i).getFont(), matriz.get(j).get(i).getSize(),
//							matriz.get(j).get(i).getColorFont(), matriz.get(j).get(i).getAling(), collSize, x, y);
				} catch (IOException e) {
					e.printStackTrace();
				}
				saltos = (saltos <= saltosTem) ? saltosTem : saltos;
				x = x + collSize;
				float hight = structureText.stringLenghtHight(matriz.get(j).get(i).getSize(),
						matriz.get(j).get(i).getFont());
				yCell = hight * (saltosTem + 1) - 1;
			}

			x = xIni;

			// for cell
			for (int j = 0; j < rows; j++) {
				collSize = colwidth[j];
				try {
					contentStream.setStrokingColor(Color.black);
					contentStream.setLineWidth(0.5f);// grosor de los bordes
					if (saltos == 0) {
						// Lineashorizontales
						contentStream.drawLine(x, y + yCell, x + collSize, (y + yCell));
						// Lineas vertical
						contentStream.drawLine(x, (y + yCell), x, y - yCell - 7);
						// cerrar la horizontal
						if (i == cols - 1) {
							contentStream.drawLine(x, y - yCell - 3, x + collSize, y - yCell - 3);
						}
						// cerrar la vertical
						if (j == rows - 1) {
							contentStream.drawLine(x + collSize, (y + yCell), x + collSize, y - yCell - 7);
						}
					} else {
						// Lineas horizontales
						contentStream.drawLine(x, y + yCell, x + collSize, y + yCell);
						// linneas verticales
						contentStream.drawLine(x, (y + yCell), x, y - (yCell) - 638);
						// cerrar la horizontal
						if (i == cols - 1) {
							contentStream.drawLine(x, y - (yCell) - 9, x + collSize, y - (yCell) - 9);
						}
						// cerrar la vertical
						if (j == rows - 1) {
							contentStream.drawLine(x + collSize, (y + yCell), x + collSize, y - (yCell) - 637);
						}
					}
				} catch (IOException e) {
					e.printStackTrace();
				}
				x = x + collSize;
			}
			y = y - (saltos * 8) - 20;
			// y = y - yCell ;
			yCell = y;

			x = xIni;
		}
		return y;
	}

	/*
	 * tabla definitiva
	 */
	public float tableFinal(StructureText structureText, PDPageContentStream contentStream, float[] colwidth,
			ArrayList<ArrayList<Paragraph>> matriz, float x, float y, int rows, int cols, float separation) {
		float yCell = 0;
		float xIni = x;
		float collSize = 0;
		float fontsize[] = sizeVertical(structureText, matriz,  cols, rows);

		// i = cols
		for (int i = 0; i < cols; i++) {
			int saltos = 0;
			// for text
			for (int j = 0; j < rows; j++) {
				
				collSize = colwidth[j];
				int saltosTem = 0;
				try {
					saltosTem = structureText.writerTableAll(matriz.get(j).get(i), collSize, x, y) ;
//					saltosTem = structureText.writerTable(matriz.get(j).get(i).getText().trim(),
//							matriz.get(j).get(i).getFont(), matriz.get(j).get(i).getSize(),
//							matriz.get(j).get(i).getColorFont(), matriz.get(j).get(i).getAling(), collSize, x, y);
				} catch (IOException e) {
					e.printStackTrace();
				}
				saltos = (saltos <= saltosTem) ? saltosTem : saltos;
				x = x + collSize;
				float hight = structureText.stringLenghtHight(matriz.get(j).get(i).getSize(),
						matriz.get(j).get(i).getFont());
				yCell = hight * (saltosTem + 1) - 1;
			}

			x = xIni;
			tableBorderWLVerical(structureText, contentStream, colwidth, rows, cols, x, y, saltos, i, fontsize);
			y = y - (saltos * 8) - separation;
			yCell = y ;
			x = xIni;

		}
			return y;
	}

	public float[] sizeVertical(StructureText structureText, ArrayList<ArrayList<Paragraph>> matriz, int rows, int cols) {
		float sizeVertical[] = new float[rows];
		float hight = 0;
			for (int i = 0; i < rows; i++) {
				float sizeTemp = 0f;
				for (int j = 0; j < cols; j++) {
					if(matriz.get(j).get(i).getSize() > sizeTemp) {
						sizeTemp = matriz.get(j).get(i).getSize();
						hight = structureText.stringLenghtHight(sizeTemp, matriz.get(j).get(i).getFont());
						sizeVertical[i] = hight;
					}
 				}
			}
		return sizeVertical;
	}
	
	
	public void tableBorder(StructureText structureText, PDPageContentStream contentStream, float[] colwidth, int rows, int cols, float x, float y, 
			float yCell, int saltos, int i, float fontsize[]) {
		float collSize = 0;
		for (int j = 0; j < rows; j++) {
			collSize = colwidth[j];
			try {
				contentStream.setStrokingColor(Color.black);
				contentStream.setLineWidth(0.5f);//grosor de los bordes
				if (saltos == 0) {
					//Lineashorizontales
					contentStream.drawLine(x, y + yCell, x + collSize, (y + yCell));
					//Lineas vertical
					contentStream.drawLine(x, (y + yCell), x, y - yCell - 1);
					//cerrar la horizontal
					if (i == cols - 1) {
						contentStream.drawLine(x, y - yCell - 1, x + collSize, y - yCell - 1);
					}
					//cerrar la vertical
					if (j == rows - 1) {
						contentStream.drawLine(x + collSize, (y + yCell), x + collSize, y - yCell - 1);
					}
				} else {
					//Lineas horizontales
					contentStream.drawLine(x, y + yCell, x + collSize, y + yCell);
					//linneas verticales
					//contentStream.drawLine(x, (y + yCell), x, y - yCell - 1);
					contentStream.drawLine(x, (y + fontsize[j]+ 3), x, y - fontsize[j] - (saltos * 8));
					//cerrar la horizontal
					if (i == cols - 1) {
						contentStream.drawLine(x, y - (yCell) - 3, x + collSize, y - (yCell) - 3);
					}
					//cerrar la vertical
					if (j == rows - 1) {
						//contentStream.drawLine(x + collSize, (y + yCell), x + collSize, y - (yCell) - 3);
						contentStream.drawLine(x + collSize, (y + fontsize[j] + 3), x + collSize, y - fontsize[j] - (saltos * 8));
					}
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
			x = x + collSize;
		}
	}
	
	public void tableBorderWLVerical(StructureText structureText, PDPageContentStream contentStream, float[] colwidth, int rows, int cols, float x, float y, 
			 int saltos, int i, float fontsize[]) {
		float collSize = 0;
		for (int j = 0; j < rows; j++) {
			collSize = colwidth[j];
			try {
				contentStream.setStrokingColor(Color.black);
				contentStream.setLineWidth(1f);//grosor de los bordes
				if (saltos == 0) {
					if (i == 0 || i == 1) {
						//Lineashorizontales
						contentStream.drawLine(x, (y + fontsize[i] ) , x + collSize, (y + fontsize[i]));
					}
					//Lineas vertical
					contentStream.drawLine(x, (y + fontsize[i]), x, y - fontsize[i]);
					//cerrar la horizontal
					if (i == cols - 1) {
						contentStream.drawLine(x, y - fontsize[i] , x + collSize , y - fontsize[i]);
					}
					//cerrar la vertical
					if (j == rows - 1) {
						contentStream.drawLine(x + collSize , y + fontsize[i] , x + collSize, y - fontsize[i]);
					}
				} else {
					if (i == 0 || i == 1) {
						//Lineas horizontales
						contentStream.drawLine(x, y + fontsize[i], x + collSize, y + fontsize[i]);
					}
					//lineas verticales
					contentStream.drawLine(x , (y + fontsize[i] + 1), x , y - fontsize[i] - (saltos * fontsize[i]));
					//cerrar la horizontal
					if (i == cols - 1) {
						contentStream.drawLine(x , y - fontsize[i] , x + collSize, y - fontsize[i]);
					}
					//cerrar la vertical
					if (j == rows - 1) {
						//contentStream.drawLine(x + collSize, (y + yCell), x + collSize, y - (yCell) - 3);
						contentStream.drawLine(x + collSize, y + fontsize[i], x + collSize , y - fontsize[i] - (saltos * fontsize[i]));
					}
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
			x = x + collSize;
		}
	}
	
	/*
	 * metodo para tablas
	 */
	public static void cellTextBorderUnbounden1(PDPageContentStream contentStream, PDPage page, float[] colwidth, ArrayList<ArrayList<Paragraph>> matriz,
			float x, float y, int row, float col, float border, boolean mixFont) throws IOException {
		StructureText structureText = new StructureText(contentStream, page);
//		float tableTopY = y;
//		float xPosition = x;
//		float[] heightCell ;
//		//recorrer la matriz de izquierda a derecha
//		for (int i = 0; i <row; i++) {
//			
//			for (int j = 0; j < col; j++) {
////				heightCell[i] = structureText.;
//				try {
//					//que tippo de letra soy ?
//					if(matriz.get(i).get(j).getFont0() != null) {
//						//cuanto espacio ocupo?
//						float stringLenght0 = structureText.stringLenght0(matriz.get(i).get(j).getText(), matriz.get(i).get(j).getSize(), matriz.get(i).get(j).getFont0());
//						//cuanto espacio tengo?
//						float cellwidth = colwidth[j];
//						//ocupo mas espacio?
//						if(stringLenght0 > cellwidth) {
//							//adonde lo align
//							switch (matriz.get(i).get(j).getAling()) {
//							case "RIGHT":
//								structureText.alignRight(matriz.get(i).get(j), stringLenght0, cellwidth);
//								break;
//							case "CENTER":
//								structureText.alignRight(matriz.get(i).get(j), stringLenght0, cellwidth);
//								break;
//							default:
//								//left
//							}
//						} 
//						
//					} else {
//						float stringLenght = structureText.stringLenght(matriz.get(i).get(j).getText(), matriz.get(i).get(j).getSize(), matriz.get(i).get(j).getFont());
//						
//					}
//				} catch (Exception e)  {
//					
//				}
//			}
//			
//		}
//		int count = 0;
//		float hrowWithgTemp = hcolWidth;
//		for (int j = 0; j < hcols; j++) {
//			tableTopY = hyPosition;
//			float hrowHeightTemp = hrowHeight;
//
//			for (int i = 0; i < hrow; i++) {
//
//				contentStream.setStrokingColor(hborderColor);
//				contentStream.setLineWidth(0.5f);// grosor de los bordes
//				contentStream.drawLine(hmargin + ((hcolWidth + hcellMargin) * j), tableTopY,
//						hmargin + ((hcolWidth + hcellMargin) * (j + 1)), tableTopY);// Lineas horizontales
//
//				if (title.get(count).length() >= 25) {
//					contentStream.beginText();
//					contentStream.setNonStrokingColor(hcolorFont);
//					// contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition -
//					// hrowHeight + 4f);
//					contentStream.newLineAtOffset(xPosition + hcellMargin, tableTopY - hrowHeight + 12f);
//					contentStream.showText(title.get(count).substring(0, 25));
//					contentStream.endText();
//					///////////////////////////////////////////
//					// hrowHeightTemp = hrowHeightTemp * 2;
//					///////////////////////////////////////////
//					contentStream.beginText();
//					contentStream.setNonStrokingColor(hcolorFont);
//					contentStream.newLineAtOffset(xPosition + hcellMargin, tableTopY - hrowHeight + 4);
//					// contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition -
//					// hrowHeight + 4f);
//					contentStream.showText(title.get(count).substring(25));
//					contentStream.endText();
//
//				} else {
//					contentStream.beginText();
//					contentStream.setNonStrokingColor(hcolorFont);
//					// contentStream.newLineAtOffset(xPosition + hcellMargin, hyPosition -
//					// hrowHeight + 4f);
//					contentStream.newLineAtOffset(xPosition + hcellMargin, tableTopY - hrowHeight + 12f);
//					contentStream.showText(title.get(count));
//					contentStream.endText();
//				}
//
//				contentStream.drawLine(xPosition, tableTopY, xPosition, tableTopY - hrowHeightTemp);// vertical
//																									// izquierda
//				if (i == (hrow - 1) && j == (hcols - 1)) {
//					contentStream.drawLine(hmargin + htableWidth + (hcellMargin * 4), hyPosition,
//							hmargin + (hcolWidth * (hcols)) + (hcellMargin * 4), tableBottomY);// vertical derecha
//				}
//				count++;
//				tableTopY = tableTopY - hrowHeightTemp;
//			}
//			xPosition = xPosition + hcolWidth + hcellMargin;
//		}
//		contentStream.setLineWidth(0.5f);
//		contentStream.drawLine(hmargin, tableBottomY, hmargin + (hcolWidth * hcols) + (hcellMargin * 4), tableBottomY);// linea horizontal final
	}
	
}
