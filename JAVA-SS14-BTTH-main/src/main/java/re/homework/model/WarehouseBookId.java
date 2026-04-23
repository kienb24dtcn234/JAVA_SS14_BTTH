package re.homework.model;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class WarehouseBookId implements Serializable {

    private Integer warehouseCode;
    private String bookIsbn;
}
