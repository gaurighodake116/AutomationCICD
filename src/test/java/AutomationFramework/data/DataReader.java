package AutomationFramework.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {
	
	public List<HashMap<String, String>> getJsonDataToMap() throws IOException 
	{
		// readFileToString method reads json and converts that into string variable
		String jsonContent = FileUtils.readFileToString(
				new File(System.getProperty("user.dir")+"src\\test\\java\\AutomationFramework\\data\\PurchaseOrderData.json"), 
				StandardCharsets.UTF_8);

		// convert string to HashMap: jackson.databind. now this data is a list with 2 arguments: {map, map}
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data =
		        mapper.readValue(jsonContent,
		                new TypeReference<List<HashMap<String, String>>>() {});
		return data;

	}

}
