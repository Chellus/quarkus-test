package marce.project.models.request;

import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.QueryParam;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PageRequest {
    @QueryParam("page")
    @DefaultValue("0")
    private int page;

    @QueryParam("size")
    @DefaultValue("20")
    private int size;

    @QueryParam("sortBy")
    @DefaultValue("id")
    private String sortBy;

    @QueryParam("sortDir")
    @DefaultValue("asc")
    private String sortDir;
}
