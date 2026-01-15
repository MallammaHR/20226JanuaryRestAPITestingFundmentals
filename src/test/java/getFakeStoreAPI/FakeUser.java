package getFakeStoreAPI;
import lombok.Data;
import lombok.Builder;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * 
 * [
    {
        "address": {
            "geolocation": {
                "lat": "-37.3159",
                "long": "81.1496"
            },
            "city": "kilcoole",
            "street": "new road",
            "number": 7682,
            "zipcode": "12926-3874"
        },
        
        "email": "john@gmail.com",
        "username": "johnd",
        "password": "m38rmF$",
        
        "name": {
            "firstname": "john",
            "lastname": "doe"
        },
        "phone": "1-570-236-7033"
    }
]
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class FakeUser 
{
	private String email;
	private String username;
	private String password;
	private String phone;
	private Name name;
	private Address address;
	
	@Data
	@Builder
	@NoArgsConstructor
	@AllArgsConstructor
	public static class Name{
		private String firstname;
		private String lastname;
	}
	
	@Data
	@Builder
	@NoArgsConstructor
	@AllArgsConstructor
	public static class Address
	{
		
		private String city;
		private String street;
		private Integer number;
		private String zipcode;
		private Geolocation geolocation;

		@Data
		@Builder
		@NoArgsConstructor
		@AllArgsConstructor
		public static class Geolocation{
			
			private String  lat;
			@JsonProperty("long")
			private String  longitude;
			
		}
		
		
	}
	
	
}
