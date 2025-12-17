package ltwebct4.input;

import lombok.Data;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

@Data
public class UserInput {
	
	@NotBlank(message = "Username không được để trống")
    private String username;
	
    @NotBlank(message = "Họ tên không được để trống")
    private String fullName;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @NotBlank(message = "Mật khẩu không được để trống")
    @Size(min = 6, message = "Mật khẩu phải từ 6 ký tự trở lên")
    private String password;

    private String phone;
    private List<Long> categoryIds; 
    
    // Thêm trường này để có thể tạo Admin/User từ API nếu muốn
    private String role; 
}