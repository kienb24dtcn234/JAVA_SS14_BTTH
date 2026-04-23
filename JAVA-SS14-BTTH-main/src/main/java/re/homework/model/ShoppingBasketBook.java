package re.homework.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "shopping_basket_book")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ShoppingBasketBook {

    @EmbeddedId
    private ShoppingBasketBookId id;

    private int count;

    @ManyToOne
    @MapsId("basketId")
    @JoinColumn(name = "shopping_basket_id")
    private ShoppingBasket basket;

    @ManyToOne
    @MapsId("bookIsbn")
    @JoinColumn(name = "book_isbn")
    private Book book;
}