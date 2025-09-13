package in.sonuit.utill;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import in.sonuit.bindings.Passenger;
//converting complex json data into complex Java object
public class JsonToJava {
	public static void main (String[] args) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		Passenger passenger = mapper.readValue(new File("passenger.json"), Passenger.class);
		System.out.println(passenger);
	}
}
 