package re.homework.model;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "warehouse")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class WareHouse {

    @Id
    private Integer code;

    private String phone;

    private String address;
}
