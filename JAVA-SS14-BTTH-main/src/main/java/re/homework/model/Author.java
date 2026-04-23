package re.homework.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "author")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Author {

    @Id
    private String name;

    private String address;

    private String url;
}
