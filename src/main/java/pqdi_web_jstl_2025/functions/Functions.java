package pqdi_web_jstl_2025.functions;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import jakarta.servlet.jsp.PageContext;

public class Functions {
	public static java.lang.String Bonjour(){
		Calendar now = Calendar.getInstance();
		int heure = now.get(Calendar.HOUR);
		int amPm = now.get(Calendar.AM_PM);
		if(amPm == Calendar.AM) {
			return "Bonjour";
		}else if(amPm == Calendar.PM && heure < 6) {
			return "Bon après midi";
		}else
			return "Bonne soirée";
	}
	
	public static java.lang.String DateHeure(){
		Date aujourdhui = new Date();
		DateFormat fulldateFormat = DateFormat.getDateTimeInstance(DateFormat.FULL,DateFormat.FULL);
		return fulldateFormat.format(aujourdhui);
	}
	
	public static String GetDate() {
		SimpleDateFormat formater = null;
		Date auj=new Date();
		formater = new SimpleDateFormat("dd-MM-yy");
		
		return formater.format(auj);
	}
	
	public static String getTime() {
		SimpleDateFormat formater = null;
		Date auj=new Date();
		formater = new SimpleDateFormat("h:mm a");
		
		return formater.format(auj);
	}
	
	public static String minMaj(String txt) {
		String texte="";
		for(int i=0;i<txt.length();i++) {
			if(txt.substring(i, i+1).equals(txt.substring(i, i+1).toLowerCase())){
				 texte+=txt.substring(i, i+1).toUpperCase();
			}else {
				texte+=txt.substring(i, i+1).toLowerCase();
			}
		}
		return texte;
	}
	public static String toUpperCase(String txt) {
		String maj = txt.toUpperCase();
		return maj;
	}
	public static String toLowerCase(String txt) {
		String min = txt.toLowerCase();
		return min;
	}
	public static String FirstToUpperCase(String txt) {
		String texte = txt.substring(0,1).toUpperCase()+txt.substring(1).toLowerCase();
		return texte;
	}
	
	public static java.lang.String source(String fichier, PageContext pagecontext) throws IOException{
		InputStream in = null;
		BufferedReader br = null;
		StringBuffer sbuf = new StringBuffer();
		in = pagecontext.getServletContext().getResourceAsStream(fichier);
		br = new BufferedReader(new InputStreamReader(in));
		String line = br.readLine();
		while(line!=null){
			line = line.replace("<", "&lt");
			line = line.replace(">", "&gt");
			line += "<br>";
			sbuf.append(line);
			line = br.readLine();
		}
		br.close();
		in.close();
		return sbuf.toString();
	}
}
