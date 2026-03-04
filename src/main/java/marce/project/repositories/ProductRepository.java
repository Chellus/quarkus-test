package marce.project.repositories;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.extern.slf4j.Slf4j;
import marce.project.models.ProductEntity;
import marce.project.models.request.ProductsRequest;
import marce.project.models.response.PageResponse;
import marce.project.utils.FilterQueryBuilder;

import java.util.Set;

@ApplicationScoped
@Slf4j
public class ProductRepository implements PanacheRepository<ProductEntity> {
    public PageResponse<ProductEntity> findAll(ProductsRequest request) {
        var query = FilterQueryBuilder.build(request);

        PanacheQuery<ProductEntity> panacheQuery = find(
                query.hql(),
                buildSort(request),
                query.params()
        );

        log.info("Filtros aplicados a productos: {}", FilterQueryBuilder.toReadableSQL(query.hql(), query.params()));

        return PageResponse.of(panacheQuery, request.getPage(), request.getSize());
    }

    private Sort buildSort(ProductsRequest page) {
        var allowed = Set.of("id", "name", "price", "createdAt");
        String col  = allowed.contains(page.getSortBy()) ? page.getSortBy() : "id";
        return "desc".equalsIgnoreCase(page.getSortDir())
                ? Sort.by(col).descending()
                : Sort.by(col).ascending();
    }
}
