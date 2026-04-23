package re.homework.model;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "publisher")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Publisher {

    @Id
    private String name;

    private String address;

    private String phone;

    private String url;
}
