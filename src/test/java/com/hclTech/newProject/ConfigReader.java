package com.hclTech.newProject;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	 
private static Properties properties;
 
public static void loadProperties() {
 
try {
 
FileInputStream fis = new FileInputStream("C:\\Users\\v.vikas1\\eclipse-workspace\\newProject\\src\\test\\resources\\config.properties");
 
properties = new Properties();
 
properties.load(fis);
 
} 
catch (IOException e) {
 
System.out.println("Failed to load config file:"+ e.getMessage());
}
}
public static String get(String key) {
 
if (properties == null) {
 
loadProperties();
 
}
return properties.getProperty(key);

 
}
 
 
}
 
