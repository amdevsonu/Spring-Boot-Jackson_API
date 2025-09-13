package in.sonuit.utill;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;

import in.sonuit.bindings.Address;
import in.sonuit.bindings.Passenger;

//Converting Complex Java Object to Complex Json data
public class JavaToJson {

	public static void main(String[] args) throws Exception{
		Address ad = new Address();
		ad.setCity("KDP");
		ad.setState("Odisha");
		
		Passenger passenger = new Passenger();
		passenger.setName("Sonu");
		passenger.setFrom("BBSR");
		passenger.setTo("HYD");
		passenger.setGender("Male");
		passenger.setAddr(ad);
		
		ObjectMapper mapper = new ObjectMapper();
		mapper.writeValue(new File("passenger.json"), passenger);
		System.out.println("Converting complete");
	}

}
