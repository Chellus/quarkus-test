package marce.project.models.response;

import io.quarkus.hibernate.orm.panache.PanacheQuery;

import java.util.List;

public record PageResponse<T> (
        List<T> data,
        Long total,
        Integer page,
        Integer size,
        Integer totalPages
) {
    public static <T> PageResponse<T> of(PanacheQuery<T> query, int page, int size) {
        return new PageResponse<>(
                query.page(page, size).list(),
                query.count(),
                page,
                size,
                (int) Math.ceil((double) query.count() / size)
        );
    }
}
