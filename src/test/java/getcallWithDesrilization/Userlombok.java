package getcallWithDesrilization;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import  lombok.Builder;



@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Userlombok
{
	private String name;
	private String email;
	private String gender;
	private String status;
}
