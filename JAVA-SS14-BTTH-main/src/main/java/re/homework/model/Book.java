package re.homework.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "book")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    private String isbn;

    private String title;

    private int year;

    private double price;

    // Many Book - One Publisher
    @ManyToOne
    @JoinColumn(name = "publisher_name")
    private Publisher publisher;

    // Many Book - One Author
    @ManyToOne
    @JoinColumn(name = "author_name")
    private Author author;
}
