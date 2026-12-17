package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class HandlingPropertyFile {
public static void main(String[] args) throws IOException {
	FileInputStream fis=new FileInputStream("./data/commondata.properties");
	Properties p=new Properties();
	p.load(fis);
	String url = p.getProperty("url");
	String email=p.getProperty("email");
	String pwd=p.getProperty("password");
	System.out.println(url);
	System.out.println(email);
	System.out.println(pwd);
}
}
