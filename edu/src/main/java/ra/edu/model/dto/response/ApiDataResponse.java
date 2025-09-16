package ra.edu.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.util.Map;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ApiDataResponse <T>{
    private T data;
    private Boolean success;
    private String message;
    private HttpStatus status;
    private Map<String,String> errors;
}
