package hn.com.tigo.core.pdfbox;

import java.awt.Color;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   // Definir el color RGB
        int red = 0;
        int green = 200;
        int blue = 255;

        // Normalizar los valores de RGB para estar en el rango [0, 1]
        float[] rgbNormalized = new float[]{(float) red / 255, (float) green / 255, (float) blue / 255};

        // Convertir RGB a HSB
        float[] hsb = Color.RGBtoHSB(red, green, blue, null);

        // Imprimir los valores HSB
        System.out.println("Hue: " + hsb[0]); // Matiz
        System.out.println("Saturation: " + hsb[1]); // Saturación
        System.out.println("Brightness: " + hsb[2]); // Brillo
	}

}
