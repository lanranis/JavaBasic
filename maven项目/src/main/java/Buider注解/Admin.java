package Buider注解;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

/**
 * @Author lanRan
 * @Date 2021/9/8 10:47
 * @Version 1.0
 **/
@Data
@Builder
public class Admin implements Serializable {
    private Long id;
    private String department;
    private String email;
    private String encodedpassword;
    private String name;
    private String username;
    private static final long serialVersionUID = 1L;
}
