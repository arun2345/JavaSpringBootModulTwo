package moduleTwo.moduleTwoAPIs.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {
    Long id;
    String name;
    String email;
    Boolean isActive;
}
