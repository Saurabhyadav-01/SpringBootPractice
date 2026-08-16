package in.saurabh_yadav.springPracticalDemo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequestDto {
    private String username;

    private String password;
}
