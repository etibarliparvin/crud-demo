package guru.springframework.cruddemo.dto.request;

import lombok.Data;

@Data
public class StudentCreateRequest {

    private String name;
    private String surname;
    private String pin;

}
