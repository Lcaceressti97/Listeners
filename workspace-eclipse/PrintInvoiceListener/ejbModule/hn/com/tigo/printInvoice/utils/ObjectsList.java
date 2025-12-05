package hn.com.tigo.printInvoice.utils;

public class ObjectsList {
	
	
	public static String spaceTwoColumns(String st1,String st2) {
		
		st1=String.format("%1$-52s", st1);
		st2=String.format("%1$59s", st2);
		
		return st1+st2+"\r\n";
	}
	
public static String spaceTwoColumnsAnexos(String st1,String st2) {
		
		st1=String.format("%1$-10s", st1);
		st2=String.format("%1$15s", st2);
		
		return st1+" "+st2+"\r\n";
	}
	
	public static String spaceTwoColumnProgram(String st1,String st2) {
		
		st1=String.format("%1$-45s", st1);
		st2=String.format("%1$32s", st2);
		
		return st1+st2+"\r\n";
	}
	
	public static String spaceThreeColumns(String st1,String st2,String st3) {
		st1=String.format("%1$-11s", st1);
		st2=String.format("%1$-66s", st2);
		st3=String.format("%1$-4s", st3);
		return st1+" "+st2+" "+st3+"\r\n";
	}
	
	public static String spaceSevenColumns(String st1,String st2,String st3,String st4,String st5,String st6,String st7,String st8) {
		if(st4.length()>35) {	
			st4=st4.substring(0, 35);
		}
		st1=String.format("%1$10s", st1);
		st2=String.format("%1$10s", st2);
		st3=String.format("%1$-8s", st3);
		st4=String.format("%1$-35s", st4);
		st5=String.format("%1$-19s", st5);
		st6=String.format("%1$7s", st6);
		st7=String.format("%1$-5s", st7);
		st8=String.format("%1$-5s", st8).replace(" ", "0");
		return st1+" "+st2+" "+st3+" "+st4+" "+st5+" "+st6+" "+st7+" "+st8+"\r\n";
	}
	
	public static String spaceThreeColumnsListResume(String st2) {
		if(st2.length()>35) {	
			st2=st2.substring(0, 35);
		}
		st2=String.format("%1$-35s", st2);
		//st3=String.format("%1$-8s", st3);
		return "+                 1          "+st2+" Clientes normales\r\n";
	}
	
	public static String spaceSevenColumns2(String st1,String st2,String st3,String st4,String st5,String st6,String st7,String st8) {
		if(st4.length()>35) {	
			st4=st4.substring(0, 35);
		}
		st1=String.format("%1$-10s", st1);
		st2=String.format("%1$-10s", st2);
		st3=String.format("%1$-8s", st3);
		st4=String.format("%1$-35s", st4);
		st5=String.format("%1$-19s", st5);
		st6=String.format("%1$7s", st6);
		st7=String.format("%1$-5s", st7);
		st8=String.format("%1$-5s", st8).replace(" ", "0");
		return st1+" "+st2+" "+st3+" "+st4+" "+st5+" "+st6+" "+st7+" "+st8+"\r\n";
	}
}
