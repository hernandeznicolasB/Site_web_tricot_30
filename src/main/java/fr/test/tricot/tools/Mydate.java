package fr.test.tricot.tools;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Mydate {

	public static Date now() {
		long current = System.currentTimeMillis();
		return new Date(current);
	}
	
	public static Date stringToSqldate(String format, String strdate) {
		SimpleDateFormat sdf_util = new SimpleDateFormat(format);
		java.util.Date date;
		try {
			date=sdf_util.parse(strdate);
			String str_sql_date = sdf_util.format(date);
			long time = sdf_util.parse(str_sql_date).getTime();
			return new Date(time);
		}catch (ParseException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	public static String sqlToUtil(String sqlDate) {
		SimpleDateFormat sdf_sql = new SimpleDateFormat("yyyy-MM-dd");
		
		java.util.Date date;
		try {
			date = sdf_sql.parse(sqlDate);
			return sdf_sql.format(date);
		}catch(ParseException e) {
			e.printStackTrace();
			return null;
		}
	}
	
}
