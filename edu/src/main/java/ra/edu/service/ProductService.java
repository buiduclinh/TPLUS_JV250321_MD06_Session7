package ra.edu.service;

import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.Product;

import java.io.IOException;

public interface ProductService {
    Product findById(Long id);
    ApiDataResponse<Page<Product>> findAll(int page, int size);
    ApiDataResponse<Product> save(String image, MultipartFile multipartFile, Product product) throws IOException;
    ApiDataResponse<Product> update(String image, MultipartFile multipartFile, Product product) throws IOException;
    ApiDataResponse<Void> delete(Long id);
}
