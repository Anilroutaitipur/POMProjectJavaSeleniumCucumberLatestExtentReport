package utility;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class JSONReader {

    private static final Logger logger = LoggerHelper.getLogger(JSONReader.class);

    public static Map<String, String> getJsonData(String jsonPath) throws FileNotFoundException {
        logger.info("Reading Json file from path"+jsonPath);
        Map<String, String> map;

        try
        {
            FileInputStream fis = new FileInputStream("D:\\Filecount\\JsonData.json");
            ObjectMapper mapper = new ObjectMapper();

            map = mapper.readValue(fis,Map.class);

            System.out.println("username: "+map.get("username"));
            System.out.println("password: "+map.get("password"));

        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }

        return map;
    }

}
