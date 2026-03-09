package fr.test.tricot.tools;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Properties;

import fr.bs.dev.dico.Dico;

public class ReadProperties {
	private static Dico dico = new Dico();
	private static String path;
	public static Dico readALLItem(String filename) {
		Properties p = new Properties();	// pour recevoir le contenu d'un fichier de type properties
		InputStream input = null;			// mettre en oeuvre un objet de type InputStream pour lire le contenu du fichier properties
		try {
			path = Configuration.getInstance().getPath();
			File ff=new File(path+filename);
			input = new FileInputStream(ff.getAbsolutePath());
			p.load(input);//l'objet p contient l'ensemble des (key,value) contenu dans le fichier bddconf.properties
			Enumeration<?> lp=p.keys(); // on récupère la liste des keys
			while(lp.hasMoreElements()) {
				String key = (String) lp.nextElement();
				dico.put(key, p.getProperty(key));
			}
			return dico;
		}catch(IOException io) {
			io.getStackTrace();
			return null;
		}
		
	}
}
