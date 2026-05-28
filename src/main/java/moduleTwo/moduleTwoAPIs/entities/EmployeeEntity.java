package moduleTwo.moduleTwoAPIs.entities;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="employees")
@Getter
@Setter
@NoArgsConstructor
@JsonPropertyOrder({"id", "name", "email", "isActive"})
public class EmployeeEntity {
   @Id
   @GeneratedValue(strategy=GenerationType.AUTO)

   private Long id;
   private String name;
   private String email;
   private Boolean isActive;
}
