package fr.test.tricot.tools;

import java.util.Objects;

public class Configuration {
	private String path;
	private String propertiesFile;
	private String api;
	private String Json_conf;
	
	private volatile static Configuration instance = null;
	
	public synchronized static Configuration getInstance() {
		if(instance==null)
			instance = new Configuration();
		return instance;
	}
	
	public void destroy() {
		if(instance != null)
			instance=null;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public String getPropertiesFile() {
		return propertiesFile;
	}

	public void setPropertiesFile(String propertiesFile) {
		this.propertiesFile = propertiesFile;
	}

	public String getApi() {
		return api;
	}

	public void setApi(String api) {
		this.api = api;
	}

	public String getJson_conf() {
		return Json_conf;
	}

	public void setJson_conf(String json_conf) {
		Json_conf = json_conf;
	}

	public static void setInstance(Configuration instance) {
		Configuration.instance = instance;
	}

	@Override
	public int hashCode() {
		return Objects.hash(Json_conf, api, path, propertiesFile);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Configuration other = (Configuration) obj;
		return Objects.equals(Json_conf, other.Json_conf) && Objects.equals(api, other.api)
				&& Objects.equals(path, other.path) && Objects.equals(propertiesFile, other.propertiesFile);
	}

	@Override
	public String toString() {
		return "Configuration [path=" + path + ", propertiesFile=" + propertiesFile + ", api=" + api + ", Json_conf="
				+ Json_conf + "]";
	}
	
	

}
