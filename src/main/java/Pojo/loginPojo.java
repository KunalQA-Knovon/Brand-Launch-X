package Pojo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class loginPojo {
    private int userId;
    private String firstName;
    private String lastName;
    private int profileId;
    private String emailId;
    private String userName;
    private String password;
    private int geographyId;
    @JsonProperty("isActive")
    private boolean isActive;

}