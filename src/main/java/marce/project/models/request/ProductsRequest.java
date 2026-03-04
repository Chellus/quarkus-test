package marce.project.models.request;

import jakarta.ws.rs.QueryParam;
import lombok.Getter;
import lombok.Setter;
import marce.project.utils.FilterField;
import marce.project.utils.FilterField.Op;

import java.util.List;

@Getter
@Setter
public class ProductsRequest extends PageRequest {
    @FilterField(op = Op.LIKE)
    @QueryParam("name")
    private String name;

    @FilterField(op = Op.IN)
    @QueryParam("category")
    private List<String> category;

    @FilterField(op = Op.EQ)
    @QueryParam("active")
    private Boolean active;

    @FilterField(op = Op.GTE, column = "price")
    @QueryParam("minPrice")
    private Double minPrice;

    @FilterField(op = Op.LTE, column = "price")
    @QueryParam("maxPrice")
    private Double maxPrice;
}
