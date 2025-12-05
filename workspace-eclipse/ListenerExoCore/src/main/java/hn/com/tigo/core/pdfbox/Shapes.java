package hn.com.tigo.core.pdfbox;

import java.awt.Color;
import java.io.IOException;

import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;

public class Shapes {

	//contentStream.setNonStrokingColor(Color.LIGHT_GRAY);//relleno
	// contentStream.setStrokingColor(color); borde
	public static void drawRoundedRect(PDPageContentStream contentStream, float x, float y, float width, float height, float cornerRadius, 
			float sizeBorder, Color color) throws IOException {
		
		float x0 = x;
        float y0 = y;
        float x1 = x + width;
        float y1 = y + height;
        float radius = cornerRadius;

        // Draw rectangle excluding rounded corners
        contentStream.setStrokingColor(color);
        contentStream.moveTo(x0 + radius, y0);
        contentStream.lineTo(x1 - radius, y0);
        contentStream.curveTo(x1 - radius / 2, y0, x1, y0 + radius / 2, x1, y0 + radius);
        contentStream.lineTo(x1, y1 - radius);
        contentStream.curveTo(x1, y1 - radius / 2, x1 - radius / 2, y1, x1 - radius, y1);
        contentStream.lineTo(x0 + radius, y1);
        contentStream.curveTo(x0 + radius / 2, y1, x0, y1 - radius / 2, x0, y1 - radius);
        contentStream.lineTo(x0, y0 + radius);
        contentStream.curveTo(x0, y0 + radius / 2, x0 + radius / 2, y0, x0 + radius, y0);
        contentStream.setLineWidth(sizeBorder);
        contentStream.closeAndStroke();
 
    }
	
	public static void drawRoundedRectFill(PDPageContentStream contentStream, float x, float y, float width, float height, float cornerRadius, 
			float sizeBorder, Color color) throws IOException {
		
		contentStream.setNonStrokingColor(color);
		// Dibujamos el rectángulo con curvas en las esquinas y lo llenamos de color
		float x0 = x;
        float y0 = y;
        float x1 = x + width;
        float y1 = y + height;
        float radius = cornerRadius;

        // Draw rectangle excluding rounded corners
        contentStream.moveTo(x0 + radius, y0);
        contentStream.lineTo(x1 - radius, y0);
        contentStream.curveTo(x1 - radius / 2, y0, x1, y0 + radius / 2, x1, y0 + radius);
        contentStream.lineTo(x1, y1 - radius);
        contentStream.curveTo(x1, y1 - radius / 2, x1 - radius / 2, y1, x1 - radius, y1);
        contentStream.lineTo(x0 + radius, y1);
        contentStream.curveTo(x0 + radius / 2, y1, x0, y1 - radius / 2, x0, y1 - radius);
        contentStream.lineTo(x0, y0 + radius);
        contentStream.curveTo(x0, y0 + radius / 2, x0 + radius / 2, y0, x0 + radius, y0);
        contentStream.fill();
        contentStream.closeAndStroke();
 
    }
	
	public static void lineHorizontal(PDPageContentStream contentStream, float xi, float yi, float xf, float yf, float border, Color color) {
		try {
			contentStream.setLineWidth(border);// grosor de los bordes
			contentStream.setStrokingColor(color);
            contentStream.drawLine(xi, yi, xf, yf);
   
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void lineVertical(PDPageContentStream contentStream, float xi, float yi, float xf, float yf, float border, Color color) {
		try {
			contentStream.setLineWidth(border);// grosor de los bordes
			contentStream.setStrokingColor(color);
            contentStream.drawLine(xi, yi, xf, yf);
	        
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
