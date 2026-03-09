package Rivision;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class OrgJson {

	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException 
	{
		String path ="C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\orgCd.json";
		//step 1 read json file
		JSONParser jp=new JSONParser();
		//by parsing the file we are storing it into java obj
		Object obj = jp.parse(new FileReader(path));
		//telling java that it is json object and tet it like json object 
		JSONObject jobj=(JSONObject)obj;
		
		//System.out.println(jobj.get("username"));
		System.out.println(jobj.size());
		System.out.println(jobj.containsKey("password"));
		//jobj.put("username", "jyoti");
		System.out.println(jobj.keySet());


	}

}
