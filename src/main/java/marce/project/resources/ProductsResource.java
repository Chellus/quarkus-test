package marce.project.resources;

import jakarta.inject.Inject;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import marce.project.models.ProductEntity;
import marce.project.models.request.ProductsRequest;
import marce.project.models.response.PageResponse;
import marce.project.repositories.ProductRepository;

@Path("/products")
public class ProductsResource {
    @Inject
    ProductRepository productRepository;

    @GET
    public PageResponse<ProductEntity> list(@BeanParam ProductsRequest productsRequest) {
        return productRepository.findAll(productsRequest);
    }
}
