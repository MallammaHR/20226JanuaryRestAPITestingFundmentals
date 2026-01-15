package PETAPI;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

import java.util.List;

import lombok.AllArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Pet {
	
	private long id;
	private String name ;
	private String status;
	private Category category;
	private List<String> photoUrls;
	private List<Tag> Tags;
	
	@Data
	@Builder
	@AllArgsConstructor
	@NoArgsConstructor
	public static class Category{
		private Integer id;
		private String name ;
	}

	@Data
	@Builder
	@AllArgsConstructor
	@NoArgsConstructor
	public static class Tag
	{
		private Integer id;
		private String name;
				
	}
	
}
