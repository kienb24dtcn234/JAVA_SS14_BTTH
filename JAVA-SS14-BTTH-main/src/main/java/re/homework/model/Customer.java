package re.homework.model;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "customer")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Customer {

    @Id
    private String email;

    private String name;

    private String phone;

    private String address;
}