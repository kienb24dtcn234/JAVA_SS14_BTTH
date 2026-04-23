package re.homework.model;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "warehouse_book")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class WareHouseBook {

    @EmbeddedId
    private WarehouseBookId id;

    private int count;

    @ManyToOne
    @MapsId("warehouseCode")
    @JoinColumn(name = "warehouse_code")
    private WareHouse warehouse;

    @ManyToOne
    @MapsId("bookIsbn")
    @JoinColumn(name = "book_isbn")
    private Book book;
}